package lunarfx;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ParticleTest {
 @Test void gravity(){var p=new Particle(0,0,0,1,2,0,0,2).step(1,2);assertEquals(1,p.x(),1e-9);assertEquals(1,p.y(),1e-9);assertEquals(0,p.vy(),1e-9);}
 @Test void capacity(){var s=new ParticleSystem(1);var p=new Particle(0,0,0,0,0,0,0,1);assertTrue(s.emit(p));assertFalse(s.emit(p));s.step(1,0);assertTrue(s.snapshot().isEmpty());}
 @Test void smoothing(){double a=HudMotion.approach(0,1,4,1);double b=HudMotion.approach(HudMotion.approach(0,1,4,.5),1,4,.5);assertEquals(a,b,1e-9);}
 @Test void pulse(){assertEquals(1,Presets.pulse(0,1),1e-9);assertEquals(0,Presets.pulse(.5,1),1e-9);}
}
