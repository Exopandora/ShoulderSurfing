package com.github.exopandora.shouldersurfing.api.config;

import com.github.exopandora.shouldersurfing.api.client.CeilingSize;
import com.github.exopandora.shouldersurfing.api.client.Perspective;

public interface IPerspectiveConfig {
	boolean isThirdPersonReplaced();
	
	boolean isFirstPersonEnabled();
	
	boolean isThirdPersonFrontEnabled();
	
	boolean isThirdPersonBackEnabled();
	
	Perspective getDefaultPerspective();
	
	boolean isPerspectivePersistent();
	
	@Deprecated
	default boolean isTemporaryFirstPersonInConstrainedSpacesEnabled() {
		return this.isTemporaryFirstPersonWhenInConstrainedSpacesEnabled();
	}
	
	@Deprecated
	default int getTemporaryFirstPersonInConstrainedSpacesMinimumTime() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpacesMinimumTime();
	}
	
	@Deprecated
	default int getTemporaryFirstPersonInConstrainedSpacesAdditionalTime() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpacesAdditionalTime();
	}
	
	@Deprecated
	default int getTemporaryFirstPersonInConstrainedSpacesCooldownTime() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpacesCooldownTime();
	}
	
	@Deprecated
	default double getTemporaryFirstPersonOffsetXThreshold() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpacesOffsetXThreshold();
	}
	
	@Deprecated
	default double getTemporaryFirstPersonOffsetYThreshold() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpacesOffsetYThreshold();
	}
	
	@Deprecated
	default double getTemporaryFirstPersonOffsetZThreshold() {
		return this.getTemporaryFirstPersonWhenInConstrainedSpacesOffsetZThreshold();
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
	
	boolean isTemporaryFirstPersonWhenInConstrainedSpacesEnabled();
	
	int getTemporaryFirstPersonWhenInConstrainedSpacesMinimumTime();
	
	int getTemporaryFirstPersonWhenInConstrainedSpacesAdditionalTime();
	
	int getTemporaryFirstPersonWhenInConstrainedSpacesCooldownTime();
	
	double getTemporaryFirstPersonWhenInConstrainedSpacesOffsetXThreshold();
	
	double getTemporaryFirstPersonWhenInConstrainedSpacesOffsetYThreshold();
	
	double getTemporaryFirstPersonWhenInConstrainedSpacesOffsetZThreshold();
	
	boolean isTemporaryFirstPersonWhenIndoorsEnabled();
	
	int getTemporaryFirstPersonWhenIndoorsMinimumTime();
	
	int getTemporaryFirstPersonWhenIndoorsAdditionalTime();
	
	int getTemporaryFirstPersonWhenIndoorsCooldownTime();
	
	CeilingSize getTemporaryFirstPersonWhenIndoorsCeilingSize();
	
	boolean isTemporaryFirstPersonWhenPassengerEnabled();
	
	int getTemporaryFirstPersonWhenPassengerMinimumTime();
	
	int getTemporaryFirstPersonWhenPassengerAdditionalTime();
}
