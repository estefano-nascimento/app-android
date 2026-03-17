package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ&\u0010\u0013\u001a\u00020\u0012*\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\rJ#\u0010\u0016\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u001e\u0010\f\u001a\u00020\u0017*\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0018J\u001e\u0010\u000e\u001a\u00020\u0017*\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0018J\u001e\u0010\u0013\u001a\u00020\u0017*\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0018J\u001e\u0010\u0016\u001a\u00020\u0017*\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0018R\u0016\u0010\u000e\u001a\u00020\u00038\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0016\u0010\u0015\u001a\u00020\u00058\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "", "p0", "", "p1", "<init>", "(FZ)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "FlutterError", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "ColorUtils", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/compose/ui/unit/IntSize;", "(JZ)J", CoreConstants.Wrapper.Type.FLUTTER, "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {
    float ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;

    public AspectRatioNode(float f, boolean z) {
        this.ColorUtils = f;
        this.IsEnabledMessageCompanion = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0120  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.layout.MeasureResult IsEnabledMessage(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.AspectRatioNode.IsEnabledMessage(androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, long):androidx.compose.ui.layout.MeasureResult");
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return MathKt.roundToInt(i * this.ColorUtils);
        }
        return intrinsicMeasurable.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return MathKt.roundToInt(i * this.ColorUtils);
        }
        return intrinsicMeasurable.ColorUtils(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return MathKt.roundToInt(i / this.ColorUtils);
        }
        return intrinsicMeasurable.IsEnabledMessage(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return MathKt.roundToInt(i / this.ColorUtils);
        }
        return intrinsicMeasurable.ColorUtilsCompanion(i);
    }

    private final long ColorUtils(long j, boolean z) {
        int iRoundToInt;
        int iWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(j);
        if (iWakelockPlusApiCompanion != Integer.MAX_VALUE && (iRoundToInt = MathKt.roundToInt(iWakelockPlusApiCompanion / this.ColorUtils)) > 0) {
            long jFlutterError = IntSizeKt.FlutterError(iWakelockPlusApiCompanion, iRoundToInt);
            if (!z || ConstraintsKt.ColorUtils(j, jFlutterError)) {
                return jFlutterError;
            }
        }
        IntSize.Companion companion = IntSize.INSTANCE;
        return IntSize.Companion.IsEnabledMessage();
    }

    private final long FlutterError(long j, boolean z) {
        int iRoundToInt;
        int iMessages_gKt = Constraints.Messages_gKt(j);
        if (iMessages_gKt != Integer.MAX_VALUE && (iRoundToInt = MathKt.roundToInt(iMessages_gKt * this.ColorUtils)) > 0) {
            long jFlutterError = IntSizeKt.FlutterError(iRoundToInt, iMessages_gKt);
            if (!z || ConstraintsKt.ColorUtils(j, jFlutterError)) {
                return jFlutterError;
            }
        }
        IntSize.Companion companion = IntSize.INSTANCE;
        return IntSize.Companion.IsEnabledMessage();
    }

    private final long ColorUtilsCompanion(long j, boolean z) {
        int iWakelockPlusApi = Constraints.WakelockPlusApi(j);
        int iRoundToInt = MathKt.roundToInt(iWakelockPlusApi / this.ColorUtils);
        if (iRoundToInt > 0) {
            long jFlutterError = IntSizeKt.FlutterError(iWakelockPlusApi, iRoundToInt);
            if (!z || ConstraintsKt.ColorUtils(j, jFlutterError)) {
                return jFlutterError;
            }
        }
        IntSize.Companion companion = IntSize.INSTANCE;
        return IntSize.Companion.IsEnabledMessage();
    }

    private final long IsEnabledMessage(long j, boolean z) {
        int iToggleMessage = Constraints.ToggleMessage(j);
        int iRoundToInt = MathKt.roundToInt(iToggleMessage * this.ColorUtils);
        if (iRoundToInt > 0) {
            long jFlutterError = IntSizeKt.FlutterError(iRoundToInt, iToggleMessage);
            if (!z || ConstraintsKt.ColorUtils(j, jFlutterError)) {
                return jFlutterError;
            }
        }
        IntSize.Companion companion = IntSize.INSTANCE;
        return IntSize.Companion.IsEnabledMessage();
    }
}
