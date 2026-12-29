package lunarfx;

import java.util.Objects;

/** Cubic spatial curve, useful for camera paths and particle trajectories. */
public record Bezier(Vec3 start, Vec3 controlA, Vec3 controlB, Vec3 end) {
    public Bezier {
        Objects.requireNonNull(start);
        Objects.requireNonNull(controlA);
        Objects.requireNonNull(controlB);
        Objects.requireNonNull(end);
    }

    public Vec3 sample(double progress) {
        double t = Effects.clamp(progress);
        double u = 1 - t;
        return start.scale(u*u*u)
            .add(controlA.scale(3*u*u*t))
            .add(controlB.scale(3*u*t*t))
            .add(end.scale(t*t*t));
    }

    public Vec3 tangent(double progress) {
        double t = Effects.clamp(progress);
        double u = 1 - t;
        return controlA.add(start.scale(-1)).scale(3*u*u)
            .add(controlB.add(controlA.scale(-1)).scale(6*u*t))
            .add(end.add(controlB.scale(-1)).scale(3*t*t));
    }

    public double approximateLength(int segments) {
        if (segments < 1 || segments > 65536) throw new IllegalArgumentException("segments");
        Vec3 previous = start;
        double length = 0;
        for (int i = 1; i <= segments; i++) {
            Vec3 current = sample(i / (double)segments);
            length += current.add(previous.scale(-1)).length();
            previous = current;
        }
        return length;
    }
}
