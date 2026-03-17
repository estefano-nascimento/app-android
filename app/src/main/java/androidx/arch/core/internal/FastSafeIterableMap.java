package androidx.arch.core.internal;

import androidx.arch.core.internal.SafeIterableMap;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class FastSafeIterableMap<K, V> extends SafeIterableMap<K, V> {
    public final HashMap<K, SafeIterableMap.Entry<K, V>> ColorUtils = new HashMap<>();

    @Override // androidx.arch.core.internal.SafeIterableMap
    protected final SafeIterableMap.Entry<K, V> IsEnabledMessage(K k) {
        return this.ColorUtils.get(k);
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    public final V ColorUtils(K k, V v) {
        SafeIterableMap.Entry<K, V> entry = this.ColorUtils.get(k);
        if (entry != null) {
            return entry.IsEnabledMessage;
        }
        this.ColorUtils.put(k, FlutterError(k, v));
        return null;
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    public final V ColorUtils(K k) {
        V v = (V) super.ColorUtils(k);
        this.ColorUtils.remove(k);
        return v;
    }
}
