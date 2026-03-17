package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\nR\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/compose/ui/node/IntStack;", "", "", "p0", "<init>", "(I)V", "p1", "p2", "", "IsEnabledMessage", "(III)V", "p3", "ColorUtilsCompanion", "(IIII)V", "ColorUtils", "I", "", "IsEnabledMessageCompanion", "[I", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class IntStack {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int[] FlutterError;

    public IntStack(int i) {
        this.FlutterError = new int[i];
    }

    public final void ColorUtilsCompanion(int p0, int p1, int p2, int p3) {
        int i = this.ColorUtils;
        int i2 = i + 4;
        int[] iArr = this.FlutterError;
        if (i2 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
            this.FlutterError = iArrCopyOf;
        }
        int[] iArr2 = this.FlutterError;
        iArr2[i] = p0;
        iArr2[i + 1] = p1;
        iArr2[i + 2] = p2;
        iArr2[i + 3] = p3;
        this.ColorUtils = i2;
    }

    public final void IsEnabledMessage(int p0, int p1, int p2) {
        int i = this.ColorUtils;
        int i2 = i + 3;
        int[] iArr = this.FlutterError;
        if (i2 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
            this.FlutterError = iArrCopyOf;
        }
        int[] iArr2 = this.FlutterError;
        iArr2[i] = p0 + p2;
        iArr2[i + 1] = p1 + p2;
        iArr2[i + 2] = p2;
        this.ColorUtils = i2;
    }

    final void ColorUtils(int p0, int p1, int p2) {
        while (p0 < p1) {
            int i = p0 - p2;
            int i2 = p0;
            while (i2 < p1) {
                int[] iArr = this.FlutterError;
                int i3 = iArr[i2];
                int i4 = iArr[p1];
                if (i3 < i4 || (i3 == i4 && iArr[i2 + 1] <= iArr[p1 + 1])) {
                    i += p2;
                    MyersDiffKt.ColorUtilsCompanion(iArr, i, i2);
                    MyersDiffKt.ColorUtilsCompanion(iArr, i + 1, i2 + 1);
                    MyersDiffKt.ColorUtilsCompanion(iArr, i + 2, i2 + 2);
                }
                i2 += p2;
            }
            int i5 = i + p2;
            int[] iArr2 = this.FlutterError;
            MyersDiffKt.ColorUtilsCompanion(iArr2, i5, p1);
            MyersDiffKt.ColorUtilsCompanion(iArr2, i5 + 1, p1 + 1);
            MyersDiffKt.ColorUtilsCompanion(iArr2, i5 + 2, p1 + 2);
            ColorUtils(p0, i5 - p2, p2);
            p0 = i5 + p2;
        }
    }
}
