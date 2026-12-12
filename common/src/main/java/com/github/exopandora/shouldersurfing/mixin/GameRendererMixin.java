package com.github.exopandora.shouldersurfing.mixin;

import com.github.exopandora.shouldersurfing.api.client.IShoulderSurfing;
import com.github.exopandora.shouldersurfing.api.client.ViewBobbingMode;
import com.github.exopandora.shouldersurfing.client.ShoulderSurfing;
import com.github.exopandora.shouldersurfing.config.Config;
import net.minecraft.client.CameraType;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
	@Inject(
		method = "render",
		at = @At("TAIL")
	)
	private void render(CallbackInfo ci) {
		ShoulderSurfing.getInstance().getCameraEntityRenderer().setCameraEntityRenderState(null);
	}
	
	@Redirect(
		method = "render3dHud",
		at = @At(
			value = "INVOKE",
			target = "net/minecraft/client/CameraType.isFirstPerson()Z"
		)
	)
	private boolean doRenderCrosshair(CameraType cameraType) {
		return IShoulderSurfing.getInstance().getCrosshairRenderer().isCrosshairVisible();
	}
	
	@Inject(
		method = "bobView",
		at = @At("HEAD"),
		cancellable = true
	)
	private void bobView(CallbackInfo ci) {
		if (IShoulderSurfing.getInstance().isShoulderSurfing()) {
			if (Config.CLIENT.getCameraConfig().getViewBobbingMode() == ViewBobbingMode.OFF) {
				ci.cancel();
			}
		}
	}
}
