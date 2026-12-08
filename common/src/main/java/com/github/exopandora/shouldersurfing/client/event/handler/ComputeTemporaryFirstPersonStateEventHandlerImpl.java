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
import com.github.exopandora.shouldersurfing.client.ShoulderSurfingCamera;
import com.github.exopandora.shouldersurfing.config.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class ComputeTemporaryFirstPersonStateEventHandlerImpl {
	public static class WhenAiming extends AbstractTemporaryFirstPersonStateHandler {
		public static final WhenAiming INSTANCE = new WhenAiming();
		
		private WhenAiming() {
			super();
		}
		
		@Override
		protected boolean isEnabled() {
			return Config.CLIENT.getPerspectiveConfig().isTemporaryFirstPersonWhenAimingEnabled();
		}
		
		@Override
		protected boolean isTemporaryFirstPersonActive() {
			return IShoulderSurfing.getInstance().isAiming();
		}
		
		@Override
		protected int getMinimumTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenAimingMinimumTime();
		}
		
		@Override
		protected int getAdditionalTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenAimingAdditionalTime();
		}
		
		@Override
		protected int getCooldownTime() {
			return 0;
		}
	}
	
	public static class WhenClimbing extends AbstractTemporaryFirstPersonStateHandler {
		public static final WhenClimbing INSTANCE = new WhenClimbing();
		
		private WhenClimbing() {
			super();
		}
		
		@Override
		protected boolean isEnabled() {
			return Config.CLIENT.getPerspectiveConfig().isTemporaryFirstPersonWhenClimbingEnabled();
		}
		
		@Override
		protected boolean isTemporaryFirstPersonActive() {
			var cameraEntity = Minecraft.getInstance().getCameraEntity();
			if (cameraEntity instanceof LivingEntity living) {
				return living.onClimbable();
			}
			return false;
		}
		
		@Override
		protected int getMinimumTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenClimbingMinimumTime();
		}
		
		@Override
		protected int getAdditionalTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenClimbingAdditionalTime();
		}
		
		@Override
		protected int getCooldownTime() {
			return 0;
		}
	}
	
	public static class WhenFallFlying extends AbstractTemporaryFirstPersonStateHandler {
		public static final WhenFallFlying INSTANCE = new WhenFallFlying();
		
		private WhenFallFlying() {
			super();
		}
		
		@Override
		protected boolean isEnabled() {
			return Config.CLIENT.getPerspectiveConfig().isTemporaryFirstPersonWhenFallFlyingEnabled();
		}
		
		@Override
		protected boolean isTemporaryFirstPersonActive() {
			var cameraEntity = Minecraft.getInstance().getCameraEntity();
			if (cameraEntity instanceof LivingEntity living) {
				return living.isFallFlying();
			}
			return false;
		}
		
		@Override
		protected int getMinimumTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenFallFlyingMinimumTime();
		}
		
		@Override
		protected int getAdditionalTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenFallFlyingAdditionalTime();
		}
		
		@Override
		protected int getCooldownTime() {
			return 0;
		}
	}
	
	public static class WhenInConstrainedSpaces extends AbstractTemporaryFirstPersonStateHandler {
		public static final WhenInConstrainedSpaces INSTANCE = new WhenInConstrainedSpaces();
		
		private WhenInConstrainedSpaces() {
			super();
		}
		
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
	
	public static class WhenIndoors extends AbstractTemporaryFirstPersonStateHandler {
		public static final WhenIndoors INSTANCE = new WhenIndoors();
		
		private WhenIndoors() {
			super();
		}
		
		@Override
		protected boolean isEnabled() {
			return Config.CLIENT.getPerspectiveConfig().isTemporaryFirstPersonWhenIndoorsEnabled();
		}
		
		@Override
		protected boolean isTemporaryFirstPersonActive() {
			var cameraEntity = Minecraft.getInstance().getCameraEntity();
			if (cameraEntity != null) {
				var ceilingRadius = Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenIndoorsCeilingSize().getRadius();
				var level = cameraEntity.level();
				var eyePos = BlockPos.containing(cameraEntity.getEyePosition(1.0F));
				var minX = eyePos.getX() - ceilingRadius;
				var maxX = eyePos.getX() + ceilingRadius + 1;
				var minY = eyePos.getY();
				var maxY = level.getMaxBuildHeight();
				var minZ = eyePos.getZ() - ceilingRadius;
				var maxZ = eyePos.getZ() + ceilingRadius + 1;
				return hasCeiling(level, minX, minY, minZ, maxX, maxY, maxZ);
			}
			return false;
		}
		
		private static boolean hasCeiling(Level level, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
			for (var x = minX; x < maxX; x++) {
				for (var z = minZ; z < maxZ; z++) {
					if (!hasColumnCollision(level, x, z, minY, maxY)) {
						return false;
					}
				}
			}
			return true;
		}
		
		private static boolean hasColumnCollision(Level level, int x, int z, int minY, int maxY) {
			for (var y = minY; y < maxY; y++) {
				var pos = new BlockPos(x, y, z);
				var blockState = level.getBlockState(pos);
				if (hasCollision(blockState, level, pos)) {
					return true;
				}
			}
			return false;
		}
		
		private static boolean hasCollision(BlockState blockState, Level level, BlockPos pos) {
			return !blockState.isAir() && !blockState.getCollisionShape(level, pos).isEmpty() && !ShoulderSurfingCamera.hasNoCollision(blockState, level, pos);
		}
		
		@Override
		protected int getMinimumTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenIndoorsMinimumTime();
		}
		
		@Override
		protected int getCooldownTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenIndoorsCooldownTime();
		}
		
		@Override
		protected int getAdditionalTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenIndoorsAdditionalTime();
		}
	}
	
	public static class WhenPassenger extends AbstractTemporaryFirstPersonStateHandler {
		public static final WhenPassenger INSTANCE = new WhenPassenger();
		
		private WhenPassenger() {
			super();
		}
		
		@Override
		protected boolean isEnabled() {
			return Config.CLIENT.getPerspectiveConfig().isTemporaryFirstPersonWhenPassengerEnabled();
		}
		
		@Override
		protected boolean isTemporaryFirstPersonActive() {
			var cameraEntity = Minecraft.getInstance().getCameraEntity();
			if (cameraEntity != null) {
				return cameraEntity.isPassenger();
			}
			return false;
		}
		
		@Override
		protected int getMinimumTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenPassengerMinimumTime();
		}
		
		@Override
		protected int getAdditionalTime() {
			return Config.CLIENT.getPerspectiveConfig().getTemporaryFirstPersonWhenPassengerAdditionalTime();
		}
		
		@Override
		protected int getCooldownTime() {
			return 0;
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
