package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAnalysisWatchlistSymbolSearchFragment_MembersInjector implements MembersInjector<StockAnalysisWatchlistSymbolSearchFragment> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static void ColorUtilsCompanion(StockAnalysisWatchlistSymbolSearchFragment stockAnalysisWatchlistSymbolSearchFragment, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        stockAnalysisWatchlistSymbolSearchFragment.reporter = iReporter;
        if (i3 != 0) {
            int i4 = 10 / 0;
        }
    }
}
