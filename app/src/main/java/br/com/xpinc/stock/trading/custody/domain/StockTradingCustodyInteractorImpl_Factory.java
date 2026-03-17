package br.com.xpinc.stock.trading.custody.domain;

import android.content.res.Resources;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangePositionDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSource;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingCustodyInteractorImpl_Factory implements Factory<StockTradingCustodyInteractorImpl> {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<ExchangeOrderDataSource> ColorUtils;
    private final Provider<ExchangeBookingDataSource> ColorUtilsCompanion;
    private final Provider<ExchangePositionDataSource> FlutterError;
    private final Provider<ExchangeQuoteDataSource> IsEnabledMessage;
    private final Provider<ExchangeSecurityListDataSource> IsEnabledMessageCompanion;
    private final Provider<RemoteConfigRepository> Messages_gKt;
    private final Provider<String> ToggleMessage;
    private final Provider<Resources> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingCustodyInteractorImpl_Factory(Provider<ExchangeOrderDataSource> provider, Provider<ExchangeBookingDataSource> provider2, Provider<String> provider3, Provider<Resources> provider4, Provider<RemoteConfigRepository> provider5, Provider<ExchangePositionDataSource> provider6, Provider<ExchangeSecurityListDataSource> provider7, Provider<ExchangeQuoteDataSource> provider8) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.ToggleMessage = provider3;
        this.ToggleMessageCompanion = provider4;
        this.Messages_gKt = provider5;
        this.FlutterError = provider6;
        this.IsEnabledMessageCompanion = provider7;
        this.IsEnabledMessage = provider8;
    }

    private StockTradingCustodyInteractorImpl FlutterError() {
        int i = 2 % 2;
        StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl = new StockTradingCustodyInteractorImpl(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.ToggleMessage.get(), this.ToggleMessageCompanion.get(), this.Messages_gKt.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApi + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingCustodyInteractorImpl;
    }

    public static StockTradingCustodyInteractorImpl_Factory ColorUtils(Provider<ExchangeOrderDataSource> provider, Provider<ExchangeBookingDataSource> provider2, Provider<String> provider3, Provider<Resources> provider4, Provider<RemoteConfigRepository> provider5, Provider<ExchangePositionDataSource> provider6, Provider<ExchangeSecurityListDataSource> provider7, Provider<ExchangeQuoteDataSource> provider8) {
        int i = 2 % 2;
        StockTradingCustodyInteractorImpl_Factory stockTradingCustodyInteractorImpl_Factory = new StockTradingCustodyInteractorImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = WakelockPlusApiCompanion + 69;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 88 / 0;
        }
        return stockTradingCustodyInteractorImpl_Factory;
    }
}
