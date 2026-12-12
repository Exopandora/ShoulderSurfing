package com.github.exopandora.shouldersurfing.mixin;

import com.github.exopandora.shouldersurfing.client.renderer.pipeline.variant.EntityRenderPipelineVariantExtensions;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;
import net.minecraft.client.renderer.pipeline.variant.VariantValuesList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderPipelineVariant.class)
class EntityRenderPipelineVariantMixin {
	@Shadow
	private static @Final VariantValuesList<EntityRenderPipelineVariant> VALUES;
	
	@Inject(
		method = "<clinit>",
		at = @At("TAIL")
	)
	private static void init(CallbackInfo ci) {
		VALUES.add(EntityRenderPipelineVariantExtensions.ARMOR_TRANSLUCENT_NO_CULL);
		VALUES.add(EntityRenderPipelineVariantExtensions.ARMOR_TRANSLUCENT_NO_CULL_GLINT);
		VALUES.add(EntityRenderPipelineVariantExtensions.ARMOR_TRIM_TRANSLUCENT_DECAL);
	}
}
