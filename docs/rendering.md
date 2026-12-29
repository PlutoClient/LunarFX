# Rendering integration

LunarFX currently supplies CPU-side animation math and ring geometry, not a Minecraft mod. A host renderer can sample a Timeline each frame, obtain JumpRing geometry, transform it to world coordinates, and submit it to its own render pipeline. Use the opacity value for blending. Keep rendering on the host render thread and restore render state after drawing.

Planned: version-specific Fabric adapter, shader resource lifecycle, batched particles, HUD layout, and GPU profiling. These are not implemented yet.
