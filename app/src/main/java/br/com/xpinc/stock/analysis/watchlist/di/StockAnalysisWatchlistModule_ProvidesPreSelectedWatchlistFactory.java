package br.com.xpinc.stock.analysis.watchlist.di;

import br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockAnalysisWatchlistModule_ProvidesPreSelectedWatchlistFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<StockAnalysisWatchlistActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.IsEnabledMessage.get());
        }
        IsEnabledMessageCompanion(this.IsEnabledMessage.get());
        throw null;
    }

    private static String IsEnabledMessageCompanion(StockAnalysisWatchlistActivity stockAnalysisWatchlistActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(StockAnalysisWatchlistModule.IsEnabledMessage(stockAnalysisWatchlistActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (String) objIsEnabledMessage;
        }
        int i4 = 81 / 0;
        return (String) objIsEnabledMessage;
    }
}
