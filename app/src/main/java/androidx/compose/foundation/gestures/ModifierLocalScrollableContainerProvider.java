package androidx.compose.foundation.gestures;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import kotlin.Metadata;
import kotlin.TuplesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00038\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\n8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/foundation/gestures/ModifierLocalScrollableContainerProvider;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "", "p0", "<init>", "(Z)V", "ColorUtilsCompanion", "Z", "FlutterError", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "IsEnabledMessage", "()Landroidx/compose/ui/modifier/ModifierLocalMap;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ModifierLocalScrollableContainerProvider extends Modifier.Node implements ModifierLocalModifierNode {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ModifierLocalMap IsEnabledMessage = ModifierLocalModifierNodeKt.IsEnabledMessageCompanion(TuplesKt.to(ScrollableKt.WakelockPlusApi(), Boolean.TRUE));

    public ModifierLocalScrollableContainerProvider(boolean z) {
        this.FlutterError = z;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final ModifierLocalMap getIsEnabledMessageCompanion() {
        return this.FlutterError ? this.IsEnabledMessage : ModifierLocalModifierNodeKt.ColorUtils();
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public final /* synthetic */ Object ColorUtilsCompanion(ModifierLocal modifierLocal) {
        return ModifierLocalModifierNode.CC.IsEnabledMessage(this, modifierLocal);
    }
}
