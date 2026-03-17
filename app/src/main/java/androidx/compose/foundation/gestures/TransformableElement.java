package androidx.compose.foundation.gestures;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Landroidx/compose/foundation/gestures/TransformableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/TransformableNode;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "FlutterError", "Z", "Landroidx/compose/foundation/gestures/TransformableState;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/gestures/TransformableState;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TransformableElement extends ModifierNodeElement<TransformableNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;
    private final boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<Offset, Boolean> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TransformableState ColorUtilsCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        TransformableNode transformableNode = (TransformableNode) node;
        TransformableState transformableState = this.ColorUtilsCompanion;
        Function1<Offset, Boolean> function1 = this.ColorUtils;
        boolean z = this.IsEnabledMessage;
        boolean z2 = this.FlutterError;
        transformableNode.IsEnabledMessageCompanion = function1;
        if (Intrinsics.areEqual(transformableNode.WakelockPlusApiCompanion, transformableState) && transformableNode.FlutterError == z2 && transformableNode.ColorUtilsCompanion == z) {
            return;
        }
        transformableNode.WakelockPlusApiCompanion = transformableState;
        transformableNode.FlutterError = z2;
        transformableNode.ColorUtilsCompanion = z;
        transformableNode.ColorUtils.FlutterError();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        TransformableElement transformableElement = (TransformableElement) p0;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, transformableElement.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, transformableElement.ColorUtils) && this.IsEnabledMessage == transformableElement.IsEnabledMessage && this.FlutterError == transformableElement.FlutterError;
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int iHashCode2 = this.ColorUtils.hashCode();
        return (((((iHashCode * 31) + iHashCode2) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new TransformableNode(this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessage, this.FlutterError);
    }
}
