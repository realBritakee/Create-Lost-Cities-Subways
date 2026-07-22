# Changelog

All notable changes to this project will be documented in this file.

## [1.1.2] - 2026-06-29

### Fixed
- **Subway Entry Generation:** Fixed a missing ramp in the central shaft of subway entries. The parts were originally generating a 6x6 open void instead of a solid staircase for train tracks. Added a solid 1:1 staircase ramp made of polished deepslate to allow Create tracks to be placed downward into the subway entries seamlessly.

## [1.1.1] - 2026-06-25

### Fixed
- **Chunk Generation Crash:** Fixed a critical chunk generation crash that occurred when spawning subway stations.
- **Ghost Block Entity Lag / Freeze:** Fixed an issue where Lost Cities leaves behind "ghost" block entities when it uses minecraft:structure_void to clear blocks (e.g. slicing through a library). These ghost entities caused massive log spam (Failed to create block entity) that would freeze world generation and crash the JVM. Added a ChunkCleanupListener that automatically scrubs corrupt block entities from pendingBlockEntities during chunk loading.

