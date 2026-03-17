package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ&\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u00020\u00058\u0006@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00038\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0019\u0010\u000e\u001a\u00020\u00058\u0006@\u0007X\u0086\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/layout/AlignmentLine;", "p0", "Landroidx/compose/ui/unit/TextUnit;", "p1", "p2", "<init>", "(Landroidx/compose/ui/layout/AlignmentLine;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "ColorUtilsCompanion", "J", "Landroidx/compose/ui/layout/AlignmentLine;", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AlignmentLineOffsetTextUnitNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    long IsEnabledMessage;
    long ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    AlignmentLine FlutterError;

    private AlignmentLineOffsetTextUnitNode(AlignmentLine alignmentLine, long j, long j2) {
        this.FlutterError = alignmentLine;
        this.IsEnabledMessage = j;
        this.ColorUtilsCompanion = j2;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        float fColorUtils;
        float fColorUtils2;
        AlignmentLine alignmentLine = this.FlutterError;
        if (TextUnitKt.ColorUtils(this.IsEnabledMessage)) {
            Dp.Companion companion = Dp.INSTANCE;
            fColorUtils = Dp.Companion.ColorUtils();
        } else {
            fColorUtils = measureScope.b_(this.IsEnabledMessage);
        }
        float f = fColorUtils;
        if (TextUnitKt.ColorUtils(this.ColorUtilsCompanion)) {
            Dp.Companion companion2 = Dp.INSTANCE;
            fColorUtils2 = Dp.Companion.ColorUtils();
        } else {
            fColorUtils2 = measureScope.b_(this.ColorUtilsCompanion);
        }
        return AlignmentLineKt.IsEnabledMessage(measureScope, alignmentLine, f, fColorUtils2, measurable, j);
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

    public /* synthetic */ AlignmentLineOffsetTextUnitNode(AlignmentLine alignmentLine, long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(alignmentLine, j, j2);
    }
}
