package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.focus.FocusEventModifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusEventModifierNodeKt;
import androidx.compose.ui.focus.FocusOrderModifier;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusPropertiesModifierNodeKt;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTargetNodeKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode;
import androidx.compose.ui.input.pointer.PointerInputModifier;
import androidx.compose.ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.ui.layout.IntermediateLayoutModifierNode;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.layout.OnRemeasuredModifier;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.semantics.SemanticsModifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0003\u0010\b\u001a'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0004\u001a\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\t\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0013\u0010\r\u001a\u00020\u0002*\u00020\u0010H\u0002¢\u0006\u0004\b\r\u0010\u0011\"\u001c\u0010\t\u001a\u00020\u0013*\u0006\u0012\u0002\b\u00030\u00128AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0014"}, d2 = {"Landroidx/compose/ui/Modifier$Node;", "p0", "", "ColorUtils", "(Landroidx/compose/ui/Modifier$Node;)V", "", "p1", "p2", "(Landroidx/compose/ui/Modifier$Node;II)V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/compose/ui/Modifier$Element;", "(Landroidx/compose/ui/Modifier$Element;)I", "IsEnabledMessage", "(Landroidx/compose/ui/Modifier$Node;)I", "FlutterError", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "(Landroidx/compose/ui/focus/FocusPropertiesModifierNode;)V", "Landroidx/compose/ui/node/NodeKind;", "", "(I)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NodeKindKt {
    public static final int IsEnabledMessage(Modifier.Node node) {
        if (node.getToggleMessageCompanion() != 0) {
            return node.getToggleMessageCompanion();
        }
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1);
        if (node instanceof LayoutModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(2);
        }
        if (node instanceof DrawModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(4);
        }
        if (node instanceof SemanticsModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(8);
        }
        if (node instanceof PointerInputModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(16);
        }
        if (node instanceof ModifierLocalModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(32);
        }
        if (node instanceof ParentDataModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(64);
        }
        if (node instanceof LayoutAwareModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(128);
        }
        if (node instanceof GlobalPositionAwareModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(256);
        }
        if (node instanceof IntermediateLayoutModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(512);
        }
        if (node instanceof FocusTargetNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(1024);
        }
        if (node instanceof FocusPropertiesModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(2048);
        }
        if (node instanceof FocusEventModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(4096);
        }
        if (node instanceof KeyInputModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(8192);
        }
        if (node instanceof RotaryInputModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(16384);
        }
        if (node instanceof CompositionLocalConsumerModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(32768);
        }
        if (node instanceof SoftKeyboardInterceptionModifierNode) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(131072);
        }
        return node instanceof TraversableNode ? iIsEnabledMessageCompanion | NodeKind.IsEnabledMessageCompanion(262144) : iIsEnabledMessageCompanion;
    }

    public static final void IsEnabledMessageCompanion(Modifier.Node node) {
        if (!node.getToggleMessage()) {
            throw new IllegalStateException("autoInvalidateRemovedNode called on unattached node".toString());
        }
        ColorUtils(node, -1, 2);
    }

    public static final void ColorUtils(Modifier.Node node) {
        if (!node.getToggleMessage()) {
            throw new IllegalStateException("autoInvalidateInsertedNode called on unattached node".toString());
        }
        ColorUtils(node, -1, 1);
    }

    public static final void ColorUtilsCompanion(Modifier.Node node) {
        if (!node.getToggleMessage()) {
            throw new IllegalStateException("autoInvalidateUpdatedNode called on unattached node".toString());
        }
        ColorUtils(node, -1, 0);
    }

    private static void ColorUtils(Modifier.Node node, int i, int i2) {
        if (node instanceof DelegatingNode) {
            DelegatingNode delegatingNode = (DelegatingNode) node;
            IsEnabledMessageCompanion(node, delegatingNode.getColorUtils() & i, i2);
            int colorUtils = delegatingNode.getColorUtils();
            for (Modifier.Node isEnabledMessageCompanion = delegatingNode.IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                ColorUtils(isEnabledMessageCompanion, (~colorUtils) & i, i2);
            }
            return;
        }
        IsEnabledMessageCompanion(node, i & node.getToggleMessageCompanion(), i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void IsEnabledMessageCompanion(Modifier.Node node, int i, int i2) {
        if (i2 != 0 || node.h_()) {
            if ((NodeKind.IsEnabledMessageCompanion(2) & i) != 0 && (node instanceof LayoutModifierNode)) {
                LayoutModifierNodeKt.IsEnabledMessage((LayoutModifierNode) node);
                if (i2 == 2) {
                    DelegatableNodeKt.ColorUtils(node, NodeKind.IsEnabledMessageCompanion(2)).IPostMessageService();
                }
            }
            if ((NodeKind.IsEnabledMessageCompanion(256) & i) != 0 && (node instanceof GlobalPositionAwareModifierNode)) {
                LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(node);
                if (layoutNodeIsEnabledMessage._CREATION != null) {
                    LayoutNode.FlutterError(layoutNodeIsEnabledMessage, false, false, 3);
                } else {
                    layoutNodeIsEnabledMessage.ColorUtils(false, true);
                }
            }
            if ((NodeKind.IsEnabledMessageCompanion(4) & i) != 0 && (node instanceof DrawModifierNode)) {
                DrawModifierNodeKt.ColorUtilsCompanion((DrawModifierNode) node);
            }
            if ((NodeKind.IsEnabledMessageCompanion(8) & i) != 0 && (node instanceof SemanticsModifierNode)) {
                SemanticsModifierNodeKt.FlutterError((SemanticsModifierNode) node);
            }
            if ((NodeKind.IsEnabledMessageCompanion(64) & i) != 0 && (node instanceof ParentDataModifierNode)) {
                ParentDataModifierNodeKt.IsEnabledMessage((ParentDataModifierNode) node);
            }
            if ((NodeKind.IsEnabledMessageCompanion(1024) & i) != 0 && (node instanceof FocusTargetNode)) {
                if (i2 == 2) {
                    node.i_();
                } else {
                    DelegatableNodeKt.FlutterError((DelegatableNode) node).get_CREATION().IsEnabledMessageCompanion((FocusTargetNode) node);
                }
            }
            if ((NodeKind.IsEnabledMessageCompanion(2048) & i) != 0 && (node instanceof FocusPropertiesModifierNode)) {
                FocusPropertiesModifierNode focusPropertiesModifierNode = (FocusPropertiesModifierNode) node;
                CanFocusChecker canFocusChecker = CanFocusChecker.INSTANCE;
                CanFocusChecker.ArtificialStackFrames();
                focusPropertiesModifierNode.IsEnabledMessage(CanFocusChecker.INSTANCE);
                CanFocusChecker canFocusChecker2 = CanFocusChecker.INSTANCE;
                if (CanFocusChecker.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    if (i2 == 2) {
                        IsEnabledMessage(focusPropertiesModifierNode);
                    } else {
                        FocusPropertiesModifierNodeKt.IsEnabledMessage(focusPropertiesModifierNode);
                    }
                }
            }
            if ((i & NodeKind.IsEnabledMessageCompanion(4096)) == 0 || !(node instanceof FocusEventModifierNode)) {
                return;
            }
            FocusEventModifierNodeKt.ColorUtilsCompanion((FocusEventModifierNode) node);
        }
    }

    private static final void IsEnabledMessage(FocusPropertiesModifierNode focusPropertiesModifierNode) {
        FocusPropertiesModifierNode focusPropertiesModifierNode2 = focusPropertiesModifierNode;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
        if (!focusPropertiesModifierNode2.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node isEnabledMessageCompanion = focusPropertiesModifierNode2.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector, focusPropertiesModifierNode2.getWakelockPlusApiCompanion());
        } else {
            mutableVector.FlutterError(isEnabledMessageCompanion);
        }
        while (mutableVector.ColorUtils != 0) {
            Modifier.Node nodeColorUtilsCompanion = (Modifier.Node) mutableVector.IsEnabledMessage(mutableVector.ColorUtils - 1);
            if ((nodeColorUtilsCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
                DelegatableNodeKt.ColorUtilsCompanion(mutableVector, nodeColorUtilsCompanion);
            } else {
                while (true) {
                    if (nodeColorUtilsCompanion == null) {
                        break;
                    }
                    if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        MutableVector mutableVector2 = null;
                        while (nodeColorUtilsCompanion != null) {
                            if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                                FocusTargetNodeKt.ColorUtils((FocusTargetNode) nodeColorUtilsCompanion);
                            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeColorUtilsCompanion != null) {
                                                if (mutableVector2 != null) {
                                                    mutableVector2.FlutterError(nodeColorUtilsCompanion);
                                                }
                                                nodeColorUtilsCompanion = null;
                                            }
                                            if (mutableVector2 != null) {
                                                mutableVector2.FlutterError(isEnabledMessageCompanion2);
                                            }
                                        }
                                    }
                                }
                                if (i != 1) {
                                }
                            }
                            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector2);
                        }
                    } else {
                        nodeColorUtilsCompanion = nodeColorUtilsCompanion.getIsEnabledMessageCompanion();
                    }
                }
            }
        }
    }

    public static final int FlutterError(Modifier.Node node) {
        if (node instanceof DelegatingNode) {
            DelegatingNode delegatingNode = (DelegatingNode) node;
            int colorUtils = delegatingNode.getColorUtils();
            for (Modifier.Node isEnabledMessageCompanion = delegatingNode.IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                colorUtils |= FlutterError(isEnabledMessageCompanion);
            }
            return colorUtils;
        }
        return IsEnabledMessage(node);
    }

    public static final boolean ColorUtils(int i) {
        return (i & NodeKind.IsEnabledMessageCompanion(128)) != 0;
    }

    public static final int IsEnabledMessageCompanion(Modifier.Element element) {
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1);
        if (element instanceof LayoutModifier) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(2);
        }
        if (element instanceof DrawModifier) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(4);
        }
        if (element instanceof SemanticsModifier) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(8);
        }
        if (element instanceof PointerInputModifier) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(16);
        }
        if ((element instanceof ModifierLocalConsumer) || (element instanceof ModifierLocalProvider)) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(32);
        }
        if (element instanceof FocusEventModifier) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(4096);
        }
        if (element instanceof FocusOrderModifier) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(2048);
        }
        if (element instanceof OnGloballyPositionedModifier) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(256);
        }
        if (element instanceof ParentDataModifier) {
            iIsEnabledMessageCompanion |= NodeKind.IsEnabledMessageCompanion(64);
        }
        return ((element instanceof OnPlacedModifier) || (element instanceof OnRemeasuredModifier)) ? iIsEnabledMessageCompanion | NodeKind.IsEnabledMessageCompanion(128) : iIsEnabledMessageCompanion;
    }
}
