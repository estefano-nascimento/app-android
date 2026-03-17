package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tR\u0016\u0010\r\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/focus/FocusRequesterNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/focus/FocusRequester;", "p0", "<init>", "(Landroidx/compose/ui/focus/FocusRequester;)V", "", "n_", "()V", "ToggleMessage", "IsEnabledMessageCompanion", "Landroidx/compose/ui/focus/FocusRequester;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FocusRequesterNode extends Modifier.Node implements FocusRequesterModifierNode {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    FocusRequester ColorUtilsCompanion;

    public FocusRequesterNode(FocusRequester focusRequester) {
        this.ColorUtilsCompanion = focusRequester;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        super.n_();
        this.ColorUtilsCompanion.FlutterError().FlutterError(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        MutableVector<FocusRequesterModifierNode> mutableVectorFlutterError = this.ColorUtilsCompanion.FlutterError();
        int iIsEnabledMessage = mutableVectorFlutterError.IsEnabledMessage(this);
        if (iIsEnabledMessage >= 0) {
            mutableVectorFlutterError.IsEnabledMessage(iIsEnabledMessage);
        }
        super.ToggleMessage();
    }
}
