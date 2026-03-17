package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u0007\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\u0088\u0001\u000e\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/node/CenteredArray;", "", "", "p0", "FlutterError", "([I)[I", "", "ColorUtils", "([II)I", "p1", "", "([III)V", "ColorUtilsCompanion", "[I", "data"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
final class CenteredArray {
    private final int[] ColorUtilsCompanion;

    public static int[] FlutterError(int[] iArr) {
        return iArr;
    }

    public static final int ColorUtils(int[] iArr, int i) {
        return iArr[i + (iArr.length / 2)];
    }

    public static final void ColorUtils(int[] iArr, int i, int i2) {
        iArr[i + (iArr.length / 2)] = i2;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof CenteredArray) && Intrinsics.areEqual(this.ColorUtilsCompanion, ((CenteredArray) obj).ColorUtilsCompanion);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.ColorUtilsCompanion);
    }

    public final String toString() {
        int[] iArr = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("CenteredArray(data=");
        sb.append(Arrays.toString(iArr));
        sb.append(')');
        return sb.toString();
    }
}
