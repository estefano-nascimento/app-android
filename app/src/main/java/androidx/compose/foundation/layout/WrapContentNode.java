package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0012\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00038\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0012\u001a\u00020\u00058\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/foundation/layout/Direction;", "p0", "", "p1", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/IntOffset;", "p2", "<init>", "(Landroidx/compose/foundation/layout/Direction;ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "ColorUtils", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessageCompanion", "FlutterError", "Landroidx/compose/foundation/layout/Direction;", "ColorUtilsCompanion", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class WrapContentNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Function2<? super IntSize, ? super LayoutDirection, IntOffset> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Direction ColorUtilsCompanion;

    public WrapContentNode(Direction direction, boolean z, Function2<? super IntSize, ? super LayoutDirection, IntOffset> function2) {
        this.ColorUtilsCompanion = direction;
        this.IsEnabledMessage = z;
        this.IsEnabledMessageCompanion = function2;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessage(this.ColorUtilsCompanion != Direction.Vertical ? 0 : Constraints.WakelockPlusApi(j), (this.ColorUtilsCompanion == Direction.Vertical || !this.IsEnabledMessage) ? Constraints.WakelockPlusApiCompanion(j) : Integer.MAX_VALUE, this.ColorUtilsCompanion == Direction.Horizontal ? Constraints.ToggleMessage(j) : 0, (this.ColorUtilsCompanion == Direction.Horizontal || !this.IsEnabledMessage) ? Constraints.Messages_gKt(j) : Integer.MAX_VALUE));
        final int iCoerceIn = RangesKt.coerceIn(placeableColorUtilsCompanion.Messages_gKt, Constraints.WakelockPlusApi(j), Constraints.WakelockPlusApiCompanion(j));
        final int iCoerceIn2 = RangesKt.coerceIn(placeableColorUtilsCompanion.IsEnabledMessage, Constraints.ToggleMessage(j), Constraints.Messages_gKt(j));
        return measureScope.IsEnabledMessage(iCoerceIn, iCoerceIn2, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.WrapContentNode$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                FlutterError(placementScope);
                return Unit.INSTANCE;
            }

            public final void FlutterError(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.invoke(IntSize.IsEnabledMessage(IntSizeKt.FlutterError(iCoerceIn - placeableColorUtilsCompanion.Messages_gKt, iCoerceIn2 - placeableColorUtilsCompanion.IsEnabledMessage)), measureScope.getColorUtilsCompanion()).ColorUtilsCompanion, 0.0f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.ColorUtils(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.IsEnabledMessage(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }
}
