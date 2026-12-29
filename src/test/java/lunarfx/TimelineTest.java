package lunarfx;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TimelineTest {
 @Test void timing(){assertEquals(.5,new Timeline(2,false).progress(1),1e-9);assertEquals(1,new Timeline(2,false).progress(5),1e-9);assertEquals(.5,new Timeline(2,true).progress(3),1e-9);}
 @Test void ring(){var ring=JumpRing.sample(.5,4);assertTrue(ring.radius()>0);var p=ring.vertices(32);assertEquals(33,p.length);assertArrayEquals(p[0],p[32],1e-9);}
}
