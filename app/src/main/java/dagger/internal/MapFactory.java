package dagger.internal;

import dagger.internal.AbstractMapFactory;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes10.dex */
public final class MapFactory<K, V> extends AbstractMapFactory<K, V, V> {
    private static final Provider<Map<Object, Object>> IsEnabledMessage = InstanceFactory.ColorUtils(Collections.emptyMap());

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        LinkedHashMap linkedHashMapColorUtils = DaggerCollections.ColorUtils(IsEnabledMessage().size());
        for (Map.Entry<K, Provider<V>> entry : IsEnabledMessage().entrySet()) {
            linkedHashMapColorUtils.put(entry.getKey(), entry.getValue().get());
        }
        return Collections.unmodifiableMap(linkedHashMapColorUtils);
    }

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, V> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // dagger.internal.AbstractMapFactory.Builder
        public final /* bridge */ /* synthetic */ AbstractMapFactory.Builder ColorUtils(Object obj, Provider provider) {
            super.ColorUtils(obj, provider);
            return this;
        }
    }
}
