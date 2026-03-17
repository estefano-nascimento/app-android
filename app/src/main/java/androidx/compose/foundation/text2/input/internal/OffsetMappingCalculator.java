package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ:\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/OffsetMappingCalculator;", "", "<init>", "()V", "", "p0", "", "p1", "Landroidx/compose/ui/text/TextRange;", "IsEnabledMessageCompanion", "(IZ)J", "p2", "p3", "p4", "ColorUtils", "(IIIIZ)J", "Landroidx/compose/foundation/text2/input/internal/OpArray;", "ColorUtilsCompanion", "[I", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OffsetMappingCalculator {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;
    public int[] ColorUtilsCompanion = OpArray.IsEnabledMessageCompanion();

    private static long ColorUtils(int p0, int p1, int p2, int p3, boolean p4) {
        int i = p4 ? p2 : p3;
        if (p4) {
            p2 = p3;
        }
        if (p0 < p1) {
            return TextRangeKt.FlutterError(p0);
        }
        if (p0 == p1) {
            if (i == 0) {
                return TextRangeKt.FlutterError(p1, p2 + p1);
            }
            return TextRangeKt.FlutterError(p1);
        }
        if (p0 >= p1 + i) {
            return TextRangeKt.FlutterError((p0 - i) + p2);
        }
        if (p2 == 0) {
            return TextRangeKt.FlutterError(p1);
        }
        return TextRangeKt.FlutterError(p1, p2 + p1);
    }

    final long IsEnabledMessageCompanion(int p0, boolean p1) {
        int iMax;
        int[] iArr = this.ColorUtilsCompanion;
        int i = this.IsEnabledMessageCompanion;
        if (i < 0) {
            iMax = p0;
        } else if (!p1) {
            iMax = p0;
            for (int i2 = i - 1; i2 >= 0; i2--) {
                int i3 = i2 * 3;
                int i4 = iArr[i3];
                int i5 = iArr[i3 + 1];
                int i6 = iArr[i3 + 2];
                long jColorUtils = ColorUtils(p0, i4, i5, i6, p1);
                long jColorUtils2 = ColorUtils(iMax, i4, i5, i6, p1);
                p0 = Math.min(TextRange.Messages_gKt(jColorUtils), TextRange.Messages_gKt(jColorUtils2));
                iMax = Math.max(TextRange.IsEnabledMessage(jColorUtils), TextRange.IsEnabledMessage(jColorUtils2));
            }
        } else {
            int iMax2 = p0;
            for (int i7 = 0; i7 < i; i7++) {
                int i8 = i7 * 3;
                int i9 = iArr[i8];
                int i10 = iArr[i8 + 1];
                int i11 = iArr[i8 + 2];
                long jColorUtils3 = ColorUtils(p0, i9, i10, i11, p1);
                long jColorUtils4 = ColorUtils(iMax2, i9, i10, i11, p1);
                p0 = Math.min(TextRange.Messages_gKt(jColorUtils3), TextRange.Messages_gKt(jColorUtils4));
                iMax2 = Math.max(TextRange.IsEnabledMessage(jColorUtils3), TextRange.IsEnabledMessage(jColorUtils4));
            }
            iMax = iMax2;
        }
        return TextRangeKt.FlutterError(p0, iMax);
    }
}
