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
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\r\u001a\u00020\f*\u00020\t2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00038\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\r\u001a\u00020\u00058\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/FillNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/foundation/layout/Direction;", "p0", "", "p1", "<init>", "(Landroidx/compose/foundation/layout/Direction;F)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/layout/Direction;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FillNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Direction FlutterError;

    public FillNode(Direction direction, float f) {
        this.FlutterError = direction;
        this.IsEnabledMessage = f;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        int iWakelockPlusApi;
        int iWakelockPlusApiCompanion;
        int iMessages_gKt;
        int iCoerceIn;
        if (Constraints.ColorUtils(j) && this.FlutterError != Direction.Vertical) {
            iWakelockPlusApi = RangesKt.coerceIn(MathKt.roundToInt(Constraints.WakelockPlusApiCompanion(j) * this.IsEnabledMessage), Constraints.WakelockPlusApi(j), Constraints.WakelockPlusApiCompanion(j));
            iWakelockPlusApiCompanion = iWakelockPlusApi;
        } else {
            iWakelockPlusApi = Constraints.WakelockPlusApi(j);
            iWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(j);
        }
        if (Constraints.FlutterError(j) && this.FlutterError != Direction.Horizontal) {
            iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(Constraints.Messages_gKt(j) * this.IsEnabledMessage), Constraints.ToggleMessage(j), Constraints.Messages_gKt(j));
            iMessages_gKt = iCoerceIn;
        } else {
            int iToggleMessage = Constraints.ToggleMessage(j);
            iMessages_gKt = Constraints.Messages_gKt(j);
            iCoerceIn = iToggleMessage;
        }
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessage(iWakelockPlusApi, iWakelockPlusApiCompanion, iCoerceIn, iMessages_gKt));
        return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FillNode$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessageCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion, 0, 0);
            }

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
