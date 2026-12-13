package com.dinilmusick.ultrstarmada.floksjv;

import com.dinilmusick.ultrstarmada.frnljv.StateStore;
import com.dinilmusick.ultrstarmada.gutjv.GutUtils;
import com.dinilmusick.ultrstarmada.kloksjv.CapabilityRegistry;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ComponentRegistry {
    public static final String VERSION = "0.1.0";

    @FunctionalInterface
    public interface Renderer {
        Object render(Map<String, Object> props, Map<String, Object> state, CapabilityRegistry capabilities);
    }

    private final StateStore store;
    private final CapabilityRegistry capabilities;
    private final Map<String, Renderer> components = new ConcurrentHashMap<>();

    public ComponentRegistry(StateStore store, CapabilityRegistry capabilities) {
        GutUtils.invariant(store != null, "StateStore is required");
        GutUtils.invariant(capabilities != null, "CapabilityRegistry is required");
        this.store = store;
        this.capabilities = capabilities;
    }

    public String register(String name, Renderer renderer) {
        String slug = GutUtils.normalizeSlug(name);
        GutUtils.invariant(!slug.isEmpty(), "Component name is required");
        GutUtils.invariant(renderer != null, "Component renderer is required");
        components.put(slug, renderer);
        return slug;
    }

    public Object render(String name, Map<String, Object> props) {
        String slug = GutUtils.normalizeSlug(name);
        Renderer renderer = components.get(slug);
        if (renderer == null) {
            throw new IllegalArgumentException("Unknown component: " + name);
        }
        return renderer.render(props != null ? props : Collections.emptyMap(), store.snapshot(), capabilities);
    }

    public Set<String> list() {
        return Collections.unmodifiableSet(components.keySet());
    }
}
