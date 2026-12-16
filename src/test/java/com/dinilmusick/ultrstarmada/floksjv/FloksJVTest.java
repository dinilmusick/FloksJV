package com.dinilmusick.ultrstarmada.floksjv;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class FloksJVTest {
    @Test
    void testFloksParity() {
        assertTrue(new FloksRuntime.FloksContract("f1", "canvas-ui", "0.1.0").isValid());
        assertFalse(new FloksRuntime.FloksContract("f2", "unknown", "0.1.0").isValid());

        FloksRuntime rt = new FloksRuntime();
        rt.mountPanel("nav", "Navigation");
        assertEquals(List.of("nav:Navigation"), rt.renderSummary());

        rt.addNode(new FloksRuntime.CanvasNode("n1", 10, 20, 100, 50));
        rt.addNode(new FloksRuntime.CanvasNode("n2", 200, 20, 160, 80));
        rt.connect("n1", "n2", "next");
        assertEquals("n1", rt.hitTest(50, 40));
        assertTrue(rt.moveNode("n1", 300, 300));
        assertNull(rt.hitTest(50, 40));
        rt.pan(15, -5);
        assertEquals(15.0, rt.panX());
        assertEquals(-5.0, rt.panY());
    }
}
