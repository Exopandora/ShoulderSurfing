package com.github.exopandora.shouldersurfing.api.callback;

import com.github.exopandora.shouldersurfing.api.client.event.SetupCameraRotationEvent;
import com.github.exopandora.shouldersurfing.api.client.event.handler.SetupCameraRotationEventHandler;
import net.minecraft.client.player.LocalPlayer;

/**
 * This callback can be used to change the camera angle computation.
 *
 * @since 4.17.0
 * @deprecated Replace with {@link SetupCameraRotationEventHandler}
 */
@Deprecated
public interface ICameraRotationSetupCallback {
	/**
	 * @param context The arguments of this callback.
	 * @param result  The result of this callback.
	 * @since 4.17.0
	 * @deprecated Replace with {@link SetupCameraRotationEventHandler#handle(SetupCameraRotationEvent)}
	 */
	@Deprecated
	default void pre(CameraRotationSetupContext context, CameraRotationSetupResult result) {
	}
	
	/**
	 * @param context The arguments of this callback.
	 * @param result  The result of this callback.
	 * @since 4.17.0
	 * @deprecated Replace with {@link SetupCameraRotationEventHandler#handle(SetupCameraRotationEvent)}
	 */
	@Deprecated
	default void post(CameraRotationSetupContext context, CameraRotationSetupResult result) {
	}
	
	@Deprecated
	record CameraRotationSetupContext(LocalPlayer player, double deltaXRot, double deltaYRot) {
	}
	
	@Deprecated
	class CameraRotationSetupResult {
		private float xRot;
		private float yRot;
		
		public CameraRotationSetupResult(float xRot, float yRot) {
			this.xRot = xRot;
			this.yRot = yRot;
		}
		
		public float getXRot() {
			return this.xRot;
		}
		
		public void setXRot(float xRot) {
			this.xRot = xRot;
		}
		
		public float getYRot() {
			return this.yRot;
		}
		
		public void setYRot(float yRot) {
			this.yRot = yRot;
		}
	}
}
