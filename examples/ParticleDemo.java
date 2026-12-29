import lunarfx.*;
public class ParticleDemo {
 public static void main(String[] args){
  var system=new ParticleSystem(128);
  system.emit(new Particle(0,0,0,1,3,0,0,2));
  for(int i=0;i<120;i++){
   system.step(1.0/60,9.81);
   for(var p:system.snapshot())System.out.printf("%.3f %.3f %.3f%n",p.x(),p.y(),p.opacity());
  }
 }
}
