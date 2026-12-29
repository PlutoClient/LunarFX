package lunarfx;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class EffectsTest {
 @Test void easing(){assertEquals(0,Effects.easeOutCubic(0),1e-9);assertEquals(1,Effects.easeOutCubic(1),1e-9);assertEquals(.5,Effects.smoothstep(.5),1e-9);}
 @Test void fade(){assertEquals(0,Effects.fade(0,.2,.3),1e-9);assertEquals(1,Effects.fade(.5,.2,.3),1e-9);assertEquals(0,Effects.fade(1,.2,.3),1e-9);}
 @Test void color(){assertEquals(0xff808080,Effects.color(0xff000000,0xffffffff,.5));}
 @Test void invalid(){assertThrows(IllegalArgumentException.class,()->Effects.fade(.5,.8,.8));assertThrows(IllegalArgumentException.class,()->Effects.clamp(Double.NaN));}
}
