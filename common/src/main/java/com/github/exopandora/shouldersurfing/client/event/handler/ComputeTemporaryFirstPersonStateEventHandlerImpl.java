package com.github.exopandora.shouldersurfing.client.event.handler;

import com.github.exopandora.shouldersurfing.api.client.IShoulderSurfing;
import com.github.exopandora.shouldersurfing.api.client.IShoulderSurfingCamera;
import com.github.exopandora.shouldersurfing.api.client.Perspective;
import com.github.exopandora.shouldersurfing.api.client.event.ComputeTemporaryFirstPersonStateEvent;
import com.github.exopandora.shouldersurfing.api.client.event.PerspectiveChangedEvent;
import com.github.exopandora.shouldersurfing.api.client.event.TickEvent;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputeTemporaryFirstPersonStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.PerspectiveChangedEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.TickEventHandler;
import com.github.exopandora.shouldersurfing.config.Config;

public class ComputeTemporaryFirstPersonStateEventHandlerImpl {
	public enum WhenAiming implements ComputeTemporaryFirstPersonStateEventHandler {
		INSTANCE;
		
		@Override
		public void handle(ComputeTemporaryFirstPersonStateEvent event) {
			if (!event.getResult()) {
				var result = switch (Config.CLIENT.getCrosshairConfig().getCrosshairType()) {
					case STATIC_WITH_1PP, DYNAMIC_WITH_1PP -> IShoulderSurfing.getInstance().isAiming();
					default -> false;
				};
				event.setResult(result);
			}
		}
	}
	
	public static class ConstrainedSpace extends AbstractTemporaryFirstPersonStateHandler {
		public static final ConstrainedSpace INSTANCE = new ConstrainedSpace();
		
		@Override
		protected boolean isEnabled() {
			return Config.CLIENT.getPerspectiveConfig().isTemporaryFirstPersonWhenInConstrainedSpacesEnabled();
		}
		
		@Override
		protected boolean isTemporaryFirstPersonActive() {
			IShoulderSurfingCamera camera = IShoulderSurfing.getInstance().getCamera();
			var perspectiveConfig = Config.CLIENT.getPerspectiveConfig();
			var cameraConfig = Config.CLIENT.getCameraConfig();
			var thresholdX = Math.min(
				perspectiveConfig.getTemporaryFirstPersonWhenInConstrainedSpacesOffsetXThreshold(),
				Math.abs(cameraConfig.getOffsetX()) - 0.0001
			);
			var renderOffsetX = Math.abs(camera.getRenderOffset().x);
			if (renderOffsetX < thresholdX) {
				return true;
			}
			var thresholdY = Math.min(
				perspectiveConfig.getTemporaryFirstPersonWhenInConstrainedSpacesOffsetYThreshold(),
				Math.abs(cameraConfig.getOffsetY()) - 0.0001
			);
			var renderOffsetY = Math.abs(camera.getRenderOffset().y);
			if (renderOffsetY < thresholdY) {
				return true;
			}
			var thresholdZ = Math.min(
				perspectiveConfig.getTemporaryFirstPersonWhenInConstrainedSpacesOffsetZThreshold(),
				Math.abs(cameraConfig.getOffsetZ()) - 0.0001
			);
			var renderOffsetZ = Math.abs(camera.getRenderOffset().z);
			return renderOffsetZ < thresholdZ;
		}
		
		@Override
		protected int getMinimumTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenInConstrainedSpacesMinimumTime();
		}
		
		@Override
		protected int getCooldownTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenInConstrainedSpacesCooldownTime();
		}
		
		@Override
		protected int getAdditionalTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenInConstrainedSpacesAdditionalTime();
		}
	}
	
	private abstract static class AbstractTemporaryFirstPersonStateHandler implements ComputeTemporaryFirstPersonStateEventHandler, PerspectiveChangedEventHandler, TickEventHandler {
		private boolean isTemporaryFirstPersonActive;
		private int minimumTimeRemaining;
		private int additionalTimeRemaining;
		private int cooldownTimeRemaining;
		
		@Override
		public void handle(ComputeTemporaryFirstPersonStateEvent event) {
			if (!event.getResult()) {
				event.setResult(
					(this.isTemporaryFirstPersonActive || this.additionalTimeRemaining > 0 || this.minimumTimeRemaining > 0)
						&& this.cooldownTimeRemaining == 0
				);
			}
		}
		
		@Override
		public void handle(TickEvent event) {
			if (this.isEnabled()) {
				this.isTemporaryFirstPersonActive = this.isTemporaryFirstPersonActive();
				if (this.isTemporaryFirstPersonActive) {
					this.additionalTimeRemaining = this.getAdditionalTime();
				} else if (this.additionalTimeRemaining > 0) {
					this.additionalTimeRemaining--;
				}
				if (this.minimumTimeRemaining > 0) {
					this.minimumTimeRemaining--;
				}
				if (this.cooldownTimeRemaining > 0) {
					this.cooldownTimeRemaining--;
				}
			} else {
				this.isTemporaryFirstPersonActive = false;
				this.additionalTimeRemaining = 0;
				this.cooldownTimeRemaining = 0;
				this.minimumTimeRemaining = 0;
			}
		}
		
		@Override
		public void handle(PerspectiveChangedEvent event) {
			if (IShoulderSurfing.getInstance().isTemporaryFirstPerson()) {
				if (event.getPerspective() != Perspective.FIRST_PERSON) {
					this.cooldownTimeRemaining = this.getCooldownTime();
					this.additionalTimeRemaining = 0;
					this.minimumTimeRemaining = 0;
				} else if (this.isTemporaryFirstPersonActive) {
					this.minimumTimeRemaining = this.getMinimumTime();
				}
			}
		}
		
		protected abstract boolean isEnabled();
		
		protected abstract boolean isTemporaryFirstPersonActive();
		
		protected abstract int getMinimumTime();
		
		protected abstract int getCooldownTime();
		
		protected abstract int getAdditionalTime();
	}
}
