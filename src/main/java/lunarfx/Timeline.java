package lunarfx;
/** Immutable animation timing in seconds. */
public record Timeline(double duration, boolean loop) {
 public Timeline { if (!Double.isFinite(duration)||duration<=0) throw new IllegalArgumentException("duration"); }
 public double progress(double elapsed) {
  if (!Double.isFinite(elapsed)) throw new IllegalArgumentException("elapsed");
  if(elapsed<=0)return 0;
  return loop ? (elapsed%duration)/duration : Effects.clamp(elapsed/duration);
 }
}
