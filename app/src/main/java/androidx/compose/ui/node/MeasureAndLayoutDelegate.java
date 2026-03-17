package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.unit.Constraints;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0000\u0018\u00002\u00020\u0001:\u0001OB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020(2\b\b\u0002\u0010*\u001a\u00020\bJ\"\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0002ø\u0001\u0000¢\u0006\u0002\b.J\"\u0010/\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0002ø\u0001\u0000¢\u0006\u0002\b0J\u0016\u00101\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00032\u0006\u00102\u001a\u00020\bJ\u0018\u00103\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00032\u0006\u00102\u001a\u00020\bH\u0002J\u0018\u00104\u001a\u00020\b2\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020(\u0018\u000106J \u00104\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b7\u00108J\u0006\u00109\u001a\u00020(J\u000e\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020\u0003J\u0018\u0010<\u001a\u00020(2\u0006\u0010;\u001a\u00020\u00032\u0006\u00102\u001a\u00020\bH\u0002J\u0017\u0010=\u001a\u00020(2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020(06H\u0082\bJ\u000e\u0010?\u001a\u00020(2\u0006\u0010@\u001a\u00020\u0015J$\u0010A\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00032\b\b\u0002\u00102\u001a\u00020\b2\b\b\u0002\u0010B\u001a\u00020\bH\u0002J\u0010\u0010C\u001a\u00020(2\u0006\u0010,\u001a\u00020\u0003H\u0002J\u0018\u0010D\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00032\u0006\u00102\u001a\u00020\bH\u0002J\u0018\u0010E\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00032\b\b\u0002\u0010F\u001a\u00020\bJ\u0018\u0010G\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00032\b\b\u0002\u0010F\u001a\u00020\bJ\u000e\u0010H\u001a\u00020(2\u0006\u0010,\u001a\u00020\u0003J\u0018\u0010I\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00032\b\b\u0002\u0010F\u001a\u00020\bJ\u0018\u0010J\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00032\b\b\u0002\u0010F\u001a\u00020\bJ\u0018\u0010K\u001a\u00020(2\u0006\u0010-\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\bL\u0010MJ\u0014\u0010N\u001a\u00020\b*\u00020\u00032\u0006\u00102\u001a\u00020\bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0018\u0010\u001e\u001a\u00020\b*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u00020\b*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0018\u0010#\u001a\u00020\b*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010 R\u0018\u0010%\u001a\u00020\b*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006P"}, d2 = {"Landroidx/compose/ui/node/MeasureAndLayoutDelegate;", "", "root", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;)V", "consistencyChecker", "Landroidx/compose/ui/node/LayoutTreeConsistencyChecker;", "duringMeasureLayout", "", "hasPendingMeasureOrLayout", "getHasPendingMeasureOrLayout", "()Z", "hasPendingOnPositionedCallbacks", "getHasPendingOnPositionedCallbacks", "<set-?>", "", "measureIteration", "getMeasureIteration", "()J", "onLayoutCompletedListeners", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "onPositionedDispatcher", "Landroidx/compose/ui/node/OnPositionedDispatcher;", "postponedMeasureRequests", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate$PostponedRequest;", "relayoutNodes", "Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "rootConstraints", "Landroidx/compose/ui/unit/Constraints;", "canAffectParent", "getCanAffectParent", "(Landroidx/compose/ui/node/LayoutNode;)Z", "canAffectParentInLookahead", "getCanAffectParentInLookahead", "measureAffectsParent", "getMeasureAffectsParent", "measureAffectsParentLookahead", "getMeasureAffectsParentLookahead", "callOnLayoutCompletedListeners", "", "dispatchOnPositionedCallbacks", "forceDispatch", "doLookaheadRemeasure", "layoutNode", "constraints", "doLookaheadRemeasure-sdFAvZA", "doRemeasure", "doRemeasure-sdFAvZA", "forceMeasureTheSubtree", "affectsLookahead", "forceMeasureTheSubtreeInternal", "measureAndLayout", "onLayout", "Lkotlin/Function0;", "measureAndLayout-0kLqBqw", "(Landroidx/compose/ui/node/LayoutNode;J)V", "measureOnly", "onNodeDetached", "node", "onlyRemeasureIfScheduled", "performMeasureAndLayout", "block", "registerOnLayoutCompletedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "remeasureAndRelayoutIfNeeded", "relayoutNeeded", "remeasureLookaheadRootsInSubtree", "remeasureOnly", "requestLookaheadRelayout", "forced", "requestLookaheadRemeasure", "requestOnPositionedCallback", "requestRelayout", "requestRemeasure", "updateRootConstraints", "updateRootConstraints-BRTryo0", "(J)V", "measurePending", "PostponedRequest", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MeasureAndLayoutDelegate {
    public final OnPositionedDispatcher ColorUtils;
    public long ColorUtilsCompanion;
    public final MutableVector<Owner.OnLayoutCompletedListener> FlutterError;
    public boolean IsEnabledMessage;
    public final LayoutTreeConsistencyChecker IsEnabledMessageCompanion;
    public Constraints Messages_gKt;
    public final DepthSortedSetsForDifferentPasses ToggleMessage;
    public final LayoutNode ToggleMessageCompanion;
    private final MutableVector<PostponedRequest> WakelockPlusApiCompanion;

    public MeasureAndLayoutDelegate(LayoutNode layoutNode) {
        LayoutTreeConsistencyChecker layoutTreeConsistencyChecker;
        this.ToggleMessageCompanion = layoutNode;
        Owner.Companion companion = Owner.IsEnabledMessageCompanion;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = new DepthSortedSetsForDifferentPasses(Owner.Companion.ColorUtils());
        this.ToggleMessage = depthSortedSetsForDifferentPasses;
        this.ColorUtils = new OnPositionedDispatcher();
        this.FlutterError = new MutableVector<>(new Owner.OnLayoutCompletedListener[16]);
        this.ColorUtilsCompanion = 1L;
        MutableVector<PostponedRequest> mutableVector = new MutableVector<>(new PostponedRequest[16]);
        this.WakelockPlusApiCompanion = mutableVector;
        Owner.Companion companion2 = Owner.IsEnabledMessageCompanion;
        if (Owner.Companion.ColorUtils()) {
            MutableVector.MutableVectorList mutableVectorList = mutableVector.ColorUtilsCompanion;
            if (mutableVectorList == null) {
                mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
                mutableVector.ColorUtilsCompanion = mutableVectorList;
            }
            layoutTreeConsistencyChecker = new LayoutTreeConsistencyChecker(layoutNode, depthSortedSetsForDifferentPasses, mutableVectorList);
        } else {
            layoutTreeConsistencyChecker = null;
        }
        this.IsEnabledMessageCompanion = layoutTreeConsistencyChecker;
    }

    public final boolean Messages_gKt(LayoutNode layoutNode, boolean z) {
        int i = WhenMappings.$EnumSwitchMapping$0[layoutNode.ICustomTabsCallback.Messages_gKt.ordinal()];
        if (i == 1 || i == 2) {
            return false;
        }
        if (i == 3 || i == 4) {
            this.WakelockPlusApiCompanion.FlutterError(new PostponedRequest(layoutNode, false, z));
            LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.IsEnabledMessageCompanion;
            if (layoutTreeConsistencyChecker == null) {
                return false;
            }
            layoutTreeConsistencyChecker.ColorUtils();
            return false;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        if (layoutNode.ICustomTabsCallback.ArtificialStackFrames && !z) {
            return false;
        }
        layoutNode.ICustomTabsCallback.ArtificialStackFrames = true;
        if (layoutNode.WakelockPlusApiCodec) {
            return false;
        }
        if (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage || (layoutNode.ICustomTabsCallback.ArtificialStackFrames && ColorUtilsCompanion(layoutNode))) {
            LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
            while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                layoutNode2 = layoutNode2.ToggleMessageCompanion;
            }
            if (layoutNode2 == null || !layoutNode2.ICustomTabsCallback.ArtificialStackFrames) {
                this.ToggleMessage.ColorUtils(layoutNode, false);
            }
        }
        return !this.IsEnabledMessage;
    }

    public final boolean FlutterError(LayoutNode layoutNode, boolean z) {
        int i = WhenMappings.$EnumSwitchMapping$0[layoutNode.ICustomTabsCallback.Messages_gKt.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if ((layoutNode.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0 || layoutNode.ICustomTabsCallback.ToggleMessageCompanion) && !z) {
                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.IsEnabledMessageCompanion;
                if (layoutTreeConsistencyChecker == null) {
                    return false;
                }
                layoutTreeConsistencyChecker.ColorUtils();
                return false;
            }
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.ICustomTabsCallback;
            layoutNodeLayoutDelegate.ToggleMessageCompanion = true;
            layoutNodeLayoutDelegate.WakelockPlusApiCompanion = true;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.ICustomTabsCallback;
            layoutNodeLayoutDelegate2.WakelockPlusApi = true;
            layoutNodeLayoutDelegate2.ToggleMessage = true;
            if (layoutNode.WakelockPlusApiCodec) {
                return false;
            }
            LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
            while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                layoutNode2 = layoutNode2.ToggleMessageCompanion;
            }
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
            if (Intrinsics.areEqual(lookaheadPassDelegate != null ? Boolean.valueOf(lookaheadPassDelegate.WakelockPlusApi) : null, Boolean.TRUE) && ((layoutNode2 == null || !layoutNode2.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0) && (layoutNode2 == null || !layoutNode2.ICustomTabsCallback.ToggleMessageCompanion))) {
                this.ToggleMessage.ColorUtils(layoutNode, true);
            } else if (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage && ((layoutNode2 == null || !layoutNode2.ICustomTabsCallback.WakelockPlusApi) && (layoutNode2 == null || !layoutNode2.ICustomTabsCallback.ArtificialStackFrames))) {
                this.ToggleMessage.ColorUtils(layoutNode, false);
            }
            return !this.IsEnabledMessage;
        }
        LayoutTreeConsistencyChecker layoutTreeConsistencyChecker2 = this.IsEnabledMessageCompanion;
        if (layoutTreeConsistencyChecker2 == null) {
            return false;
        }
        layoutTreeConsistencyChecker2.ColorUtils();
        return false;
    }

    public final boolean ColorUtils(LayoutNode layoutNode, boolean z) {
        int i = WhenMappings.$EnumSwitchMapping$0[layoutNode.ICustomTabsCallback.Messages_gKt.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.IsEnabledMessageCompanion;
            if (layoutTreeConsistencyChecker == null) {
                return false;
            }
            layoutTreeConsistencyChecker.ColorUtils();
            return false;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        if (!z && layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage == layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanion && (layoutNode.ICustomTabsCallback.ArtificialStackFrames || layoutNode.ICustomTabsCallback.WakelockPlusApi)) {
            LayoutTreeConsistencyChecker layoutTreeConsistencyChecker2 = this.IsEnabledMessageCompanion;
            if (layoutTreeConsistencyChecker2 == null) {
                return false;
            }
            layoutTreeConsistencyChecker2.ColorUtils();
            return false;
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.ICustomTabsCallback;
        layoutNodeLayoutDelegate.WakelockPlusApi = true;
        layoutNodeLayoutDelegate.ToggleMessage = true;
        if (layoutNode.WakelockPlusApiCodec) {
            return false;
        }
        if (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanion) {
            LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
            while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                layoutNode2 = layoutNode2.ToggleMessageCompanion;
            }
            if ((layoutNode2 == null || !layoutNode2.ICustomTabsCallback.WakelockPlusApi) && (layoutNode2 == null || !layoutNode2.ICustomTabsCallback.ArtificialStackFrames)) {
                this.ToggleMessage.ColorUtils(layoutNode, false);
            }
        }
        return !this.IsEnabledMessage;
    }

    public final boolean IsEnabledMessageCompanion(LayoutNode layoutNode, Constraints constraints) {
        boolean zFlutterError;
        if (constraints != null) {
            zFlutterError = layoutNode.ColorUtils(constraints);
        } else {
            zFlutterError = LayoutNode.FlutterError(layoutNode);
        }
        LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
        while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
        }
        if (zFlutterError && layoutNode2 != null) {
            if (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ArtificialStackFrames != LayoutNode.UsageByParent.InMeasureBlock) {
                if (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ArtificialStackFrames == LayoutNode.UsageByParent.InLayoutBlock) {
                    ColorUtils(layoutNode2, false);
                }
            } else {
                Messages_gKt(layoutNode2, false);
            }
        }
        return zFlutterError;
    }

    public final void ColorUtilsCompanion(LayoutNode layoutNode, boolean z) {
        Constraints constraints;
        if (layoutNode == this.ToggleMessageCompanion) {
            constraints = this.Messages_gKt;
            Intrinsics.checkNotNull(constraints);
        } else {
            constraints = null;
        }
        if (z) {
            FlutterError(layoutNode, constraints);
        } else {
            IsEnabledMessageCompanion(layoutNode, constraints);
        }
    }

    public final void IsEnabledMessageCompanion(LayoutNode layoutNode, boolean z) {
        boolean z2;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.ToggleMessage;
        if ((z ? depthSortedSetsForDifferentPasses.IsEnabledMessageCompanion : depthSortedSetsForDifferentPasses.ColorUtils).FlutterError.isEmpty()) {
            return;
        }
        if (!this.IsEnabledMessage) {
            throw new IllegalStateException("forceMeasureTheSubtree should be executed during the measureAndLayout pass".toString());
        }
        if (z) {
            z2 = layoutNode.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0;
        } else {
            z2 = layoutNode.ICustomTabsCallback.ArtificialStackFrames;
        }
        if (!(!z2)) {
            throw new IllegalArgumentException("node not yet measured".toString());
        }
        ToggleMessageCompanion(layoutNode, z);
    }

    public final void IsEnabledMessage(boolean z) {
        if (z) {
            OnPositionedDispatcher onPositionedDispatcher = this.ColorUtils;
            LayoutNode layoutNode = this.ToggleMessageCompanion;
            onPositionedDispatcher.ColorUtils.FlutterError();
            onPositionedDispatcher.ColorUtils.FlutterError(layoutNode);
            layoutNode.ICustomTabsServiceDefault = true;
        }
        this.ColorUtils.ColorUtils();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\r\u0010\u0010"}, d2 = {"Landroidx/compose/ui/node/MeasureAndLayoutDelegate$PostponedRequest;", "", "Landroidx/compose/ui/node/LayoutNode;", "p0", "", "p1", "p2", "<init>", "(Landroidx/compose/ui/node/LayoutNode;ZZ)V", "FlutterError", "Z", "ColorUtils", "()Z", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/compose/ui/node/LayoutNode;", "()Landroidx/compose/ui/node/LayoutNode;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class PostponedRequest {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final LayoutNode FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final boolean ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final boolean ColorUtilsCompanion;

        public PostponedRequest(LayoutNode layoutNode, boolean z, boolean z2) {
            this.FlutterError = layoutNode;
            this.ColorUtilsCompanion = z;
            this.ColorUtils = z2;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final boolean getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final boolean getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final LayoutNode getFlutterError() {
            return this.FlutterError;
        }
    }

    public final void IsEnabledMessageCompanion(LayoutNode layoutNode) {
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = layoutNode.ICustomTabsCallback();
        int i = mutableVectorICustomTabsCallback.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = layoutNodeArr[i2];
                if (ColorUtilsCompanion(layoutNode2)) {
                    if (LayoutNodeLayoutDelegateKt.ColorUtils(layoutNode2)) {
                        ColorUtilsCompanion(layoutNode2, true);
                    } else {
                        IsEnabledMessageCompanion(layoutNode2);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    private final void ToggleMessageCompanion(LayoutNode layoutNode, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = layoutNode.ICustomTabsCallback();
        int i = mutableVectorICustomTabsCallback.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = layoutNodeArr[i2];
                if ((!z && ColorUtilsCompanion(layoutNode2)) || (z && FlutterError(layoutNode2))) {
                    if (LayoutNodeLayoutDelegateKt.ColorUtils(layoutNode2) && !z) {
                        if (layoutNode2.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0 && this.ToggleMessage.IsEnabledMessage(layoutNode2, true)) {
                            IsEnabledMessageCompanion(layoutNode2, true, false);
                        } else {
                            IsEnabledMessageCompanion(layoutNode2, true);
                        }
                    }
                    if (z) {
                        z3 = layoutNode2.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    } else {
                        z3 = layoutNode2.ICustomTabsCallback.ArtificialStackFrames;
                    }
                    if (z3 && this.ToggleMessage.IsEnabledMessage(layoutNode2, z)) {
                        IsEnabledMessageCompanion(layoutNode2, z, false);
                    }
                    if (z) {
                        z4 = layoutNode2.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    } else {
                        z4 = layoutNode2.ICustomTabsCallback.ArtificialStackFrames;
                    }
                    if (!z4) {
                        ToggleMessageCompanion(layoutNode2, z);
                    }
                }
                i2++;
            } while (i2 < i);
        }
        if (z) {
            z2 = layoutNode.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0;
        } else {
            z2 = layoutNode.ICustomTabsCallback.ArtificialStackFrames;
        }
        if (z2 && this.ToggleMessage.IsEnabledMessage(layoutNode, z)) {
            IsEnabledMessageCompanion(layoutNode, z, false);
        }
    }

    public final void FlutterError() {
        MutableVector<Owner.OnLayoutCompletedListener> mutableVector = this.FlutterError;
        int i = mutableVector.ColorUtils;
        if (i > 0) {
            Owner.OnLayoutCompletedListener[] onLayoutCompletedListenerArr = mutableVector.IsEnabledMessage;
            int i2 = 0;
            do {
                onLayoutCompletedListenerArr[i2].ColorUtils();
                i2++;
            } while (i2 < i);
        }
        this.FlutterError.FlutterError();
    }

    public final boolean FlutterError(LayoutNode layoutNode, Constraints constraints) {
        boolean zIsEnabledMessageCompanion;
        LayoutNode.UsageByParent usageByParent;
        LayoutNode.UsageByParent usageByParent2;
        if (layoutNode._CREATION == null) {
            return false;
        }
        if (constraints != null) {
            zIsEnabledMessageCompanion = layoutNode.IsEnabledMessage(constraints);
        } else {
            zIsEnabledMessageCompanion = LayoutNode.IsEnabledMessageCompanion(layoutNode);
        }
        LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
        while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
        }
        if (zIsEnabledMessageCompanion && layoutNode2 != null) {
            if (layoutNode2._CREATION == null) {
                Messages_gKt(layoutNode2, false);
            } else {
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
                if (lookaheadPassDelegate == null || (usageByParent = lookaheadPassDelegate.ArtificialStackFrames) == null) {
                    usageByParent = LayoutNode.UsageByParent.NotUsed;
                }
                if (usageByParent == LayoutNode.UsageByParent.InMeasureBlock) {
                    IsEnabledMessage(layoutNode2, false);
                } else {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
                    if (lookaheadPassDelegate2 == null || (usageByParent2 = lookaheadPassDelegate2.ArtificialStackFrames) == null) {
                        usageByParent2 = LayoutNode.UsageByParent.NotUsed;
                    }
                    if (usageByParent2 == LayoutNode.UsageByParent.InLayoutBlock) {
                        FlutterError(layoutNode2, false);
                    }
                }
            }
        }
        return zIsEnabledMessageCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean IsEnabledMessageCompanion(androidx.compose.ui.node.LayoutNode r5, boolean r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.IsEnabledMessageCompanion(androidx.compose.ui.node.LayoutNode, boolean, boolean):boolean");
    }

    public final boolean ColorUtils(Function0<Unit> function0) {
        boolean z;
        if (this.ToggleMessageCompanion.IEngagementSignalsCallback == null) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unattached root".toString());
        }
        if (this.ToggleMessageCompanion.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage) {
            if (!this.IsEnabledMessage) {
                boolean z2 = false;
                if (this.Messages_gKt != null) {
                    this.IsEnabledMessage = true;
                    try {
                        if (this.ToggleMessage.FlutterError()) {
                            DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.ToggleMessage;
                            z = false;
                            while (depthSortedSetsForDifferentPasses.FlutterError()) {
                                boolean z3 = !depthSortedSetsForDifferentPasses.IsEnabledMessageCompanion.FlutterError.isEmpty();
                                DepthSortedSet depthSortedSet = z3 ? depthSortedSetsForDifferentPasses.IsEnabledMessageCompanion : depthSortedSetsForDifferentPasses.ColorUtils;
                                LayoutNode layoutNodeFirst = depthSortedSet.FlutterError.first();
                                depthSortedSet.ColorUtilsCompanion(layoutNodeFirst);
                                boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutNodeFirst, z3, true);
                                if (layoutNodeFirst == this.ToggleMessageCompanion && zIsEnabledMessageCompanion) {
                                    z = true;
                                }
                            }
                            if (function0 != null) {
                                function0.invoke();
                            }
                        } else {
                            z = false;
                        }
                        this.IsEnabledMessage = false;
                        LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.IsEnabledMessageCompanion;
                        if (layoutTreeConsistencyChecker != null) {
                            layoutTreeConsistencyChecker.ColorUtils();
                        }
                        z2 = z;
                    } catch (Throwable th) {
                        this.IsEnabledMessage = false;
                        throw th;
                    }
                }
                FlutterError();
                return z2;
            }
            throw new IllegalArgumentException("performMeasureAndLayout called during measure layout".toString());
        }
        throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root".toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessage(androidx.compose.ui.node.LayoutNode r5, boolean r6) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.IsEnabledMessage(androidx.compose.ui.node.LayoutNode, boolean):boolean");
    }

    private static boolean ColorUtilsCompanion(LayoutNode layoutNode) {
        if (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ArtificialStackFrames != LayoutNode.UsageByParent.InMeasureBlock) {
            AlignmentLines colorUtilsCompanion = layoutNode.getICustomTabsCallback().WakelockPlusApiCompanionExternalSyntheticLambda1.getColorUtilsCompanion();
            colorUtilsCompanion.ColorUtilsCompanion();
            if (colorUtilsCompanion.WakelockPlusApiCompanion == null) {
                return false;
            }
        }
        return true;
    }

    private static boolean FlutterError(LayoutNode layoutNode) {
        LayoutNode.UsageByParent usageByParent;
        AlignmentLines colorUtilsCompanion;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
        if (lookaheadPassDelegate == null || (usageByParent = lookaheadPassDelegate.ArtificialStackFrames) == null) {
            usageByParent = LayoutNode.UsageByParent.NotUsed;
        }
        if (usageByParent == LayoutNode.UsageByParent.InMeasureBlock) {
            return true;
        }
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = layoutNode.getICustomTabsCallback().WakelockPlusApiCodec;
        if (lookaheadPassDelegate2 != null && (colorUtilsCompanion = lookaheadPassDelegate2.getColorUtilsCompanion()) != null) {
            colorUtilsCompanion.ColorUtilsCompanion();
            if (colorUtilsCompanion.WakelockPlusApiCompanion != null) {
                return true;
            }
        }
        return false;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutNode.LayoutState.values().length];
            try {
                iArr[LayoutNode.LayoutState.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutNode.LayoutState.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutNode.LayoutState.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutNode.LayoutState.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LayoutNode.LayoutState.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
