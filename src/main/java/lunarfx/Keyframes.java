package lunarfx;
import java.util.*;
public final class Keyframes {
 public record Key(double time,double value){public Key{if(!Double.isFinite(time)||!Double.isFinite(value)||time<0)throw new IllegalArgumentException("key");}}
 private final List<Key> keys;
 public Keyframes(List<Key> input){
  var sorted=new ArrayList<>(input);sorted.sort(Comparator.comparingDouble(Key::time));
  if(sorted.isEmpty())throw new IllegalArgumentException("empty");
  for(int i=1;i<sorted.size();i++)if(sorted.get(i).time()==sorted.get(i-1).time())throw new IllegalArgumentException("duplicate time");
  keys=List.copyOf(sorted);
 }
 public double sample(double time){
  if(!Double.isFinite(time))throw new IllegalArgumentException("time");
  if(time<=keys.getFirst().time())return keys.getFirst().value();
  if(time>=keys.getLast().time())return keys.getLast().value();
  int lo=0,hi=keys.size()-1;
  while(hi-lo>1){int mid=(lo+hi)/2;if(keys.get(mid).time()<=time)lo=mid;else hi=mid;}
  Key a=keys.get(lo),b=keys.get(hi);
  return Effects.lerp(a.value(),b.value(),Effects.smoothstep((time-a.time())/(b.time()-a.time())));
 }
}
