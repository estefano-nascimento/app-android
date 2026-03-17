package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/foundation/HoverableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/HoverableNode;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p0", "<init>", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class HoverableElement extends ModifierNodeElement<HoverableNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableInteractionSource IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        HoverableNode hoverableNode = (HoverableNode) node;
        MutableInteractionSource mutableInteractionSource = this.IsEnabledMessageCompanion;
        if (Intrinsics.areEqual(hoverableNode.IsEnabledMessage, mutableInteractionSource)) {
            return;
        }
        hoverableNode.IsEnabledMessage();
        hoverableNode.IsEnabledMessage = mutableInteractionSource;
    }

    public HoverableElement(MutableInteractionSource mutableInteractionSource) {
        this.IsEnabledMessageCompanion = mutableInteractionSource;
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode() * 31;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof HoverableElement) && Intrinsics.areEqual(((HoverableElement) p0).IsEnabledMessageCompanion, this.IsEnabledMessageCompanion);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new HoverableNode(this.IsEnabledMessageCompanion);
    }
}
