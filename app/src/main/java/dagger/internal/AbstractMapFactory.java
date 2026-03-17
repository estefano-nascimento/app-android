package dagger.internal;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractMapFactory<K, V, V2> implements Factory<Map<K, V2>> {
    private final Map<K, Provider<V>> ColorUtilsCompanion;

    AbstractMapFactory(Map<K, Provider<V>> map) {
        this.ColorUtilsCompanion = Collections.unmodifiableMap(map);
    }

    public static abstract class Builder<K, V, V2> {
        public final LinkedHashMap<K, Provider<V>> IsEnabledMessageCompanion;

        Builder(int i) {
            this.IsEnabledMessageCompanion = DaggerCollections.ColorUtils(i);
        }

        Builder<K, V, V2> ColorUtils(K k, Provider<V> provider) {
            this.IsEnabledMessageCompanion.put((K) Preconditions.IsEnabledMessage(k, Constants.KEY), (Provider<V>) Preconditions.IsEnabledMessage(provider, "provider"));
            return this;
        }
    }

    final Map<K, Provider<V>> IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }
}
