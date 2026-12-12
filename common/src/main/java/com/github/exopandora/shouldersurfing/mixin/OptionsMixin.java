package com.github.exopandora.shouldersurfing.mixin;

import com.github.exopandora.shouldersurfing.api.client.IShoulderSurfing;
import com.github.exopandora.shouldersurfing.api.client.Perspective;
import com.github.exopandora.shouldersurfing.config.Config;
import com.github.exopandora.shouldersurfing.mixinduck.OptionsDuck;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.renderer.state.OptionsRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Options.class)
abstract class OptionsMixin implements OptionsDuck {
	@Shadow
	private CameraType cameraType;
	
	@Inject(
		at = @At("HEAD"),
		method = "setCameraType",
		cancellable = true
	)
	private void setCameraType(CameraType cameraType, CallbackInfo ci) {
		if (cameraType != this.cameraType) {
			var isShoulderSurfing = Config.CLIENT.getPerspectiveConfig().isThirdPersonReplaced() && cameraType == CameraType.THIRD_PERSON_BACK;
			var newPerspective = Perspective.of(cameraType, isShoulderSurfing);
			IShoulderSurfing.getInstance().changePerspective(newPerspective);
			ci.cancel();
		}
	}
	
	@Unique
	public void shouldersurfing$setCameraTypeDirect(CameraType cameraType) {
		this.cameraType = cameraType;
	}
	
	@Inject(
		method = "extractRenderState",
		at = @At("TAIL")
	)
	private void extractRenderState(final OptionsRenderState optionsState, CallbackInfo ci) {
		if (Minecraft.getInstance().getCameraEntity() != null && IShoulderSurfing.getInstance().isShoulderSurfing()) {
			optionsState.bobView = switch (Config.CLIENT.getCameraConfig().getViewBobbingMode()) {
				case INHERIT -> optionsState.bobView;
				case ON -> true;
				case OFF -> false;
			};
		}
	}
}
