package com.github.exopandora.shouldersurfing.config;

import com.github.exopandora.shouldersurfing.api.client.CeilingSize;
import com.github.exopandora.shouldersurfing.api.client.Perspective;
import com.github.exopandora.shouldersurfing.api.config.IPerspectiveConfig;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;
import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;
import net.neoforged.neoforge.common.ModConfigSpec.DoubleValue;
import net.neoforged.neoforge.common.ModConfigSpec.EnumValue;
import net.neoforged.neoforge.common.ModConfigSpec.IntValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.github.exopandora.shouldersurfing.ShoulderSurfingCommon.MOD_ID;

public class PerspectiveConfig implements IPerspectiveConfig {
	private final BooleanValue isThirdPersonReplaced;
	private final BooleanValue isFirstPersonEnabled;
	private final BooleanValue isThirdPersonFrontEnabled;
	private final BooleanValue isThirdPersonBackEnabled;
	private final ConfigValue<Perspective> defaultPerspective;
	private final BooleanValue isPerspectivePersistent;
	
	private final BooleanValue isTemporaryFirstPersonWhenAimingEnabled;
	private final IntValue temporaryFirstPersonWhenAimingMinimumTime;
	private final IntValue temporaryFirstPersonWhenAimingAdditionalTime;
	
	private final BooleanValue isTemporaryFirstPersonWhenClimbingEnabled;
	private final IntValue temporaryFirstPersonWhenClimbingMinimumTime;
	private final IntValue temporaryFirstPersonWhenClimbingAdditionalTime;
	
	private final BooleanValue isTemporaryFirstPersonWhenFallFlyingEnabled;
	private final IntValue temporaryFirstPersonWhenFallFlyingMinimumTime;
	private final IntValue temporaryFirstPersonWhenFallFlyingAdditionalTime;
	
	private final BooleanValue isTemporaryFirstPersonWhenInConstrainedSpaceEnabled;
	private final IntValue temporaryFirstPersonWhenInConstrainedSpaceMinimumTime;
	private final IntValue temporaryFirstPersonWhenInConstrainedSpaceAdditionalTime;
	private final IntValue temporaryFirstPersonWhenInConstrainedSpaceCooldownTime;
	private final DoubleValue temporaryFirstPersonWhenInConstrainedSpaceOffsetXThreshold;
	private final DoubleValue temporaryFirstPersonWhenInConstrainedSpaceOffsetYThreshold;
	private final DoubleValue temporaryFirstPersonWhenInConstrainedSpaceOffsetZThreshold;
	
	private final BooleanValue isTemporaryFirstPersonWhenIndoorsEnabled;
	private final IntValue temporaryFirstPersonWhenIndoorsMinimumTime;
	private final IntValue temporaryFirstPersonWhenIndoorsAdditionalTime;
	private final IntValue temporaryFirstPersonWhenIndoorsCooldownTime;
	private final EnumValue<CeilingSize> temporaryFirstPersonWhenIndoorsCeilingSize;
	private final IntValue temporaryFirstPersonWhenIndoorsMaxCeilingHeight;
	private final DoubleValue temporaryFirstPersonWhenIndoorsMinCeilingCoverage;
	private final ConfigValue<List<? extends String>> temporaryFirstPersonWhenIndoorsNonCeilingBlocks;
	
	private final BooleanValue isTemporaryFirstPersonWhenPassengerEnabled;
	private final IntValue temporaryFirstPersonWhenPassengerMinimumTime;
	private final IntValue temporaryFirstPersonWhenPassengerAdditionalTime;
	
