package lunarfx;

import java.util.Objects;
import java.util.Random;

/** Seeded spherical emitter with a bounded per-frame emission budget. */
public final class Emitter {
    private final Random random;
    private final double rate;
    private final double speed;
    private final double lifetime;
    private double carry;

    public Emitter(long seed, double rate, double speed, double lifetime) {
        if (!Double.isFinite(rate) || rate < 0 || !Double.isFinite(speed) || speed < 0
            || !Double.isFinite(lifetime) || lifetime <= 0)
            throw new IllegalArgumentException("emitter parameters");
        this.random = new Random(seed);
        this.rate = rate;
        this.speed = speed;
        this.lifetime = lifetime;
    }

    public int emit(ParticleSystem system, Vec3 origin, double dt, int budget) {
        Objects.requireNonNull(system);
        Objects.requireNonNull(origin);
        if (!Double.isFinite(dt) || dt < 0 || budget < 0)
            throw new IllegalArgumentException("emission step");
        double requested = carry + rate * dt;
        if (!Double.isFinite(requested)) throw new IllegalArgumentException("emission overflow");
        double whole = Math.floor(requested);
        carry = requested - whole;
        int count = (int)Math.min(whole, budget);
        int emitted = 0;
        for (int i = 0; i < count; i++) {
            double y = random.nextDouble() * 2 - 1;
            double angle = random.nextDouble() * Math.PI * 2;
            double radius = Math.sqrt(Math.max(0, 1 - y*y));
            Particle p = new Particle(origin.x(), origin.y(), origin.z(),
                speed * radius * Math.cos(angle), speed * y,
                speed * radius * Math.sin(angle), 0, lifetime);
            if (system.emit(p)) emitted++;
        }
        return emitted;
    }
}
