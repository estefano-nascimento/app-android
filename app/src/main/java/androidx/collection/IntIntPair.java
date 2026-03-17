package androidx.collection;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\u0088\u0001\u0006\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/collection/IntIntPair;", "", "", "ColorUtils", "J", "IsEnabledMessage", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class IntIntPair {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final long IsEnabledMessage;

    public final boolean equals(Object obj) {
        return (obj instanceof IntIntPair) && this.IsEnabledMessage == ((IntIntPair) obj).IsEnabledMessage;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public final String toString() {
        long j = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        sb.append((int) (j & KeyboardMap.kValueMask));
        sb.append(')');
        return sb.toString();
    }
}
