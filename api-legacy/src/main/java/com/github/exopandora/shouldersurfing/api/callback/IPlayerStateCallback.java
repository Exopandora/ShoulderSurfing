package com.github.exopandora.shouldersurfing.api.callback;

import com.github.exopandora.shouldersurfing.api.client.event.ComputePlayerAttackStateEvent;
import com.github.exopandora.shouldersurfing.api.client.event.ComputePlayerInteractionStateEvent;
import com.github.exopandora.shouldersurfing.api.client.event.ComputePlayerPickStateEvent;
import com.github.exopandora.shouldersurfing.api.client.event.ComputePlayerRideBoatStateEvent;
import com.github.exopandora.shouldersurfing.api.client.event.ComputePlayerUseItemStateEvent;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerAttackStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerInteractionStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerPickStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerRideBoatStateEventHandler;
import com.github.exopandora.shouldersurfing.api.client.event.handler.ComputePlayerUseItemStateEventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * This callback allows providing the raw input state that Shoulder Surfing uses to determine whether the player is attacking, interacting with an item, or picking (mouse middle click).
 * <p>
 * It does not define what should happen — Shoulder Surfing decides that based on its own logic.
 * <p>
 * For example, a controller mod can report that the attack input is pressed using <code>isAttacking</code>, without caring what Shoulder Surfing does in response.
 * <p>
 * Consider using a different API if you want to control the exact behavior. The exact behavior when any of these is <code>true</code> is handled entirely by Shoulder Surfing.
 * <p>
 * The final result is calculated from all partial results using a logical OR.
 * <p>
 * If no callback provides a definitive result, the default logic is used.
 *
 * @since 4.15.0
 * @deprecated Replace with
 *     {@link ComputePlayerAttackStateEventHandler},
 *     {@link ComputePlayerInteractionStateEventHandler},
 *     {@link ComputePlayerPickStateEventHandler},
 *     {@link ComputePlayerUseItemStateEventHandler} and
 *     {@link ComputePlayerRideBoatStateEventHandler}
 */
@Deprecated
public interface IPlayerStateCallback {
	/**
	 * Determines whether the player is currently attacking.
	 * <p>
	 * Default value expression:
	 * <pre>{@code
	 * minecraft.options.keyAttack.isDown()
	 * }</pre>
	 * <p>
	 * <p>
	 * An example use case is to support custom keybinds that differ from the vanilla attack key, or for a controller mod that supports only input/button binds.
	 *
	 * @param context The arguments of this callback.
	 *                <ul>
	 *                  <li>{@link Result#TRUE} – forces the attack state to <code>true</code></li>
	 *                  <li>{@link Result#FALSE} – forces the attack state to <code>false</code></li>
	 *                  <li>{@link Result#PASS} – ignores this callback and lets others or the default logic decide</li>
	 *                </ul>
	 * @since 4.15.0
	 * @deprecated Replace with {@link ComputePlayerAttackStateEventHandler#handle(ComputePlayerAttackStateEvent)}
	 */
	@Deprecated
	default @NotNull Result isAttacking(@NotNull IsAttackingContext context) {
		return Result.PASS;
	}
	
	@Deprecated
	record IsAttackingContext(@NotNull Minecraft minecraft) {
	}
	
	/**
	 * Determines whether the player is currently interacting with an item.
	 * <p>
	 * Default value expression:
	 * <pre>{@code
	 * minecraft.options.keyUse.isDown() && !cameraEntity.isUsingItem()
	 * }</pre>
	 * <p>
	 * <p>
	 * An example use case is to support custom keybinds that differ from the vanilla use key, or for a controller mod that supports only input/button binds.
	 *
	 * @param context The arguments of this callback.
	 *                <ul>
	 *                  <li>{@link Result#TRUE} – forces the interacting state to <code>true</code></li>
	 *                  <li>{@link Result#FALSE} – forces the interacting state to <code>false</code></li>
	 *                  <li>{@link Result#PASS} – ignores this callback and lets others or the default logic decide</li>
	 *                </ul>
	 * @since 4.15.0
	 * @deprecated Replace with {@link ComputePlayerInteractionStateEventHandler#handle(ComputePlayerInteractionStateEvent)}
	 */
	@Deprecated
	default @NotNull Result isInteracting(@NotNull IsInteractingContext context) {
		return Result.PASS;
	}
	
