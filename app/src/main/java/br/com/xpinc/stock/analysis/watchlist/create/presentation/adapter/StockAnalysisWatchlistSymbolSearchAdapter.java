package br.com.xpinc.stock.analysis.watchlist.create.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.adapter.StockAnalysisWatchlistSymbolSearchAdapter;
import br.com.xpinc.stock.commons.extensions.StringExtensionsKt;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001&BQ\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u00152\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\u00152\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b0\u001d¢\u0006\u0004\b\u0016\u0010\u001eJ\r\u0010\u0011\u001a\u00020\u0015¢\u0006\u0004\b\u0011\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b \u0010!R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R&\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R&\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSymbolSearchAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSymbolSearchAdapter$WatchlistSymbolAdapterViewHolder;", "Lkotlin/Function0;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p0", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "p1", "Lio/reactivex/subjects/PublishSubject;", "Lkotlin/Pair;", "", "p2", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/util/ArrayList;Lio/reactivex/subjects/PublishSubject;)V", "Landroid/view/ViewGroup;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSymbolSearchAdapter$WatchlistSymbolAdapterViewHolder;", "getItemCount", "()I", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSymbolSearchAdapter$WatchlistSymbolAdapterViewHolder;I)V", "IsEnabledMessage", "(Ljava/util/List;)V", "", "getItemId", "(I)J", "Lio/reactivex/Observable;", "()Lio/reactivex/Observable;", "()V", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;)V", "Lkotlin/jvm/functions/Function0;", "Ljava/util/ArrayList;", "FlutterError", "Lio/reactivex/subjects/PublishSubject;", "WatchlistSymbolAdapterViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistSymbolSearchAdapter extends RecyclerView.Adapter<WatchlistSymbolAdapterViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ArrayList<QuoteSearchItem> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PublishSubject<Pair<QuoteSearchItem, Integer>> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<List<QuoteSearchItem>> ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = (~(i2 | i3)) | i4;
        int i8 = i3 | i2 | i4;
        int i9 = ~i2;
        int i10 = i2 + i4 + i5 + ((-421447895) * i) + ((-859425246) * i6);
        int i11 = i10 * i10;
        int i12 = (i2 * (-629045104)) + 1817116672 + ((-629045104) * i4) + (i7 * (-1407420559)) + ((-1407420559) * i8) + (1407420559 * i9) + ((-2036465664) * i5) + ((-2125594624) * i) + (888930304 * i6) + (441384960 * i11);
        int i13 = (i2 * 1303038832) + 2077918271 + (i4 * 1303038832) + (i7 * (-49)) + (i8 * (-49)) + (i9 * 49) + (i5 * 1303038783) + (i * 1583617559) + (i6 * (-1102559138)) + (i11 * 510722048);
        return i12 + ((i13 * i13) * 607191040) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public static final /* synthetic */ Function0 ColorUtilsCompanion(StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function0<List<QuoteSearchItem>> function0 = stockAnalysisWatchlistSymbolSearchAdapter.ColorUtilsCompanion;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public static final /* synthetic */ PublishSubject IsEnabledMessageCompanion(StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Pair<QuoteSearchItem, Integer>> publishSubject = stockAnalysisWatchlistSymbolSearchAdapter.IsEnabledMessage;
        if (i3 == 0) {
            return publishSubject;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter = (StockAnalysisWatchlistSymbolSearchAdapter) objArr[0];
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatchlistSymbolAdapterViewHolder watchlistSymbolAdapterViewHolderIsEnabledMessageCompanion = stockAnalysisWatchlistSymbolSearchAdapter.IsEnabledMessageCompanion(viewGroup);
        int i4 = ColorUtils + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistSymbolAdapterViewHolderIsEnabledMessageCompanion;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((WatchlistSymbolAdapterViewHolder) viewHolder, i);
        int i5 = ColorUtils + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockAnalysisWatchlistSymbolSearchAdapter(Function0 function0, ArrayList arrayList, PublishSubject publishSubject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        arrayList = (i & 2) != 0 ? new ArrayList() : arrayList;
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessageCompanion + 7;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                publishSubject = PublishSubject.IsEnabledMessage();
                int i3 = 2 % 2;
            } else {
                PublishSubject.IsEnabledMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        this(function0, arrayList, publishSubject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private StockAnalysisWatchlistSymbolSearchAdapter(Function0<? extends List<QuoteSearchItem>> function0, ArrayList<QuoteSearchItem> arrayList, PublishSubject<Pair<QuoteSearchItem, Integer>> publishSubject) {
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        this.ColorUtilsCompanion = function0;
        this.ColorUtils = arrayList;
        this.IsEnabledMessage = publishSubject;
    }

    private WatchlistSymbolAdapterViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        StockAnalysisWatchlistNewSymbolItemBinding stockAnalysisWatchlistNewSymbolItemBindingColorUtilsCompanion = StockAnalysisWatchlistNewSymbolItemBinding.ColorUtilsCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(stockAnalysisWatchlistNewSymbolItemBindingColorUtilsCompanion, "");
        WatchlistSymbolAdapterViewHolder watchlistSymbolAdapterViewHolder = new WatchlistSymbolAdapterViewHolder(this, stockAnalysisWatchlistNewSymbolItemBindingColorUtilsCompanion);
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return watchlistSymbolAdapterViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ColorUtils.size();
            obj.hashCode();
            throw null;
        }
        int size = this.ColorUtils.size();
        int i3 = ColorUtils + 111;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return size;
        }
        throw null;
    }

    private void ColorUtilsCompanion(WatchlistSymbolAdapterViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        QuoteSearchItem quoteSearchItem = this.ColorUtils.get(p1);
        Intrinsics.checkNotNullExpressionValue(quoteSearchItem, "");
        p0.ColorUtils(quoteSearchItem, p1);
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter = (StockAnalysisWatchlistSymbolSearchAdapter) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            stockAnalysisWatchlistSymbolSearchAdapter.ColorUtils.addAll(list);
            stockAnalysisWatchlistSymbolSearchAdapter.notifyDataSetChanged();
            int i3 = 14 / 0;
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            stockAnalysisWatchlistSymbolSearchAdapter.ColorUtils.addAll(list);
            stockAnalysisWatchlistSymbolSearchAdapter.notifyDataSetChanged();
        }
        int i4 = ColorUtils + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final Observable<Pair<QuoteSearchItem, Integer>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        PublishSubject<Pair<QuoteSearchItem, Integer>> publishSubject = this.IsEnabledMessage;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.clear();
            notifyDataSetChanged();
            throw null;
        }
        this.ColorUtils.clear();
        notifyDataSetChanged();
        int i3 = IsEnabledMessageCompanion + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void ColorUtils(QuoteSearchItem p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int iIndexOf = this.ColorUtils.indexOf(p0);
        if (iIndexOf != -1) {
            int i4 = ColorUtils + 41;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            notifyItemChanged(iIndexOf);
            if (i5 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSymbolSearchAdapter$WatchlistSymbolAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistNewSymbolItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/adapter/StockAnalysisWatchlistSymbolSearchAdapter;Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistNewSymbolItemBinding;)V", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "", "p1", "", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;I)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/analysis/watchlist/create/databinding/StockAnalysisWatchlistNewSymbolItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class WatchlistSymbolAdapterViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final StockAnalysisWatchlistNewSymbolItemBinding ColorUtils;
        final /* synthetic */ StockAnalysisWatchlistSymbolSearchAdapter FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WatchlistSymbolAdapterViewHolder(StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter, StockAnalysisWatchlistNewSymbolItemBinding stockAnalysisWatchlistNewSymbolItemBinding) {
            super(stockAnalysisWatchlistNewSymbolItemBinding.IsEnabledMessageCompanion());
            Intrinsics.checkNotNullParameter(stockAnalysisWatchlistNewSymbolItemBinding, "");
            this.FlutterError = stockAnalysisWatchlistSymbolSearchAdapter;
            this.ColorUtils = stockAnalysisWatchlistNewSymbolItemBinding;
        }

        public final void ColorUtils(final QuoteSearchItem p0, final int p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StockAnalysisWatchlistNewSymbolItemBinding stockAnalysisWatchlistNewSymbolItemBinding = this.ColorUtils;
            final StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter = this.FlutterError;
            SomaTextView somaTextView = stockAnalysisWatchlistNewSymbolItemBinding.ColorUtilsCompanion;
            String description = p0.getDescription();
            somaTextView.setText(description != null ? StringExtensionsKt.ColorUtilsCompanion(description) : null);
            stockAnalysisWatchlistNewSymbolItemBinding.FlutterError.setText(p0.getName());
            SomaCheckBox somaCheckBox = stockAnalysisWatchlistNewSymbolItemBinding.IsEnabledMessage;
            Iterable iterable = (Iterable) StockAnalysisWatchlistSymbolSearchAdapter.ColorUtilsCompanion(stockAnalysisWatchlistSymbolSearchAdapter).invoke();
            boolean z = false;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int i2 = IsEnabledMessageCompanion + 17;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    if (Intrinsics.areEqual(((QuoteSearchItem) it.next()).getName(), p0.getName())) {
                        z = true;
                        break;
                    }
                }
            } else {
                int i4 = ColorUtils + 65;
                int i5 = i4 % 128;
                IsEnabledMessageCompanion = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 67;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            }
            somaCheckBox.setChecked(z);
            stockAnalysisWatchlistNewSymbolItemBinding.IsEnabledMessageCompanion().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.adapter.StockAnalysisWatchlistSymbolSearchAdapter$WatchlistSymbolAdapterViewHolder$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i9 = 2 % 2;
                    int i10 = IsEnabledMessage + 21;
                    FlutterError = i10 % 128;
                    Object obj = null;
                    if (i10 % 2 != 0) {
                        StockAnalysisWatchlistSymbolSearchAdapter.WatchlistSymbolAdapterViewHolder.ColorUtils(stockAnalysisWatchlistSymbolSearchAdapter, p0, p1, view);
                        throw null;
                    }
                    StockAnalysisWatchlistSymbolSearchAdapter.WatchlistSymbolAdapterViewHolder.ColorUtils(stockAnalysisWatchlistSymbolSearchAdapter, p0, p1, view);
                    int i11 = IsEnabledMessage + 39;
                    FlutterError = i11 % 128;
                    if (i11 % 2 == 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
            });
        }

        private static final void ColorUtilsCompanion(StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(stockAnalysisWatchlistSymbolSearchAdapter, "");
            Intrinsics.checkNotNullParameter(quoteSearchItem, "");
            StockAnalysisWatchlistSymbolSearchAdapter.IsEnabledMessageCompanion(stockAnalysisWatchlistSymbolSearchAdapter).onNext(new Pair(quoteSearchItem, Integer.valueOf(i)));
            int i3 = IsEnabledMessageCompanion + 57;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 84 / 0;
            }
        }

        /* JADX WARN: Finally extract failed */
        private static /* synthetic */ void IsEnabledMessageCompanion(StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i, View view) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 33;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Callback.onClick_enter(view);
            try {
                if (i4 != 0) {
                    ColorUtilsCompanion(stockAnalysisWatchlistSymbolSearchAdapter, quoteSearchItem, i);
                    Callback.onClick_exit();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ColorUtilsCompanion(stockAnalysisWatchlistSymbolSearchAdapter, quoteSearchItem, i);
                Callback.onClick_exit();
                int i5 = IsEnabledMessageCompanion + 9;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 65 / 0;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void ColorUtils(StockAnalysisWatchlistSymbolSearchAdapter stockAnalysisWatchlistSymbolSearchAdapter, QuoteSearchItem quoteSearchItem, int i, View view) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 73;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            IsEnabledMessageCompanion(stockAnalysisWatchlistSymbolSearchAdapter, quoteSearchItem, i, view);
            if (i4 != 0) {
                int i5 = 81 / 0;
            }
            int i6 = ColorUtils + 77;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public final void IsEnabledMessage(List<QuoteSearchItem> p0) {
        ColorUtilsCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1790584748, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1790584748, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this, p0}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ColorUtilsCompanion(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1490598190, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1490598189, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this, viewGroup, Integer.valueOf(i)}, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        long j = p0;
        if (i2 % 2 != 0) {
            int i4 = 50 / 0;
        }
        int i5 = i3 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }
}
