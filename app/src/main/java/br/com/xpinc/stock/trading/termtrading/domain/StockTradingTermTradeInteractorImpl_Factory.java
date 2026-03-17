package br.com.xpinc.stock.trading.termtrading.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingTermTradeInteractorImpl_Factory implements Factory<StockTradingTermTradeInteractorImpl> {
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<StockTradingTermTradeRepository> ColorUtilsCompanion;
    private final Provider<Resources> FlutterError;
    private final Provider<RemoteConfigRepository> IsEnabledMessage;
    private final Provider<Environments> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingTermTradeInteractorImpl_Factory(Provider<StockTradingTermTradeRepository> provider, Provider<Environments> provider2, Provider<Resources> provider3, Provider<RemoteConfigRepository> provider4) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessage = provider4;
    }

    private StockTradingTermTradeInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockTradingTermTradeInteractorImpl stockTradingTermTradeInteractorImpl = new StockTradingTermTradeInteractorImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApi + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTradeInteractorImpl;
    }

    public static StockTradingTermTradeInteractorImpl_Factory ColorUtilsCompanion(Provider<StockTradingTermTradeRepository> provider, Provider<Environments> provider2, Provider<Resources> provider3, Provider<RemoteConfigRepository> provider4) {
        int i = 2 % 2;
        StockTradingTermTradeInteractorImpl_Factory stockTradingTermTradeInteractorImpl_Factory = new StockTradingTermTradeInteractorImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtils + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTradeInteractorImpl_Factory;
    }
}
