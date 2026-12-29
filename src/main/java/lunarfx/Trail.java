package lunarfx;
import java.util.*;
public final class Trail {
 public record Point(Vec3 position,double time){}
 private final ArrayDeque<Point> points=new ArrayDeque<>();
 private final int capacity;
 private final double lifetime;
 public Trail(int capacity,double lifetime){if(capacity<2||!Double.isFinite(lifetime)||lifetime<=0)throw new IllegalArgumentException("trail");this.capacity=capacity;this.lifetime=lifetime;}
 public void append(Vec3 position,double time){
  Objects.requireNonNull(position);if(!Double.isFinite(time)||(!points.isEmpty()&&time<points.getLast().time()))throw new IllegalArgumentException("time");
  points.addLast(new Point(position,time));while(points.size()>capacity)points.removeFirst();prune(time);
 }
 public void prune(double time){if(!Double.isFinite(time))throw new IllegalArgumentException("time");while(!points.isEmpty()&&time-points.getFirst().time()>=lifetime)points.removeFirst();}
 public List<Point> snapshot(){return List.copyOf(points);}
 public double opacity(Point p,double now){return 1-Effects.clamp((now-p.time())/lifetime);}
}
