package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\n8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/node/TailModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "<init>", "()V", "", "n_", "ToggleMessage", "", "toString", "()Ljava/lang/String;", "", "IsEnabledMessage", "Z", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TailModifierNode extends Modifier.Node {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;

    public TailModifierNode() {
        IsEnabledMessageCompanion(0);
    }

    public final String toString() {
        return "<tail>";
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        this.ColorUtilsCompanion = false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        this.ColorUtilsCompanion = true;
    }
}
