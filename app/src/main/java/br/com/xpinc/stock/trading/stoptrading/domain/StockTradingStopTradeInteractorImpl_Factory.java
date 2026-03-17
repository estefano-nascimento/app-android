package br.com.xpinc.stock.trading.stoptrading.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.trading.stoptrading.data.StockTradingStopTradeRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingStopTradeInteractorImpl_Factory implements Factory<StockTradingStopTradeInteractorImpl> {
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<Environments> ColorUtilsCompanion;
    private final Provider<StockTradingStopTradeRepository> FlutterError;
    private final Provider<Resources> IsEnabledMessage;
    private final Provider<RemoteConfigRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeInteractorImpl stockTradingStopTradeInteractorImplColorUtils = ColorUtils();
        int i4 = ColorUtils + 65;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeInteractorImplColorUtils;
    }

    private StockTradingStopTradeInteractorImpl_Factory(Provider<StockTradingStopTradeRepository> provider, Provider<RemoteConfigRepository> provider2, Provider<Resources> provider3, Provider<Environments> provider4) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtilsCompanion = provider4;
    }

    private StockTradingStopTradeInteractorImpl ColorUtils() {
        int i = 2 % 2;
        StockTradingStopTradeInteractorImpl stockTradingStopTradeInteractorImpl = new StockTradingStopTradeInteractorImpl(this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 95;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 62 / 0;
        }
        return stockTradingStopTradeInteractorImpl;
    }

    public static StockTradingStopTradeInteractorImpl_Factory FlutterError(Provider<StockTradingStopTradeRepository> provider, Provider<RemoteConfigRepository> provider2, Provider<Resources> provider3, Provider<Environments> provider4) {
        int i = 2 % 2;
        StockTradingStopTradeInteractorImpl_Factory stockTradingStopTradeInteractorImpl_Factory = new StockTradingStopTradeInteractorImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtils + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingStopTradeInteractorImpl_Factory;
    }
}
