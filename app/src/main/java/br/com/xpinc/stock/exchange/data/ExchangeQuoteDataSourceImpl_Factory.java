package br.com.xpinc.stock.exchange.data;

import android.content.res.Resources;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.service.ExchangeBffService;
import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource;
import dagger.internal.Factory;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ExchangeQuoteDataSourceImpl_Factory implements Factory<ExchangeQuoteDataSourceImpl> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final Provider<RemoteConfigRepository> ColorUtils;
    private final Provider<Resources> ColorUtilsCompanion;
    private final Provider<ExchangeQuoteSignalRDataSource> FlutterError;
    private final Provider<ExchangeBffService> IsEnabledMessage;
    private final Provider<Locale> IsEnabledMessageCompanion;
    private final Provider<ExchangeService> ToggleMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImplColorUtils;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            exchangeQuoteDataSourceImplColorUtils = ColorUtils();
            int i3 = 83 / 0;
        } else {
            exchangeQuoteDataSourceImplColorUtils = ColorUtils();
        }
        int i4 = WakelockPlusApi + 119;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return exchangeQuoteDataSourceImplColorUtils;
    }

    private ExchangeQuoteDataSourceImpl_Factory(Provider<ExchangeService> provider, Provider<Resources> provider2, Provider<Locale> provider3, Provider<ExchangeBffService> provider4, Provider<RemoteConfigRepository> provider5, Provider<ExchangeQuoteSignalRDataSource> provider6) {
        this.ToggleMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.IsEnabledMessage = provider4;
        this.ColorUtils = provider5;
        this.FlutterError = provider6;
    }

    private ExchangeQuoteDataSourceImpl ColorUtils() {
        int i = 2 % 2;
        ExchangeQuoteDataSourceImpl exchangeQuoteDataSourceImpl = new ExchangeQuoteDataSourceImpl(this.ToggleMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = WakelockPlusApi + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return exchangeQuoteDataSourceImpl;
    }

    public static ExchangeQuoteDataSourceImpl_Factory FlutterError(Provider<ExchangeService> provider, Provider<Resources> provider2, Provider<Locale> provider3, Provider<ExchangeBffService> provider4, Provider<RemoteConfigRepository> provider5, Provider<ExchangeQuoteSignalRDataSource> provider6) {
        int i = 2 % 2;
        ExchangeQuoteDataSourceImpl_Factory exchangeQuoteDataSourceImpl_Factory = new ExchangeQuoteDataSourceImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return exchangeQuoteDataSourceImpl_Factory;
    }
}
