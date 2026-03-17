package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.Owner;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001e\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001e\u0010\f\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u001e\u0010\u0006\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u000b\u001a\u001e\u0010\u0004\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u000b\u001a\u0013\u0010\n\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a\u0013\u0010\f\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\u0007\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\r\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "", "p0", "p1", "FlutterError", "(Landroidx/compose/ui/focus/FocusTargetNode;ZZ)Z", "ColorUtilsCompanion", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "Landroidx/compose/ui/focus/FocusDirection;", "Landroidx/compose/ui/focus/CustomDestinationResult;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/focus/FocusTargetNode;I)Landroidx/compose/ui/focus/CustomDestinationResult;", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FocusTransactionsKt {
    public static final boolean IsEnabledMessage(FocusTargetNode focusTargetNode) {
        FocusTransactionManager focusTransactionManagerIsEnabledMessage = FocusTargetNodeKt.IsEnabledMessage(focusTargetNode);
        try {
            if (focusTransactionManagerIsEnabledMessage.ColorUtils) {
                FocusTransactionManager.IsEnabledMessageCompanion(focusTransactionManagerIsEnabledMessage);
            }
            focusTransactionManagerIsEnabledMessage.ColorUtils = true;
            FocusDirection.Companion companion = FocusDirection.INSTANCE;
            int i = WhenMappings.$EnumSwitchMapping$0[FlutterError(focusTargetNode, FocusDirection.Companion.IsEnabledMessage()).ordinal()];
            boolean zIsEnabledMessageCompanion = true;
            if (i == 1) {
                zIsEnabledMessageCompanion = IsEnabledMessageCompanion(focusTargetNode);
            } else if (i != 2) {
                if (i != 3 && i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                zIsEnabledMessageCompanion = false;
            }
            return zIsEnabledMessageCompanion;
        } finally {
            FocusTransactionManager.FlutterError(focusTransactionManagerIsEnabledMessage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean IsEnabledMessageCompanion(androidx.compose.ui.focus.FocusTargetNode r11) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusTransactionsKt.IsEnabledMessageCompanion(androidx.compose.ui.focus.FocusTargetNode):boolean");
    }

    public static final boolean FlutterError(FocusTargetNode focusTargetNode, boolean z, boolean z2) {
        int i = WhenMappings.$EnumSwitchMapping$1[focusTargetNode.WakelockPlusApiCompanion().ordinal()];
        if (i == 1) {
            focusTargetNode.ColorUtilsCompanion(FocusStateImpl.Inactive);
            if (z2) {
                FocusEventModifierNodeKt.IsEnabledMessage(focusTargetNode);
            }
        } else {
            if (i == 2) {
                if (!z) {
                    return z;
                }
                focusTargetNode.ColorUtilsCompanion(FocusStateImpl.Inactive);
                if (!z2) {
                    return z;
                }
                FocusEventModifierNodeKt.IsEnabledMessage(focusTargetNode);
                return z;
            }
            if (i == 3) {
                FocusTargetNode focusTargetNodeIsEnabledMessageCompanion = FocusTraversalKt.IsEnabledMessageCompanion(focusTargetNode);
                if (focusTargetNodeIsEnabledMessageCompanion != null && !FlutterError(focusTargetNodeIsEnabledMessageCompanion, z, z2)) {
                    return false;
                }
                focusTargetNode.ColorUtilsCompanion(FocusStateImpl.Inactive);
                if (z2) {
                    FocusEventModifierNodeKt.IsEnabledMessage(focusTargetNode);
                }
            } else if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return true;
    }

    private static final boolean ColorUtilsCompanion(final FocusTargetNode focusTargetNode) {
        ObserverModifierNodeKt.ColorUtils(focusTargetNode, new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusTransactionsKt$grantFocus$1
            public final void FlutterError() {
                focusTargetNode.IsEnabledMessageCompanion();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                FlutterError();
                return Unit.INSTANCE;
            }

            {
                super(0);
            }
        });
        int i = WhenMappings.$EnumSwitchMapping$1[focusTargetNode.WakelockPlusApiCompanion().ordinal()];
        if (i != 3 && i != 4) {
            return true;
        }
        focusTargetNode.ColorUtilsCompanion(FocusStateImpl.Active);
        return true;
    }

    private static final boolean ColorUtilsCompanion(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        Modifier.Node node;
        Modifier.Node nodeColorUtilsCompanion;
        NodeChain iCustomTabsCallback_Parcel;
        NodeChain iCustomTabsCallback_Parcel2;
        FocusTargetNode focusTargetNode3 = focusTargetNode2;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
        if (!focusTargetNode3.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Modifier.Node wakelockPlusApiCodec = focusTargetNode3.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode3);
        loop0: while (true) {
            node = null;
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
                                int i = 0;
                                for (Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                                    if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i++;
                                        if (i == 1) {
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
                                if (i != 1) {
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
            wakelockPlusApiCodec = (layoutNodeIsEnabledMessage == null || (iCustomTabsCallback_Parcel2 = layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel2.getToggleMessage();
        }
        if (!Intrinsics.areEqual(nodeColorUtilsCompanion, focusTargetNode)) {
            throw new IllegalStateException("Non child node cannot request focus.".toString());
        }
        int i2 = WhenMappings.$EnumSwitchMapping$1[focusTargetNode.WakelockPlusApiCompanion().ordinal()];
        if (i2 == 1) {
            ColorUtilsCompanion(focusTargetNode2);
            focusTargetNode.ColorUtilsCompanion(FocusStateImpl.ActiveParent);
        } else {
            if (i2 == 2) {
                return false;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    FocusTargetNode focusTargetNode4 = focusTargetNode;
                    int iIsEnabledMessageCompanion2 = NodeKind.IsEnabledMessageCompanion(1024);
                    if (!focusTargetNode4.getWakelockPlusApiCompanion().getToggleMessage()) {
                        throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                    }
                    Modifier.Node wakelockPlusApiCodec2 = focusTargetNode4.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
                    LayoutNode layoutNodeIsEnabledMessage2 = DelegatableNodeKt.IsEnabledMessage(focusTargetNode4);
                    loop4: while (true) {
                        if (layoutNodeIsEnabledMessage2 == null) {
                            break;
                        }
                        if ((layoutNodeIsEnabledMessage2.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion2) != 0) {
                            while (wakelockPlusApiCodec2 != null) {
                                if ((wakelockPlusApiCodec2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                                    Modifier.Node nodeColorUtilsCompanion2 = wakelockPlusApiCodec2;
                                    MutableVector mutableVector2 = null;
                                    while (nodeColorUtilsCompanion2 != null) {
                                        if (nodeColorUtilsCompanion2 instanceof FocusTargetNode) {
                                            node = nodeColorUtilsCompanion2;
                                            break loop4;
                                        }
                                        if ((nodeColorUtilsCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0 && (nodeColorUtilsCompanion2 instanceof DelegatingNode)) {
                                            int i3 = 0;
                                            for (Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion2).IsEnabledMessage; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                                                if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                                                    i3++;
                                                    if (i3 == 1) {
                                                        nodeColorUtilsCompanion2 = isEnabledMessageCompanion2;
                                                    } else {
                                                        if (mutableVector2 == null) {
                                                            mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                                        }
                                                        if (nodeColorUtilsCompanion2 != null) {
                                                            if (mutableVector2 != null) {
                                                                mutableVector2.FlutterError(nodeColorUtilsCompanion2);
                                                            }
                                                            nodeColorUtilsCompanion2 = null;
                                                        }
                                                        if (mutableVector2 != null) {
                                                            mutableVector2.FlutterError(isEnabledMessageCompanion2);
                                                        }
                                                    }
                                                }
                                            }
                                            if (i3 != 1) {
                                            }
                                        }
                                        nodeColorUtilsCompanion2 = DelegatableNodeKt.ColorUtilsCompanion(mutableVector2);
                                    }
                                }
                                wakelockPlusApiCodec2 = wakelockPlusApiCodec2.getWakelockPlusApiCodec();
                            }
                        }
                        layoutNodeIsEnabledMessage2 = layoutNodeIsEnabledMessage2.ToggleMessageCompanion;
                        while (layoutNodeIsEnabledMessage2 != null && layoutNodeIsEnabledMessage2.CoroutineDebuggingKt) {
                            layoutNodeIsEnabledMessage2 = layoutNodeIsEnabledMessage2.ToggleMessageCompanion;
                        }
                        wakelockPlusApiCodec2 = (layoutNodeIsEnabledMessage2 == null || (iCustomTabsCallback_Parcel = layoutNodeIsEnabledMessage2.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel.getToggleMessage();
                    }
                    FocusTargetNode focusTargetNode5 = (FocusTargetNode) node;
                    if (focusTargetNode5 == null && FlutterError(focusTargetNode)) {
                        focusTargetNode.ColorUtilsCompanion(FocusStateImpl.Active);
                        return ColorUtilsCompanion(focusTargetNode, focusTargetNode2);
                    }
                    if (focusTargetNode5 == null || !ColorUtilsCompanion(focusTargetNode5, focusTargetNode)) {
                        return false;
                    }
                    boolean zColorUtilsCompanion = ColorUtilsCompanion(focusTargetNode, focusTargetNode2);
                    if (focusTargetNode.WakelockPlusApiCompanion() != FocusStateImpl.ActiveParent) {
                        throw new IllegalStateException("Deactivated node is focused".toString());
                    }
                    if (!zColorUtilsCompanion) {
                        return zColorUtilsCompanion;
                    }
                    FocusEventModifierNodeKt.IsEnabledMessage(focusTargetNode5);
                    return zColorUtilsCompanion;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (FocusTraversalKt.IsEnabledMessageCompanion(focusTargetNode) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            FocusTargetNode focusTargetNodeIsEnabledMessageCompanion = FocusTraversalKt.IsEnabledMessageCompanion(focusTargetNode);
            if (focusTargetNodeIsEnabledMessageCompanion != null && !FlutterError(focusTargetNodeIsEnabledMessageCompanion, false, true)) {
                return false;
            }
            ColorUtilsCompanion(focusTargetNode2);
        }
        return true;
    }

    private static final boolean FlutterError(FocusTargetNode focusTargetNode) {
        LayoutNode iEngagementSignalsCallback;
        Owner owner;
        NodeCoordinator isEnabledMessage = focusTargetNode.getIsEnabledMessage();
        if (isEnabledMessage == null || (iEngagementSignalsCallback = isEnabledMessage.getIEngagementSignalsCallback()) == null || (owner = iEngagementSignalsCallback.IEngagementSignalsCallback) == null) {
            throw new IllegalStateException("Owner not initialized.".toString());
        }
        return owner.requestFocus();
    }

    public static final CustomDestinationResult FlutterError(FocusTargetNode focusTargetNode, int i) {
        Modifier.Node nodeColorUtilsCompanion;
        NodeChain iCustomTabsCallback_Parcel;
        int i2 = WhenMappings.$EnumSwitchMapping$1[focusTargetNode.WakelockPlusApiCompanion().ordinal()];
        if (i2 == 1 || i2 == 2) {
            return CustomDestinationResult.None;
        }
        if (i2 == 3) {
            FocusTargetNode focusTargetNodeIsEnabledMessageCompanion = FocusTraversalKt.IsEnabledMessageCompanion(focusTargetNode);
            if (focusTargetNodeIsEnabledMessageCompanion != null) {
                return IsEnabledMessageCompanion(focusTargetNodeIsEnabledMessageCompanion, i);
            }
            throw new IllegalArgumentException("ActiveParent with no focused child".toString());
        }
        if (i2 == 4) {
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
                                    int i3 = 0;
                                    for (Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                                        if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                            i3++;
                                            if (i3 == 1) {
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
                                    if (i3 != 1) {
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
            if (focusTargetNode3 == null) {
                return CustomDestinationResult.None;
            }
            int i4 = WhenMappings.$EnumSwitchMapping$1[focusTargetNode3.WakelockPlusApiCompanion().ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    return CustomDestinationResult.Cancelled;
                }
                if (i4 == 3) {
                    return FlutterError(focusTargetNode3, i);
                }
                if (i4 == 4) {
                    CustomDestinationResult customDestinationResultFlutterError = FlutterError(focusTargetNode3, i);
                    CustomDestinationResult customDestinationResult = customDestinationResultFlutterError != CustomDestinationResult.None ? customDestinationResultFlutterError : null;
                    if (customDestinationResult != null) {
                        return customDestinationResult;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return IsEnabledMessage(focusTargetNode3, i);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final CustomDestinationResult IsEnabledMessageCompanion(FocusTargetNode focusTargetNode, int i) {
        int i2 = WhenMappings.$EnumSwitchMapping$1[focusTargetNode.WakelockPlusApiCompanion().ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return CustomDestinationResult.Cancelled;
            }
            if (i2 == 3) {
                FocusTargetNode focusTargetNodeIsEnabledMessageCompanion = FocusTraversalKt.IsEnabledMessageCompanion(focusTargetNode);
                if (focusTargetNodeIsEnabledMessageCompanion != null) {
                    CustomDestinationResult customDestinationResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(focusTargetNodeIsEnabledMessageCompanion, i);
                    if (customDestinationResultIsEnabledMessageCompanion == CustomDestinationResult.None) {
                        customDestinationResultIsEnabledMessageCompanion = null;
                    }
                    return customDestinationResultIsEnabledMessageCompanion == null ? ColorUtilsCompanion(focusTargetNode, i) : customDestinationResultIsEnabledMessageCompanion;
                }
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return CustomDestinationResult.None;
    }

    private static final CustomDestinationResult IsEnabledMessage(FocusTargetNode focusTargetNode, int i) {
        if (!focusTargetNode.FlutterError) {
            focusTargetNode.FlutterError = true;
            try {
                FocusRequester focusRequesterInvoke = focusTargetNode.IsEnabledMessageCompanion().FlutterError().invoke(FocusDirection.IsEnabledMessageCompanion(i));
                FocusRequester.Companion companion = FocusRequester.INSTANCE;
                if (focusRequesterInvoke != FocusRequester.Companion.IsEnabledMessage()) {
                    FocusRequester.Companion companion2 = FocusRequester.INSTANCE;
                    if (focusRequesterInvoke == FocusRequester.Companion.ColorUtils()) {
                        return CustomDestinationResult.Cancelled;
                    }
                    return focusRequesterInvoke.IsEnabledMessage() ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                }
            } finally {
                focusTargetNode.FlutterError = false;
            }
        }
        return CustomDestinationResult.None;
    }

    private static final CustomDestinationResult ColorUtilsCompanion(FocusTargetNode focusTargetNode, int i) {
        if (!focusTargetNode.ColorUtilsCompanion) {
            focusTargetNode.ColorUtilsCompanion = true;
            try {
                FocusRequester focusRequesterInvoke = focusTargetNode.IsEnabledMessageCompanion().ColorUtils().invoke(FocusDirection.IsEnabledMessageCompanion(i));
                FocusRequester.Companion companion = FocusRequester.INSTANCE;
                if (focusRequesterInvoke != FocusRequester.Companion.IsEnabledMessage()) {
                    FocusRequester.Companion companion2 = FocusRequester.INSTANCE;
                    if (focusRequesterInvoke == FocusRequester.Companion.ColorUtils()) {
                        return CustomDestinationResult.Cancelled;
                    }
                    return focusRequesterInvoke.IsEnabledMessage() ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                }
            } finally {
                focusTargetNode.ColorUtilsCompanion = false;
            }
        }
        return CustomDestinationResult.None;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CustomDestinationResult.values().length];
            try {
                iArr[CustomDestinationResult.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CustomDestinationResult.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CustomDestinationResult.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CustomDestinationResult.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FocusStateImpl.values().length];
            try {
                iArr2[FocusStateImpl.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FocusStateImpl.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[FocusStateImpl.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }
}
