package br.com.xpinc.stock.exchange.data.signalr;

import br.com.xpinc.mobile.commons.reporter.ReporterImpl;
import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ExchangeQuoteSignalRDataSourceImpl_Factory implements Factory<ExchangeQuoteSignalRDataSourceImpl> {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<SignalRConnectManager> ColorUtils;
    private final Provider<ExchangeQuoteService> ColorUtilsCompanion;
    private final Provider<Locale> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<ExchangeSecurityListService> IsEnabledMessageCompanion;
    private final Provider<Scheduler> WakelockPlusApi;
    private final Provider<ReporterImpl> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImplColorUtils = ColorUtils();
        int i4 = ToggleMessageCompanion + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return exchangeQuoteSignalRDataSourceImplColorUtils;
    }

    private ExchangeQuoteSignalRDataSourceImpl_Factory(Provider<ExchangeSecurityListService> provider, Provider<ExchangeQuoteService> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4, Provider<SignalRConnectManager> provider5, Provider<Locale> provider6, Provider<ReporterImpl> provider7) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.WakelockPlusApi = provider3;
        this.IsEnabledMessage = provider4;
        this.ColorUtils = provider5;
        this.FlutterError = provider6;
        this.WakelockPlusApiCompanion = provider7;
    }

    private ExchangeQuoteSignalRDataSourceImpl ColorUtils() {
        int i = 2 % 2;
        ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl = new ExchangeQuoteSignalRDataSourceImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApi.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get(), this.WakelockPlusApiCompanion.get());
        int i2 = ToggleMessageCompanion + 93;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return exchangeQuoteSignalRDataSourceImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static ExchangeQuoteSignalRDataSourceImpl_Factory FlutterError(Provider<ExchangeSecurityListService> provider, Provider<ExchangeQuoteService> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4, Provider<SignalRConnectManager> provider5, Provider<Locale> provider6, Provider<ReporterImpl> provider7) {
        int i = 2 % 2;
        ExchangeQuoteSignalRDataSourceImpl_Factory exchangeQuoteSignalRDataSourceImpl_Factory = new ExchangeQuoteSignalRDataSourceImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessageCompanion + 79;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return exchangeQuoteSignalRDataSourceImpl_Factory;
        }
        throw null;
    }
}
