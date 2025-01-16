package com.sn.platform.module.rule.scene;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author laona
 * @since 2025/1/16
 */
public class SceneProviders {

    private static final Map<String, ActionProvider<?>> actionProviders = new ConcurrentHashMap<>();
    private static final Map<String, TriggerProvider<?>> triggerProviders = new ConcurrentHashMap<>();

    public static void register(ActionProvider<?> provider) {
        actionProviders.put(provider.getProvider(), provider);
    }

    public static void register(TriggerProvider<?> provider) {
        triggerProviders.put(provider.getProvider(), provider);
    }

    @SuppressWarnings("all")
    public static <C> Optional<ActionProvider<C>> getActionProvider(String provider) {
        return Optional.ofNullable((ActionProvider<C>) actionProviders.get(provider));
    }

    public static <C> ActionProvider<C> getActionProviderNow(String provider) {
        return SceneProviders
                .<C>getActionProvider(provider)
                .orElseThrow(() -> new UnsupportedOperationException("unsupported SceneActionProvider:" + provider));
    }

    @SuppressWarnings("all")
    public static <C extends TriggerProvider.TriggerConfig> Optional<TriggerProvider<C>> getTriggerProvider(String provider) {
        return Optional.ofNullable((TriggerProvider<C>) triggerProviders.get(provider));
    }

    public static <C extends TriggerProvider.TriggerConfig> TriggerProvider<C> getTriggerProviderNow(String provider) {
        return SceneProviders
                .<C>getTriggerProvider(provider)
                .orElseThrow(() -> new UnsupportedOperationException("unsupported SceneTriggerProvider:" + provider));
    }

    @SuppressWarnings("all")
    public static List<TriggerProvider<TriggerProvider.TriggerConfig>> triggerProviders() {
        return (List) new ArrayList<>(triggerProviders.values());
    }

    public static List<ActionProvider<?>> actionProviders() {
        return new ArrayList<>(actionProviders.values());
    }
}
