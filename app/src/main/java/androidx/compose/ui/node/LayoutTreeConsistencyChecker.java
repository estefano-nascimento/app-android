package androidx.compose.ui.node;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.MeasureAndLayoutDelegate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u000e*\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016"}, d2 = {"Landroidx/compose/ui/node/LayoutTreeConsistencyChecker;", "", "Landroidx/compose/ui/node/LayoutNode;", "p0", "Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "p1", "", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate$PostponedRequest;", "p2", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;Ljava/util/List;)V", "", "ColorUtils", "()V", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/node/LayoutNode;)Z", "FlutterError", "Ljava/util/List;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "Landroidx/compose/ui/node/LayoutNode;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayoutTreeConsistencyChecker {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<MeasureAndLayoutDelegate.PostponedRequest> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final DepthSortedSetsForDifferentPasses ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LayoutNode IsEnabledMessage;

    public LayoutTreeConsistencyChecker(LayoutNode layoutNode, DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses, List<MeasureAndLayoutDelegate.PostponedRequest> list) {
        this.IsEnabledMessage = layoutNode;
        this.ColorUtils = depthSortedSetsForDifferentPasses;
        this.IsEnabledMessageCompanion = list;
    }

    public final void ColorUtils() {
        if (!ColorUtilsCompanion(this.IsEnabledMessage)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Tree state:");
            Intrinsics.checkNotNullExpressionValue(sb, "");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "");
            ColorUtils(this, sb, this.IsEnabledMessage, 0);
            System.out.println((Object) sb.toString());
            throw new IllegalStateException("Inconsistency found!");
        }
    }

    private final boolean ColorUtilsCompanion(LayoutNode p0) {
        if (!FlutterError(p0)) {
            return false;
        }
        List<LayoutNode> listWakelockPlusApiCompanionExternalSyntheticLambda1 = p0.WakelockPlusApiCompanionExternalSyntheticLambda1();
        int size = listWakelockPlusApiCompanionExternalSyntheticLambda1.size();
        for (int i = 0; i < size; i++) {
            if (!ColorUtilsCompanion(listWakelockPlusApiCompanionExternalSyntheticLambda1.get(i))) {
                return false;
            }
        }
        return true;
    }

    private final boolean FlutterError(LayoutNode layoutNode) {
        MeasureAndLayoutDelegate.PostponedRequest postponedRequest;
        LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
        while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
        }
        MeasureAndLayoutDelegate.PostponedRequest postponedRequest2 = null;
        LayoutNode.LayoutState layoutState = layoutNode2 != null ? layoutNode2.ICustomTabsCallback.Messages_gKt : null;
        if (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage || (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy != Integer.MAX_VALUE && layoutNode2 != null && layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage)) {
            if (layoutNode.ICustomTabsCallback.ArtificialStackFrames) {
                List<MeasureAndLayoutDelegate.PostponedRequest> list = this.IsEnabledMessageCompanion;
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        postponedRequest = null;
                        break;
                    }
                    postponedRequest = list.get(i);
                    MeasureAndLayoutDelegate.PostponedRequest postponedRequest3 = postponedRequest;
                    if (Intrinsics.areEqual(postponedRequest3.getFlutterError(), layoutNode) && !postponedRequest3.getColorUtilsCompanion()) {
                        break;
                    }
                    i++;
                }
                if (postponedRequest != null) {
                    return true;
                }
            }
            if (layoutNode.ICustomTabsCallback.ArtificialStackFrames) {
                DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.ColorUtils;
                if (depthSortedSetsForDifferentPasses.IsEnabledMessageCompanion.IsEnabledMessage(layoutNode) || depthSortedSetsForDifferentPasses.ColorUtils.IsEnabledMessage(layoutNode) || layoutNode.ICustomTabsCallback.Messages_gKt == LayoutNode.LayoutState.LookaheadMeasuring) {
                    return true;
                }
                if (layoutNode2 == null || !layoutNode2.ICustomTabsCallback.ArtificialStackFrames) {
                    return (layoutNode2 != null && layoutNode2.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0) || layoutState == LayoutNode.LayoutState.Measuring;
                }
                return true;
            }
            if (layoutNode.ICustomTabsCallback.WakelockPlusApi) {
                DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses2 = this.ColorUtils;
                return depthSortedSetsForDifferentPasses2.IsEnabledMessageCompanion.IsEnabledMessage(layoutNode) || depthSortedSetsForDifferentPasses2.ColorUtils.IsEnabledMessage(layoutNode) || layoutNode2 == null || layoutNode2.ICustomTabsCallback.ArtificialStackFrames || layoutNode2.ICustomTabsCallback.WakelockPlusApi || layoutState == LayoutNode.LayoutState.Measuring || layoutState == LayoutNode.LayoutState.LayingOut;
            }
        }
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
        if (!Intrinsics.areEqual(lookaheadPassDelegate != null ? Boolean.valueOf(lookaheadPassDelegate.WakelockPlusApi) : null, Boolean.TRUE)) {
            return true;
        }
        if (layoutNode.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            List<MeasureAndLayoutDelegate.PostponedRequest> list2 = this.IsEnabledMessageCompanion;
            int size2 = list2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                MeasureAndLayoutDelegate.PostponedRequest postponedRequest4 = list2.get(i2);
                MeasureAndLayoutDelegate.PostponedRequest postponedRequest5 = postponedRequest4;
                if (Intrinsics.areEqual(postponedRequest5.getFlutterError(), layoutNode) && postponedRequest5.getColorUtilsCompanion()) {
                    postponedRequest2 = postponedRequest4;
                    break;
                }
                i2++;
            }
            if (postponedRequest2 != null) {
                return true;
            }
        }
        if (layoutNode.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            if (this.ColorUtils.IsEnabledMessage(layoutNode, true)) {
                return true;
            }
            if ((layoutNode2 == null || !layoutNode2.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0) && layoutState != LayoutNode.LayoutState.LookaheadMeasuring) {
                return layoutNode2 != null && layoutNode2.ICustomTabsCallback.ArtificialStackFrames && Intrinsics.areEqual(layoutNode._CREATION, layoutNode);
            }
            return true;
        }
        if (!layoutNode.ICustomTabsCallback.ToggleMessageCompanion || this.ColorUtils.IsEnabledMessage(layoutNode, true) || layoutNode2 == null || layoutNode2.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0 || layoutNode2.ICustomTabsCallback.ToggleMessageCompanion || layoutState == LayoutNode.LayoutState.LookaheadMeasuring || layoutState == LayoutNode.LayoutState.LookaheadLayingOut) {
            return true;
        }
        return layoutNode2.ICustomTabsCallback.WakelockPlusApi && Intrinsics.areEqual(layoutNode._CREATION, layoutNode);
    }

    private static final void ColorUtils(LayoutTreeConsistencyChecker layoutTreeConsistencyChecker, StringBuilder sb, LayoutNode layoutNode, int i) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(layoutNode);
        StringBuilder sb3 = new StringBuilder("[");
        sb3.append(layoutNode.ICustomTabsCallback.Messages_gKt);
        sb3.append(']');
        sb2.append(sb3.toString());
        if (!layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage) {
            sb2.append("[!isPlaced]");
        }
        StringBuilder sb4 = new StringBuilder("[measuredByParent=");
        sb4.append(layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ArtificialStackFrames);
        sb4.append(']');
        sb2.append(sb4.toString());
        if (!layoutTreeConsistencyChecker.FlutterError(layoutNode)) {
            sb2.append("[INCONSISTENT]");
        }
        String string = sb2.toString();
        if (string.length() > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("..");
            }
            sb.append(string);
            Intrinsics.checkNotNullExpressionValue(sb, "");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "");
            i++;
        }
        List<LayoutNode> listWakelockPlusApiCompanionExternalSyntheticLambda1 = layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda1();
        int size = listWakelockPlusApiCompanionExternalSyntheticLambda1.size();
        for (int i3 = 0; i3 < size; i3++) {
            ColorUtils(layoutTreeConsistencyChecker, sb, listWakelockPlusApiCompanionExternalSyntheticLambda1.get(i3), i);
        }
    }
}
