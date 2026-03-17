package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class MapFieldLite<K, V> extends LinkedHashMap<K, V> {
    private static final MapFieldLite FlutterError;
    public boolean ColorUtilsCompanion;

    public MapFieldLite() {
        this.ColorUtilsCompanion = true;
    }

    public MapFieldLite(Map<K, V> map) {
        super(map);
        this.ColorUtilsCompanion = true;
    }

    static {
        MapFieldLite mapFieldLite = new MapFieldLite();
        FlutterError = mapFieldLite;
        mapFieldLite.ColorUtilsCompanion = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this != map) {
                if (size() == map.size()) {
                    for (Map.Entry<K, V> entry : entrySet()) {
                        if (map.containsKey(entry.getKey())) {
                            V value = entry.getValue();
                            Object obj2 = map.get(entry.getKey());
                            if ((value instanceof byte[]) && (obj2 instanceof byte[])) {
                                zEquals = Arrays.equals((byte[]) value, (byte[]) obj2);
                            } else {
                                zEquals = value.equals(obj2);
                            }
                            if (!zEquals) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    private static int IsEnabledMessage(Object obj) {
        if (obj instanceof byte[]) {
            return Internal.IsEnabledMessage((byte[]) obj);
        }
        if (obj instanceof Internal.EnumLite) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (this.ColorUtilsCompanion) {
            super.clear();
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iIsEnabledMessage = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            iIsEnabledMessage += IsEnabledMessage(entry.getValue()) ^ IsEnabledMessage(entry.getKey());
        }
        return iIsEnabledMessage;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        if (this.ColorUtilsCompanion) {
            Internal.IsEnabledMessage(k);
            Internal.IsEnabledMessage(v);
            return (V) super.put(k, v);
        }
        throw new UnsupportedOperationException();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        if (!this.ColorUtilsCompanion) {
            throw new UnsupportedOperationException();
        }
        for (K k : map.keySet()) {
            Internal.IsEnabledMessage(k);
            Internal.IsEnabledMessage(map.get(k));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        if (this.ColorUtilsCompanion) {
            return (V) super.remove(obj);
        }
        throw new UnsupportedOperationException();
    }

    public static <K, V> MapFieldLite<K, V> IsEnabledMessageCompanion() {
        return FlutterError;
    }
}
