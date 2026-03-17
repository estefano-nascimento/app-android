package androidx.compose.foundation.lazy.staggeredgrid;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0081@\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\b\u0088\u0001\n\u0092\u0001\u00020\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "", "", "p0", "p1", "FlutterError", "(II)J", "", "J", "IsEnabledMessageCompanion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class SpanRange {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    public static long FlutterError(int i, int i2) {
        return (((long) (i2 + i)) & KeyboardMap.kValueMask) | (((long) i) << 32);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof SpanRange) && this.IsEnabledMessageCompanion == ((SpanRange) obj).IsEnabledMessageCompanion;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        long j = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("SpanRange(packedValue=");
        sb.append(j);
        sb.append(')');
        return sb.toString();
    }
}
