package lunarfx;
import java.util.*;
/** Bounded CPU particle collection. Access from one thread. */
public final class ParticleSystem {
 private final int capacity;
 private final List<Particle> particles=new ArrayList<>();
 public ParticleSystem(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity");this.capacity=capacity;}
 public boolean emit(Particle p){Objects.requireNonNull(p);if(!p.alive()||particles.size()>=capacity)return false;return particles.add(p);}
 public void step(double dt,double gravity){
  if(!Double.isFinite(dt)||dt<0||!Double.isFinite(gravity))throw new IllegalArgumentException("step");
  particles.replaceAll(p->p.step(dt,gravity));particles.removeIf(p->!p.alive());
 }
 public List<Particle> snapshot(){return List.copyOf(particles);}
 public void clear(){particles.clear();}
}
