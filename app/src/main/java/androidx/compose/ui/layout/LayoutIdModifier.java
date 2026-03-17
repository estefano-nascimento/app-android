package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ParentDataModifierNode;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\t\u001a\u0004\u0018\u00010\u0004*\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\u00020\u00048\u0017@QX\u0096\f¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/ui/layout/LayoutIdModifier;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/layout/LayoutIdParentData;", "Landroidx/compose/ui/Modifier$Node;", "", "p0", "<init>", "(Ljava/lang/Object;)V", "Landroidx/compose/ui/unit/Density;", "ColorUtils", "(Landroidx/compose/ui/unit/Density;Ljava/lang/Object;)Ljava/lang/Object;", "FlutterError", "Ljava/lang/Object;", "IsEnabledMessage", "()Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayoutIdModifier extends Modifier.Node implements ParentDataModifierNode, LayoutIdParentData {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Object IsEnabledMessage;

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public final Object ColorUtils(Density density, Object obj) {
        return this;
    }

    public LayoutIdModifier(Object obj) {
        this.IsEnabledMessage = obj;
    }

    @Override // androidx.compose.ui.layout.LayoutIdParentData
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final Object getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
