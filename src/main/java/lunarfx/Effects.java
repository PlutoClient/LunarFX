package lunarfx;

public final class Effects {
    private Effects() {}
    public static double clamp(double t) {
        if (!Double.isFinite(t)) throw new IllegalArgumentException("Non-finite progress");
        return Math.max(0, Math.min(1, t));
    }
    public static double lerp(double a, double b, double t) {
        return a * (1-clamp(t)) + b * clamp(t);
    }
    public static double easeOutCubic(double t) {
        double u = 1-clamp(t);
        return 1-u*u*u;
    }
    public static double smoothstep(double t) {
        t=clamp(t); return t*t*(3-2*t);
    }
    public static double fade(double t, double in, double out) {
        if (!Double.isFinite(in) || !Double.isFinite(out) || in<0 || out<0 || in+out>1)
            throw new IllegalArgumentException("Invalid fade durations");
        t=clamp(t);
        return Math.min(in==0?1:clamp(t/in), out==0?1:clamp((1-t)/out));
    }
    public static int color(int a,int b,double t) {
        int result=0;
        for(int shift=0;shift<32;shift+=8)
            result |= ((int)Math.round(lerp((a>>>shift)&255,(b>>>shift)&255,t)))<<shift;
        return result;
    }
}
