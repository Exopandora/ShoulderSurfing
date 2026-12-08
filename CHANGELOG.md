# Unreleased
- Added options to automatically switch to temporary first person when indoors
  - Added the option to configure whether to switch to temporary first person when indoors (default: false)
  - Added the option to configure the cooldown time before temporary first person can be entered again (default: 60)
  - Added the option to configure the additional time to stay in temporary first person when going outdoors again (default: 20)
  - Added the option to configure the minimum time to stay in temporary first person when indoors (default: 60)
  - Added the option to configure the ceiling size required to trigger temporary first person (default: 3x3)
- Added options to automatically switch to temporary first person when aiming
  - Added the option to configure whether to switch to temporary first person when aiming (default: false)
  - Added the option to configure the additional time to stay in temporary first person when aiming (default: 20)
  - Added the option to configure the minimum time to stay in temporary first person when aiming (default: 60)
- Added options to automatically switch to temporary first person when aiming
  - Added the option to configure whether to switch to temporary first person when aiming (default: false)
  - Added the option to configure the additional time to stay in temporary first person when aiming (default: 20)
  - Added the option to configure the minimum time to stay in temporary first person when aiming (default: 60)
- Added options to automatically switch to temporary first person when being a passenger
  - Added the option to configure whether to switch to temporary first person when being a passenger (default: false)
  - Added the option to configure the additional time to stay in temporary first person when being a passenger (default: 0)
  - Added the option to configure the minimum time to stay in temporary first person when being a passenger (default: 0)
- Added options to automatically switch to temporary first person when fall flying
  - Added the option to configure whether to switch to temporary first person when fall flying (default: false)
  - Added the option to configure the additional time to stay in temporary first person when fall flying (default: 0)
  - Added the option to configure the minimum time to stay in temporary first person when fall flying (default: 0)
- Added options to automatically switch to temporary first person when climbing
  - Added the option to configure whether to switch to temporary first person when climbing (default: false)
  - Added the option to configure the additional time to stay in temporary first person when climbing (default: 20)
  - Added the option to configure the minimum time to stay in temporary first person when climbing (default: 60)
- Moved config options perspective.temporary_first_person_in_constrained_spaces.* to perspective.temporary_first_person.when_in_constrained_space.*
- Limited render type replacement to camera entity rendering pass which should lead to less visual artifacts
- Updated Russian translations (thanks to mpustovoi)
- Fixed underwater item interaction
- Fixed iris shader pipeline assignments
  - Fixed startup crash for iris 1.12.1+
  - Fixed transparency and enchantment glint issues

# 5.3.1
- Improved player transparency calculation
- Fixed a crash when using spectator mode
- Fixed lightmap color not being applied to armor and elytra when improved transparency is disabled
- Fixed ignore lists not working for Jade integration
- Fixed incorrect iris shader pipeline assignment (thanks to IMS)
- Removed mixin refmap references

# 5.3.0
- Added map item overlay rendering when in shoulder surfing perspective
  - Added config option for map item overlay rendering (default: enabled)
  - Added config option for map item overlay scaling (default: 40)
  - Added config option for map item overlay anchor (default: BOTTOM)
  - Added config options for map item overlay insets (default: 1, 1, 1, 1)
- Fixed block and item desync on multiplayer servers for certain item interactions
- Fixed compatibility with OptiFabric Reforged (thanks to Kynarain)

# 5.2.0
- Added config option to define unpickable invisible entities
- Added config option to ignore block pillars when calculating camera offsets
- Updated Russian translations (thanks to mpustovoi)
- Updated curios compatibility
- Fixed typo in mod description
- Removed obsolete boat riding check for transparent player entity rendering

# 5.1.2
- Fixed startup crash on forge
- Fixed resource pack format version

# 5.1.1
- Improved compatibility with iris
- Fixed a rare config related crash on (neo-)forge

# 5.1.0
- Updated to 26.3
  - Partially disabled integrations for curios until curios updates to 26.3
- Added options to automatically switch to temporary first person in constrained spaced
  - Added the option to configure whether to switch to temporary first person in constrained spaced
  - Added options to configure offset thresholds for each axis
  - Added the option to configure the cooldown time before temporary first person can be entered again
  - Added the option to configure the addition time to stay in temporary first person
  - Added the option to configure the minimum time to stay in temporary first person
- Added the option to turn the player x-rotation towards the camera when facing it
- Added the option to define non collidable blocks for the camera
  - Glass bocks now collide with the camera by default
- Added issue url to mod metadata
- Fixed cancellable event handlers not working correctly
- Fixed camera rotations when flying Cobblemon rides (Cobblemon 1.7)
- API: Added ComputeCameraDrag event
- API: Added ComputeCameraSway event
- API: Added PerspectiveChanged event

# 5.0.11
- Fixed compatibility with neat

# 5.0.10
- Trigger new release build

# 5.0.7
- Fixed dynamic crosshair remaining active after switching perspective

# 5.0.6
- Fixed curios compatibility plugin loading

# 5.0.5
- Fixed obstruction indicator remaining visible after switching perspective

# 5.0.4
- Improved compatibility with other crosshair mods for forge build (thanks to Fealtous)
- Fixed incorrect behavior of setXRot and setYRot API methods

# 5.0.3
- Updated traditional and simplified Chinese translations (thanks to Xinyang-Gao)

# 5.0.2
- Improved mod-compatibility

# 5.0.1
- Updated Russian translations (thanks to mpustovoi)

# 5.0.0
- Added config option to control player transparency effect when climbing (disabled by default)
- Changed default keybind for swapping shoulders from 'O' to 'U'
- Enabled config option "turn_player_x_rot_with_camera" by default
- Enabled config option "turn_player_y_rot_with_camera" by default
- Disabled config option "turn_with_player" by default
- The player no longer turns with the camera when "turn_with_player" is enabled
- The player now turns with the camera when 'pick_vector' is 'PLAYER' and 'crosshair_type' is 'DYNAMIC'
- Fixed eye height being too low when flying in creative
- Other optimizations and stability fixes
- Reorganized several config options. The following mapping can be used for migration:
    - camera.fov_override_enabled → camera.fov.fov_override_enabled
    - camera.fov_override → camera.fov.fov_override
    - camera.dynamically_adjust_offsets → camera.offset.dynamic_offsets
    - camera.camera_step_size → camera.offset.step_size
    - camera.follow_player_rotations → camera.turn_with_player
    - camera.follow_player_rotations_delay → camera.turn_with_player_delay
    - crosshair.obstruction.show_obstruction_indicator → crosshair.obstruction.obstruction_indicator
    - player.adjust_player_transparency → player.transparency.adjust_transparency
    - player.player_x_rot_follows_camera → player.turning.turn_player_x_rot_with_camera
    - player.player_y_rot_follows_camera → player.turning.turn_player_y_rot_with_camera
    - player.player_y_rot_follow_angle_limit → player.turning.turn_player_y_rot_angle_limit
    - player.turn_player_transparent_when_aiming → player.transparency.when_aiming
- Valkyrien Skies >2.4.11 is no longer marked as incompatible
- API: Replaced callback system with an event system
- API: It is now possible to register multiple plugin classes per mod
- API: The API was restructured and some parts were renamed. A migration guide can be found in the wiki: https://github.com/Exopandora/ShoulderSurfing/wiki/API-Documentation-v5-Migration
