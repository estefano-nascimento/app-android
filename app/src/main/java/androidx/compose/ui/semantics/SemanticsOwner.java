package androidx.compose.ui.semantics;

import androidx.compose.ui.node.LayoutNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0011\u0010\f\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsOwner;", "", "Landroidx/compose/ui/node/LayoutNode;", "p0", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "IsEnabledMessageCompanion", "Landroidx/compose/ui/node/LayoutNode;", "ColorUtilsCompanion", "Landroidx/compose/ui/semantics/SemanticsNode;", "IsEnabledMessage", "()Landroidx/compose/ui/semantics/SemanticsNode;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SemanticsOwner {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LayoutNode ColorUtilsCompanion;

    public SemanticsOwner(LayoutNode layoutNode) {
        this.ColorUtilsCompanion = layoutNode;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0076 A[LOOP:0: B:61:0x0017->B:94:0x0076, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x007b A[EDGE_INSN: B:98:0x007b->B:95:0x007b BREAK  A[LOOP:0: B:61:0x0017->B:94:0x0076], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.semantics.SemanticsNode IsEnabledMessage() {
        /*
            r10 = this;
            androidx.compose.ui.node.LayoutNode r0 = r10.ColorUtilsCompanion
            androidx.compose.ui.node.NodeChain r0 = r0.getICustomTabsCallback_Parcel()
            r1 = 8
            int r1 = androidx.compose.ui.node.NodeKind.IsEnabledMessageCompanion(r1)
            int r2 = androidx.compose.ui.node.NodeChain.ColorUtils(r0)
            r2 = r2 & r1
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L7b
            androidx.compose.ui.Modifier$Node r0 = r0.ColorUtils
        L17:
            if (r0 == 0) goto L7b
            int r2 = r0.getToggleMessageCompanion()
            r2 = r2 & r1
            if (r2 == 0) goto L6f
            r2 = r0
            r5 = r4
        L22:
            if (r2 == 0) goto L6f
            boolean r6 = r2 instanceof androidx.compose.ui.node.SemanticsModifierNode
            if (r6 == 0) goto L2a
            r4 = r2
            goto L7b
        L2a:
            int r6 = r2.getToggleMessageCompanion()
            r6 = r6 & r1
            if (r6 == 0) goto L6a
            boolean r6 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto L6a
            r6 = r2
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.IsEnabledMessage
            r7 = r3
        L3b:
            r8 = 1
            if (r6 == 0) goto L68
            int r9 = r6.getToggleMessageCompanion()
            r9 = r9 & r1
            if (r9 == 0) goto L63
            int r7 = r7 + 1
            if (r7 != r8) goto L4b
            r2 = r6
            goto L63
        L4b:
            if (r5 != 0) goto L56
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r8 = 16
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r8]
            r5.<init>(r8)
        L56:
            if (r2 == 0) goto L5e
            if (r5 == 0) goto L5d
            r5.FlutterError(r2)
        L5d:
            r2 = r4
        L5e:
            if (r5 == 0) goto L63
            r5.FlutterError(r6)
        L63:
            androidx.compose.ui.Modifier$Node r6 = r6.getIsEnabledMessageCompanion()
            goto L3b
        L68:
            if (r7 == r8) goto L22
        L6a:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.ColorUtilsCompanion(r5)
            goto L22
        L6f:
            int r2 = r0.getColorUtils()
            r2 = r2 & r1
            if (r2 == 0) goto L7b
            androidx.compose.ui.Modifier$Node r0 = r0.getIsEnabledMessageCompanion()
            goto L17
        L7b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            androidx.compose.ui.node.SemanticsModifierNode r4 = (androidx.compose.ui.node.SemanticsModifierNode) r4
            androidx.compose.ui.Modifier$Node r0 = r4.getWakelockPlusApiCompanion()
            androidx.compose.ui.node.LayoutNode r1 = r10.ColorUtilsCompanion
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = new androidx.compose.ui.semantics.SemanticsConfiguration
            r2.<init>()
            androidx.compose.ui.semantics.SemanticsNode r4 = new androidx.compose.ui.semantics.SemanticsNode
            r4.<init>(r0, r3, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.semantics.SemanticsOwner.IsEnabledMessage():androidx.compose.ui.semantics.SemanticsNode");
    }
}