	protected PerspectiveConfig(ModConfigSpec.Builder builder) {
		builder.push("perspective");
		
		this.defaultPerspective = builder
			.comment("The default perspective when you load the game.")
			.translation(MOD_ID + ".configuration.perspective.default_perspective")
			.defineEnum("default_perspective", Perspective.SHOULDER_SURFING, Perspective.values());
		
		this.isPerspectivePersistent = builder
			.comment("Whether to remember the last perspective used.")
			.translation(MOD_ID + ".configuration.perspective.remember_last_perspective")
			.define("remember_last_perspective", true);
		
		this.isThirdPersonReplaced = builder
			.comment("Whether to replace the default third person perspective.")
			.translation(MOD_ID + ".configuration.perspective.replace_default_perspective")
			.define("replace_default_perspective", false);
		
		this.isFirstPersonEnabled = builder
			.comment("Whether the first person perspective is enabled.")
			.translation(MOD_ID + ".configuration.perspective.first_person_enabled")
			.define("first_person_enabled", true);
		
		this.isThirdPersonFrontEnabled = builder
			.comment("Whether the third person front perspective is enabled.")
			.translation(MOD_ID + ".configuration.perspective.third_person_front_enabled")
			.define("third_person_front_enabled", true);
		
		this.isThirdPersonBackEnabled = builder
			.comment("Whether the third person back perspective is enabled.")
			.translation(MOD_ID + ".configuration.perspective.third_person_back_enabled")
			.define("third_person_back_enabled", true);
		
		builder.push("temporary_first_person");
		builder.push("when_aiming");
		
		this.isTemporaryFirstPersonWhenAimingEnabled = builder
			.comment("Whether to temporarily switch to first person when aiming.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_aiming.enabled")
			.define("enabled", false);
		
		this.temporaryFirstPersonWhenAimingMinimumTime = builder
			.comment("The minium time in ticks temporary first person will be active when aiming.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_aiming.minimum_time")
			.defineInRange("minimum_time", 60, 0, Integer.MAX_VALUE);
		
		this.temporaryFirstPersonWhenAimingAdditionalTime = builder
			.comment("The additional time in ticks the perspective will stay in temporary first person after aiming.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_aiming.additional_time")
			.defineInRange("additional_time", 20, 0, Integer.MAX_VALUE);
		
		builder.pop();
		builder.push("when_climbing");
		
		this.isTemporaryFirstPersonWhenClimbingEnabled = builder
			.comment("Whether to temporarily switch to first person when climbing.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_climbing.enabled")
			.define("enabled", false);
		
		this.temporaryFirstPersonWhenClimbingMinimumTime = builder
			.comment("The minium time in ticks temporary first person will be active when climbing.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_climbing.minimum_time")
			.defineInRange("minimum_time", 60, 0, Integer.MAX_VALUE);
		
		this.temporaryFirstPersonWhenClimbingAdditionalTime = builder
			.comment("The additional time in ticks the perspective will stay in temporary first person after climbing.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_climbing.additional_time")
			.defineInRange("additional_time", 20, 0, Integer.MAX_VALUE);
		
		builder.pop();
		builder.push("when_fall_flying");
		
		this.isTemporaryFirstPersonWhenFallFlyingEnabled = builder
			.comment("Whether to temporarily switch to first person when the fall flying.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_fall_flying.enabled")
			.define("enabled", false);
		
		this.temporaryFirstPersonWhenFallFlyingMinimumTime = builder
			.comment("The minium time in ticks temporary first person will be active when the fall flying.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_fall_flying.minimum_time")
			.defineInRange("minimum_time", 0, 0, Integer.MAX_VALUE);
		
		this.temporaryFirstPersonWhenFallFlyingAdditionalTime = builder
			.comment("The additional time in ticks the perspective will stay in temporary first person after landing.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_fall_flying.additional_time")
			.defineInRange("additional_time", 0, 0, Integer.MAX_VALUE);
		
		builder.pop();
		builder.push("when_in_constrained_space");
		
		this.isTemporaryFirstPersonWhenInConstrainedSpaceEnabled = builder
			.comment("Whether to temporarily switch to first person perspective when entering areas with limited height. For example, small buildings or caves.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_in_constrained_space.enabled")
			.define("enabled", false);
		
		this.temporaryFirstPersonWhenInConstrainedSpaceMinimumTime = builder
			.comment("The minium time in ticks temporary first person will be active when entering a constrained space.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_in_constrained_space.minimum_time")
			.defineInRange("minimum_time", 60, 0, Integer.MAX_VALUE);
		
		this.temporaryFirstPersonWhenInConstrainedSpaceAdditionalTime = builder
			.comment("The additional time in ticks the perspective will stay in temporary first person after leaving a constrained space.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_in_constrained_space.additional_time")
			.defineInRange("additional_time", 20, 0, Integer.MAX_VALUE);
		
		this.temporaryFirstPersonWhenInConstrainedSpaceCooldownTime = builder
			.comment("The time in ticks temporary first person will be on cooldown before it can be entered again.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_in_constrained_space.cooldown_time")
			.defineInRange("cooldown_time", 60, 0, Integer.MAX_VALUE);
		
		builder.push("offset_threshold");
		
		this.temporaryFirstPersonWhenInConstrainedSpaceOffsetXThreshold = builder
			.comment("The x-axis camera offset threshold. When the x-axis camera offset falls below the configured threshold, the perspective will switch to temporary first person.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_in_constrained_space.offset_threshold.offset_x")
			.defineInRange("offset_x", 0.1D, 0, Double.MAX_VALUE);
		
		this.temporaryFirstPersonWhenInConstrainedSpaceOffsetYThreshold = builder
			.comment("The y-axis camera offset threshold. When the y-axis camera offset falls below the configured threshold, the perspective will switch to temporary first person.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_in_constrained_space.offset_threshold.offset_y")
			.defineInRange("offset_y", 0.0D, 0, Double.MAX_VALUE);
		
		this.temporaryFirstPersonWhenInConstrainedSpaceOffsetZThreshold = builder
			.comment("The z-axis camera offset threshold. When the z-axis camera offset falls below the configured threshold, the perspective will switch to temporary first person.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_in_constrained_space.offset_threshold.offset_z")
			.defineInRange("offset_z", 0.1D, 0, Double.MAX_VALUE);
		
		builder.pop();
		builder.pop();
		builder.push("when_indoors");
		
		this.isTemporaryFirstPersonWhenIndoorsEnabled = builder
			.comment("Whether to temporarily switch to first person when indoors.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_indoors.enabled")
			.define("enabled", false);
		
		this.temporaryFirstPersonWhenIndoorsMinimumTime = builder
			.comment("The minium time in ticks temporary first person will be active when going indoors.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_indoors.minimum_time")
			.defineInRange("minimum_time", 60, 0, Integer.MAX_VALUE);
		
		this.temporaryFirstPersonWhenIndoorsAdditionalTime = builder
			.comment("The additional time in ticks the perspective will stay in temporary first person after going outdoors.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_indoors.additional_time")
			.defineInRange("additional_time", 20, 0, Integer.MAX_VALUE);
		
		this.temporaryFirstPersonWhenIndoorsCooldownTime = builder
			.comment("The time in ticks temporary first person will be on cooldown before it can be entered again.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_indoors.cooldown_time")
			.defineInRange("cooldown_time", 60, 0, Integer.MAX_VALUE);
		
		this.temporaryFirstPersonWhenIndoorsCeilingSize = builder
			.comment("The size of the ceiling in blocks that needs to exist above the player in order to be considered indoors.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_indoors.ceiling_size")
			.defineEnum("ceiling_size", CeilingSize.SIZE_3X3, CeilingSize.values());
		
		this.temporaryFirstPersonWhenIndoorsMaxCeilingHeight = builder
			.comment("The maximum height above the player to check for a ceiling. Set to 0 to check for ceilings at any height.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_indoors.max_ceiling_height")
			.defineInRange("max_ceiling_height", 0, 0, Integer.MAX_VALUE);
		
		this.temporaryFirstPersonWhenIndoorsMinCeilingCoverage = builder
			.comment("The minimum percentage of ceiling blocks that need to exist above the player in order to be considered indoors.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_indoors.min_ceiling_coverage")
			.defineInRange("min_ceiling_coverage", 100.0D, 0.0D, 100.0D);
		
		this.temporaryFirstPersonWhenIndoorsNonCeilingBlocks = builder
			.comment("The list of blocks that do not count as ceiling blocks. This config option supports regular expressions. Example: 'minecraft:.*leaves' matches 'minecraft:oak_leaves' and 'minecraft:spruce_leaves'.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_indoors.non_ceiling_blocks")
			.defineList("non_ceiling_blocks", ArrayList::new, String::new, Objects::nonNull);
		
		builder.pop();
		builder.push("when_passenger");
		
		this.isTemporaryFirstPersonWhenPassengerEnabled = builder
			.comment("Whether to temporarily switch to first person when the player is a passenger.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_passenger.enabled")
			.define("enabled", false);
		
		this.temporaryFirstPersonWhenPassengerMinimumTime = builder
			.comment("The minium time in ticks temporary first person will be active when the player is a passenger.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_passenger.minimum_time")
			.defineInRange("minimum_time", 0, 0, Integer.MAX_VALUE);
		
		this.temporaryFirstPersonWhenPassengerAdditionalTime = builder
			.comment("The additional time in ticks the perspective will stay in temporary first person after the player is no longer a passenger.")
			.translation(MOD_ID + ".configuration.perspective.temporary_first_person.when_passenger.additional_time")
			.defineInRange("additional_time", 0, 0, Integer.MAX_VALUE);
		
		builder.pop();
		builder.pop();
		builder.pop();
	}
	
