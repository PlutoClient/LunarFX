# CPU particle API

Create a ParticleSystem with a maximum particle count. Emit immutable Particle instances with initial position, velocity, age zero and lifetime in seconds. Call step(deltaSeconds, gravity) each frame, then draw snapshot() using the host renderer. Expired particles are removed automatically. Gravity acts along negative Y. The collection is single-threaded and does not issue GPU commands.

HUD values can be smoothed using HudMotion.approach(current, target, rate, deltaSeconds). Presets provides pulse, gradient and ring helpers.

This API is renderer-independent; Fabric integration remains planned.
