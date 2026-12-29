package lunarfx;

/** Analytic critically damped spring for scalar animation. */
public final class Spring {
    private double value;
    private double velocity;
    private final double frequency;

    public Spring(double value, double frequency) {
        if (!Double.isFinite(value) || !Double.isFinite(frequency) || frequency <= 0)
            throw new IllegalArgumentException("spring");
        this.value = value;
        this.frequency = frequency;
    }

    public double update(double target, double dt) {
        if (!Double.isFinite(target) || !Double.isFinite(dt) || dt < 0)
            throw new IllegalArgumentException("step");
        double offset = value - target;
        double coefficient = velocity + frequency * offset;
        double decay = Math.exp(-frequency * dt);
        double next = target + (offset + coefficient * dt) * decay;
        double speed = (velocity - frequency * coefficient * dt) * decay;
        if (!Double.isFinite(next) || !Double.isFinite(speed))
            throw new ArithmeticException("spring overflow");
        value = next;
        velocity = speed;
        return value;
    }

    public double value() { return value; }
    public double velocity() { return velocity; }
    public void reset(double target) {
        if (!Double.isFinite(target)) throw new IllegalArgumentException("target");
        value = target;
        velocity = 0;
    }
}
