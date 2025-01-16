package com.sn.platform.module.linkage.service.scene;

import com.sn.platform.module.linkage.service.scene.triggers.SceneTriggerProvider;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author laona
 * @since 2025/1/15
 */
public class SceneProviders {

    private static final Map<String, SceneTriggerProvider<?>> triggerProviders = new ConcurrentHashMap<>();

    public static void register(SceneTriggerProvider<?> provider) {
        triggerProviders.put(provider.getProvider(), provider);
    }

    @SuppressWarnings("all")
    public static <C extends SceneTriggerProvider.TriggerConfig> Optional<SceneTriggerProvider<C>> getTriggerProvider(String provider) {
        return Optional.ofNullable((SceneTriggerProvider<C>) triggerProviders.get(provider));
    }

    public static <C extends SceneTriggerProvider.TriggerConfig> SceneTriggerProvider<C> getTriggerProviderNow(String provider) {
        return SceneProviders
                .<C>getTriggerProvider(provider)
                .orElseThrow(() -> new UnsupportedOperationException("unsupported SceneTriggerProvider:" + provider));
    }

    @SuppressWarnings("all")
    public static List<SceneTriggerProvider<SceneTriggerProvider.TriggerConfig>> triggerProviders() {
        return (List) new ArrayList<>(triggerProviders.values());
    }
}
