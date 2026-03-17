package androidx.compose.ui.node;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/LayoutModifierNode;", "", "FlutterError", "(Landroidx/compose/ui/node/LayoutModifierNode;)V", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LayoutModifierNodeKt {
    public static final void FlutterError(LayoutModifierNode layoutModifierNode) {
        NodeCoordinator nodeCoordinatorColorUtils = DelegatableNodeKt.ColorUtils(layoutModifierNode, NodeKind.IsEnabledMessageCompanion(2));
        OwnedLayer ownedLayer = nodeCoordinatorColorUtils.Messages_gKt;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
            return;
        }
        NodeCoordinator nodeCoordinator = nodeCoordinatorColorUtils.WakelockPlusApiCodec;
        if (nodeCoordinator != null) {
            do {
                OwnedLayer ownedLayer2 = nodeCoordinator.Messages_gKt;
                if (ownedLayer2 != null) {
                    ownedLayer2.invalidate();
                    return;
                }
                nodeCoordinator = nodeCoordinator.WakelockPlusApiCodec;
            } while (nodeCoordinator != null);
        }
    }

    public static final void IsEnabledMessage(LayoutModifierNode layoutModifierNode) {
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(layoutModifierNode);
        if (layoutNodeIsEnabledMessage._CREATION != null) {
            LayoutNode.FlutterError(layoutNodeIsEnabledMessage, false, false, 3);
        } else {
            LayoutNode.IsEnabledMessage(layoutNodeIsEnabledMessage, false, false, 3);
        }
    }
}
