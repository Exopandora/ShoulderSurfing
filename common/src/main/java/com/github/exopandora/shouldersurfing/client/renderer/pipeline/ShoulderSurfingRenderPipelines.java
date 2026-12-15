package com.github.exopandora.shouldersurfing.client.renderer.pipeline;

import com.github.exopandora.shouldersurfing.ShoulderSurfingCommon;
import com.github.exopandora.shouldersurfing.client.renderer.pipeline.variant.EntityRenderPipelineVariantExtensions;
import com.github.exopandora.shouldersurfing.mixin.RenderPipelinesAccessor;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.Locale;
import java.util.Optional;
import java.util.function.Consumer;

public class ShoulderSurfingRenderPipelines {
	public static RenderPipeline armorTranslucentNoCullGlint(@Nullable OitStage stage) {
		return RenderPipelines.dynamicPipeline(
			new RenderPipelines.EntityParameters(EntityRenderPipelineVariantExtensions.ARMOR_TRANSLUCENT_NO_CULL_GLINT, stage),
			"shouldersurfing_entity",
			parameters -> {
				var builder = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
					.withBindGroupLayout(BindGroupLayouts.PROJECTION)
					.withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
					.withBindGroupLayout(BindGroupLayouts.FOG)
					.withVertexShader("core/entity")
					.withFragmentShader(Identifier.fromNamespaceAndPath(ShoulderSurfingCommon.MOD_ID, "core/entity_translucent"))
					.withVertexBinding(0, DefaultVertexFormat.ENTITY)
					.withPrimitiveTopology(PrimitiveTopology.QUADS)
					.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
					.withBindGroupLayout(BindGroupLayouts.LIGHTING)
					.withShaderDefine("PER_FACE_LIGHTING")
					.withShaderDefine("ALPHA_CUTOUT", 0.1F)
					.withCull(false)
					.withSnippet(RenderPipelines.GLINT_SNIPPET);
				return finishDynamicPipeline(
					builder,
					"shouldersurfing_armor_translucent_no_cull_glint",
					true,
					parameters.oitStage(),
					nonOitSetup -> nonOitSetup
						.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
						.withDepthStencilState(DepthStencilState.DEFAULT),
					null,
					null,
					null,
					null,
					colorOutputSetup -> colorOutputSetup
						.withShaderDefine("NO_OVERLAY")
						.withBindGroupLayout(BindGroupLayouts.SAMPLER2)
				);
			}
		);
	}
	
	public static RenderPipeline trimmedArmorGlintTranslucent(@Nullable OitStage stage) {
		return RenderPipelines.dynamicPipeline(
			stage,
			"shouldersurfing_trimmed_armor_glint_translucent",
			parameters -> {
				var builder = RenderPipeline.builder(RenderPipelinesAccessor.getGlobalsSnippet())
					.withLocation(Identifier.fromNamespaceAndPath(ShoulderSurfingCommon.MOD_ID, "pipeline/glint_translucent"))
					.withBindGroupLayout(BindGroupLayouts.PROJECTION)
					.withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
					.withBindGroupLayout(BindGroupLayouts.FOG)
					.withVertexShader("core/glint")
					.withFragmentShader("core/glint")
					.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
					.withCull(false)
					.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
					.withPrimitiveTopology(PrimitiveTopology.QUADS);
				return finishDynamicPipeline(
					builder,
					"shouldersurfing_trimmed_armor_glint_translucent",
					true,
					parameters,
					nonOitSetup -> nonOitSetup
						.withDepthStencilState(new DepthStencilState(CompareOp.EQUAL, false))
						.withColorTargetState(new ColorTargetState(BlendFunction.GLINT))
						.build(),
					oitSetup -> oitSetup
						.withCull(false)
						.build(),
					oitTransmittanceSetup -> oitTransmittanceSetup
						.withDepthStencilState(new DepthStencilState(CompareOp.EQUAL, false))
						.build(),
					oitDepthBoundsSetup -> oitDepthBoundsSetup
						.withDepthStencilState(new DepthStencilState(CompareOp.EQUAL, false))
						.build(),
					oitAccumulateSetup -> oitAccumulateSetup
						.withDepthStencilState(new DepthStencilState(CompareOp.EQUAL, false))
						.withColorTargetState(new ColorTargetState(Optional.of(BlendFunction.GLINT), 15))
						.build(),
					colorOutputSetup -> colorOutputSetup
						.withBindGroupLayout(BindGroupLayouts.SAMPLER1)
						.withBindGroupLayout(BindGroupLayouts.SAMPLER2)
						.build()
				);
			}
		);
	}
	
	private static RenderPipeline finishDynamicPipeline(
		final RenderPipeline.Builder builder,
		final String baseName,
		final boolean supportsOit,
		final @Nullable OitStage oitStage,
		final @Nullable Consumer<RenderPipeline.Builder> nonOitSetup,
		final @Nullable Consumer<RenderPipeline.Builder> oitSetup,
		final @Nullable Consumer<RenderPipeline.Builder> oitDepthBoundsSetup,
		final @Nullable Consumer<RenderPipeline.Builder> oitTransmittanceSetup,
		final @Nullable Consumer<RenderPipeline.Builder> oitAccumulateSetup,
		final @Nullable Consumer<RenderPipeline.Builder> colorOutputSetup
	) {
		if (oitStage != null) {
			if (!supportsOit) {
				throw new IllegalArgumentException("OIT stage must be null for pipeline permutation of \"" + baseName + "\" which doesn't support OIT.");
			}
			if (oitSetup != null) {
				oitSetup.accept(builder);
			}
			switch (oitStage) {
				case DEPTH_BOUNDS:
					builder.withSnippet(RenderPipelines.OIT_DEPTH_BOUNDS_SNIPPET);
					if (oitDepthBoundsSetup != null) {
						oitDepthBoundsSetup.accept(builder);
					}
					break;
				case TRANSMITTANCE:
					builder.withSnippet(RenderPipelines.OIT_TRANSMITTANCE_SNIPPET);
					if (oitTransmittanceSetup != null) {
						oitTransmittanceSetup.accept(builder);
					}
					break;
				case ACCUMULATE:
					builder.withSnippet(RenderPipelines.OIT_ACCUMULATE_SNIPPET);
					if (oitAccumulateSetup != null) {
						oitAccumulateSetup.accept(builder);
					}
					
					if (colorOutputSetup != null) {
						colorOutputSetup.accept(builder);
					}
			}
		} else {
			if (nonOitSetup != null) {
				nonOitSetup.accept(builder);
			}
			if (colorOutputSetup != null) {
				colorOutputSetup.accept(builder);
			}
		}
		builder.withLocation(
			Identifier.fromNamespaceAndPath(
				ShoulderSurfingCommon.MOD_ID,
				"pipeline/"
					+ (oitStage != null ? "oit_" + oitStage.name().toLowerCase(Locale.ROOT) + "_" : "")
					+ baseName
			)
		);
		return builder.build();
	}
}
