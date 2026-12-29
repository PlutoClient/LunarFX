package lunarfx;
public record Vec3(double x,double y,double z) {
 public Vec3 { if(!Double.isFinite(x)||!Double.isFinite(y)||!Double.isFinite(z))throw new IllegalArgumentException("nonfinite vector"); }
 public Vec3 add(Vec3 v){return new Vec3(x+v.x,y+v.y,z+v.z);}
 public Vec3 scale(double s){return new Vec3(x*s,y*s,z*s);}
 public double dot(Vec3 v){return x*v.x+y*v.y+z*v.z;}
 public Vec3 cross(Vec3 v){return new Vec3(y*v.z-z*v.y,z*v.x-x*v.z,x*v.y-y*v.x);}
 public double length(){return Math.hypot(Math.hypot(x,y),z);}
 public Vec3 normalized(){double n=length();return n==0?this:scale(1/n);}
}
