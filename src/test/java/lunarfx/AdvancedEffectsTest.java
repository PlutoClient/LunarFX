package lunarfx;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdvancedEffectsTest {
    @Test void emissionBudget() {
        var emitter = new Emitter(42, 100, 2, 1);
        var particles = new ParticleSystem(100);
        assertEquals(5, emitter.emit(particles, new Vec3(0,0,0), 1, 5));
        assertEquals(5, particles.snapshot().size());
    }

    @Test void curveEndpoints() {
        var a = new Vec3(0,0,0);
        var b = new Vec3(3,0,0);
        var curve = new Bezier(a, new Vec3(1,0,0), new Vec3(2,0,0), b);
        assertEquals(a, curve.sample(0));
        assertEquals(b, curve.sample(1));
        assertEquals(3, curve.approximateLength(32), 1e-9);
    }

    @Test void queueOrdering() {
        var queue = new RenderQueue<String>(3);
        assertTrue(queue.submit(1, 0, "hud"));
        assertTrue(queue.submit(0, 1, "near"));
        assertTrue(queue.submit(0, 2, "far"));
        assertFalse(queue.submit(0, 3, "overflow"));
        var entries = queue.drain();
        assertEquals("far", entries.get(0).command());
        assertEquals("hud", entries.get(2).command());
        assertEquals(0, queue.size());
    }
}
