package androidx.compose.foundation.relocation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\"\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078E@BX\u0084\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewChildNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "<init>", "()V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "p0", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "Landroidx/compose/foundation/relocation/BringIntoViewParent;", "FlutterError", "Landroidx/compose/foundation/relocation/BringIntoViewParent;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroidx/compose/ui/layout/LayoutCoordinates;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BringIntoViewChildNode extends Modifier.Node implements ModifierLocalModifierNode, LayoutAwareModifierNode, CompositionLocalConsumerModifierNode {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final BringIntoViewParent IsEnabledMessageCompanion = BringIntoViewResponder_androidKt.IsEnabledMessage(this);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    LayoutCoordinates FlutterError;

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public /* synthetic */ void ColorUtilsCompanion(long j) {
        LayoutAwareModifierNode.CC.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public void ColorUtilsCompanion(LayoutCoordinates p0) {
        this.FlutterError = p0;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: IsEnabledMessage */
    public /* synthetic */ ModifierLocalMap getIsEnabledMessage() {
        return ModifierLocalModifierNode.CC.ColorUtils();
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public /* synthetic */ Object ColorUtilsCompanion(ModifierLocal modifierLocal) {
        return ModifierLocalModifierNode.CC.IsEnabledMessage(this, modifierLocal);
    }
}
