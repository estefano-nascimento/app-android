package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081@\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\t\u0012\u0006\u0010\u0004\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\fR\u0017\u0010\u000f\u001a\u00020\t8\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0088\u0001\u0010\u0092\u0001\u00020\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "", "", "p0", "p1", "p2", "p3", "ColorUtils", "(IIII)J", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/foundation/layout/LayoutOrientation;", "ColorUtilsCompanion", "(JLandroidx/compose/foundation/layout/LayoutOrientation;)J", "IsEnabledMessage", "J", "FlutterError", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class OrientationIndependentConstraints {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long FlutterError;

    public static long ColorUtils(int i, int i2, int i3, int i4) {
        return ConstraintsKt.IsEnabledMessage(i, i2, 0, i4);
    }

    public static long ColorUtilsCompanion(long j, LayoutOrientation layoutOrientation) {
        return ConstraintsKt.IsEnabledMessage(layoutOrientation == LayoutOrientation.Horizontal ? Constraints.WakelockPlusApi(j) : Constraints.ToggleMessage(j), layoutOrientation == LayoutOrientation.Horizontal ? Constraints.WakelockPlusApiCompanion(j) : Constraints.Messages_gKt(j), layoutOrientation == LayoutOrientation.Horizontal ? Constraints.ToggleMessage(j) : Constraints.WakelockPlusApi(j), layoutOrientation == LayoutOrientation.Horizontal ? Constraints.Messages_gKt(j) : Constraints.WakelockPlusApiCompanion(j));
    }

    public static final long ColorUtils(long j, LayoutOrientation layoutOrientation) {
        if (layoutOrientation == LayoutOrientation.Horizontal) {
            return ConstraintsKt.IsEnabledMessage(Constraints.WakelockPlusApi(j), Constraints.WakelockPlusApiCompanion(j), Constraints.ToggleMessage(j), Constraints.Messages_gKt(j));
        }
        return ConstraintsKt.IsEnabledMessage(Constraints.ToggleMessage(j), Constraints.Messages_gKt(j), Constraints.WakelockPlusApi(j), Constraints.WakelockPlusApiCompanion(j));
    }

    public static /* synthetic */ long IsEnabledMessage(long j, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = Constraints.WakelockPlusApi(j);
        }
        if ((i5 & 2) != 0) {
            i2 = Constraints.WakelockPlusApiCompanion(j);
        }
        if ((i5 & 4) != 0) {
            i3 = Constraints.ToggleMessage(j);
        }
        if ((i5 & 8) != 0) {
            i4 = Constraints.Messages_gKt(j);
        }
        return ConstraintsKt.IsEnabledMessage(i, i2, i3, i4);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof OrientationIndependentConstraints) && Constraints.IsEnabledMessage(this.FlutterError, ((OrientationIndependentConstraints) obj).FlutterError);
    }

    public final int hashCode() {
        return Constraints.WakelockPlusApiCodec(this.FlutterError);
    }

    public final String toString() {
        long j = this.FlutterError;
        StringBuilder sb = new StringBuilder("OrientationIndependentConstraints(value=");
        sb.append((Object) Constraints.ArtificialStackFrames(j));
        sb.append(')');
        return sb.toString();
    }
}
