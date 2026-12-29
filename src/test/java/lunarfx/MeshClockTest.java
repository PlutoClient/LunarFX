package lunarfx;

import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MeshClockTest {
    @Test void ringTopology() {
        var mesh = MeshFactory.annulus(1,2,32,0xffffffff);
        assertEquals(66,mesh.vertices().size());
        assertEquals(64,mesh.triangleCount());
        assertEquals(mesh.vertices().get(0).position(),mesh.vertices().get(64).position());
    }

    @Test void translatedMesh() {
        var mesh = MeshFactory.annulus(1,2,8,0xffffffff);
        var offset = new Vec3(2,3,4);
        assertEquals(mesh.vertices().get(0).position().add(offset),
            mesh.translated(offset).vertices().get(0).position());
        assertEquals(mesh.indices(),mesh.translated(offset).indices());
    }

    @Test void clockPauseAndScale() {
        var now = new AtomicLong();
        var clock = new EffectClock(now::get);
        now.addAndGet(1_000_000_000);
        assertEquals(1,clock.tick(),1e-9);
        clock.setPaused(true);
        now.addAndGet(1_000_000_000);
        assertEquals(0,clock.tick(),1e-9);
        clock.setPaused(false);
        clock.setScale(2);
        now.addAndGet(1_000_000_000);
        assertEquals(2,clock.tick(),1e-9);
        assertEquals(3,clock.elapsed(),1e-9);
    }
}
