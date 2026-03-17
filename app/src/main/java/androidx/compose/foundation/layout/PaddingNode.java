package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0010\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0014\u001a\u00020\u00038\u0006@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0012\u001a\u00020\u00038\u0006@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\b8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0015\u001a\u00020\u00038\u0007@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0019\u0010\u0010\u001a\u00020\u00038\u0007@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/PaddingNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "p3", "", "p4", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "ColorUtils", "Z", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PaddingNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    float IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    float ColorUtilsCompanion;

    private PaddingNode(float f, float f2, float f3, float f4, boolean z) {
        this.ColorUtils = f;
        this.IsEnabledMessage = f2;
        this.IsEnabledMessageCompanion = f3;
        this.ColorUtilsCompanion = f4;
        this.FlutterError = z;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, Measurable measurable, long j) {
        int iColorUtils = measureScope.ColorUtils(this.ColorUtils) + measureScope.ColorUtils(this.IsEnabledMessageCompanion);
        int iColorUtils2 = measureScope.ColorUtils(this.IsEnabledMessage) + measureScope.ColorUtils(this.ColorUtilsCompanion);
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(ConstraintsKt.FlutterError(j, -iColorUtils, -iColorUtils2));
        return measureScope.IsEnabledMessage(ConstraintsKt.ColorUtilsCompanion(j, placeableColorUtilsCompanion.Messages_gKt + iColorUtils), ConstraintsKt.ColorUtils(j, placeableColorUtilsCompanion.IsEnabledMessage + iColorUtils2), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.PaddingNode$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                FlutterError(placementScope);
                return Unit.INSTANCE;
            }

            public final void FlutterError(Placeable.PlacementScope placementScope) {
                if (!this.IsEnabledMessageCompanion.FlutterError) {
                    Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, measureScope.ColorUtils(this.IsEnabledMessageCompanion.ColorUtils), measureScope.ColorUtils(this.IsEnabledMessageCompanion.IsEnabledMessage), 0.0f);
                } else {
                    Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion, measureScope.ColorUtils(this.IsEnabledMessageCompanion.ColorUtils), measureScope.ColorUtils(this.IsEnabledMessageCompanion.IsEnabledMessage));
                }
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

    public /* synthetic */ PaddingNode(float f, float f2, float f3, float f4, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, z);
    }
}
