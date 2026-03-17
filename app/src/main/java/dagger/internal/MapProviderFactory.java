package dagger.internal;

import dagger.Lazy;
import dagger.internal.AbstractMapFactory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class MapProviderFactory<K, V> extends AbstractMapFactory<K, V, Provider<V>> implements Lazy<Map<K, Provider<V>>> {
    public /* synthetic */ MapProviderFactory(Map map, byte b) {
        this(map);
    }

    public static <K, V> Builder<K, V> IsEnabledMessage(int i) {
        return new Builder<>(i, (byte) 0);
    }

    private MapProviderFactory(Map<K, Provider<V>> map) {
        super(map);
    }

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, Provider<V>> {
        /* synthetic */ Builder(int i, byte b) {
            this(i);
        }

        private Builder(int i) {
            super(i);
        }

        public final Builder<K, V> ColorUtilsCompanion(K k, Provider<V> provider) {
            super.ColorUtils(k, provider);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // dagger.internal.AbstractMapFactory.Builder
        public final /* bridge */ /* synthetic */ AbstractMapFactory.Builder ColorUtils(Object obj, Provider provider) {
            super.ColorUtils(obj, provider);
            return this;
        }
    }

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        return IsEnabledMessage();
    }
}
