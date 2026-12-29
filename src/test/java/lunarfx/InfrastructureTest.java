package lunarfx;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class InfrastructureTest {
 @Test void vector(){assertEquals(new Vec3(0,0,1),new Vec3(1,0,0).cross(new Vec3(0,1,0)));}
 @Test void keys(){var k=new Keyframes(List.of(new Keyframes.Key(2,10),new Keyframes.Key(0,0)));assertEquals(5,k.sample(1),1e-9);}
 @Test void trail(){var t=new Trail(2,1);t.append(new Vec3(0,0,0),0);t.append(new Vec3(1,0,0),.5);t.prune(1);assertEquals(1,t.snapshot().size());}
 @Test void stats(){var s=new FrameStats(2);s.record(1);s.record(2);s.record(3);assertEquals(2.5,s.mean(),1e-9);assertEquals(3,s.percentile(.95),1e-9);}
}
