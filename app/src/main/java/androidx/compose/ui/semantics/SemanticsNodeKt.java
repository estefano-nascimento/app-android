package androidx.compose.ui.semantics;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\t\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u000bH\u0000¢\u0006\u0004\b\t\u0010\f\"\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u0007*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\r"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "p0", "", "p1", "Landroidx/compose/ui/semantics/SemanticsNode;", "ColorUtils", "(Landroidx/compose/ui/node/LayoutNode;Z)Landroidx/compose/ui/semantics/SemanticsNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "p2", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/node/SemanticsModifierNode;Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Function1;", "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/node/SemanticsModifierNode;", "ColorUtilsCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SemanticsNodeKt {
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073 A[LOOP:0: B:5:0x0014->B:38:0x0073, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078 A[EDGE_INSN: B:43:0x0078->B:39:0x0078 BREAK  A[LOOP:0: B:5:0x0014->B:38:0x0073], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.semantics.SemanticsNode ColorUtils(androidx.compose.ui.node.LayoutNode r9, boolean r10) {
        /*
            androidx.compose.ui.node.NodeChain r0 = r9.getICustomTabsCallback_Parcel()
            r1 = 8
            int r1 = androidx.compose.ui.node.NodeKind.IsEnabledMessageCompanion(r1)
            int r2 = androidx.compose.ui.node.NodeChain.ColorUtils(r0)
            r2 = r2 & r1
            r3 = 0
            if (r2 == 0) goto L78
            androidx.compose.ui.Modifier$Node r0 = r0.ColorUtils
        L14:
            if (r0 == 0) goto L78
            int r2 = r0.getToggleMessageCompanion()
            r2 = r2 & r1
            if (r2 == 0) goto L6c
            r2 = r0
            r4 = r3
        L1f:
            if (r2 == 0) goto L6c
            boolean r5 = r2 instanceof androidx.compose.ui.node.SemanticsModifierNode
            if (r5 == 0) goto L27
            r3 = r2
            goto L78
        L27:
            int r5 = r2.getToggleMessageCompanion()
            r5 = r5 & r1
            if (r5 == 0) goto L67
            boolean r5 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto L67
            r5 = r2
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.IsEnabledMessage
            r6 = 0
        L38:
            r7 = 1
            if (r5 == 0) goto L65
            int r8 = r5.getToggleMessageCompanion()
            r8 = r8 & r1
            if (r8 == 0) goto L60
            int r6 = r6 + 1
            if (r6 != r7) goto L48
            r2 = r5
            goto L60
        L48:
            if (r4 != 0) goto L53
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r4.<init>(r7)
        L53:
            if (r2 == 0) goto L5b
            if (r4 == 0) goto L5a
            r4.FlutterError(r2)
        L5a:
            r2 = r3
        L5b:
            if (r4 == 0) goto L60
            r4.FlutterError(r5)
        L60:
            androidx.compose.ui.Modifier$Node r5 = r5.getIsEnabledMessageCompanion()
            goto L38
        L65:
            if (r6 == r7) goto L1f
        L67:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.ColorUtilsCompanion(r4)
            goto L1f
        L6c:
            int r2 = r0.getColorUtils()
            r2 = r2 & r1
            if (r2 == 0) goto L78
            androidx.compose.ui.Modifier$Node r0 = r0.getIsEnabledMessageCompanion()
            goto L14
        L78:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            androidx.compose.ui.node.SemanticsModifierNode r3 = (androidx.compose.ui.node.SemanticsModifierNode) r3
            androidx.compose.ui.Modifier$Node r0 = r3.getWakelockPlusApiCompanion()
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r9.WakelockPlusApiCompanioncodec2()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.ui.semantics.SemanticsNode r2 = new androidx.compose.ui.semantics.SemanticsNode
            r2.<init>(r0, r10, r9, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.semantics.SemanticsNodeKt.ColorUtils(androidx.compose.ui.node.LayoutNode, boolean):androidx.compose.ui.semantics.SemanticsNode");
    }

    public static final SemanticsNode IsEnabledMessageCompanion(SemanticsModifierNode semanticsModifierNode, LayoutNode layoutNode) {
        Modifier.Node nodeICustomTabsService = semanticsModifierNode.getWakelockPlusApiCompanion();
        SemanticsConfiguration semanticsConfigurationWakelockPlusApiCompanioncodec2 = layoutNode.WakelockPlusApiCompanioncodec2();
        if (semanticsConfigurationWakelockPlusApiCompanioncodec2 == null) {
            semanticsConfigurationWakelockPlusApiCompanioncodec2 = new SemanticsConfiguration();
        }
        return new SemanticsNode(nodeICustomTabsService, true, layoutNode, semanticsConfigurationWakelockPlusApiCompanioncodec2);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007c A[LOOP:0: B:5:0x0014->B:40:0x007c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081 A[EDGE_INSN: B:45:0x0081->B:41:0x0081 BREAK  A[LOOP:0: B:5:0x0014->B:40:0x007c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.node.SemanticsModifierNode ColorUtils(androidx.compose.ui.node.LayoutNode r8) {
        /*
            androidx.compose.ui.node.NodeChain r8 = r8.getICustomTabsCallback_Parcel()
            r0 = 8
            int r0 = androidx.compose.ui.node.NodeKind.IsEnabledMessageCompanion(r0)
            int r1 = androidx.compose.ui.node.NodeChain.ColorUtils(r8)
            r1 = r1 & r0
            r2 = 0
            if (r1 == 0) goto L81
            androidx.compose.ui.Modifier$Node r8 = r8.ColorUtils
        L14:
            if (r8 == 0) goto L81
            int r1 = r8.getToggleMessageCompanion()
            r1 = r1 & r0
            if (r1 == 0) goto L75
            r1 = r8
            r3 = r2
        L1f:
            if (r1 == 0) goto L75
            boolean r4 = r1 instanceof androidx.compose.ui.node.SemanticsModifierNode
            if (r4 == 0) goto L30
            r4 = r1
            androidx.compose.ui.node.SemanticsModifierNode r4 = (androidx.compose.ui.node.SemanticsModifierNode) r4
            boolean r4 = r4.getFlutterError()
            if (r4 == 0) goto L70
            r2 = r1
            goto L81
        L30:
            int r4 = r1.getToggleMessageCompanion()
            r4 = r4 & r0
            if (r4 == 0) goto L70
            boolean r4 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L70
            r4 = r1
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.IsEnabledMessage
            r5 = 0
        L41:
            r6 = 1
            if (r4 == 0) goto L6e
            int r7 = r4.getToggleMessageCompanion()
            r7 = r7 & r0
            if (r7 == 0) goto L69
            int r5 = r5 + 1
            if (r5 != r6) goto L51
            r1 = r4
            goto L69
        L51:
            if (r3 != 0) goto L5c
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r6 = 16
            androidx.compose.ui.Modifier$Node[] r6 = new androidx.compose.ui.Modifier.Node[r6]
            r3.<init>(r6)
        L5c:
            if (r1 == 0) goto L64
            if (r3 == 0) goto L63
            r3.FlutterError(r1)
        L63:
            r1 = r2
        L64:
            if (r3 == 0) goto L69
            r3.FlutterError(r4)
        L69:
            androidx.compose.ui.Modifier$Node r4 = r4.getIsEnabledMessageCompanion()
            goto L41
        L6e:
            if (r5 == r6) goto L1f
        L70:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.ColorUtilsCompanion(r3)
            goto L1f
        L75:
            int r1 = r8.getColorUtils()
            r1 = r1 & r0
            if (r1 == 0) goto L81
            androidx.compose.ui.Modifier$Node r8 = r8.getIsEnabledMessageCompanion()
            goto L14
        L81:
            androidx.compose.ui.node.SemanticsModifierNode r2 = (androidx.compose.ui.node.SemanticsModifierNode) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.semantics.SemanticsNodeKt.ColorUtils(androidx.compose.ui.node.LayoutNode):androidx.compose.ui.node.SemanticsModifierNode");
    }

    public static final LayoutNode IsEnabledMessageCompanion(LayoutNode layoutNode, Function1<? super LayoutNode, Boolean> function1) {
        LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
        while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
        }
        while (layoutNode2 != null) {
            if (function1.invoke(layoutNode2).booleanValue()) {
                return layoutNode2;
            }
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
            while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                layoutNode2 = layoutNode2.ToggleMessageCompanion;
            }
        }
        return null;
    }

    public static final /* synthetic */ int ColorUtilsCompanion(SemanticsNode semanticsNode) {
        return semanticsNode.getColorUtils() + 2000000000;
    }

    public static final /* synthetic */ Role IsEnabledMessageCompanion(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfigurationWakelockPlusApiCompanion = semanticsNode.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        return (Role) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationWakelockPlusApiCompanion, SemanticsProperties.ICustomTabsCallbackStubProxy);
    }

    public static final /* synthetic */ int ColorUtils(SemanticsNode semanticsNode) {
        return semanticsNode.getColorUtils() + 1000000000;
    }
}
