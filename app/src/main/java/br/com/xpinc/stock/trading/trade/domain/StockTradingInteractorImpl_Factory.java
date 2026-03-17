package br.com.xpinc.stock.trading.trade.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.trading.settings.data.StockTradingSettingsRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingInteractorImpl_Factory implements Factory<StockTradingInteractorImpl> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<ExchangeBookingDataSource> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<ExchangeQuoteDataSource> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<ExchangeOrderDataSource> IsEnabledMessageCompanion;
    private final Provider<Resources> ToggleMessage;
    private final Provider<StockTradingSettingsRepository> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingInteractorImpl stockTradingInteractorImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 111;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingInteractorImplColorUtilsCompanion;
        }
        throw null;
    }

    private StockTradingInteractorImpl_Factory(Provider<ExchangeQuoteDataSource> provider, Provider<ExchangeOrderDataSource> provider2, Provider<ExchangeBookingDataSource> provider3, Provider<StockTradingSettingsRepository> provider4, Provider<CustomerCache> provider5, Provider<Resources> provider6, Provider<String> provider7) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
        this.WakelockPlusApi = provider4;
        this.ColorUtilsCompanion = provider5;
        this.ToggleMessage = provider6;
        this.IsEnabledMessage = provider7;
    }

    private StockTradingInteractorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockTradingInteractorImpl stockTradingInteractorImpl = new StockTradingInteractorImpl(this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.WakelockPlusApi.get(), this.ColorUtilsCompanion.get(), this.ToggleMessage.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingInteractorImpl;
    }

    public static StockTradingInteractorImpl_Factory ColorUtilsCompanion(Provider<ExchangeQuoteDataSource> provider, Provider<ExchangeOrderDataSource> provider2, Provider<ExchangeBookingDataSource> provider3, Provider<StockTradingSettingsRepository> provider4, Provider<CustomerCache> provider5, Provider<Resources> provider6, Provider<String> provider7) {
        int i = 2 % 2;
        StockTradingInteractorImpl_Factory stockTradingInteractorImpl_Factory = new StockTradingInteractorImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingInteractorImpl_Factory;
    }
}
