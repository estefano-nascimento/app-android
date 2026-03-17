package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/focus/FocusableChildrenComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/focus/FocusTargetNode;", "Lkotlin/ColorUtilsCompanion;", "<init>", "()V", "Landroidx/compose/ui/node/LayoutNode;", "p0", "Landroidx/compose/runtime/collection/MutableVector;", "IsEnabledMessage", "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/runtime/collection/MutableVector;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FocusableChildrenComparator implements Comparator<FocusTargetNode> {
    public static final FocusableChildrenComparator INSTANCE = new FocusableChildrenComparator();

    private FocusableChildrenComparator() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        FocusTargetNode focusTargetNode3 = focusTargetNode;
        FocusTargetNode focusTargetNode4 = focusTargetNode2;
        if (focusTargetNode3 == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets".toString());
        }
        if (focusTargetNode4 == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets".toString());
        }
        int i = 0;
        if (!FocusTraversalKt.FlutterError(focusTargetNode3) || !FocusTraversalKt.FlutterError(focusTargetNode4)) {
            if (FocusTraversalKt.FlutterError(focusTargetNode3)) {
                return -1;
            }
            return FocusTraversalKt.FlutterError(focusTargetNode4) ? 1 : 0;
        }
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode3);
        LayoutNode layoutNodeIsEnabledMessage2 = DelegatableNodeKt.IsEnabledMessage(focusTargetNode4);
        if (Intrinsics.areEqual(layoutNodeIsEnabledMessage, layoutNodeIsEnabledMessage2)) {
            return 0;
        }
        MutableVector<LayoutNode> mutableVectorIsEnabledMessage = IsEnabledMessage(layoutNodeIsEnabledMessage);
        MutableVector<LayoutNode> mutableVectorIsEnabledMessage2 = IsEnabledMessage(layoutNodeIsEnabledMessage2);
        int iMin = Math.min(mutableVectorIsEnabledMessage.ColorUtils - 1, mutableVectorIsEnabledMessage2.ColorUtils - 1);
        if (iMin >= 0) {
            while (Intrinsics.areEqual(mutableVectorIsEnabledMessage.IsEnabledMessage[i], mutableVectorIsEnabledMessage2.IsEnabledMessage[i])) {
                if (i != iMin) {
                    i++;
                }
            }
            return Intrinsics.compare(mutableVectorIsEnabledMessage.IsEnabledMessage[i].ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy, mutableVectorIsEnabledMessage2.IsEnabledMessage[i].ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy);
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.".toString());
    }

    private static MutableVector<LayoutNode> IsEnabledMessage(LayoutNode p0) {
        MutableVector<LayoutNode> mutableVector = new MutableVector<>(new LayoutNode[16]);
        while (p0 != null) {
            mutableVector.IsEnabledMessageCompanion(0, p0);
            p0 = p0.ToggleMessageCompanion;
            while (p0 != null && p0.CoroutineDebuggingKt) {
                p0 = p0.ToggleMessageCompanion;
            }
        }
        return mutableVector;
    }
}
