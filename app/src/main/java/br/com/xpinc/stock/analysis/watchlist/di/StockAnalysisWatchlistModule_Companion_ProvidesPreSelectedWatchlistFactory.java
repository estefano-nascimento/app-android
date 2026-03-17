package br.com.xpinc.stock.analysis.watchlist.di;

import br.com.xpinc.stock.analysis.watchlist.di.StockAnalysisWatchlistModule;
import br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockAnalysisWatchlistModule_Companion_ProvidesPreSelectedWatchlistFactory implements Factory<String> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<StockAnalysisWatchlistActivity> ColorUtilsCompanion;
    private final StockAnalysisWatchlistModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strFlutterError;
    }

    private String FlutterError() {
        String strColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            strColorUtils = ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
            int i3 = 10 / 0;
        } else {
            strColorUtils = ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        }
        int i4 = IsEnabledMessage + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtils(StockAnalysisWatchlistModule.Companion companion, StockAnalysisWatchlistActivity stockAnalysisWatchlistActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(stockAnalysisWatchlistActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (String) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
