package androidx.compose.ui.node;

import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/ParentDataModifierNode;", "", "IsEnabledMessage", "(Landroidx/compose/ui/node/ParentDataModifierNode;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ParentDataModifierNodeKt {
    public static final void IsEnabledMessage(ParentDataModifierNode parentDataModifierNode) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = DelegatableNodeKt.IsEnabledMessage(parentDataModifierNode).ICustomTabsCallback;
        layoutNodeLayoutDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1.ICustomTabsCallbackStub = true;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.WakelockPlusApiCodec;
        if (lookaheadPassDelegate != null) {
            lookaheadPassDelegate.ICustomTabsCallback = true;
        }
    }
}
