package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000b\u001a\u00020\n*\u00020\b2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000b\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u000b\u0010\u0010J#\u0010\u0011\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u001c\u0010\u000b\u001a\u00020\u00048\u0017@\u0017X\u0096\f¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00028\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicHeightNode;", "Landroidx/compose/foundation/layout/IntrinsicSizeModifier;", "Landroidx/compose/foundation/layout/IntrinsicSize;", "p0", "", "p1", "<init>", "(Landroidx/compose/foundation/layout/IntrinsicSize;Z)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "FlutterError", "(Landroidx/compose/ui/layout/Measurable;J)J", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "IsEnabledMessageCompanion", "Z", "IsEnabledMessage", "()Z", "ColorUtils", "Landroidx/compose/foundation/layout/IntrinsicSize;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class IntrinsicHeightNode extends IntrinsicSizeModifier {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    IntrinsicSize ColorUtilsCompanion;
    boolean FlutterError;

    public IntrinsicHeightNode(IntrinsicSize intrinsicSize, boolean z) {
        this.ColorUtilsCompanion = intrinsicSize;
        this.FlutterError = z;
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    public final long FlutterError(Measurable p0, long p1) {
        int iColorUtilsCompanion;
        if (this.ColorUtilsCompanion == IntrinsicSize.Min) {
            iColorUtilsCompanion = p0.IsEnabledMessage(Constraints.WakelockPlusApiCompanion(p1));
        } else {
            iColorUtilsCompanion = p0.ColorUtilsCompanion(Constraints.WakelockPlusApiCompanion(p1));
        }
        if (iColorUtilsCompanion < 0) {
            iColorUtilsCompanion = 0;
        }
        return Constraints.FlutterError.IsEnabledMessage(iColorUtilsCompanion);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.LayoutModifierNode
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return this.ColorUtilsCompanion == IntrinsicSize.Min ? intrinsicMeasurable.IsEnabledMessage(i) : intrinsicMeasurable.ColorUtilsCompanion(i);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier, androidx.compose.ui.node.LayoutModifierNode
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return this.ColorUtilsCompanion == IntrinsicSize.Min ? intrinsicMeasurable.IsEnabledMessage(i) : intrinsicMeasurable.ColorUtilsCompanion(i);
    }

    @Override // androidx.compose.foundation.layout.IntrinsicSizeModifier
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getColorUtils() {
        return this.FlutterError;
    }
}
