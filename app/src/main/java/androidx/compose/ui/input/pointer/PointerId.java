package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0007\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0007\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0011\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerId;", "", "", "p0", "FlutterError", "(J)J", "", "ColorUtils", "(JLjava/lang/Object;)Z", "", "IsEnabledMessage", "(J)I", "", "(J)Ljava/lang/String;", "ColorUtilsCompanion", "J", "IsEnabledMessageCompanion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class PointerId {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    public static final boolean ColorUtils(long j, long j2) {
        return j == j2;
    }

    public static long FlutterError(long j) {
        return j;
    }

    private /* synthetic */ PointerId(long j) {
        this.IsEnabledMessageCompanion = j;
    }

    public static boolean ColorUtils(long j, Object obj) {
        return (obj instanceof PointerId) && j == ((PointerId) obj).IsEnabledMessageCompanion;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PointerId) && this.IsEnabledMessageCompanion == ((PointerId) obj).IsEnabledMessageCompanion;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        long j = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("PointerId(value=");
        sb.append(j);
        sb.append(')');
        return sb.toString();
    }

    public static String ColorUtils(long j) {
        StringBuilder sb = new StringBuilder("PointerId(value=");
        sb.append(j);
        sb.append(')');
        return sb.toString();
    }

    public static int IsEnabledMessage(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    public static final /* synthetic */ PointerId ColorUtilsCompanion(long j) {
        return new PointerId(j);
    }
}