	@Deprecated
	record IsInteractingContext(@NotNull Minecraft minecraft, @NotNull LivingEntity cameraEntity) {
	}
	
	/**
	 * Determines whether the player is currently picking with an item.
	 * <p>
	 * Default value expression:
	 * <pre>{@code
	 * minecraft.options.keyPickItem.isDown()
	 * }</pre>
	 * <p>
	 * <p>
	 * An example use case is to support custom keybinds that differ from the vanilla pick key (mouse middle button), or for a controller mod that supports only input/button binds.
	 *
	 * @param context The arguments of this callback.
	 *                <ul>
	 *                  <li>{@link Result#TRUE} – forces the picking state to <code>true</code></li>
	 *                  <li>{@link Result#FALSE} – forces the picking state to <code>false</code></li>
	 *                  <li>{@link Result#PASS} – ignores this callback and lets others or the default logic decide</li>
	 *                </ul>
	 * @since 4.15.0
	 * @deprecated Replace with {@link ComputePlayerPickStateEventHandler#handle(ComputePlayerPickStateEvent)}
	 */
	@Deprecated
	default @NotNull Result isPicking(@NotNull IsPickingContext context) {
		return Result.PASS;
	}
	
	@Deprecated
	record IsPickingContext(@NotNull Minecraft minecraft) {
	}
	
	/**
	 * Determines whether the player is currently using an item.
	 * <p>
	 * Default value expression:
	 * <pre>{@code
	 * cameraEntity.isUsingItem() && !cameraEntity.getUseItem().has(DataComponents.FOOD)
	 * }</pre>
	 * <p>
	 *
	 * @param context The arguments of this callback.
	 *                <ul>
	 *                  <li>{@link Result#TRUE} – forces the using state to <code>true</code></li>
	 *                  <li>{@link Result#FALSE} – forces the using state to <code>false</code></li>
	 *                  <li>{@link Result#PASS} – ignores this callback and lets others or the default logic decide</li>
	 *                </ul>
	 * @since 4.15.0
	 * @deprecated Replace with {@link ComputePlayerUseItemStateEventHandler#handle(ComputePlayerUseItemStateEvent)}
	 */
	@Deprecated
	default @NotNull Result isUsingItem(@NotNull IsUsingContext context) {
		return Result.PASS;
	}
	
	@Deprecated
	record IsUsingContext(@NotNull Minecraft minecraft, @NotNull LivingEntity cameraEntity) {
	}
	
	/**
	 * Determines whether the player is currently riding a boat.
	 *
	 * @param context The arguments of this callback.
	 *                <ul>
	 *                  <li>{@link Result#TRUE} – forces the riding boat state to <code>true</code></li>
	 *                  <li>{@link Result#FALSE} – forces the riding boat state to <code>false</code></li>
	 *                  <li>{@link Result#PASS} – ignores this callback and lets others or the default logic decide</li>
	 *                </ul>
	 * @since 4.17.0
	 * @deprecated Replace with {@link ComputePlayerRideBoatStateEventHandler#handle(ComputePlayerRideBoatStateEvent)}
	 */
	@Deprecated
	default @NotNull Result isRidingBoat(@NotNull IsRidingBoatContext context) {
		return Result.PASS;
	}
	
	@Deprecated
	record IsRidingBoatContext(@NotNull Minecraft minecraft, @NotNull Entity cameraEntity, @NotNull Entity vehicle) {
	}
	
	/**
	 * Represents the possible outcomes of an {@link IPlayerStateCallback}.
	 */
	@Deprecated
	enum Result {
		TRUE,
		FALSE,
		/**
		 * Defers to other callbacks or the default logic.
		 */
		PASS;
		
		/**
		 * Converts a {@link Boolean} value to a {@link Result}.
		 *
		 * @param b the Boolean to convert; may be null
		 * @return {@link #TRUE} if {@code b} is {@code true}, {@link #FALSE} if {@code b} is {@code false}, {@link #PASS} if {@code b} is {@code null}
		 */
		static @NotNull Result of(@Nullable Boolean b) {
			return b == null ? PASS : b ? TRUE : FALSE;
		}
	}
}
