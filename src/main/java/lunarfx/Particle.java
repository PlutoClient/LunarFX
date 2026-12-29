package lunarfx;
/** Immutable particle state, using seconds and world units. */
public record Particle(double x,double y,double z,double vx,double vy,double vz,double age,double lifetime) {
 public Particle {
  for(double n:new double[]{x,y,z,vx,vy,vz,age,lifetime}) if(!Double.isFinite(n)) throw new IllegalArgumentException("nonfinite");
  if(age<0||lifetime<=0)throw new IllegalArgumentException("lifetime");
 }
 public boolean alive(){return age<lifetime;}
 public double opacity(){return Effects.fade(age/lifetime,.1,.4);}
 public Particle step(double dt,double gravity){
  if(!Double.isFinite(dt)||dt<0||!Double.isFinite(gravity))throw new IllegalArgumentException("step");
  return new Particle(x+vx*dt,y+vy*dt-.5*gravity*dt*dt,z+vz*dt,vx,vy-gravity*dt,vz,age+dt,lifetime);
 }
}
