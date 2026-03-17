package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicWatchlistEmptyStateBinding;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/WatchlistEmptyStateViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/WatchListEmptyStateViewHolder;", "<init>", "()V", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p0", "p1", "", "p2", "", "p3", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/WatchListEmptyStateViewHolder;)V", "Landroid/view/ViewGroup;", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/WatchListEmptyStateViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistEmptyStateViewRenderer extends ViewRenderer<WatchListEmptyStateViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public WatchlistEmptyStateViewRenderer() {
        super(DynamicComponent.ArtificialStackFrames.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WatchListEmptyStateViewHolder watchListEmptyStateViewHolderColorUtils = ColorUtils(viewGroup);
        int i4 = FlutterError + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return watchListEmptyStateViewHolderColorUtils;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void IsEnabledMessageCompanion(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage(simpleVO, (WatchListEmptyStateViewHolder) viewHolder);
        int i5 = FlutterError + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static void IsEnabledMessage(SimpleVO simpleVO, WatchListEmptyStateViewHolder watchListEmptyStateViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(watchListEmptyStateViewHolder, "");
        watchListEmptyStateViewHolder.ColorUtils().ColorUtils(simpleVO);
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
    }

    private static WatchListEmptyStateViewHolder ColorUtils(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object systemService = p0.getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingInflate, "");
        WatchListEmptyStateViewHolder watchListEmptyStateViewHolder = new WatchListEmptyStateViewHolder((ViewDynamicWatchlistEmptyStateBinding) viewDataBindingInflate);
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchListEmptyStateViewHolder;
    }
}
