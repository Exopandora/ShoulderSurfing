package com.github.exopandora.shouldersurfing.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.function.Consumer;

@Mixin(RenderPipelines.class)
public interface RenderPipelinesAccessor {
	@Accessor("GLOBALS_SNIPPET")
	static RenderPipeline.Snippet getGlobalsSnippet() {
		throw new AssertionError();
	}
	
	@Invoker
	static RenderPipeline invokeFinishDynamicPipeline(
		final RenderPipeline.Builder builder,
		final String baseName,
		final boolean supportsOit,
		final @Nullable OitStage oitStage,
		final @Nullable Consumer<RenderPipeline.Builder> nonOitSetup,
		final @Nullable Consumer<RenderPipeline.Builder> oitSetup,
		final @Nullable Consumer<RenderPipeline.Builder> oitAccumulateSetup,
		final @Nullable Consumer<RenderPipeline.Builder> colorOutputSetup,
		final @Nullable String locationPostfix
	) {
		throw new AssertionError();
	}
}
