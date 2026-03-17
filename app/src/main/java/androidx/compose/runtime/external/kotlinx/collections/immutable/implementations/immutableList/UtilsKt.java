package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0007\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\r"}, d2 = {"", "p0", "p1", "FlutterError", "(II)I", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "IsEnabledMessage", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "", "", "(Ljava/lang/Object;)[Ljava/lang/Object;", "IsEnabledMessageCompanion", "(I)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class UtilsKt {
    public static final int FlutterError(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final int IsEnabledMessageCompanion(int i) {
        return (i - 1) & (-32);
    }

    public static final <E> PersistentList<E> IsEnabledMessage() {
        SmallPersistentVector.Companion companion = SmallPersistentVector.INSTANCE;
        return SmallPersistentVector.Companion.ColorUtils();
    }

    public static final Object[] IsEnabledMessage(Object obj) {
        Object[] objArr = new Object[32];
        objArr[0] = obj;
        return objArr;
    }
}
