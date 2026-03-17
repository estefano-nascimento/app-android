package androidx.compose.ui.focus;

import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Owner;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "", "ColorUtils", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Landroidx/compose/ui/focus/FocusTransactionManager;", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTransactionManager;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FocusTargetNodeKt {
    public static final FocusTransactionManager IsEnabledMessage(FocusTargetNode focusTargetNode) {
        return DelegatableNodeKt.FlutterError((DelegatableNode) focusTargetNode).get_CREATION().getIsEnabledMessage();
    }

    public static final void ColorUtils(FocusTargetNode focusTargetNode) {
        DelegatableNodeKt.FlutterError((DelegatableNode) focusTargetNode).get_CREATION().IsEnabledMessageCompanion(focusTargetNode);
    }

    public static final /* synthetic */ FocusTransactionManager ColorUtilsCompanion(FocusTargetNode focusTargetNode) {
        LayoutNode iEngagementSignalsCallback;
        Owner owner;
        FocusOwner _creation;
        NodeCoordinator isEnabledMessage = focusTargetNode.getWakelockPlusApiCompanion().getIsEnabledMessage();
        if (isEnabledMessage == null || (iEngagementSignalsCallback = isEnabledMessage.getIEngagementSignalsCallback()) == null || (owner = iEngagementSignalsCallback.IEngagementSignalsCallback) == null || (_creation = owner.get_CREATION()) == null) {
            return null;
        }
        return _creation.getIsEnabledMessage();
    }
}
