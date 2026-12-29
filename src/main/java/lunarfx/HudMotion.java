package lunarfx;
/** Frame-rate independent exponential smoothing for HUD values. */
public final class HudMotion {
 private HudMotion(){}
 public static double approach(double current,double target,double rate,double dt){
  for(double n:new double[]{current,target,rate,dt})if(!Double.isFinite(n))throw new IllegalArgumentException("nonfinite");
  if(rate<0||dt<0)throw new IllegalArgumentException("negative timing");
  return Effects.lerp(current,target,-Math.expm1(-rate*dt));
 }
}
