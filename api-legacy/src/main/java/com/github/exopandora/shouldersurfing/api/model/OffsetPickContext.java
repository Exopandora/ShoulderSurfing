package com.github.exopandora.shouldersurfing.api.model;

import com.github.exopandora.shouldersurfing.api.client.IShoulderSurfing;
import com.github.exopandora.shouldersurfing.api.client.ShoulderSurfing;
import com.github.exopandora.shouldersurfing.legacy.mixinduck.IShoulderSurfingLegacy;
import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.Vec3;

import java.util.function.Predicate;

/**
 * @deprecated Replace with {@link com.github.exopandora.shouldersurfing.api.client.world.phys.OffsetPickContext}
 */
@Deprecated
public final class OffsetPickContext extends PickContext {
	final PickOrigin blockPickOrigin;
	final PickOrigin entityPickOrigin;
	
	public OffsetPickContext(Camera camera, ClipContext.Fluid fluidContext, Entity entity, Predicate<Entity> entityFilter, PickOrigin blockPickOrigin, PickOrigin entityPickOrigin) {
		super(camera, fluidContext, entity, entityFilter);
		this.blockPickOrigin = blockPickOrigin;
		this.entityPickOrigin = entityPickOrigin;
	}
	
	@Override
	public ClipContext.Block blockContext() {
		IShoulderSurfing instance = ShoulderSurfing.getInstance();
		
		if (instance.isAiming() || ((IShoulderSurfingLegacy) instance).getCrosshairRenderer().isCrosshairDynamic(this.entity())) {
			return ClipContext.Block.COLLIDER;
		}
		
		return ClipContext.Block.OUTLINE;
	}
	
	@Override
	public Couple<Vec3> entityTrace(double interactionRange, float partialTick) {
		return calcRay(this.camera(), this.entity(), interactionRange, partialTick, this.entityPickOrigin);
	}
	
	@Override
	public Couple<Vec3> blockTrace(double interactionRange, float partialTick) {
		return calcRay(this.camera(), this.entity(), interactionRange, partialTick, this.blockPickOrigin);
	}
	
	private static Couple<Vec3> calcRay(Camera camera, Entity entity, double interactionRange, float partialTick, PickOrigin pickOrigin) {
		Vec3 eyePosition = entity.getEyePosition(partialTick);
		Vec3 cameraPos = camera.getPosition();
		Vec3 cameraOffset = cameraPos.subtract(eyePosition);
		Vec3 renderOffset = ShoulderSurfing.getInstance().getCamera().getRenderOffset();
		Vec3 rayTraceStartOffset = new Vec3(camera.getLeftVector()).scale(renderOffset.x()).add(new Vec3(camera.getUpVector()).scale(renderOffset.y()));
		Vec3 viewVector = new Vec3(camera.getLookVector());
		double interactionRangeSq = Mth.square(interactionRange);
		
		if (rayTraceStartOffset.lengthSqr() < interactionRangeSq) {
			interactionRange = Math.sqrt(interactionRangeSq - rayTraceStartOffset.lengthSqr());
		}
		
		double distance = interactionRange + cameraOffset.distanceTo(rayTraceStartOffset);
		Vec3 startPos = pickOrigin.calc(cameraPos, eyePosition, rayTraceStartOffset);
		Vec3 endPos = cameraPos.add(viewVector.scale(distance));
		return new Couple<Vec3>(startPos, endPos);
	}
}
