package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import com.appsamurai.storyly.exoplayer2.extractor.audio.WavUtil;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a2\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000e\u001a\u00020\u0000*\u00020\r2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/unit/Constraints;", "p0", "", "p1", "Landroidx/compose/ui/text/style/TextOverflow;", "p2", "", "p3", "ColorUtils", "(JZIF)J", "", "IsEnabledMessage", "(ZII)I", "Landroidx/compose/ui/unit/Constraints$Companion;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Constraints$Companion;II)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LayoutUtilsKt {
    public static final int IsEnabledMessage(boolean z, int i, int i2) {
        if (!z) {
            TextOverflow.Companion companion = TextOverflow.INSTANCE;
            if (TextOverflow.IsEnabledMessageCompanion(i, TextOverflow.Companion.ColorUtils())) {
                return 1;
            }
        }
        return RangesKt.coerceAtLeast(i2, 1);
    }

    public static final long IsEnabledMessageCompanion(Constraints.Companion companion, int i, int i2) {
        int iMin;
        int iMin2 = Math.min(i, 262142);
        if (iMin2 < 8191) {
            iMin = Math.min(i2, 262142);
        } else if (iMin2 < 32767) {
            iMin = Math.min(i2, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
        } else if (iMin2 < 65535) {
            iMin = Math.min(i2, 32766);
        } else {
            iMin = Math.min(i2, 8190);
        }
        return companion.IsEnabledMessageCompanion(iMin2, iMin);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long ColorUtils(long r0, boolean r2, int r3, float r4) {
        /*
            if (r2 != 0) goto Le
            androidx.compose.ui.text.style.TextOverflow$Companion r2 = androidx.compose.ui.text.style.TextOverflow.INSTANCE
            int r2 = androidx.compose.ui.text.style.TextOverflow.Companion.ColorUtils()
            boolean r2 = androidx.compose.ui.text.style.TextOverflow.IsEnabledMessageCompanion(r3, r2)
            if (r2 == 0) goto L19
        Le:
            boolean r2 = androidx.compose.ui.unit.Constraints.ColorUtils(r0)
            if (r2 == 0) goto L19
            int r2 = androidx.compose.ui.unit.Constraints.WakelockPlusApiCompanion(r0)
            goto L1c
        L19:
            r2 = 2147483647(0x7fffffff, float:NaN)
        L1c:
            int r3 = androidx.compose.ui.unit.Constraints.WakelockPlusApi(r0)
            if (r3 == r2) goto L2e
            int r3 = androidx.compose.foundation.text.TextDelegateKt.ColorUtilsCompanion(r4)
            int r4 = androidx.compose.ui.unit.Constraints.WakelockPlusApi(r0)
            int r2 = kotlin.ranges.RangesKt.coerceIn(r3, r4, r2)
        L2e:
            int r0 = androidx.compose.ui.unit.Constraints.Messages_gKt(r0)
            r1 = 5
            long r0 = androidx.compose.ui.unit.ConstraintsKt.IsEnabledMessage(r2, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.LayoutUtilsKt.ColorUtils(long, boolean, int, float):long");
    }
}
