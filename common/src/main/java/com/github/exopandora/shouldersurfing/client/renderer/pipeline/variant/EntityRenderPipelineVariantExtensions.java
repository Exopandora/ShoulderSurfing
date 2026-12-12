package com.github.exopandora.shouldersurfing.client.renderer.pipeline.variant;

import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;

public class EntityRenderPipelineVariantExtensions {
	public static final EntityRenderPipelineVariant ARMOR_TRANSLUCENT_NO_CULL =
		new EntityRenderPipelineVariant(
			"armor_translucent_no_cull",
			new ColorTargetState(BlendFunction.TRANSLUCENT),
			DepthStencilState.DEFAULT,
			EntityRenderPipelineVariant.Lighting.PER_FACE,
			true,
			false,
			true,
			false,
			false,
			false,
			false,
			false,
			false
		);
	public static final EntityRenderPipelineVariant ARMOR_TRANSLUCENT_NO_CULL_GLINT =
		new EntityRenderPipelineVariant(
			"armor_translucent_no_cull_glint",
			new ColorTargetState(BlendFunction.TRANSLUCENT),
			DepthStencilState.DEFAULT,
			EntityRenderPipelineVariant.Lighting.PER_FACE,
			true,
			false,
			true,
			false,
			true,
			false,
			false,
			false,
			false
		);
	public static final EntityRenderPipelineVariant ARMOR_TRIM_TRANSLUCENT_DECAL =
		new EntityRenderPipelineVariant(
			"armor_trim_translucent_decal",
			new ColorTargetState(BlendFunction.TRANSLUCENT),
			new DepthStencilState(CompareOp.EQUAL, false),
			EntityRenderPipelineVariant.Lighting.PER_FACE,
			true,
			false,
			true,
			false,
			false,
			false,
			false,
			false,
			false
		);
}
