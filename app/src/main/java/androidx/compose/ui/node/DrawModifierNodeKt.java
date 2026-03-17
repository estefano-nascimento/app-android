package androidx.compose.ui.node;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/DrawModifierNode;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/node/DrawModifierNode;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DrawModifierNodeKt {
    public static final void ColorUtilsCompanion(DrawModifierNode drawModifierNode) {
        if (drawModifierNode.getWakelockPlusApiCompanion().getToggleMessage()) {
            NodeCoordinator nodeCoordinatorColorUtils = DelegatableNodeKt.ColorUtils(drawModifierNode, NodeKind.IsEnabledMessageCompanion(1));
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
    }
}
