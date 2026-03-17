package androidx.collection;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\u00028\u00008\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\b\u001a\u00028\u00018\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b"}, d2 = {"Landroidx/collection/MapEntry;", "K", "V", "", "p0", "p1", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "FlutterError", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "ColorUtilsCompanion", "ColorUtils", "getValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class MapEntry<K, V> implements Map.Entry<K, V>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final V FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final K ColorUtilsCompanion;

    public MapEntry(K k, V v) {
        this.ColorUtilsCompanion = k;
        this.FlutterError = v;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.FlutterError;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.ColorUtilsCompanion;
    }
}
