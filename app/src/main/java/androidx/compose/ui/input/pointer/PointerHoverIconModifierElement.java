package androidx.compose.ui.input.pointer;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/input/pointer/PointerHoverIconModifierNode;", "Landroidx/compose/ui/input/pointer/PointerIcon;", "p0", "", "p1", "<init>", "(Landroidx/compose/ui/input/pointer/PointerIcon;Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/ui/input/pointer/PointerIcon;", "ColorUtils", "IsEnabledMessageCompanion", "Z", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PointerHoverIconModifierElement extends ModifierNodeElement<PointerHoverIconModifierNode> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PointerIcon ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage = false;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) node;
        PointerIcon pointerIcon = this.ColorUtils;
        if (!Intrinsics.areEqual(pointerHoverIconModifierNode.ColorUtilsCompanion, pointerIcon)) {
            pointerHoverIconModifierNode.ColorUtilsCompanion = pointerIcon;
            if (pointerHoverIconModifierNode.IsEnabledMessage) {
                pointerHoverIconModifierNode.WakelockPlusApiCompanionExternalSyntheticLambda0();
            }
        }
        boolean z = this.IsEnabledMessage;
        if (pointerHoverIconModifierNode.FlutterError != z) {
            pointerHoverIconModifierNode.FlutterError = z;
            if (z) {
                if (pointerHoverIconModifierNode.IsEnabledMessage) {
                    pointerHoverIconModifierNode.WakelockPlusApiCodec();
                }
            } else if (pointerHoverIconModifierNode.IsEnabledMessage && pointerHoverIconModifierNode.IsEnabledMessage) {
                if (!pointerHoverIconModifierNode.FlutterError) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    TraversableNodeKt.IsEnabledMessageCompanion(pointerHoverIconModifierNode, new Function1<PointerHoverIconModifierNode, TraversableNode.Companion.TraverseDescendantsAction>() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findDescendantNodeWithCursorInBounds$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                        public final TraversableNode.Companion.TraverseDescendantsAction invoke(PointerHoverIconModifierNode pointerHoverIconModifierNode2) {
                            TraversableNode.Companion.TraverseDescendantsAction traverseDescendantsAction = TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                            if (!pointerHoverIconModifierNode2.IsEnabledMessage) {
                                return traverseDescendantsAction;
                            }
                            objectRef.element = pointerHoverIconModifierNode2;
                            return pointerHoverIconModifierNode2.FlutterError ? TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal : traverseDescendantsAction;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    });
                    PointerHoverIconModifierNode pointerHoverIconModifierNode2 = (PointerHoverIconModifierNode) objectRef.element;
                    if (pointerHoverIconModifierNode2 != null) {
                        pointerHoverIconModifierNode = pointerHoverIconModifierNode2;
                    }
                }
                pointerHoverIconModifierNode.WakelockPlusApiCodec();
            }
        }
    }

    public PointerHoverIconModifierElement(PointerIcon pointerIcon, boolean z) {
        this.ColorUtils = pointerIcon;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new PointerHoverIconModifierNode(this.ColorUtils, this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerHoverIconModifierElement(ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.ColorUtils.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) p0;
        return Intrinsics.areEqual(this.ColorUtils, pointerHoverIconModifierElement.ColorUtils) && this.IsEnabledMessage == pointerHoverIconModifierElement.IsEnabledMessage;
    }
}
