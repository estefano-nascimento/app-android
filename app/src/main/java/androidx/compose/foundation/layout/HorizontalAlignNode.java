package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.CrossAxisAlignment;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ParentDataModifierNode;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00038\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/foundation/layout/HorizontalAlignNode;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/Alignment$Horizontal;", "p0", "<init>", "(Landroidx/compose/ui/Alignment$Horizontal;)V", "IsEnabledMessage", "Landroidx/compose/ui/Alignment$Horizontal;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HorizontalAlignNode extends Modifier.Node implements ParentDataModifierNode {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Alignment.Horizontal FlutterError;

    public HorizontalAlignNode(Alignment.Horizontal horizontal) {
        this.FlutterError = horizontal;
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public final /* synthetic */ Object ColorUtils(Density density, Object obj) {
        RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
        if (rowColumnParentData == null) {
            rowColumnParentData = new RowColumnParentData(0.0f, false, null, 7, null);
        }
        CrossAxisAlignment.Companion companion = CrossAxisAlignment.INSTANCE;
        rowColumnParentData.ColorUtils = CrossAxisAlignment.Companion.ColorUtils(this.FlutterError);
        return rowColumnParentData;
    }
}
