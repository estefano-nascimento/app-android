package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ParentDataModifierNode;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u00058\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/foundation/layout/BoxChildDataNode;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/Alignment;", "p0", "", "p1", "<init>", "(Landroidx/compose/ui/Alignment;Z)V", "ColorUtils", "Landroidx/compose/ui/Alignment;", "IsEnabledMessage", "FlutterError", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class BoxChildDataNode extends Modifier.Node implements ParentDataModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Alignment IsEnabledMessage;
    boolean FlutterError;

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public final /* bridge */ /* synthetic */ Object ColorUtils(Density density, Object obj) {
        return this;
    }

    public BoxChildDataNode(Alignment alignment, boolean z) {
        this.IsEnabledMessage = alignment;
        this.FlutterError = z;
    }
}
