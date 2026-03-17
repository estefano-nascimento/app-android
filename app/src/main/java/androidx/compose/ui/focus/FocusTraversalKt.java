package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a&\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a:\u0010\u0006\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0010\"\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u0000*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t\"\u0018\u0010\u000b\u001a\u00020\u000e*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/FocusDirection;", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/focus/FocusRequester;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/focus/FocusTargetNode;ILandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/focus/FocusRequester;", "ColorUtils", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/geometry/Rect;", "Lkotlin/Function1;", "", "p2", "(Landroidx/compose/ui/focus/FocusTargetNode;ILandroidx/compose/ui/unit/LayoutDirection;Lkotlin/jvm/functions/Function1;)Z", "FlutterError", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FocusTraversalKt {
    public static final FocusRequester IsEnabledMessageCompanion(FocusTargetNode focusTargetNode, int i, LayoutDirection layoutDirection) {
        FocusRequester colorUtilsCompanion;
        FocusRequester focusRequester;
        FocusRequester wakelockPlusApi;
        FocusProperties focusPropertiesIsEnabledMessageCompanion = focusTargetNode.IsEnabledMessageCompanion();
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.ColorUtilsCompanion())) {
            return focusPropertiesIsEnabledMessageCompanion.getToggleMessageCompanion();
        }
        FocusDirection.Companion companion2 = FocusDirection.INSTANCE;
        if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.WakelockPlusApi())) {
            return focusPropertiesIsEnabledMessageCompanion.getWakelockPlusApiCompanion();
        }
        FocusDirection.Companion companion3 = FocusDirection.INSTANCE;
        if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.Messages_gKt())) {
            return focusPropertiesIsEnabledMessageCompanion.getWakelockPlusApiCodec();
        }
        FocusDirection.Companion companion4 = FocusDirection.INSTANCE;
        if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.IsEnabledMessageCompanion())) {
            return focusPropertiesIsEnabledMessageCompanion.getIsEnabledMessage();
        }
        FocusDirection.Companion companion5 = FocusDirection.INSTANCE;
        if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.FlutterError())) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
            if (i2 == 1) {
                wakelockPlusApi = focusPropertiesIsEnabledMessageCompanion.getWakelockPlusApi();
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                wakelockPlusApi = focusPropertiesIsEnabledMessageCompanion.getColorUtilsCompanion();
            }
            FocusRequester.Companion companion6 = FocusRequester.INSTANCE;
            focusRequester = wakelockPlusApi != FocusRequester.Companion.IsEnabledMessage() ? wakelockPlusApi : null;
            if (focusRequester == null) {
                return focusPropertiesIsEnabledMessageCompanion.getToggleMessage();
            }
        } else {
            FocusDirection.Companion companion7 = FocusDirection.INSTANCE;
            if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.WakelockPlusApiCompanion())) {
                int i3 = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
                if (i3 == 1) {
                    colorUtilsCompanion = focusPropertiesIsEnabledMessageCompanion.getColorUtilsCompanion();
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    colorUtilsCompanion = focusPropertiesIsEnabledMessageCompanion.getWakelockPlusApi();
                }
                FocusRequester.Companion companion8 = FocusRequester.INSTANCE;
                focusRequester = colorUtilsCompanion != FocusRequester.Companion.IsEnabledMessage() ? colorUtilsCompanion : null;
                if (focusRequester == null) {
                    return focusPropertiesIsEnabledMessageCompanion.getMessages_gKt();
                }
            } else {
                FocusDirection.Companion companion9 = FocusDirection.INSTANCE;
                if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.IsEnabledMessage())) {
                    return focusPropertiesIsEnabledMessageCompanion.FlutterError().invoke(FocusDirection.IsEnabledMessageCompanion(i));
                }
                FocusDirection.Companion companion10 = FocusDirection.INSTANCE;
                if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.ColorUtils())) {
                    return focusPropertiesIsEnabledMessageCompanion.ColorUtils().invoke(FocusDirection.IsEnabledMessageCompanion(i));
                }
                throw new IllegalStateException("invalid FocusDirection".toString());
            }
        }
        return focusRequester;
    }

    public static final boolean IsEnabledMessageCompanion(FocusTargetNode focusTargetNode, int i, LayoutDirection layoutDirection, Function1<? super FocusTargetNode, Boolean> function1) {
        NodeChain iCustomTabsCallback_Parcel;
        int iWakelockPlusApiCompanion;
        Boolean boolColorUtilsCompanion;
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.ColorUtilsCompanion())) {
            FocusDirection.Companion companion2 = FocusDirection.INSTANCE;
            if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.WakelockPlusApi())) {
                FocusDirection.Companion companion3 = FocusDirection.INSTANCE;
                if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.FlutterError())) {
                    FocusDirection.Companion companion4 = FocusDirection.INSTANCE;
                    if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.WakelockPlusApiCompanion())) {
                        FocusDirection.Companion companion5 = FocusDirection.INSTANCE;
                        if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.Messages_gKt())) {
                            FocusDirection.Companion companion6 = FocusDirection.INSTANCE;
                            if (!FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.IsEnabledMessageCompanion())) {
                                FocusDirection.Companion companion7 = FocusDirection.INSTANCE;
                                if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.IsEnabledMessage())) {
                                    int i2 = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
                                    if (i2 == 1) {
                                        FocusDirection.Companion companion8 = FocusDirection.INSTANCE;
                                        iWakelockPlusApiCompanion = FocusDirection.Companion.WakelockPlusApiCompanion();
                                    } else {
                                        if (i2 != 2) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        FocusDirection.Companion companion9 = FocusDirection.INSTANCE;
                                        iWakelockPlusApiCompanion = FocusDirection.Companion.FlutterError();
                                    }
                                    FocusTargetNode focusTargetNodeColorUtils = ColorUtils(focusTargetNode);
                                    if (focusTargetNodeColorUtils == null || (boolColorUtilsCompanion = TwoDimensionalFocusSearchKt.ColorUtilsCompanion(focusTargetNodeColorUtils, iWakelockPlusApiCompanion, function1)) == null) {
                                        return false;
                                    }
                                    return boolColorUtilsCompanion.booleanValue();
                                }
                                FocusDirection.Companion companion10 = FocusDirection.INSTANCE;
                                if (FocusDirection.ColorUtilsCompanion(i, FocusDirection.Companion.ColorUtils())) {
                                    FocusTargetNode focusTargetNodeColorUtils2 = ColorUtils(focusTargetNode);
                                    FocusTargetNode focusTargetNode2 = null;
                                    if (focusTargetNodeColorUtils2 != null) {
                                        FocusTargetNode focusTargetNode3 = focusTargetNodeColorUtils2;
                                        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
                                        if (!focusTargetNode3.getWakelockPlusApiCompanion().getToggleMessage()) {
                                            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                                        }
                                        Modifier.Node wakelockPlusApiCodec = focusTargetNode3.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
                                        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode3);
                                        loop0: while (true) {
                                            if (layoutNodeIsEnabledMessage == null) {
                                                break;
                                            }
                                            if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                                                while (wakelockPlusApiCodec != null) {
                                                    if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                                        MutableVector mutableVector = null;
                                                        Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCodec;
                                                        while (nodeColorUtilsCompanion != null) {
                                                            if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                                                                FocusTargetNode focusTargetNode4 = (FocusTargetNode) nodeColorUtilsCompanion;
                                                                if (focusTargetNode4.IsEnabledMessageCompanion().getIsEnabledMessageCompanion()) {
                                                                    focusTargetNode2 = focusTargetNode4;
                                                                    break loop0;
                                                                }
                                                            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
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
                                    }
                                    if (focusTargetNode2 == null || Intrinsics.areEqual(focusTargetNode2, focusTargetNode)) {
                                        return false;
                                    }
                                    return function1.invoke(focusTargetNode2).booleanValue();
                                }
                                StringBuilder sb = new StringBuilder("Focus search invoked with invalid FocusDirection ");
                                sb.append((Object) FocusDirection.ColorUtils(i));
                                throw new IllegalStateException(sb.toString().toString());
                            }
                        }
                    }
                }
                Boolean boolColorUtilsCompanion2 = TwoDimensionalFocusSearchKt.ColorUtilsCompanion(focusTargetNode, i, function1);
                if (boolColorUtilsCompanion2 != null) {
                    return boolColorUtilsCompanion2.booleanValue();
                }
                return false;
            }
        }
        return OneDimensionalFocusSearchKt.IsEnabledMessageCompanion(focusTargetNode, i, function1);
    }

    public static final Rect IsEnabledMessage(FocusTargetNode focusTargetNode) {
        NodeCoordinator isEnabledMessage = focusTargetNode.getIsEnabledMessage();
        if (isEnabledMessage != null) {
            NodeCoordinator nodeCoordinator = isEnabledMessage;
            Rect rectColorUtilsCompanion = LayoutCoordinatesKt.IsEnabledMessage(nodeCoordinator).ColorUtilsCompanion(nodeCoordinator, false);
            if (rectColorUtilsCompanion != null) {
                return rectColorUtilsCompanion;
            }
        }
        Rect.Companion companion = Rect.INSTANCE;
        return Rect.Companion.ColorUtilsCompanion();
    }

    public static final boolean FlutterError(FocusTargetNode focusTargetNode) {
        LayoutNode iEngagementSignalsCallback;
        NodeCoordinator isEnabledMessage;
        LayoutNode iEngagementSignalsCallback2;
        NodeCoordinator isEnabledMessage2 = focusTargetNode.getIsEnabledMessage();
        return (isEnabledMessage2 == null || (iEngagementSignalsCallback = isEnabledMessage2.getIEngagementSignalsCallback()) == null || !iEngagementSignalsCallback.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage || (isEnabledMessage = focusTargetNode.getIsEnabledMessage()) == null || (iEngagementSignalsCallback2 = isEnabledMessage.getIEngagementSignalsCallback()) == null || iEngagementSignalsCallback2.IEngagementSignalsCallback == null) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x003c, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.focus.FocusTargetNode IsEnabledMessageCompanion(androidx.compose.ui.focus.FocusTargetNode r9) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusTraversalKt.IsEnabledMessageCompanion(androidx.compose.ui.focus.FocusTargetNode):androidx.compose.ui.focus.FocusTargetNode");
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0050, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.focus.FocusTargetNode ColorUtils(androidx.compose.ui.focus.FocusTargetNode r9) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusTraversalKt.ColorUtils(androidx.compose.ui.focus.FocusTargetNode):androidx.compose.ui.focus.FocusTargetNode");
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FocusStateImpl.values().length];
            try {
                iArr2[FocusStateImpl.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[FocusStateImpl.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[FocusStateImpl.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }
}
