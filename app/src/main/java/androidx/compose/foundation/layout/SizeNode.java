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
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e*\u00020\f2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u00020\u000e*\u00020\f2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J&\u0010\u0016\u001a\u00020\u0015*\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u000e*\u00020\f2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J#\u0010\u0019\u001a\u00020\u000e*\u00020\f2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0010R\u0016\u0010\u0018\u001a\u00020\b8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0019\u0010\u000f\u001a\u00020\u00038\u0006@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0019\u0010\u0016\u001a\u00020\u00038\u0006@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0019\u0010\u0019\u001a\u00020\u00038\u0006@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0011\u001a\u00020\u00038\u0006@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u001b\u0010\u001e\u001a\u00020\u0014*\u00020\u001c8CX\u0082\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/SizeNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "p3", "", "p4", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "FlutterError", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "ColorUtils", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Z", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/unit/Density;)J", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SizeNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    float IsEnabledMessage;
    float ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    float FlutterError;

    private SizeNode(float f, float f2, float f3, float f4, boolean z) {
        this.ColorUtils = f;
        this.ColorUtilsCompanion = f2;
        this.IsEnabledMessage = f3;
        this.FlutterError = f4;
        this.IsEnabledMessageCompanion = z;
    }

    private final long IsEnabledMessage(Density density) {
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        float f = this.IsEnabledMessage;
        Dp.Companion companion = Dp.INSTANCE;
        int i = 0;
        int iCoerceAtLeast3 = !Dp.ColorUtils(f, Dp.Companion.ColorUtils()) ? RangesKt.coerceAtLeast(density.ColorUtils(this.IsEnabledMessage), 0) : Integer.MAX_VALUE;
        float f2 = this.FlutterError;
        Dp.Companion companion2 = Dp.INSTANCE;
        int iCoerceAtLeast4 = !Dp.ColorUtils(f2, Dp.Companion.ColorUtils()) ? RangesKt.coerceAtLeast(density.ColorUtils(this.FlutterError), 0) : Integer.MAX_VALUE;
        float f3 = this.ColorUtils;
        Dp.Companion companion3 = Dp.INSTANCE;
        if (Dp.ColorUtils(f3, Dp.Companion.ColorUtils()) || (iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(density.ColorUtils(this.ColorUtils), iCoerceAtLeast3), 0)) == Integer.MAX_VALUE) {
            iCoerceAtLeast = 0;
        }
        float f4 = this.ColorUtilsCompanion;
        Dp.Companion companion4 = Dp.INSTANCE;
        if (!Dp.ColorUtils(f4, Dp.Companion.ColorUtils()) && (iCoerceAtLeast2 = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(density.ColorUtils(this.ColorUtilsCompanion), iCoerceAtLeast4), 0)) != Integer.MAX_VALUE) {
            i = iCoerceAtLeast2;
        }
        return ConstraintsKt.IsEnabledMessage(iCoerceAtLeast, iCoerceAtLeast3, i, iCoerceAtLeast4);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        int iCoerceAtMost;
        int iCoerceAtLeast;
        int iCoerceAtMost2;
        int iCoerceAtLeast2;
        long jIsEnabledMessage;
        long jIsEnabledMessage2 = IsEnabledMessage(measureScope);
        if (this.IsEnabledMessageCompanion) {
            jIsEnabledMessage = ConstraintsKt.IsEnabledMessageCompanion(j, jIsEnabledMessage2);
        } else {
            float f = this.ColorUtils;
            Dp.Companion companion = Dp.INSTANCE;
            if (!Dp.ColorUtils(f, Dp.Companion.ColorUtils())) {
                iCoerceAtMost = Constraints.WakelockPlusApi(jIsEnabledMessage2);
            } else {
                iCoerceAtMost = RangesKt.coerceAtMost(Constraints.WakelockPlusApi(j), Constraints.WakelockPlusApiCompanion(jIsEnabledMessage2));
            }
            float f2 = this.IsEnabledMessage;
            Dp.Companion companion2 = Dp.INSTANCE;
            if (!Dp.ColorUtils(f2, Dp.Companion.ColorUtils())) {
                iCoerceAtLeast = Constraints.WakelockPlusApiCompanion(jIsEnabledMessage2);
            } else {
                iCoerceAtLeast = RangesKt.coerceAtLeast(Constraints.WakelockPlusApiCompanion(j), Constraints.WakelockPlusApi(jIsEnabledMessage2));
            }
            float f3 = this.ColorUtilsCompanion;
            Dp.Companion companion3 = Dp.INSTANCE;
            if (!Dp.ColorUtils(f3, Dp.Companion.ColorUtils())) {
                iCoerceAtMost2 = Constraints.ToggleMessage(jIsEnabledMessage2);
            } else {
                iCoerceAtMost2 = RangesKt.coerceAtMost(Constraints.ToggleMessage(j), Constraints.Messages_gKt(jIsEnabledMessage2));
            }
            float f4 = this.FlutterError;
            Dp.Companion companion4 = Dp.INSTANCE;
            if (!Dp.ColorUtils(f4, Dp.Companion.ColorUtils())) {
                iCoerceAtLeast2 = Constraints.Messages_gKt(jIsEnabledMessage2);
            } else {
                iCoerceAtLeast2 = RangesKt.coerceAtLeast(Constraints.Messages_gKt(j), Constraints.ToggleMessage(jIsEnabledMessage2));
            }
            jIsEnabledMessage = ConstraintsKt.IsEnabledMessage(iCoerceAtMost, iCoerceAtLeast, iCoerceAtMost2, iCoerceAtLeast2);
        }
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(jIsEnabledMessage);
        return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.SizeNode$measure$1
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
        long jIsEnabledMessage = IsEnabledMessage(intrinsicMeasureScope);
        if (Constraints.ToggleMessageCompanion(jIsEnabledMessage)) {
            return Constraints.WakelockPlusApiCompanion(jIsEnabledMessage);
        }
        return ConstraintsKt.ColorUtilsCompanion(jIsEnabledMessage, intrinsicMeasurable.IsEnabledMessageCompanion(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jIsEnabledMessage = IsEnabledMessage(intrinsicMeasureScope);
        if (Constraints.IsEnabledMessage(jIsEnabledMessage)) {
            return Constraints.Messages_gKt(jIsEnabledMessage);
        }
        return ConstraintsKt.ColorUtils(jIsEnabledMessage, intrinsicMeasurable.IsEnabledMessage(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jIsEnabledMessage = IsEnabledMessage(intrinsicMeasureScope);
        if (Constraints.ToggleMessageCompanion(jIsEnabledMessage)) {
            return Constraints.WakelockPlusApiCompanion(jIsEnabledMessage);
        }
        return ConstraintsKt.ColorUtilsCompanion(jIsEnabledMessage, intrinsicMeasurable.ColorUtils(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jIsEnabledMessage = IsEnabledMessage(intrinsicMeasureScope);
        if (Constraints.IsEnabledMessage(jIsEnabledMessage)) {
            return Constraints.Messages_gKt(jIsEnabledMessage);
        }
        return ConstraintsKt.ColorUtils(jIsEnabledMessage, intrinsicMeasurable.ColorUtilsCompanion(i));
    }

    public /* synthetic */ SizeNode(float f, float f2, float f3, float f4, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, z);
    }
}
