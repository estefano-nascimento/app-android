package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\"\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\"\u0010\u000b\u001a\u00020\n*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000b\u001a\u00020\r*\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u000e\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\b\u001a\u00020\u0012*\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0013\u001a\u0013\u0010\u0002\u001a\u00020\u0014*\u00020\u0004H\u0000¢\u0006\u0004\b\u0002\u0010\u0015\"\u0018\u0010\u0016\u001a\u00020\u0007*\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "FlutterError", "(Landroidx/compose/ui/Modifier$Node;)Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/ui/node/NodeKind;", "p0", "", "IsEnabledMessage", "(Landroidx/compose/ui/node/DelegatableNode;I)Z", "Landroidx/compose/ui/node/NodeCoordinator;", "ColorUtils", "(Landroidx/compose/ui/node/DelegatableNode;I)Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/Owner;", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/Owner;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/node/DelegatableNode;)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DelegatableNodeKt {
    public static final boolean IsEnabledMessageCompanion(DelegatableNode delegatableNode) {
        return delegatableNode.getWakelockPlusApiCompanion() == delegatableNode;
    }

    public static final boolean IsEnabledMessage(DelegatableNode delegatableNode, int i) {
        return (delegatableNode.getWakelockPlusApiCompanion().getColorUtils() & i) != 0;
    }

    public static final NodeCoordinator ColorUtils(DelegatableNode delegatableNode, int i) {
        NodeCoordinator isEnabledMessage = delegatableNode.getWakelockPlusApiCompanion().getIsEnabledMessage();
        Intrinsics.checkNotNull(isEnabledMessage);
        if (isEnabledMessage.ICustomTabsCallbackDefault() != delegatableNode || !NodeKindKt.ColorUtils(i)) {
            return isEnabledMessage;
        }
        NodeCoordinator nodeCoordinator = isEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(nodeCoordinator);
        return nodeCoordinator;
    }

    public static final LayoutNode IsEnabledMessage(DelegatableNode delegatableNode) {
        NodeCoordinator isEnabledMessage = delegatableNode.getWakelockPlusApiCompanion().getIsEnabledMessage();
        if (isEnabledMessage == null) {
            throw new IllegalStateException("Cannot obtain node coordinator. Is the Modifier.Node attached?".toString());
        }
        return isEnabledMessage.getIEngagementSignalsCallback();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final LayoutModifierNode FlutterError(Modifier.Node node) {
        if ((NodeKind.IsEnabledMessageCompanion(2) & node.getToggleMessageCompanion()) == 0) {
            return null;
        }
        if (node instanceof LayoutModifierNode) {
            return (LayoutModifierNode) node;
        }
        if (!(node instanceof DelegatingNode)) {
            return null;
        }
        Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) node).IsEnabledMessage;
        while (isEnabledMessageCompanion != 0) {
            if (isEnabledMessageCompanion instanceof LayoutModifierNode) {
                return (LayoutModifierNode) isEnabledMessageCompanion;
            }
            if (!(isEnabledMessageCompanion instanceof DelegatingNode) || (NodeKind.IsEnabledMessageCompanion(2) & isEnabledMessageCompanion.getToggleMessageCompanion()) == 0) {
                isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
            } else {
                isEnabledMessageCompanion = ((DelegatingNode) isEnabledMessageCompanion).IsEnabledMessage;
            }
        }
        return null;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(MutableVector mutableVector, Modifier.Node node) {
        NodeCoordinator isEnabledMessage = node.getWakelockPlusApiCompanion().getIsEnabledMessage();
        if (isEnabledMessage != null) {
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = isEnabledMessage.getIEngagementSignalsCallback().ICustomTabsCallback();
            int i = mutableVectorICustomTabsCallback.ColorUtils;
            if (i > 0) {
                int i2 = i - 1;
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                do {
                    mutableVector.FlutterError(layoutNodeArr[i2].getICustomTabsCallback_Parcel().ColorUtils);
                    i2--;
                } while (i2 >= 0);
                return;
            }
            return;
        }
        throw new IllegalStateException("Cannot obtain node coordinator. Is the Modifier.Node attached?".toString());
    }

    public static final /* synthetic */ Modifier.Node ColorUtilsCompanion(MutableVector mutableVector) {
        if (mutableVector == null || mutableVector.ColorUtils == 0) {
            return null;
        }
        return (Modifier.Node) mutableVector.IsEnabledMessage(mutableVector.ColorUtils - 1);
    }

    public static final Density ColorUtils(DelegatableNode delegatableNode) {
        NodeCoordinator isEnabledMessage = delegatableNode.getWakelockPlusApiCompanion().getIsEnabledMessage();
        if (isEnabledMessage == null) {
            throw new IllegalStateException("Cannot obtain node coordinator. Is the Modifier.Node attached?".toString());
        }
        return isEnabledMessage.getIEngagementSignalsCallback().WakelockPlusApi;
    }

    public static final LayoutDirection ColorUtilsCompanion(DelegatableNode delegatableNode) {
        NodeCoordinator isEnabledMessage = delegatableNode.getWakelockPlusApiCompanion().getIsEnabledMessage();
        if (isEnabledMessage == null) {
            throw new IllegalStateException("Cannot obtain node coordinator. Is the Modifier.Node attached?".toString());
        }
        return isEnabledMessage.getIEngagementSignalsCallback()._BOUNDARY;
    }

    public static final Owner FlutterError(DelegatableNode delegatableNode) {
        NodeCoordinator isEnabledMessage = delegatableNode.getWakelockPlusApiCompanion().getIsEnabledMessage();
        if (isEnabledMessage == null) {
            throw new IllegalStateException("Cannot obtain node coordinator. Is the Modifier.Node attached?".toString());
        }
        Owner owner = isEnabledMessage.getIEngagementSignalsCallback().IEngagementSignalsCallback;
        if (owner != null) {
            return owner;
        }
        throw new IllegalStateException("This node does not have an owner.".toString());
    }
}
