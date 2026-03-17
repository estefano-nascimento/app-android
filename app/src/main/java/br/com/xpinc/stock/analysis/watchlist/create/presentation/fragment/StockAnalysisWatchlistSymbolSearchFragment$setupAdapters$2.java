package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment;

import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistSymbolSearchViewModel;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StockAnalysisWatchlistSymbolSearchFragment$setupAdapters$2 extends FunctionReferenceImpl implements Function0<List<? extends QuoteSearchItem>> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final List<QuoteSearchItem> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModel = (StockAnalysisWatchlistSymbolSearchViewModel) this.receiver;
        if (i3 == 0) {
            return stockAnalysisWatchlistSymbolSearchViewModel.FlutterError();
        }
        int i4 = 75 / 0;
        return stockAnalysisWatchlistSymbolSearchViewModel.FlutterError();
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ List<? extends QuoteSearchItem> invoke() {
        List<QuoteSearchItem> listIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            listIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 95 / 0;
        } else {
            listIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessageCompanion;
    }

    StockAnalysisWatchlistSymbolSearchFragment$setupAdapters$2(Object obj) {
        super(0, obj, StockAnalysisWatchlistSymbolSearchViewModel.class, "getSelectedList", "getSelectedList()Ljava/util/List;", 0);
    }
}
