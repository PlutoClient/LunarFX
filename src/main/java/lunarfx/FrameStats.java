package lunarfx;
import java.util.Arrays;
public final class FrameStats {
 private final double[] samples;
 private int count,index;
 public FrameStats(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity");samples=new double[capacity];}
 public void record(double milliseconds){if(!Double.isFinite(milliseconds)||milliseconds<0)throw new IllegalArgumentException("duration");samples[index]=milliseconds;index=(index+1)%samples.length;count=Math.min(count+1,samples.length);}
 public int count(){return count;}
 public double mean(){if(count==0)return 0;double sum=0;for(int i=0;i<count;i++)sum+=samples[i]/count;return sum;}
 public double percentile(double q){if(count==0)return 0;q=Effects.clamp(q);double[] copy=Arrays.copyOf(samples,count);Arrays.sort(copy);return copy[Math.max(0,(int)Math.ceil(q*count)-1)];}
}
