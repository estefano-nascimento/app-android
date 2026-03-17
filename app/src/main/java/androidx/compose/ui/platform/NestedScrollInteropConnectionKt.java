package androidx.compose.ui.platform;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0001H\u0000\u001a\u0017\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a\"\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\f\u0010\u0014\u001a\u00020\u0001*\u00020\u0001H\u0002\u001a\f\u0010\u0015\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\u0016\u0010\u0016\u001a\u00020\u0003*\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\f\u0010\u001a\u001a\u00020\u0001*\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u0002\u001a\u00020\u0003*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"ScrollingAxesThreshold", "", "scrollAxes", "", "Landroidx/compose/ui/geometry/Offset;", "getScrollAxes-k-4lQ0M", "(J)I", "composeToViewOffset", "offset", "rememberNestedScrollInteropConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "hostView", "Landroid/view/View;", "(Landroid/view/View;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "toOffset", "consumed", "", "available", "toOffset-Uv8p0NA", "([IJ)J", "ceilAwayFromZero", "reverseAxis", "toViewType", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "toViewType-GyEprt8", "(I)I", "toViewVelocity", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NestedScrollInteropConnectionKt {
    public static final /* synthetic */ float IsEnabledMessage(float f) {
        return f * (-1.0f);
    }

    public static final /* synthetic */ int FlutterError(long j) {
        int i = Math.abs(Offset.ToggleMessage(j)) >= 0.5f ? 1 : 0;
        return Math.abs(Offset.Messages_gKt(j)) >= 0.5f ? i | 2 : i;
    }

    public static final /* synthetic */ long IsEnabledMessageCompanion(int[] iArr, long j) {
        float fCoerceAtLeast;
        float fCoerceAtLeast2;
        if (Offset.ToggleMessage(j) >= 0.0f) {
            fCoerceAtLeast = RangesKt.coerceAtMost(iArr[0] * (-1.0f), Offset.ToggleMessage(j));
        } else {
            fCoerceAtLeast = RangesKt.coerceAtLeast(iArr[0] * (-1.0f), Offset.ToggleMessage(j));
        }
        if (Offset.Messages_gKt(j) >= 0.0f) {
            fCoerceAtLeast2 = RangesKt.coerceAtMost(iArr[1] * (-1.0f), Offset.Messages_gKt(j));
        } else {
            fCoerceAtLeast2 = RangesKt.coerceAtLeast(iArr[1] * (-1.0f), Offset.Messages_gKt(j));
        }
        return OffsetKt.ColorUtils(fCoerceAtLeast, fCoerceAtLeast2);
    }

    public static final /* synthetic */ int ColorUtils(int i) {
        NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
        return !NestedScrollSource.FlutterError(i, NestedScrollSource.Companion.ColorUtilsCompanion()) ? 1 : 0;
    }

    public static final int FlutterError(float f) {
        return ((int) (f >= 0.0f ? Math.ceil(f) : Math.floor(f))) * (-1);
    }
}
