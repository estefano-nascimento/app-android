package br.com.xpinc.stock.analysis.watchlist.list.presentation.adapter;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.WatchlistItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/adapter/WatchlistViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/WatchlistItemView;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/WatchlistItemView;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/WatchlistItemView;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/WatchlistItemView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final WatchlistItemView IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchlistViewHolder(WatchlistItemView watchlistItemView) {
        super(watchlistItemView);
        Intrinsics.checkNotNullParameter(watchlistItemView, "");
        this.IsEnabledMessageCompanion = watchlistItemView;
    }

    public final WatchlistItemView IsEnabledMessageCompanion() {
        WatchlistItemView watchlistItemView;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            watchlistItemView = this.IsEnabledMessageCompanion;
            int i4 = 5 / 0;
        } else {
            watchlistItemView = this.IsEnabledMessageCompanion;
        }
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return watchlistItemView;
    }
}
