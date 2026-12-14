package com.github.exopandora.shouldersurfing.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(RenderPipelines.class)
public interface RenderPipelinesAccessor {
	@Accessor("GLOBALS_SNIPPET")
	static RenderPipeline.Snippet getGlobalsSnippet() {
		throw new AssertionError();
	}
}
