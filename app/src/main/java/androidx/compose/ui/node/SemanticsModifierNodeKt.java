package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0018\u0010\f\u001a\u00020\u0005*\u00020\n8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u000b"}, d2 = {"Landroidx/compose/ui/node/SemanticsModifierNode;", "", "FlutterError", "(Landroidx/compose/ui/node/SemanticsModifierNode;)V", "Landroidx/compose/ui/Modifier$Node;", "", "p0", "Landroidx/compose/ui/geometry/Rect;", "ColorUtils", "(Landroidx/compose/ui/Modifier$Node;Z)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)Z", "IsEnabledMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SemanticsModifierNodeKt {
    public static final void FlutterError(SemanticsModifierNode semanticsModifierNode) {
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(semanticsModifierNode);
        layoutNodeIsEnabledMessage.IsEnabledMessageCompanion = null;
        LayoutNodeKt.IsEnabledMessage(layoutNodeIsEnabledMessage).ICustomTabsServiceStub();
    }

    public static final boolean FlutterError(SemanticsConfiguration semanticsConfiguration) {
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        return SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfiguration, SemanticsActions.ToggleMessageCompanion()) != null;
    }

    public static final Rect ColorUtils(Modifier.Node node, boolean z) {
        if (!node.getWakelockPlusApiCompanion().getToggleMessage()) {
            Rect.Companion companion = Rect.INSTANCE;
            return Rect.Companion.ColorUtilsCompanion();
        }
        if (!z) {
            return LayoutCoordinatesKt.ColorUtils(DelegatableNodeKt.ColorUtils(node, NodeKind.IsEnabledMessageCompanion(8)));
        }
        return DelegatableNodeKt.ColorUtils(node, NodeKind.IsEnabledMessageCompanion(8)).IPostMessageService_Parcel();
    }
}
