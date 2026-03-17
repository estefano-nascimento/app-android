package androidx.compose.ui.unit;

import androidx.compose.ui.unit.Constraints;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\u001a5\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0007\u001a\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0002\u001a\u001c\u0010\u000b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001e\u0010\u000b\u001a\u00020\u000f*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000e\u001a\u001e\u0010\u0012\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001e\u0010\u0016\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0015\u001a\u001e\u0010\u0019\u001a\u00020\u001a*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a*\u0010\u001d\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"Constraints", "Landroidx/compose/ui/unit/Constraints;", "minWidth", "", "maxWidth", "minHeight", "maxHeight", "(IIII)J", "addMaxWithMinimum", "max", "value", "constrain", "otherConstraints", "constrain-N9IONVI", "(JJ)J", "Landroidx/compose/ui/unit/IntSize;", ContentDisposition.Parameters.Size, "constrain-4WqzIAM", "constrainHeight", "height", "constrainHeight-K40F9xA", "(JI)I", "constrainWidth", "width", "constrainWidth-K40F9xA", "isSatisfiedBy", "", "isSatisfiedBy-4WqzIAM", "(JJ)Z", "offset", "horizontal", "vertical", "offset-NN6Ew-U", "(JII)J", "ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ConstraintsKt {
    public static /* synthetic */ long IsEnabledMessage(int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 8) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return IsEnabledMessage(0, i, 0, i2);
    }

    public static final long IsEnabledMessage(int i, int i2, int i3, int i4) {
        if (i2 < i) {
            StringBuilder sb = new StringBuilder("maxWidth(");
            sb.append(i2);
            sb.append(") must be >= than minWidth(");
            sb.append(i);
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i4 < i3) {
            StringBuilder sb2 = new StringBuilder("maxHeight(");
            sb2.append(i4);
            sb2.append(") must be >= than minHeight(");
            sb2.append(i3);
            sb2.append(')');
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        if (i < 0 || i3 < 0) {
            StringBuilder sb3 = new StringBuilder("minWidth(");
            sb3.append(i);
            sb3.append(") and minHeight(");
            sb3.append(i3);
            sb3.append(") must be >= 0");
            throw new IllegalArgumentException(sb3.toString().toString());
        }
        Constraints.Companion companion = Constraints.FlutterError;
        return Constraints.Companion.ColorUtils(i, i2, i3, i4);
    }

    public static final long IsEnabledMessageCompanion(long j, long j2) {
        return IsEnabledMessage(RangesKt.coerceIn(Constraints.WakelockPlusApi(j2), Constraints.WakelockPlusApi(j), Constraints.WakelockPlusApiCompanion(j)), RangesKt.coerceIn(Constraints.WakelockPlusApiCompanion(j2), Constraints.WakelockPlusApi(j), Constraints.WakelockPlusApiCompanion(j)), RangesKt.coerceIn(Constraints.ToggleMessage(j2), Constraints.ToggleMessage(j), Constraints.Messages_gKt(j)), RangesKt.coerceIn(Constraints.Messages_gKt(j2), Constraints.ToggleMessage(j), Constraints.Messages_gKt(j)));
    }

    public static final long FlutterError(long j, long j2) {
        return IntSizeKt.FlutterError(RangesKt.coerceIn(IntSize.ColorUtilsCompanion(j2), Constraints.WakelockPlusApi(j), Constraints.WakelockPlusApiCompanion(j)), RangesKt.coerceIn(IntSize.IsEnabledMessageCompanion(j2), Constraints.ToggleMessage(j), Constraints.Messages_gKt(j)));
    }

    public static final int ColorUtilsCompanion(long j, int i) {
        return RangesKt.coerceIn(i, Constraints.WakelockPlusApi(j), Constraints.WakelockPlusApiCompanion(j));
    }

    public static final int ColorUtils(long j, int i) {
        return RangesKt.coerceIn(i, Constraints.ToggleMessage(j), Constraints.Messages_gKt(j));
    }

    public static final boolean ColorUtils(long j, long j2) {
        int iWakelockPlusApi = Constraints.WakelockPlusApi(j);
        int iWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(j);
        int iColorUtilsCompanion = IntSize.ColorUtilsCompanion(j2);
        if (iWakelockPlusApi <= iColorUtilsCompanion && iColorUtilsCompanion <= iWakelockPlusApiCompanion) {
            int iToggleMessage = Constraints.ToggleMessage(j);
            int iMessages_gKt = Constraints.Messages_gKt(j);
            int iIsEnabledMessageCompanion = IntSize.IsEnabledMessageCompanion(j2);
            if (iToggleMessage <= iIsEnabledMessageCompanion && iIsEnabledMessageCompanion <= iMessages_gKt) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ long IsEnabledMessageCompanion(long j, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return FlutterError(j, i, i2);
    }

    public static final long FlutterError(long j, int i, int i2) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(Constraints.WakelockPlusApi(j) + i, 0);
        int iWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(j);
        if (iWakelockPlusApiCompanion != Integer.MAX_VALUE) {
            iWakelockPlusApiCompanion = RangesKt.coerceAtLeast(iWakelockPlusApiCompanion + i, 0);
        }
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(Constraints.ToggleMessage(j) + i2, 0);
        int iMessages_gKt = Constraints.Messages_gKt(j);
        if (iMessages_gKt != Integer.MAX_VALUE) {
            iMessages_gKt = RangesKt.coerceAtLeast(iMessages_gKt + i2, 0);
        }
        return IsEnabledMessage(iCoerceAtLeast, iWakelockPlusApiCompanion, iCoerceAtLeast2, iMessages_gKt);
    }
}
