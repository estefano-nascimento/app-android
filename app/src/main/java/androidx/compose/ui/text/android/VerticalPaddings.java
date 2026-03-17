package androidx.compose.ui.text.android;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0081@\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\t\u0010\b\u0088\u0001\f\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/android/VerticalPaddings;", "", "", "p0", "IsEnabledMessage", "(J)J", "", "IsEnabledMessageCompanion", "(J)I", "FlutterError", "J", "ColorUtils", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class VerticalPaddings {
    private final long IsEnabledMessageCompanion;

    public static final int FlutterError(long j) {
        return (int) (j >> 32);
    }

    public static long IsEnabledMessage(long j) {
        return j;
    }

    public static final int IsEnabledMessageCompanion(long j) {
        return (int) (j & KeyboardMap.kValueMask);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof VerticalPaddings) && this.IsEnabledMessageCompanion == ((VerticalPaddings) obj).IsEnabledMessageCompanion;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        long j = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("VerticalPaddings(packedValue=");
        sb.append(j);
        sb.append(')');
        return sb.toString();
    }
}
