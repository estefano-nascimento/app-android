package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ&\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00068\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0019\u0010\u000e\u001a\u00020\u00038\u0007@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0014\u001a\u00020\u00038\u0007@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/OffsetNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "", "p2", "<init>", "(FFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Z", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class OffsetNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    float IsEnabledMessage;

    private OffsetNode(float f, float f2, boolean z) {
        this.IsEnabledMessage = f;
        this.ColorUtils = f2;
        this.IsEnabledMessageCompanion = z;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(j);
        return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.OffsetNode$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessage(placementScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                if (this.ColorUtils.IsEnabledMessageCompanion) {
                    Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion, measureScope.ColorUtils(this.ColorUtils.IsEnabledMessage), measureScope.ColorUtils(this.ColorUtils.ColorUtils));
                } else {
                    Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, measureScope.ColorUtils(this.ColorUtils.IsEnabledMessage), measureScope.ColorUtils(this.ColorUtils.ColorUtils), 0.0f);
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

    public /* synthetic */ OffsetNode(float f, float f2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, z);
    }
}
