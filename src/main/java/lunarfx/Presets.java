package lunarfx;
public final class Presets {
 private Presets(){}
 public static double pulse(double seconds,double frequency){
  if(!Double.isFinite(seconds)||!Double.isFinite(frequency)||frequency<0)throw new IllegalArgumentException("pulse");
  return .5+.5*Math.cos(2*Math.PI*((seconds*frequency)%1));
 }
 public static int gradient(int start,int end,double progress){return Effects.color(start,end,Effects.smoothstep(progress));}
 public static JumpRing softRing(double progress){return JumpRing.sample(progress,3);}
}
