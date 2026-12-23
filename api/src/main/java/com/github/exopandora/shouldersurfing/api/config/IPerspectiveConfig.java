package com.github.exopandora.shouldersurfing.api.config;

import com.github.exopandora.shouldersurfing.api.client.CeilingSize;
import com.github.exopandora.shouldersurfing.api.client.Perspective;

import java.util.List;

public interface IPerspectiveConfig {
	boolean isThirdPersonReplaced();
	
	boolean isFirstPersonEnabled();
	
	boolean isThirdPersonFrontEnabled();
	
	boolean isThirdPersonBackEnabled();
	
	Perspective getDefaultPerspective();
	
	boolean isPerspectivePersistent();
	
	@Deprecated
	default boolean isTemporaryFirstPersonInConstrainedSpacesEnabled() {
		return this.isTemporaryFirstPersonWhenInConstrainedSpaceEnabled();
	}
	
	@Deprecated
	default int getTemporaryFirstPersonInConstrainedSpacesMinimumTime() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpaceMinimumTime();
	}
	
	@Deprecated
	default int getTemporaryFirstPersonInConstrainedSpacesAdditionalTime() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpaceAdditionalTime();
	}
	
	@Deprecated
	default int getTemporaryFirstPersonInConstrainedSpacesCooldownTime() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpaceCooldownTime();
	}
	
	@Deprecated
	default double getTemporaryFirstPersonOffsetXThreshold() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpaceOffsetXThreshold();
	}
	
	@Deprecated
	default double getTemporaryFirstPersonOffsetYThreshold() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpaceOffsetYThreshold();
	}
	
	@Deprecated
	default double getTemporaryFirstPersonOffsetZThreshold() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpaceOffsetZThreshold();
	}
	
	boolean isTemporaryFirstPersonWhenAimingEnabled();
	
	int getTemporaryFirstPersonWhenAimingMinimumTime();
	
	int getTemporaryFirstPersonWhenAimingAdditionalTime();
	
	boolean isTemporaryFirstPersonWhenClimbingEnabled();
	
	int getTemporaryFirstPersonWhenClimbingMinimumTime();
	
	int getTemporaryFirstPersonWhenClimbingAdditionalTime();
	
	boolean isTemporaryFirstPersonWhenFallFlyingEnabled();
	
	int getTemporaryFirstPersonWhenFallFlyingMinimumTime();
	
	int getTemporaryFirstPersonWhenFallFlyingAdditionalTime();
	
	boolean isTemporaryFirstPersonWhenInConstrainedSpaceEnabled();
	
	int getTemporaryFirstPersonWhenInConstrainedSpaceMinimumTime();
	
	int getTemporaryFirstPersonWhenInConstrainedSpaceAdditionalTime();
	
	int getTemporaryFirstPersonWhenInConstrainedSpaceCooldownTime();
	
	double getTemporaryFirstPersonWhenInConstrainedSpaceOffsetXThreshold();
	
	double getTemporaryFirstPersonWhenInConstrainedSpaceOffsetYThreshold();
	
	double getTemporaryFirstPersonWhenInConstrainedSpaceOffsetZThreshold();
	
	boolean isTemporaryFirstPersonWhenIndoorsEnabled();
	
	int getTemporaryFirstPersonWhenIndoorsMinimumTime();
	
	int getTemporaryFirstPersonWhenIndoorsAdditionalTime();
	
	int getTemporaryFirstPersonWhenIndoorsCooldownTime();
	
	CeilingSize getTemporaryFirstPersonWhenIndoorsCeilingSize();
	
	int getTemporaryFirstPersonWhenIndoorsMaxCeilingHeight();
	
	double getTemporaryFirstPersonWhenIndoorsMinCeilingCoverage();
	
	List<? extends String> getTemporaryFirstPersonWhenIndoorsNonCeilingBlocks();
	
	boolean isTemporaryFirstPersonWhenPassengerEnabled();
	
	int getTemporaryFirstPersonWhenPassengerMinimumTime();
	
	int getTemporaryFirstPersonWhenPassengerAdditionalTime();
}
