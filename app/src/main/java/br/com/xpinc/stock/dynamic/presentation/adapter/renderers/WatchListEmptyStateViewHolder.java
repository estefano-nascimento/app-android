package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicWatchlistEmptyStateBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/WatchListEmptyStateViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicWatchlistEmptyStateBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicWatchlistEmptyStateBinding;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicWatchlistEmptyStateBinding;", "ColorUtils", "()Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicWatchlistEmptyStateBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchListEmptyStateViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewDynamicWatchlistEmptyStateBinding IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchListEmptyStateViewHolder(ViewDynamicWatchlistEmptyStateBinding viewDynamicWatchlistEmptyStateBinding) {
        super(viewDynamicWatchlistEmptyStateBinding.getRoot());
        Intrinsics.checkNotNullParameter(viewDynamicWatchlistEmptyStateBinding, "");
        this.IsEnabledMessage = viewDynamicWatchlistEmptyStateBinding;
    }

    public final ViewDynamicWatchlistEmptyStateBinding ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ViewDynamicWatchlistEmptyStateBinding viewDynamicWatchlistEmptyStateBinding = this.IsEnabledMessage;
        int i4 = i3 + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return viewDynamicWatchlistEmptyStateBinding;
        }
        obj.hashCode();
        throw null;
    }
}
