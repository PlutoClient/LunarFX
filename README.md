# LunarFX

An early-stage Java library for game visual effects. The initial release candidate provides engine-independent easing, color interpolation and animated effect lifetimes. Minecraft/Fabric integration and GPU shaders are planned, not implemented.

## Usage
Requires Java 21 and Maven. Run `mvn test` to execute the tests and `mvn package` to build the library.

```java
double opacity = lunarfx.Effects.fade(0.25, 0.2, 0.3);
double radius = lunarfx.Effects.lerp(0, 4, lunarfx.Effects.easeOutCubic(0.5));
```

All progress values are normalized to [0,1]. Fade durations are fractions of an effect lifetime.

## Roadmap
- Fabric rendering adapter and example mod
- Particle and HUD animation APIs
- Shader pipeline and performance benchmarks

Contributions and bug reports are welcome. This is a new project; adoption and download statistics are not yet established.
