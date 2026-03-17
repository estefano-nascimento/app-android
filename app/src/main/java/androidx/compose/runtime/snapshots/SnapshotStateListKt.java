package androidx.compose.runtime.snapshots;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002"}, d2 = {"", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SnapshotStateListKt {
    private static final Object IsEnabledMessageCompanion = new Object();

    public static final /* synthetic */ Void FlutterError() {
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()".toString());
    }

    public static final /* synthetic */ Void IsEnabledMessage() {
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }

    public static final /* synthetic */ void IsEnabledMessage(int i, int i2) {
        if (i < 0 || i >= i2) {
            StringBuilder sb = new StringBuilder("index (");
            sb.append(i);
            sb.append(") is out of bound of [0, ");
            sb.append(i2);
            sb.append(')');
            throw new IndexOutOfBoundsException(sb.toString());
        }
    }
}
