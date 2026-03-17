package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\f*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ&\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\f*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ#\u0010\u0017\u001a\u00020\f*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u000eR\u0016\u0010\u0016\u001a\u00020\u00058\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0016\u0010\u0014\u001a\u00020\u00058\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/ScrollingLayoutNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/foundation/ScrollState;", "p0", "", "p1", "p2", "<init>", "(Landroidx/compose/foundation/ScrollState;ZZ)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "FlutterError", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "ColorUtils", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Z", "Landroidx/compose/foundation/ScrollState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScrollingLayoutNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    ScrollState ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;

    public ScrollingLayoutNode(ScrollState scrollState, boolean z, boolean z2) {
        this.ColorUtils = scrollState;
        this.IsEnabledMessageCompanion = z;
        this.IsEnabledMessage = z2;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        CheckScrollableContainerConstraintsKt.ColorUtilsCompanion(j, this.IsEnabledMessage ? Orientation.Vertical : Orientation.Horizontal);
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(j, 0, this.IsEnabledMessage ? Constraints.WakelockPlusApiCompanion(j) : Integer.MAX_VALUE, 0, this.IsEnabledMessage ? Integer.MAX_VALUE : Constraints.Messages_gKt(j), 5));
        int iCoerceAtMost = RangesKt.coerceAtMost(placeableColorUtilsCompanion.Messages_gKt, Constraints.WakelockPlusApiCompanion(j));
        int iCoerceAtMost2 = RangesKt.coerceAtMost(placeableColorUtilsCompanion.IsEnabledMessage, Constraints.Messages_gKt(j));
        final int i = placeableColorUtilsCompanion.IsEnabledMessage - iCoerceAtMost2;
        int i2 = placeableColorUtilsCompanion.Messages_gKt;
        if (!this.IsEnabledMessage) {
            i = i2 - iCoerceAtMost;
        }
        this.ColorUtils.ColorUtilsCompanion(i);
        this.ColorUtils.ColorUtils(this.IsEnabledMessage ? iCoerceAtMost2 : iCoerceAtMost);
        return measureScope.IsEnabledMessage(iCoerceAtMost, iCoerceAtMost2, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.ScrollingLayoutNode$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                FlutterError(placementScope);
                return Unit.INSTANCE;
            }

            public final void FlutterError(Placeable.PlacementScope placementScope) {
                int iCoerceIn = RangesKt.coerceIn(this.FlutterError.ColorUtils.ColorUtilsCompanion(), 0, i);
                int i3 = this.FlutterError.IsEnabledMessageCompanion ? iCoerceIn - i : -iCoerceIn;
                Placeable.PlacementScope.IsEnabledMessageCompanion(placementScope, placeableColorUtilsCompanion, this.FlutterError.IsEnabledMessage ? 0 : i3, this.FlutterError.IsEnabledMessage ? i3 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (this.IsEnabledMessage) {
            return intrinsicMeasurable.IsEnabledMessageCompanion(Integer.MAX_VALUE);
        }
        return intrinsicMeasurable.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (this.IsEnabledMessage) {
            return intrinsicMeasurable.IsEnabledMessage(i);
        }
        return intrinsicMeasurable.IsEnabledMessage(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (this.IsEnabledMessage) {
            return intrinsicMeasurable.ColorUtils(Integer.MAX_VALUE);
        }
        return intrinsicMeasurable.ColorUtils(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (this.IsEnabledMessage) {
            return intrinsicMeasurable.ColorUtilsCompanion(i);
        }
        return intrinsicMeasurable.ColorUtilsCompanion(Integer.MAX_VALUE);
    }
}
