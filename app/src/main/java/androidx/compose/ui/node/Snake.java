package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u0011\u0010\u000e\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\t\u0010\rR\u0011\u0010\t\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0011\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\r\u0088\u0001\u0012\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/node/Snake;", "", "", "p0", "IsEnabledMessageCompanion", "([I)[I", "Landroidx/compose/ui/node/IntStack;", "", "([ILandroidx/compose/ui/node/IntStack;)V", "FlutterError", "[I", "IsEnabledMessage", "", "([I)I", "ColorUtils", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "ToggleMessage", "data"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
final class Snake {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int[] IsEnabledMessage;

    public static int[] IsEnabledMessageCompanion(int[] iArr) {
        return iArr;
    }

    public static final int ColorUtilsCompanion(int[] iArr) {
        return iArr[0];
    }

    public static final int WakelockPlusApiCompanion(int[] iArr) {
        return iArr[1];
    }

    public static final int ColorUtils(int[] iArr) {
        return iArr[2];
    }

    public static final int FlutterError(int[] iArr) {
        return iArr[3];
    }

    public static final void IsEnabledMessageCompanion(int[] iArr, IntStack intStack) {
        int i = iArr[3];
        int i2 = iArr[1];
        int i3 = i - i2;
        int i4 = iArr[2];
        int i5 = iArr[0];
        if (i3 == i4 - i5) {
            intStack.IsEnabledMessage(i5, i2, i4 - i5);
            return;
        }
        if (iArr[4] != 0) {
            intStack.IsEnabledMessage(i5, i2, Math.min(i4 - i5, i - i2));
        } else if (i - i2 > i4 - i5) {
            intStack.IsEnabledMessage(i5, i2 + 1, Math.min(i4 - i5, i - i2));
        } else {
            intStack.IsEnabledMessage(i5 + 1, i2, Math.min(i4 - i5, i - i2));
        }
    }

    public static final int IsEnabledMessage(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Snake) && Intrinsics.areEqual(this.IsEnabledMessage, ((Snake) obj).IsEnabledMessage);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.IsEnabledMessage);
    }

    public final String toString() {
        int[] iArr = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("Snake(");
        sb.append(iArr[0]);
        sb.append(',');
        sb.append(iArr[1]);
        sb.append(',');
        sb.append(iArr[2]);
        sb.append(',');
        sb.append(iArr[3]);
        sb.append(',');
        sb.append(iArr[4] != 0);
        sb.append(')');
        return sb.toString();
    }
}
