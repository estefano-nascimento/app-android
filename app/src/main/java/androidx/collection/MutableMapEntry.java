package androidx.collection;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B/\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00028\u00008WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00028\u00018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013"}, d2 = {"Landroidx/collection/MutableMapEntry;", "K", "V", "", "", "", "p0", "p1", "", "p2", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;I)V", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "ColorUtils", "I", "getKey", "()Ljava/lang/Object;", "IsEnabledMessageCompanion", "[Ljava/lang/Object;", "FlutterError", "getValue", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class MutableMapEntry<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {
    private final int ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Object[] IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Object[] FlutterError;

    public MutableMapEntry(Object[] objArr, Object[] objArr2, int i) {
        Intrinsics.checkNotNullParameter(objArr, "");
        Intrinsics.checkNotNullParameter(objArr2, "");
        this.FlutterError = objArr;
        this.IsEnabledMessage = objArr2;
        this.ColorUtils = i;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V p0) {
        Object[] objArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        V v = (V) objArr[i];
        objArr[i] = p0;
        return v;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return (K) this.FlutterError[this.ColorUtils];
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return (V) this.IsEnabledMessage[this.ColorUtils];
    }
}
