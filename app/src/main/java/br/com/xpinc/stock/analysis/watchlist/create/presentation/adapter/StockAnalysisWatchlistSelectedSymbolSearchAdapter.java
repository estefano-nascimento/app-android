package br.com.xpinc.stock.analysis.watchlist.create.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.adapter.StockAnalysisWatchlistSelectedSymbolSearchAdapter;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import com.dynatrace.android.callback.Callback;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001cB?\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\"\u0010\u000b\u001a\u001e\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\b\u0012\t\u0012\u00070\t¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\n2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R0\u0010\u0016\u001a\u001e\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\b\u0012\t\u0012\u00070\t¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSelectedSymbolSearchAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSelectedSymbolSearchAdapter$WatchlistSymbolPickedAdapterViewHolder;", "Lkotlin/Function0;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p0", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "", "", "p1", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/ViewGroup;", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSelectedSymbolSearchAdapter$WatchlistSymbolPickedAdapterViewHolder;", "getItemCount", "()I", "", "getItemId", "(I)J", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSelectedSymbolSearchAdapter$WatchlistSymbolPickedAdapterViewHolder;I)V", "Lkotlin/jvm/functions/Function0;", "FlutterError", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function2;", "WatchlistSymbolPickedAdapterViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistSelectedSymbolSearchAdapter extends RecyclerView.Adapter<WatchlistSymbolPickedAdapterViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<List<QuoteSearchItem>> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function2<QuoteSearchItem, Integer, Unit> ColorUtilsCompanion;

    public static final /* synthetic */ Function2 FlutterError(StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Function2<QuoteSearchItem, Integer, Unit> function2 = stockAnalysisWatchlistSelectedSymbolSearchAdapter.ColorUtilsCompanion;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return function2;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((WatchlistSymbolPickedAdapterViewHolder) viewHolder, i);
        int i5 = FlutterError + 47;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        WatchlistSymbolPickedAdapterViewHolder watchlistSymbolPickedAdapterViewHolderColorUtils = ColorUtils(viewGroup);
        if (i4 != 0) {
            return watchlistSymbolPickedAdapterViewHolderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StockAnalysisWatchlistSelectedSymbolSearchAdapter(Function0<? extends List<QuoteSearchItem>> function0, Function2<? super QuoteSearchItem, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function2, "");
        this.FlutterError = function0;
        this.ColorUtilsCompanion = function2;
    }

    private WatchlistSymbolPickedAdapterViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        StockAnalysisWatchlistNewSymbolPickedItemBinding stockAnalysisWatchlistNewSymbolPickedItemBindingColorUtilsCompanion = StockAnalysisWatchlistNewSymbolPickedItemBinding.ColorUtilsCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(stockAnalysisWatchlistNewSymbolPickedItemBindingColorUtilsCompanion, "");
        WatchlistSymbolPickedAdapterViewHolder watchlistSymbolPickedAdapterViewHolder = new WatchlistSymbolPickedAdapterViewHolder(this, stockAnalysisWatchlistNewSymbolPickedItemBindingColorUtilsCompanion);
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 74 / 0;
        }
        return watchlistSymbolPickedAdapterViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.invoke().size();
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.FlutterError.invoke().get(p0).hashCode();
            obj.hashCode();
            throw null;
        }
        long jHashCode = this.FlutterError.invoke().get(p0).hashCode();
        int i3 = FlutterError + 113;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return jHashCode;
        }
        obj.hashCode();
        throw null;
    }

    private void ColorUtilsCompanion(WatchlistSymbolPickedAdapterViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.FlutterError(this.FlutterError.invoke().get(p1), p0.getAdapterPosition());
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSelectedSymbolSearchAdapter$WatchlistSymbolPickedAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistNewSymbolPickedItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSelectedSymbolSearchAdapter;Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistNewSymbolPickedItemBinding;)V", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "", "p1", "", "FlutterError", "(Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;I)V", "ColorUtils", "Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistNewSymbolPickedItemBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class WatchlistSymbolPickedAdapterViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final StockAnalysisWatchlistNewSymbolPickedItemBinding IsEnabledMessage;
        final /* synthetic */ StockAnalysisWatchlistSelectedSymbolSearchAdapter FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WatchlistSymbolPickedAdapterViewHolder(StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter, StockAnalysisWatchlistNewSymbolPickedItemBinding stockAnalysisWatchlistNewSymbolPickedItemBinding) {
            super(stockAnalysisWatchlistNewSymbolPickedItemBinding.IsEnabledMessageCompanion());
            Intrinsics.checkNotNullParameter(stockAnalysisWatchlistNewSymbolPickedItemBinding, "");
            this.FlutterError = stockAnalysisWatchlistSelectedSymbolSearchAdapter;
            this.IsEnabledMessage = stockAnalysisWatchlistNewSymbolPickedItemBinding;
        }

        public final void FlutterError(final QuoteSearchItem p0, final int p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StockAnalysisWatchlistNewSymbolPickedItemBinding stockAnalysisWatchlistNewSymbolPickedItemBinding = this.IsEnabledMessage;
            final StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter = this.FlutterError;
            stockAnalysisWatchlistNewSymbolPickedItemBinding.IsEnabledMessage.setText(p0.getName());
            stockAnalysisWatchlistNewSymbolPickedItemBinding.IsEnabledMessageCompanion().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.adapter.StockAnalysisWatchlistSelectedSymbolSearchAdapter$WatchlistSymbolPickedAdapterViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 77;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    StockAnalysisWatchlistSelectedSymbolSearchAdapter.WatchlistSymbolPickedAdapterViewHolder.FlutterError(stockAnalysisWatchlistSelectedSymbolSearchAdapter, p0, p1, view);
                    int i5 = FlutterError + 67;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final void ColorUtilsCompanion(StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.checkNotNullParameter(stockAnalysisWatchlistSelectedSymbolSearchAdapter, "");
                Intrinsics.checkNotNullParameter(quoteSearchItem, "");
                StockAnalysisWatchlistSelectedSymbolSearchAdapter.FlutterError(stockAnalysisWatchlistSelectedSymbolSearchAdapter).invoke(quoteSearchItem, Integer.valueOf(i));
            } else {
                Intrinsics.checkNotNullParameter(stockAnalysisWatchlistSelectedSymbolSearchAdapter, "");
                Intrinsics.checkNotNullParameter(quoteSearchItem, "");
                StockAnalysisWatchlistSelectedSymbolSearchAdapter.FlutterError(stockAnalysisWatchlistSelectedSymbolSearchAdapter).invoke(quoteSearchItem, Integer.valueOf(i));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        private static /* synthetic */ void ColorUtils(StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i, View view) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 67;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Callback.onClick_enter(view);
            try {
                ColorUtilsCompanion(stockAnalysisWatchlistSelectedSymbolSearchAdapter, quoteSearchItem, i);
                Callback.onClick_exit();
                int i5 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void FlutterError(StockAnalysisWatchlistSelectedSymbolSearchAdapter stockAnalysisWatchlistSelectedSymbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i, View view) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            ColorUtils(stockAnalysisWatchlistSelectedSymbolSearchAdapter, quoteSearchItem, i, view);
            int i5 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        }
    }
}
