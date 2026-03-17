package androidx.compose.ui.layout;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LookaheadDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0003\u001a\u00020\u0000*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/node/LookaheadDelegate;", "ColorUtils", "(Landroidx/compose/ui/node/LookaheadDelegate;)Landroidx/compose/ui/node/LookaheadDelegate;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LookaheadLayoutCoordinatesKt {
    public static final LookaheadDelegate ColorUtils(LookaheadDelegate lookaheadDelegate) {
        LayoutNode iEngagementSignalsCallback = lookaheadDelegate.getIEngagementSignalsCallback();
        while (true) {
            LayoutNode layoutNode = iEngagementSignalsCallback.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if ((layoutNode != null ? layoutNode._CREATION : null) != null) {
                LayoutNode layoutNode2 = iEngagementSignalsCallback.ToggleMessageCompanion;
                while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                    layoutNode2 = layoutNode2.ToggleMessageCompanion;
                }
                LayoutNode layoutNode3 = layoutNode2 != null ? layoutNode2._CREATION : null;
                Intrinsics.checkNotNull(layoutNode3);
                if (layoutNode3.ICustomTabsCallbackDefault) {
                    iEngagementSignalsCallback = iEngagementSignalsCallback.ToggleMessageCompanion;
                    while (iEngagementSignalsCallback != null && iEngagementSignalsCallback.CoroutineDebuggingKt) {
                        iEngagementSignalsCallback = iEngagementSignalsCallback.ToggleMessageCompanion;
                    }
                    Intrinsics.checkNotNull(iEngagementSignalsCallback);
                } else {
                    LayoutNode layoutNode4 = iEngagementSignalsCallback.ToggleMessageCompanion;
                    while (layoutNode4 != null && layoutNode4.CoroutineDebuggingKt) {
                        layoutNode4 = layoutNode4.ToggleMessageCompanion;
                    }
                    Intrinsics.checkNotNull(layoutNode4);
                    iEngagementSignalsCallback = layoutNode4._CREATION;
                    Intrinsics.checkNotNull(iEngagementSignalsCallback);
                }
            } else {
                LookaheadDelegate flutterError = iEngagementSignalsCallback.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.getFlutterError();
                Intrinsics.checkNotNull(flutterError);
                return flutterError;
            }
        }
    }
}
