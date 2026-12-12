package com.github.exopandora.shouldersurfing.compat.iris;

import com.github.exopandora.shouldersurfing.client.renderer.ShoulderSurfingRenderPipelines;
import com.github.exopandora.shouldersurfing.client.renderer.pipeline.variant.EntityRenderPipelineVariantExtensions;
import net.irisshaders.iris.api.v0.IrisApi;
import net.irisshaders.iris.pipeline.IrisPipelines;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.minecraft.client.renderer.pipeline.RenderPipelines;

public class IrisCompat {
	public static void assignPipelines() {
		IrisPipelines.assignPipeline(RenderPipelines.entity(new RenderPipelines.EntityParameters(EntityRenderPipelineVariantExtensions.ARMOR_TRANSLUCENT_NO_CULL, null)), ShaderKey.ENTITIES_TRANSLUCENT);
		IrisPipelines.assignPipeline(ShoulderSurfingRenderPipelines.armorTranslucentNoCullGlint(null), ShaderKey.ENTITIES_TRANSLUCENT_GLINT);
		IrisPipelines.assignPipeline(RenderPipelines.entity(new RenderPipelines.EntityParameters(EntityRenderPipelineVariantExtensions.ARMOR_TRIM_TRANSLUCENT_DECAL, null)), ShaderKey.ENTITIES_TRANSLUCENT);
		IrisPipelines.assignPipeline(ShoulderSurfingRenderPipelines.trimmedArmorGlintTranslucent(null), ShaderKey.GLINT);
		
		IrisPipelines.assignPipelineShadow(RenderPipelines.entity(new RenderPipelines.EntityParameters(EntityRenderPipelineVariantExtensions.ARMOR_TRANSLUCENT_NO_CULL, null)), ShaderKey.SHADOW_ENTITIES_CUTOUT);
		IrisPipelines.assignPipelineShadow(ShoulderSurfingRenderPipelines.armorTranslucentNoCullGlint(null), ShaderKey.SHADOW_ENTITIES_CUTOUT);
		IrisPipelines.assignPipelineShadow(RenderPipelines.entity(new RenderPipelines.EntityParameters(EntityRenderPipelineVariantExtensions.ARMOR_TRIM_TRANSLUCENT_DECAL, null)), ShaderKey.SHADOW_ENTITIES_CUTOUT);
		IrisPipelines.assignPipelineShadow(ShoulderSurfingRenderPipelines.trimmedArmorGlintTranslucent(null), ShaderKey.SHADOW_ENTITIES_CUTOUT);
	}
}
