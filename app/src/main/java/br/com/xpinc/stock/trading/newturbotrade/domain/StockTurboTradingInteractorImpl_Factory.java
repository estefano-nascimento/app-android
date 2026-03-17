package br.com.xpinc.stock.trading.newturbotrade.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepository;
import br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTradingTermRepository;
import br.com.xpinc.stock.trading.settings.data.StockTradingSettingsRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingInteractorImpl_Factory implements Factory<StockTurboTradingInteractorImpl> {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCodec;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<ExchangeQuoteDataSource> ColorUtilsCompanion;
    private final Provider<ExchangeOrderDataSource> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<ExchangeBookingDataSource> IsEnabledMessageCompanion;
    private final Provider<StockTradingTermRepository> Messages_gKt;
    private final Provider<StockTurboTradingRepository> ToggleMessage;
    private final Provider<Resources> ToggleMessageCompanion;
    private final Provider<RemoteConfigRepository> WakelockPlusApi;
    private final Provider<StockTradingSettingsRepository> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 105;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingInteractorImpl stockTurboTradingInteractorImplColorUtils = ColorUtils();
        int i4 = ArtificialStackFrames + 95;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return stockTurboTradingInteractorImplColorUtils;
    }

    private StockTurboTradingInteractorImpl_Factory(Provider<ExchangeQuoteDataSource> provider, Provider<ExchangeOrderDataSource> provider2, Provider<ExchangeBookingDataSource> provider3, Provider<StockTradingSettingsRepository> provider4, Provider<CustomerCache> provider5, Provider<Resources> provider6, Provider<StockTradingTermRepository> provider7, Provider<StockTurboTradingRepository> provider8, Provider<RemoteConfigRepository> provider9, Provider<String> provider10) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.WakelockPlusApiCompanion = provider4;
        this.ColorUtils = provider5;
        this.ToggleMessageCompanion = provider6;
        this.Messages_gKt = provider7;
        this.ToggleMessage = provider8;
        this.WakelockPlusApi = provider9;
        this.IsEnabledMessage = provider10;
    }

    private StockTurboTradingInteractorImpl ColorUtils() {
        int i = 2 % 2;
        StockTurboTradingInteractorImpl stockTurboTradingInteractorImpl = new StockTurboTradingInteractorImpl(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApiCompanion.get(), this.ColorUtils.get(), this.ToggleMessageCompanion.get(), this.Messages_gKt.get(), this.ToggleMessage.get(), this.WakelockPlusApi.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApiCodec + 37;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 51 / 0;
        }
        return stockTurboTradingInteractorImpl;
    }

    public static StockTurboTradingInteractorImpl_Factory FlutterError(Provider<ExchangeQuoteDataSource> provider, Provider<ExchangeOrderDataSource> provider2, Provider<ExchangeBookingDataSource> provider3, Provider<StockTradingSettingsRepository> provider4, Provider<CustomerCache> provider5, Provider<Resources> provider6, Provider<StockTradingTermRepository> provider7, Provider<StockTurboTradingRepository> provider8, Provider<RemoteConfigRepository> provider9, Provider<String> provider10) {
        int i = 2 % 2;
        StockTurboTradingInteractorImpl_Factory stockTurboTradingInteractorImpl_Factory = new StockTurboTradingInteractorImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 10 / 0;
        }
        return stockTurboTradingInteractorImpl_Factory;
    }
}
