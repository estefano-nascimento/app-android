package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment;

import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistSymbolSearchViewModel;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StockAnalysisWatchlistSymbolSearchFragment$setupAdapters$1 extends FunctionReferenceImpl implements Function0<List<? extends QuoteSearchItem>> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final List<QuoteSearchItem> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<QuoteSearchItem> listFlutterError = ((StockAnalysisWatchlistSymbolSearchViewModel) this.receiver).FlutterError();
        int i4 = ColorUtilsCompanion + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return listFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ List<? extends QuoteSearchItem> invoke() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<QuoteSearchItem> listFlutterError = FlutterError();
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listFlutterError;
    }

    StockAnalysisWatchlistSymbolSearchFragment$setupAdapters$1(Object obj) {
        super(0, obj, StockAnalysisWatchlistSymbolSearchViewModel.class, "getSelectedList", "getSelectedList()Ljava/util/List;", 0);
    }
}
