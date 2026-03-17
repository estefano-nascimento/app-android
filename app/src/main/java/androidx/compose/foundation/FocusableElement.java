package androidx.compose.foundation;

import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/foundation/FocusableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/FocusableNode;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p0", "<init>", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "FlutterError", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FocusableElement extends ModifierNodeElement<FocusableNode> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableInteractionSource IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        FocusInteraction.Focus focus;
        MutableInteractionSource mutableInteractionSource = this.IsEnabledMessageCompanion;
        FocusableInteractionNode focusableInteractionNode = ((FocusableNode) node).ColorUtils;
        if (Intrinsics.areEqual(focusableInteractionNode.ColorUtilsCompanion, mutableInteractionSource)) {
            return;
        }
        MutableInteractionSource mutableInteractionSource2 = focusableInteractionNode.ColorUtilsCompanion;
        if (mutableInteractionSource2 != null && (focus = focusableInteractionNode.FlutterError) != null) {
            mutableInteractionSource2.FlutterError(new FocusInteraction.Unfocus(focus));
        }
        focusableInteractionNode.FlutterError = null;
        focusableInteractionNode.ColorUtilsCompanion = mutableInteractionSource;
    }

    public FocusableElement(MutableInteractionSource mutableInteractionSource) {
        this.IsEnabledMessageCompanion = mutableInteractionSource;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof FocusableElement) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((FocusableElement) p0).IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        MutableInteractionSource mutableInteractionSource = this.IsEnabledMessageCompanion;
        if (mutableInteractionSource != null) {
            return mutableInteractionSource.hashCode();
        }
        return 0;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new FocusableNode(this.IsEnabledMessageCompanion);
    }
}
