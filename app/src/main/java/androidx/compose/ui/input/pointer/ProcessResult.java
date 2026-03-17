package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f\u0088\u0001\r\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/ProcessResult;", "", "", "p0", "IsEnabledMessageCompanion", "(I)I", "", "FlutterError", "(I)Z", "ColorUtilsCompanion", "IsEnabledMessage", "ColorUtils", "I", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class ProcessResult {
    private final int IsEnabledMessageCompanion;

    public static final boolean FlutterError(int i) {
        return (i & 2) != 0;
    }

    public static final boolean IsEnabledMessage(int i) {
        return (i & 1) != 0;
    }

    public static int IsEnabledMessageCompanion(int i) {
        return i;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ProcessResult) && this.IsEnabledMessageCompanion == ((ProcessResult) obj).IsEnabledMessageCompanion;
    }

    public final String toString() {
        int i = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("ProcessResult(value=");
        sb.append(i);
        sb.append(')');
        return sb.toString();
    }
}