	@Override
	public boolean isThirdPersonReplaced() {
		return this.isThirdPersonReplaced.get();
	}
	
	@Override
	public boolean isFirstPersonEnabled() {
		return this.isFirstPersonEnabled.get();
	}
	
	@Override
	public boolean isThirdPersonFrontEnabled() {
		return this.isThirdPersonFrontEnabled.get();
	}
	
	@Override
	public boolean isThirdPersonBackEnabled() {
		return this.isThirdPersonBackEnabled.get();
	}
	
	@Override
	public Perspective getDefaultPerspective() {
		return this.defaultPerspective.get();
	}
	
	public void setDefaultPerspective(Perspective perspective) {
		Config.CLIENT.set(this.defaultPerspective, perspective);
	}
	
	@Override
	public boolean isPerspectivePersistent() {
		return this.isPerspectivePersistent.get();
	}
	
	@Override
	public boolean isTemporaryFirstPersonWhenAimingEnabled() {
		return this.isTemporaryFirstPersonWhenAimingEnabled.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenAimingMinimumTime() {
		return this.temporaryFirstPersonWhenAimingMinimumTime.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenAimingAdditionalTime() {
		return this.temporaryFirstPersonWhenAimingAdditionalTime.get();
	}
	
	@Override
	public boolean isTemporaryFirstPersonWhenClimbingEnabled() {
		return this.isTemporaryFirstPersonWhenClimbingEnabled.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenClimbingMinimumTime() {
		return this.temporaryFirstPersonWhenClimbingMinimumTime.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenClimbingAdditionalTime() {
		return this.temporaryFirstPersonWhenClimbingAdditionalTime.get();
	}
	
	@Override
	public boolean isTemporaryFirstPersonWhenFallFlyingEnabled() {
		return this.isTemporaryFirstPersonWhenFallFlyingEnabled.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenFallFlyingMinimumTime() {
		return this.temporaryFirstPersonWhenFallFlyingMinimumTime.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenFallFlyingAdditionalTime() {
		return this.temporaryFirstPersonWhenFallFlyingAdditionalTime.get();
	}
	
	@Override
	public boolean isTemporaryFirstPersonWhenInConstrainedSpaceEnabled() {
		return this.isTemporaryFirstPersonWhenInConstrainedSpaceEnabled.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenInConstrainedSpaceMinimumTime() {
		return this.temporaryFirstPersonWhenInConstrainedSpaceMinimumTime.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenInConstrainedSpaceAdditionalTime() {
		return this.temporaryFirstPersonWhenInConstrainedSpaceAdditionalTime.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenInConstrainedSpaceCooldownTime() {
		return this.temporaryFirstPersonWhenInConstrainedSpaceCooldownTime.get();
	}
	
	@Override
	public double getTemporaryFirstPersonWhenInConstrainedSpaceOffsetXThreshold() {
		return this.temporaryFirstPersonWhenInConstrainedSpaceOffsetXThreshold.get();
	}
	
	@Override
	public double getTemporaryFirstPersonWhenInConstrainedSpaceOffsetYThreshold() {
		return this.temporaryFirstPersonWhenInConstrainedSpaceOffsetYThreshold.get();
	}
	
	@Override
	public double getTemporaryFirstPersonWhenInConstrainedSpaceOffsetZThreshold() {
		return this.temporaryFirstPersonWhenInConstrainedSpaceOffsetZThreshold.get();
	}
	
	@Override
	public boolean isTemporaryFirstPersonWhenIndoorsEnabled() {
		return this.isTemporaryFirstPersonWhenIndoorsEnabled.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenIndoorsMinimumTime() {
		return this.temporaryFirstPersonWhenIndoorsMinimumTime.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenIndoorsAdditionalTime() {
		return this.temporaryFirstPersonWhenIndoorsAdditionalTime.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenIndoorsCooldownTime() {
		return this.temporaryFirstPersonWhenIndoorsCooldownTime.get();
	}
	
	@Override
	public CeilingSize getTemporaryFirstPersonWhenIndoorsCeilingSize() {
		return this.temporaryFirstPersonWhenIndoorsCeilingSize.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenIndoorsMaxCeilingHeight() {
		return this.temporaryFirstPersonWhenIndoorsMaxCeilingHeight.get();
	}
	
	@Override
	public double getTemporaryFirstPersonWhenIndoorsMinCeilingCoverage() {
		return this.temporaryFirstPersonWhenIndoorsMinCeilingCoverage.get();
	}
	
	@Override
	public List<? extends String> getTemporaryFirstPersonWhenIndoorsNonCeilingBlocks() {
		return this.temporaryFirstPersonWhenIndoorsNonCeilingBlocks.get();
	}
	
	@Override
	public boolean isTemporaryFirstPersonWhenPassengerEnabled() {
		return this.isTemporaryFirstPersonWhenPassengerEnabled.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenPassengerMinimumTime() {
		return this.temporaryFirstPersonWhenPassengerMinimumTime.get();
	}
	
	@Override
	public int getTemporaryFirstPersonWhenPassengerAdditionalTime() {
		return this.temporaryFirstPersonWhenPassengerAdditionalTime.get();
	}
}
