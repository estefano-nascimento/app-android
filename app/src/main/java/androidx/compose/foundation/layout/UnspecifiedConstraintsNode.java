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
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n*\u00020\b2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\r\u001a\u00020\n*\u00020\b2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ&\u0010\u0012\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\n*\u00020\b2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\fJ#\u0010\u0015\u001a\u00020\n*\u00020\b2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\fR\u0019\u0010\r\u001a\u00020\u00038\u0006@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0019\u0010\u0015\u001a\u00020\u00038\u0006@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/UnspecifiedConstraintsNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "FlutterError", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "ColorUtils", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
final class UnspecifiedConstraintsNode extends Modifier.Node implements LayoutModifierNode {
    float ColorUtils;
    float ColorUtilsCompanion;

    private UnspecifiedConstraintsNode(float f, float f2) {
        this.ColorUtilsCompanion = f;
        this.ColorUtils = f2;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        int iWakelockPlusApi;
        int iToggleMessage;
        float f = this.ColorUtilsCompanion;
        Dp.Companion companion = Dp.INSTANCE;
        if (!Dp.ColorUtils(f, Dp.Companion.ColorUtils()) && Constraints.WakelockPlusApi(j) == 0) {
            iWakelockPlusApi = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(measureScope.ColorUtils(this.ColorUtilsCompanion), Constraints.WakelockPlusApiCompanion(j)), 0);
        } else {
            iWakelockPlusApi = Constraints.WakelockPlusApi(j);
        }
        int iWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(j);
        float f2 = this.ColorUtils;
        Dp.Companion companion2 = Dp.INSTANCE;
        if (!Dp.ColorUtils(f2, Dp.Companion.ColorUtils()) && Constraints.ToggleMessage(j) == 0) {
            iToggleMessage = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(measureScope.ColorUtils(this.ColorUtils), Constraints.Messages_gKt(j)), 0);
        } else {
            iToggleMessage = Constraints.ToggleMessage(j);
        }
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessage(iWakelockPlusApi, iWakelockPlusApiCompanion, iToggleMessage, Constraints.Messages_gKt(j)));
        return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.UnspecifiedConstraintsNode$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtils(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion, 0, 0);
            }

            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iIsEnabledMessageCompanion = intrinsicMeasurable.IsEnabledMessageCompanion(i);
        float f = this.ColorUtilsCompanion;
        Dp.Companion companion = Dp.INSTANCE;
        return RangesKt.coerceAtLeast(iIsEnabledMessageCompanion, !Dp.ColorUtils(f, Dp.Companion.ColorUtils()) ? intrinsicMeasureScope.ColorUtils(this.ColorUtilsCompanion) : 0);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iColorUtils = intrinsicMeasurable.ColorUtils(i);
        float f = this.ColorUtilsCompanion;
        Dp.Companion companion = Dp.INSTANCE;
        return RangesKt.coerceAtLeast(iColorUtils, !Dp.ColorUtils(f, Dp.Companion.ColorUtils()) ? intrinsicMeasureScope.ColorUtils(this.ColorUtilsCompanion) : 0);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iIsEnabledMessage = intrinsicMeasurable.IsEnabledMessage(i);
        float f = this.ColorUtils;
        Dp.Companion companion = Dp.INSTANCE;
        return RangesKt.coerceAtLeast(iIsEnabledMessage, !Dp.ColorUtils(f, Dp.Companion.ColorUtils()) ? intrinsicMeasureScope.ColorUtils(this.ColorUtils) : 0);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iColorUtilsCompanion = intrinsicMeasurable.ColorUtilsCompanion(i);
        float f = this.ColorUtils;
        Dp.Companion companion = Dp.INSTANCE;
        return RangesKt.coerceAtLeast(iColorUtilsCompanion, !Dp.ColorUtils(f, Dp.Companion.ColorUtils()) ? intrinsicMeasureScope.ColorUtils(this.ColorUtils) : 0);
    }

    public /* synthetic */ UnspecifiedConstraintsNode(float f, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2);
    }
}
