package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeKind;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/focus/FocusState;", "ColorUtils", "(Landroidx/compose/ui/focus/FocusEventModifierNode;)Landroidx/compose/ui/focus/FocusState;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/focus/FocusEventModifierNode;)V", "Landroidx/compose/ui/focus/FocusTargetNode;", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusTargetNode;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FocusEventModifierNodeKt {
    public static final void ColorUtilsCompanion(FocusEventModifierNode focusEventModifierNode) {
        DelegatableNodeKt.FlutterError(focusEventModifierNode).get_CREATION().IsEnabledMessageCompanion(focusEventModifierNode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x00a7, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.focus.FocusState ColorUtils(androidx.compose.ui.focus.FocusEventModifierNode r12) {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusEventModifierNodeKt.ColorUtils(androidx.compose.ui.focus.FocusEventModifierNode):androidx.compose.ui.focus.FocusState");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14 */
    public static final void IsEnabledMessage(FocusTargetNode focusTargetNode) {
        NodeChain iCustomTabsCallback_Parcel;
        FocusTargetNode focusTargetNode2 = focusTargetNode;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(4096);
        int iIsEnabledMessageCompanion2 = NodeKind.IsEnabledMessageCompanion(1024);
        Modifier.Node wakelockPlusApiCompanion = focusTargetNode2.getWakelockPlusApiCompanion();
        int i = iIsEnabledMessageCompanion | iIsEnabledMessageCompanion2;
        if (!focusTargetNode2.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Modifier.Node wakelockPlusApiCompanion2 = focusTargetNode2.getWakelockPlusApiCompanion();
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode2);
        while (layoutNodeIsEnabledMessage != null) {
            if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & i) != 0) {
                while (wakelockPlusApiCompanion2 != null) {
                    if ((wakelockPlusApiCompanion2.getToggleMessageCompanion() & i) != 0) {
                        if (wakelockPlusApiCompanion2 != wakelockPlusApiCompanion && (wakelockPlusApiCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                            return;
                        }
                        if ((wakelockPlusApiCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                            Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCompanion2;
                            MutableVector mutableVector = null;
                            while (nodeColorUtilsCompanion != 0) {
                                if (!(nodeColorUtilsCompanion instanceof FocusEventModifierNode)) {
                                    if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                        Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                                        int i2 = 0;
                                        nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                        while (isEnabledMessageCompanion != null) {
                                            if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    nodeColorUtilsCompanion = isEnabledMessageCompanion;
                                                } else {
                                                    if (mutableVector == null) {
                                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                                    }
                                                    if (nodeColorUtilsCompanion != 0) {
                                                        if (mutableVector != null) {
                                                            mutableVector.FlutterError(nodeColorUtilsCompanion);
                                                        }
                                                        nodeColorUtilsCompanion = 0;
                                                    }
                                                    if (mutableVector != null) {
                                                        mutableVector.FlutterError(isEnabledMessageCompanion);
                                                    }
                                                }
                                            }
                                            isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                                            nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                        }
                                        if (i2 != 1) {
                                        }
                                    }
                                } else {
                                    FocusEventModifierNode focusEventModifierNode = (FocusEventModifierNode) nodeColorUtilsCompanion;
                                    focusEventModifierNode.IsEnabledMessage(ColorUtils(focusEventModifierNode));
                                }
                                nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                            }
                        }
                    }
                    wakelockPlusApiCompanion2 = wakelockPlusApiCompanion2.getWakelockPlusApiCodec();
                }
            }
            layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
            while (layoutNodeIsEnabledMessage != null && layoutNodeIsEnabledMessage.CoroutineDebuggingKt) {
                layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
            }
            wakelockPlusApiCompanion2 = (layoutNodeIsEnabledMessage == null || (iCustomTabsCallback_Parcel = layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel.getToggleMessage();
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[FocusStateImpl.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FocusStateImpl.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FocusStateImpl.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
