package com.dinilmusick.ultrstarmada.floksjv;

import com.dinilmusick.ultrstarmada.gutjv.GutStrings;
import com.dinilmusick.ultrstarmada.kloksjv.AikoRuntime;
import java.util.*;

public class FloksRuntime {
    public record FloksContract(String id, String surface, String version) {
        public boolean isValid() {
            return !GutStrings.isBlank(id) && ("ui".equals(surface) || "canvas-ui".equals(surface));
        }
    }

    public static class CanvasNode {
        public final String id;
        public double x, y, width, height;
        public CanvasNode(String id, double x, double y, double width, double height) {
            this.id = id; this.x = x; this.y = y; this.width = width; this.height = height;
        }
        public boolean contains(double px, double py) {
            return px >= x && px <= x + width && py >= y && py <= y + height;
        }
    }

    public record CanvasEdge(String src, String dst, String label) {}

    private final AikoRuntime aiko = new AikoRuntime();
    private final Map<String, String> panels = new LinkedHashMap<>();
    private final Map<String, CanvasNode> nodes = new LinkedHashMap<>();
    private final List<CanvasEdge> edges = new ArrayList<>();
    private double panX = 0.0, panY = 0.0;

    public AikoRuntime aiko() { return aiko; }
    public void mountPanel(String id, String title) { panels.put(id, title); }
    public List<String> renderSummary() {
        List<String> out = new ArrayList<>();
        panels.forEach((k, v) -> out.add(k + ":" + v));
        return out;
    }

    public void addNode(CanvasNode node) { nodes.put(node.id, node); }
    public void connect(String src, String dst, String label) { edges.add(new CanvasEdge(src, dst, label)); }
    public boolean moveNode(String id, double x, double y) {
        CanvasNode n = nodes.get(id);
        if (n == null) return false;
        n.x = x; n.y = y;
        return true;
    }
    public String hitTest(double px, double py) {
        for (CanvasNode n : nodes.values()) if (n.contains(px, py)) return n.id;
        return null;
    }
    public void pan(double dx, double dy) { panX += dx; panY += dy; }
    public double panX() { return panX; }
    public double panY() { return panY; }
}
