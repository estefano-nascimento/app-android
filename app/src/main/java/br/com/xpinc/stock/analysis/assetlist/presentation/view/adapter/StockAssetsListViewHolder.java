package br.com.xpinc.stock.analysis.assetlist.presentation.view.adapter;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/adapter/StockAssetsListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/StockAssetsListItemView;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/StockAssetsListItemView;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/StockAssetsListItemView;", "()Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/StockAssetsListItemView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAssetsListViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final StockAssetsListItemView ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StockAssetsListViewHolder(StockAssetsListItemView stockAssetsListItemView) {
        super(stockAssetsListItemView);
        Intrinsics.checkNotNullParameter(stockAssetsListItemView, "");
        this.ColorUtilsCompanion = stockAssetsListItemView;
    }

    public final StockAssetsListItemView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        StockAssetsListItemView stockAssetsListItemView = this.ColorUtilsCompanion;
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return stockAssetsListItemView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
