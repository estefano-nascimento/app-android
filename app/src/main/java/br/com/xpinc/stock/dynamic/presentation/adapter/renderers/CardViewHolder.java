package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPDynamicCardStock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/CardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicCardStock;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/component/XPDynamicCardStock;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicCardStock;", "()Lbr/com/xpinc/stock/dynamic/component/XPDynamicCardStock;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final XPDynamicCardStock ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardViewHolder(XPDynamicCardStock xPDynamicCardStock) {
        super(xPDynamicCardStock);
        Intrinsics.checkNotNullParameter(xPDynamicCardStock, "");
        this.ColorUtils = xPDynamicCardStock;
    }

    public final XPDynamicCardStock IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        XPDynamicCardStock xPDynamicCardStock = this.ColorUtils;
        int i4 = i3 + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return xPDynamicCardStock;
        }
        throw null;
    }
}
