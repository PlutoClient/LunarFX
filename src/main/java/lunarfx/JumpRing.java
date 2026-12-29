package lunarfx;
/** Renderer-independent expanding ring geometry on the XZ plane. */
public record JumpRing(double radius, double opacity) {
 public static JumpRing sample(double progress,double maxRadius) {
  if(!Double.isFinite(maxRadius)||maxRadius<0)throw new IllegalArgumentException("radius");
  return new JumpRing(maxRadius*Effects.easeOutCubic(progress),Effects.fade(progress,.1,.6));
 }
 public double[][] vertices(int segments) {
  if(segments<3||segments>4096)throw new IllegalArgumentException("segments");
  double[][] points=new double[segments+1][3];
  for(int i=0;i<segments;i++){double a=2*Math.PI*i/segments;points[i][0]=radius*Math.cos(a);points[i][2]=radius*Math.sin(a);}
  points[segments]=points[0].clone();return points;
 }
}
