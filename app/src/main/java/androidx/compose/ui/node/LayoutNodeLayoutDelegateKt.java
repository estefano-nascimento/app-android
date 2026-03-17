package androidx.compose.ui.node;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "", "ColorUtils", "(Landroidx/compose/ui/node/LayoutNode;)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LayoutNodeLayoutDelegateKt {
    public static final boolean ColorUtils(LayoutNode layoutNode) {
        if (layoutNode._CREATION != null) {
            LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
            while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                layoutNode2 = layoutNode2.ToggleMessageCompanion;
            }
            if ((layoutNode2 != null ? layoutNode2._CREATION : null) == null || layoutNode.getICustomTabsCallback().FlutterError) {
                return true;
            }
        }
        return false;
    }
}
