package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeKind;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0019\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0002\b\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"T", "Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/FocusDirection;", "p0", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "Lkotlin/ExtensionFunctionType;", "p1", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BeyondBoundsLayoutKt {
    public static final <T> T IsEnabledMessage(FocusTargetNode focusTargetNode, int i, Function1<? super BeyondBoundsLayout.BeyondBoundsScope, ? extends T> function1) {
        Modifier.Node nodeColorUtilsCompanion;
        BeyondBoundsLayout beyondBoundsLayout;
        int iIsEnabledMessage;
        NodeChain iCustomTabsCallback_Parcel;
        FocusTargetNode focusTargetNode2 = focusTargetNode;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
        if (!focusTargetNode2.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Modifier.Node wakelockPlusApiCodec = focusTargetNode2.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode2);
        loop0: while (true) {
            if (layoutNodeIsEnabledMessage == null) {
                nodeColorUtilsCompanion = null;
                break;
            }
            if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                while (wakelockPlusApiCodec != null) {
                    if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        nodeColorUtilsCompanion = wakelockPlusApiCodec;
                        MutableVector mutableVector = null;
                        while (nodeColorUtilsCompanion != null) {
                            if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                int i2 = 0;
                                for (Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                                    if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nodeColorUtilsCompanion = isEnabledMessageCompanion;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeColorUtilsCompanion != null) {
                                                if (mutableVector != null) {
                                                    mutableVector.FlutterError(nodeColorUtilsCompanion);
                                                }
                                                nodeColorUtilsCompanion = null;
                                            }
                                            if (mutableVector != null) {
                                                mutableVector.FlutterError(isEnabledMessageCompanion);
                                            }
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                        }
                    }
                    wakelockPlusApiCodec = wakelockPlusApiCodec.getWakelockPlusApiCodec();
                }
            }
            layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
            while (layoutNodeIsEnabledMessage != null && layoutNodeIsEnabledMessage.CoroutineDebuggingKt) {
                layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
            }
            wakelockPlusApiCodec = (layoutNodeIsEnabledMessage == null || (iCustomTabsCallback_Parcel = layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel.getToggleMessage();
        }
        FocusTargetNode focusTargetNode3 = (FocusTargetNode) nodeColorUtilsCompanion;
        if ((focusTargetNode3 != null && Intrinsics.areEqual((BeyondBoundsLayout) focusTargetNode3.ColorUtilsCompanion(androidx.compose.ui.layout.BeyondBoundsLayoutKt.IsEnabledMessageCompanion()), (BeyondBoundsLayout) focusTargetNode.ColorUtilsCompanion(androidx.compose.ui.layout.BeyondBoundsLayoutKt.IsEnabledMessageCompanion()))) || (beyondBoundsLayout = (BeyondBoundsLayout) focusTargetNode.ColorUtilsCompanion(androidx.compose.ui.layout.BeyondBoundsLayoutKt.IsEnabledMessageCompanion())) == null) {
            return null;
        }
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.Messages_gKt())) {
            BeyondBoundsLayout.LayoutDirection.Companion companion2 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
            iIsEnabledMessage = BeyondBoundsLayout.LayoutDirection.Companion.ColorUtils();
        } else {
            FocusDirection.Companion companion3 = FocusDirection.INSTANCE;
            if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.IsEnabledMessageCompanion())) {
                BeyondBoundsLayout.LayoutDirection.Companion companion4 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
                iIsEnabledMessage = BeyondBoundsLayout.LayoutDirection.Companion.IsEnabledMessageCompanion();
            } else {
                FocusDirection.Companion companion5 = FocusDirection.INSTANCE;
                if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.FlutterError())) {
                    BeyondBoundsLayout.LayoutDirection.Companion companion6 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
                    iIsEnabledMessage = BeyondBoundsLayout.LayoutDirection.Companion.FlutterError();
                } else {
                    FocusDirection.Companion companion7 = FocusDirection.INSTANCE;
                    if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.WakelockPlusApiCompanion())) {
                        BeyondBoundsLayout.LayoutDirection.Companion companion8 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
                        iIsEnabledMessage = BeyondBoundsLayout.LayoutDirection.Companion.Messages_gKt();
                    } else {
                        FocusDirection.Companion companion9 = FocusDirection.INSTANCE;
                        if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.ColorUtilsCompanion())) {
                            BeyondBoundsLayout.LayoutDirection.Companion companion10 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
                            iIsEnabledMessage = BeyondBoundsLayout.LayoutDirection.Companion.ColorUtilsCompanion();
                        } else {
                            FocusDirection.Companion companion11 = FocusDirection.INSTANCE;
                            if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.WakelockPlusApi())) {
                                throw new IllegalStateException("Unsupported direction for beyond bounds layout".toString());
                            }
                            BeyondBoundsLayout.LayoutDirection.Companion companion12 = BeyondBoundsLayout.LayoutDirection.INSTANCE;
                            iIsEnabledMessage = BeyondBoundsLayout.LayoutDirection.Companion.IsEnabledMessage();
                        }
                    }
                }
            }
        }
        return (T) beyondBoundsLayout.IsEnabledMessageCompanion(iIsEnabledMessage, function1);
    }
}
