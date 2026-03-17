package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.CrossAxisAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ParentDataModifierNode;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00038\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/foundation/layout/VerticalAlignNode;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/Alignment$Vertical;", "p0", "<init>", "(Landroidx/compose/ui/Alignment$Vertical;)V", "ColorUtils", "Landroidx/compose/ui/Alignment$Vertical;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VerticalAlignNode extends Modifier.Node implements ParentDataModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Alignment.Vertical IsEnabledMessage;

    public VerticalAlignNode(Alignment.Vertical vertical) {
        this.IsEnabledMessage = vertical;
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public final /* synthetic */ Object ColorUtils(Density density, Object obj) {
        RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
        if (rowColumnParentData == null) {
            rowColumnParentData = new RowColumnParentData(0.0f, false, null, 7, null);
        }
        CrossAxisAlignment.Companion companion = CrossAxisAlignment.INSTANCE;
        rowColumnParentData.ColorUtils = CrossAxisAlignment.Companion.FlutterError(this.IsEnabledMessage);
        return rowColumnParentData;
    }
}
