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
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a'\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0006\u001a\u00020\u0002*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a:\u0010\n\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\u0002*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r\u001a2\u0010\n\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000e\u001a'\u0010\n\u001a\u00020\u0002*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u0005\u001a'\u0010\u000f\u001a\u00020\u0002*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0005\u001a:\u0010\f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Lkotlin/Function1;", "", "p0", "FlutterError", "(Landroidx/compose/ui/focus/FocusTargetNode;Lkotlin/jvm/functions/Function1;)Z", "ColorUtilsCompanion", "Landroidx/compose/ui/focus/FocusDirection;", "p1", "p2", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "ColorUtils", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OneDimensionalFocusSearchKt {
    public static final boolean IsEnabledMessageCompanion(FocusTargetNode focusTargetNode, int i, Function1<? super FocusTargetNode, Boolean> function1) {
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.ColorUtilsCompanion())) {
            return ColorUtilsCompanion(focusTargetNode, function1);
        }
        FocusDirection.Companion companion2 = FocusDirection.INSTANCE;
        if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.WakelockPlusApi())) {
            return FlutterError(focusTargetNode, function1);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
    }

    private static final boolean ColorUtilsCompanion(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        int i = WhenMappings.$EnumSwitchMapping$0[focusTargetNode.WakelockPlusApiCompanion().ordinal()];
        if (i == 1) {
            FocusTargetNode focusTargetNodeIsEnabledMessageCompanion = FocusTraversalKt.IsEnabledMessageCompanion(focusTargetNode);
            if (focusTargetNodeIsEnabledMessageCompanion == null) {
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            if (ColorUtilsCompanion(focusTargetNodeIsEnabledMessageCompanion, function1)) {
                return true;
            }
            FocusDirection.Companion companion = FocusDirection.INSTANCE;
            return IsEnabledMessageCompanion(focusTargetNode, focusTargetNodeIsEnabledMessageCompanion, FocusDirection.Companion.ColorUtilsCompanion(), function1);
        }
        if (i == 2 || i == 3) {
            return IsEnabledMessage(focusTargetNode, function1);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (focusTargetNode.IsEnabledMessageCompanion().getIsEnabledMessageCompanion()) {
            return function1.invoke(focusTargetNode).booleanValue();
        }
        return IsEnabledMessage(focusTargetNode, function1);
    }

    private static final boolean FlutterError(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        int i = WhenMappings.$EnumSwitchMapping$0[focusTargetNode.WakelockPlusApiCompanion().ordinal()];
        if (i == 1) {
            FocusTargetNode focusTargetNodeIsEnabledMessageCompanion = FocusTraversalKt.IsEnabledMessageCompanion(focusTargetNode);
            if (focusTargetNodeIsEnabledMessageCompanion == null) {
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[focusTargetNodeIsEnabledMessageCompanion.WakelockPlusApiCompanion().ordinal()];
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    FocusDirection.Companion companion = FocusDirection.INSTANCE;
                    return IsEnabledMessageCompanion(focusTargetNode, focusTargetNodeIsEnabledMessageCompanion, FocusDirection.Companion.WakelockPlusApi(), function1);
                }
                if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            if (!FlutterError(focusTargetNodeIsEnabledMessageCompanion, function1)) {
                FocusDirection.Companion companion2 = FocusDirection.INSTANCE;
                if (!IsEnabledMessageCompanion(focusTargetNode, focusTargetNodeIsEnabledMessageCompanion, FocusDirection.Companion.WakelockPlusApi(), function1) && (!focusTargetNodeIsEnabledMessageCompanion.IsEnabledMessageCompanion().getIsEnabledMessageCompanion() || !function1.invoke(focusTargetNodeIsEnabledMessageCompanion).booleanValue())) {
                    return false;
                }
            }
        } else {
            if (i == 2 || i == 3) {
                return IsEnabledMessageCompanion(focusTargetNode, function1);
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (!IsEnabledMessageCompanion(focusTargetNode, function1) && (!focusTargetNode.IsEnabledMessageCompanion().getIsEnabledMessageCompanion() || !function1.invoke(focusTargetNode).booleanValue())) {
                return false;
            }
        }
        return true;
    }

    private static final boolean IsEnabledMessageCompanion(final FocusTargetNode focusTargetNode, final FocusTargetNode focusTargetNode2, final int i, final Function1<? super FocusTargetNode, Boolean> function1) {
        if (ColorUtils(focusTargetNode, focusTargetNode2, i, function1)) {
            return true;
        }
        Boolean bool = (Boolean) BeyondBoundsLayoutKt.IsEnabledMessage(focusTargetNode, i, new Function1<BeyondBoundsLayout.BeyondBoundsScope, Boolean>() { // from class: androidx.compose.ui.focus.OneDimensionalFocusSearchKt$generateAndSearchChildren$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(BeyondBoundsLayout.BeyondBoundsScope beyondBoundsScope) {
                Boolean boolValueOf = Boolean.valueOf(OneDimensionalFocusSearchKt.ColorUtils(focusTargetNode, focusTargetNode2, i, function1));
                if (boolValueOf.booleanValue() || !beyondBoundsScope.getColorUtils()) {
                    return boolValueOf;
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ColorUtils(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, Function1<? super FocusTargetNode, Boolean> function1) {
        if (focusTargetNode.WakelockPlusApiCompanion() != FocusStateImpl.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
        }
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16]);
        FocusTargetNode focusTargetNode3 = focusTargetNode;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
        if (!focusTargetNode3.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node isEnabledMessageCompanion = focusTargetNode3.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector2, focusTargetNode3.getWakelockPlusApiCompanion());
        } else {
            mutableVector2.FlutterError(isEnabledMessageCompanion);
        }
        while (mutableVector2.ColorUtils != 0) {
            Modifier.Node nodeColorUtilsCompanion = (Modifier.Node) mutableVector2.IsEnabledMessage(mutableVector2.ColorUtils - 1);
            if ((nodeColorUtilsCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
                DelegatableNodeKt.ColorUtilsCompanion(mutableVector2, nodeColorUtilsCompanion);
            } else {
                while (true) {
                    if (nodeColorUtilsCompanion == null) {
                        break;
                    }
                    if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        MutableVector mutableVector3 = null;
                        while (nodeColorUtilsCompanion != null) {
                            if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                                mutableVector.FlutterError((FocusTargetNode) nodeColorUtilsCompanion);
                            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                int i2 = 0;
                                for (Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeColorUtilsCompanion != null) {
                                                if (mutableVector3 != null) {
                                                    mutableVector3.FlutterError(nodeColorUtilsCompanion);
                                                }
                                                nodeColorUtilsCompanion = null;
                                            }
                                            if (mutableVector3 != null) {
                                                mutableVector3.FlutterError(isEnabledMessageCompanion2);
                                            }
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector3);
                        }
                    } else {
                        nodeColorUtilsCompanion = nodeColorUtilsCompanion.getIsEnabledMessageCompanion();
                    }
                }
            }
        }
        ArraysKt.sortWith(mutableVector.IsEnabledMessage, FocusableChildrenComparator.INSTANCE, 0, mutableVector.ColorUtils);
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.ColorUtilsCompanion())) {
            FocusDirection.Companion companion2 = FocusDirection.INSTANCE;
            if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.WakelockPlusApi())) {
                throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
            }
            IntRange intRange = new IntRange(0, mutableVector.ColorUtils - 1);
            int first = intRange.getFirst();
            int last = intRange.getLast();
            if (first <= last) {
                boolean z = false;
                while (true) {
                    if (z) {
                        FocusTargetNode focusTargetNode4 = (FocusTargetNode) mutableVector.IsEnabledMessage[last];
                        if (FocusTraversalKt.FlutterError(focusTargetNode4) && FlutterError(focusTargetNode4, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(mutableVector.IsEnabledMessage[last], focusTargetNode2)) {
                        z = true;
                    }
                    if (last == first) {
                        break;
                    }
                    last--;
                }
            }
        } else {
            IntRange intRange2 = new IntRange(0, mutableVector.ColorUtils - 1);
            int first2 = intRange2.getFirst();
            int last2 = intRange2.getLast();
            if (first2 <= last2) {
                boolean z2 = false;
                while (true) {
                    if (z2) {
                        FocusTargetNode focusTargetNode5 = (FocusTargetNode) mutableVector.IsEnabledMessage[first2];
                        if (FocusTraversalKt.FlutterError(focusTargetNode5) && ColorUtilsCompanion(focusTargetNode5, function1)) {
                            return true;
                        }
                    }
                    if (Intrinsics.areEqual(mutableVector.IsEnabledMessage[first2], focusTargetNode2)) {
                        z2 = true;
                    }
                    if (first2 == last2) {
                        break;
                    }
                    first2++;
                }
            }
        }
        FocusDirection.Companion companion3 = FocusDirection.INSTANCE;
        if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.ColorUtilsCompanion()) || !focusTargetNode.IsEnabledMessageCompanion().getIsEnabledMessageCompanion() || ColorUtils(focusTargetNode)) {
            return false;
        }
        return function1.invoke(focusTargetNode).booleanValue();
    }

    private static final boolean ColorUtils(FocusTargetNode focusTargetNode) {
        Modifier.Node node;
        NodeChain iCustomTabsCallback_Parcel;
        FocusTargetNode focusTargetNode2 = focusTargetNode;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
        if (!focusTargetNode2.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Modifier.Node wakelockPlusApiCodec = focusTargetNode2.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode2);
        loop0: while (true) {
            node = null;
            if (layoutNodeIsEnabledMessage == null) {
                break;
            }
            if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                while (wakelockPlusApiCodec != null) {
                    if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCodec;
                        MutableVector mutableVector = null;
                        while (nodeColorUtilsCompanion != null) {
                            if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                                node = nodeColorUtilsCompanion;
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
            wakelockPlusApiCodec = (layoutNodeIsEnabledMessage == null || (iCustomTabsCallback_Parcel = layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel.getToggleMessage();
        }
        return node == null;
    }

    private static final boolean IsEnabledMessage(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16]);
        FocusTargetNode focusTargetNode2 = focusTargetNode;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
        if (!focusTargetNode2.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node isEnabledMessageCompanion = focusTargetNode2.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector2, focusTargetNode2.getWakelockPlusApiCompanion());
        } else {
            mutableVector2.FlutterError(isEnabledMessageCompanion);
        }
        while (mutableVector2.ColorUtils != 0) {
            Modifier.Node nodeColorUtilsCompanion = (Modifier.Node) mutableVector2.IsEnabledMessage(mutableVector2.ColorUtils - 1);
            if ((nodeColorUtilsCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
                DelegatableNodeKt.ColorUtilsCompanion(mutableVector2, nodeColorUtilsCompanion);
            } else {
                while (true) {
                    if (nodeColorUtilsCompanion == null) {
                        break;
                    }
                    if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        MutableVector mutableVector3 = null;
                        while (nodeColorUtilsCompanion != null) {
                            if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                                mutableVector.FlutterError((FocusTargetNode) nodeColorUtilsCompanion);
                            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeColorUtilsCompanion != null) {
                                                if (mutableVector3 != null) {
                                                    mutableVector3.FlutterError(nodeColorUtilsCompanion);
                                                }
                                                nodeColorUtilsCompanion = null;
                                            }
                                            if (mutableVector3 != null) {
                                                mutableVector3.FlutterError(isEnabledMessageCompanion2);
                                            }
                                        }
                                    }
                                }
                                if (i != 1) {
                                }
                            }
                            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector3);
                        }
                    } else {
                        nodeColorUtilsCompanion = nodeColorUtilsCompanion.getIsEnabledMessageCompanion();
                    }
                }
            }
        }
        ArraysKt.sortWith(mutableVector.IsEnabledMessage, FocusableChildrenComparator.INSTANCE, 0, mutableVector.ColorUtils);
        int i2 = mutableVector.ColorUtils;
        if (i2 <= 0) {
            return false;
        }
        Object[] objArr = mutableVector.IsEnabledMessage;
        int i3 = 0;
        do {
            FocusTargetNode focusTargetNode3 = (FocusTargetNode) objArr[i3];
            if (FocusTraversalKt.FlutterError(focusTargetNode3) && ColorUtilsCompanion(focusTargetNode3, function1)) {
                return true;
            }
            i3++;
        } while (i3 < i2);
        return false;
    }

    private static final boolean IsEnabledMessageCompanion(FocusTargetNode focusTargetNode, Function1<? super FocusTargetNode, Boolean> function1) {
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16]);
        FocusTargetNode focusTargetNode2 = focusTargetNode;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
        if (!focusTargetNode2.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16]);
        Modifier.Node isEnabledMessageCompanion = focusTargetNode2.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector2, focusTargetNode2.getWakelockPlusApiCompanion());
        } else {
            mutableVector2.FlutterError(isEnabledMessageCompanion);
        }
        while (mutableVector2.ColorUtils != 0) {
            Modifier.Node nodeColorUtilsCompanion = (Modifier.Node) mutableVector2.IsEnabledMessage(mutableVector2.ColorUtils - 1);
            if ((nodeColorUtilsCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
                DelegatableNodeKt.ColorUtilsCompanion(mutableVector2, nodeColorUtilsCompanion);
            } else {
                while (true) {
                    if (nodeColorUtilsCompanion == null) {
                        break;
                    }
                    if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        MutableVector mutableVector3 = null;
                        while (nodeColorUtilsCompanion != null) {
                            if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                                mutableVector.FlutterError((FocusTargetNode) nodeColorUtilsCompanion);
                            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeColorUtilsCompanion != null) {
                                                if (mutableVector3 != null) {
                                                    mutableVector3.FlutterError(nodeColorUtilsCompanion);
                                                }
                                                nodeColorUtilsCompanion = null;
                                            }
                                            if (mutableVector3 != null) {
                                                mutableVector3.FlutterError(isEnabledMessageCompanion2);
                                            }
                                        }
                                    }
                                }
                                if (i != 1) {
                                }
                            }
                            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector3);
                        }
                    } else {
                        nodeColorUtilsCompanion = nodeColorUtilsCompanion.getIsEnabledMessageCompanion();
                    }
                }
            }
        }
        ArraysKt.sortWith(mutableVector.IsEnabledMessage, FocusableChildrenComparator.INSTANCE, 0, mutableVector.ColorUtils);
        int i2 = mutableVector.ColorUtils;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = mutableVector.IsEnabledMessage;
            do {
                FocusTargetNode focusTargetNode3 = (FocusTargetNode) objArr[i3];
                if (FocusTraversalKt.FlutterError(focusTargetNode3) && FlutterError(focusTargetNode3, function1)) {
                    return true;
                }
                i3--;
            } while (i3 >= 0);
        }
        return false;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[FocusStateImpl.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FocusStateImpl.Active.ordinal()] = 2;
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
