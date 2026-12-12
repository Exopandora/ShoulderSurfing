package com.github.exopandora.shouldersurfing.compat.mixin.iris;

import com.github.exopandora.shouldersurfing.compat.iris.IrisCompat;
import net.irisshaders.iris.pipeline.IrisPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(IrisPipelines.class)
class IrisPipelinesMixin {
	@Inject(
		method = "<clinit>",
		at = @At("TAIL")
	)
	private static void init(CallbackInfo ci) {
		IrisCompat.assignPipelines();
	}
}
