package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.TextUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u000b8\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\r\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitNode;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/unit/TextUnit;", "IsEnabledMessageCompanion", "J", "Landroidx/compose/ui/layout/AlignmentLine;", "ColorUtilsCompanion", "Landroidx/compose/ui/layout/AlignmentLine;", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AlignmentLineOffsetTextUnitElement extends ModifierNodeElement<AlignmentLineOffsetTextUnitNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AlignmentLine IsEnabledMessage;
    private final long IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        AlignmentLineOffsetTextUnitNode alignmentLineOffsetTextUnitNode = (AlignmentLineOffsetTextUnitNode) node;
        alignmentLineOffsetTextUnitNode.FlutterError = this.IsEnabledMessage;
        alignmentLineOffsetTextUnitNode.IsEnabledMessage = this.ColorUtilsCompanion;
        alignmentLineOffsetTextUnitNode.ColorUtilsCompanion = this.IsEnabledMessageCompanion;
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        return (((iHashCode * 31) + TextUnit.ToggleMessageCompanion(this.ColorUtilsCompanion)) * 31) + TextUnit.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        AlignmentLineOffsetTextUnitElement alignmentLineOffsetTextUnitElement = p0 instanceof AlignmentLineOffsetTextUnitElement ? (AlignmentLineOffsetTextUnitElement) p0 : null;
        if (alignmentLineOffsetTextUnitElement == null) {
            return false;
        }
        return Intrinsics.areEqual(this.IsEnabledMessage, alignmentLineOffsetTextUnitElement.IsEnabledMessage) && TextUnit.FlutterError(this.ColorUtilsCompanion, alignmentLineOffsetTextUnitElement.ColorUtilsCompanion) && TextUnit.FlutterError(this.IsEnabledMessageCompanion, alignmentLineOffsetTextUnitElement.IsEnabledMessageCompanion);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new AlignmentLineOffsetTextUnitNode(this.IsEnabledMessage, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, null);
    }
}
