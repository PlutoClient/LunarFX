package lunarfx;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GraphicsMathTest {
    @Test void gradient() {
        var g = new ColorGradient(List.of(new ColorGradient.Stop(0,0xff000000),
            new ColorGradient.Stop(1,0xffffffff)));
        assertEquals(0xff808080,g.sample(.5));
        assertEquals(0xffffffff,g.texture(3)[2]);
    }
    @Test void spring() {
        var a = new Spring(0,5);
        var b = new Spring(0,5);
        a.update(1,1);
        b.update(1,.5);
        b.update(1,.5);
        assertEquals(a.value(),b.value(),1e-9);
        assertEquals(a.velocity(),b.velocity(),1e-9);
    }
    @Test void layout() {
        var cells = HudLayout.distribute(new Rect(0,0,100,20),2,10,false);
        assertEquals(new Rect(55,0,45,20),cells.get(1));
    }
    @Test void intersection() {
        assertEquals(new Rect(5,5,5,5),new Rect(0,0,10,10).intersect(new Rect(5,5,10,10)));
    }
}
