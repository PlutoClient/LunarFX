package lunarfx;

import java.util.Objects;
import java.util.function.LongSupplier;

/** Injectable monotonic clock with pause and time scaling. */
public final class EffectClock {
    private final LongSupplier source;
    private long last;
    private double elapsed;
    private double scale = 1;
    private boolean paused;

    public EffectClock(LongSupplier source) {
        this.source = Objects.requireNonNull(source);
        last = source.getAsLong();
    }

    public EffectClock() {
        this(System::nanoTime);
    }

    public double tick() {
        long now = source.getAsLong();
        long nanos = now - last;
        if (nanos < 0) throw new IllegalStateException("clock moved backwards");
        last = now;
        double dt = paused ? 0 : nanos * 1e-9 * scale;
        elapsed += dt;
        return dt;
    }

    public void setPaused(boolean value) {
        tick();
        paused = value;
    }

    public void setScale(double value) {
        if (!Double.isFinite(value) || value < 0 || value > 100)
            throw new IllegalArgumentException("scale");
        tick();
        scale = value;
    }

    public double elapsed() { return elapsed; }
    public boolean paused() { return paused; }
}
