package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B0\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n8\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0014\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/compose/foundation/layout/BoxChildDataElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/BoxChildDataNode;", "Landroidx/compose/ui/Alignment;", "p0", "", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "p2", "<init>", "(Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function1;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "Landroidx/compose/ui/Alignment;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage", "FlutterError", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class BoxChildDataElement extends ModifierNodeElement<BoxChildDataNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Alignment ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<InspectorInfo, Unit> IsEnabledMessage;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        BoxChildDataNode boxChildDataNode = (BoxChildDataNode) node;
        boxChildDataNode.IsEnabledMessage = this.ColorUtilsCompanion;
        boxChildDataNode.FlutterError = this.ColorUtils;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BoxChildDataElement(Alignment alignment, boolean z, Function1<? super InspectorInfo, Unit> function1) {
        this.ColorUtilsCompanion = alignment;
        this.ColorUtils = z;
        this.IsEnabledMessage = function1;
    }

    public final int hashCode() {
        return (this.ColorUtilsCompanion.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = p0 instanceof BoxChildDataElement ? (BoxChildDataElement) p0 : null;
        if (boxChildDataElement == null) {
            return false;
        }
        return Intrinsics.areEqual(this.ColorUtilsCompanion, boxChildDataElement.ColorUtilsCompanion) && this.ColorUtils == boxChildDataElement.ColorUtils;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new BoxChildDataNode(this.ColorUtilsCompanion, this.ColorUtils);
    }
}
