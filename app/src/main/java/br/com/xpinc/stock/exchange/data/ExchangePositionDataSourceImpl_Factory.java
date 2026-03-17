package br.com.xpinc.stock.exchange.data;

import android.content.res.Resources;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.service.ExchangeAveragePriceService;
import br.com.xpinc.stock.exchange.data.service.ExchangeBffService;
import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ExchangePositionDataSourceImpl_Factory implements Factory<ExchangePositionDataSourceImpl> {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final Provider<ExchangeAveragePriceService> ArtificialStackFrames;
    private final Provider<Environments> ColorUtils;
    private final Provider<ExchangeQuoteService> ColorUtilsCompanion;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Locale> IsEnabledMessageCompanion;
    private final Provider<Resources> Messages_gKt;
    private final Provider<RemoteConfigRepository> ToggleMessage;
    private final Provider<Scheduler> ToggleMessageCompanion;
    private final Provider<ExchangeBffService> WakelockPlusApi;
    private final Provider<ExchangeService> WakelockPlusApiCodec;
    private final Provider<CrashReporter> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ExchangePositionDataSourceImpl exchangePositionDataSourceImplIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        return exchangePositionDataSourceImplIsEnabledMessage;
    }

    private ExchangePositionDataSourceImpl_Factory(Provider<ExchangeService> provider, Provider<Resources> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4, Provider<ExchangeAveragePriceService> provider5, Provider<ExchangeBffService> provider6, Provider<Locale> provider7, Provider<CrashReporter> provider8, Provider<RemoteConfigRepository> provider9, Provider<CustomerCache> provider10, Provider<ExchangeQuoteService> provider11, Provider<Environments> provider12) {
        this.WakelockPlusApiCodec = provider;
        this.Messages_gKt = provider2;
        this.ToggleMessageCompanion = provider3;
        this.IsEnabledMessage = provider4;
        this.ArtificialStackFrames = provider5;
        this.WakelockPlusApi = provider6;
        this.IsEnabledMessageCompanion = provider7;
        this.WakelockPlusApiCompanion = provider8;
        this.ToggleMessage = provider9;
        this.FlutterError = provider10;
        this.ColorUtilsCompanion = provider11;
        this.ColorUtils = provider12;
    }

    private ExchangePositionDataSourceImpl IsEnabledMessage() {
        int i = 2 % 2;
        ExchangePositionDataSourceImpl exchangePositionDataSourceImpl = new ExchangePositionDataSourceImpl(this.WakelockPlusApiCodec.get(), this.Messages_gKt.get(), this.ToggleMessageCompanion.get(), this.IsEnabledMessage.get(), this.ArtificialStackFrames.get(), this.WakelockPlusApi.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApiCompanion.get(), this.ToggleMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return exchangePositionDataSourceImpl;
    }

    public static ExchangePositionDataSourceImpl_Factory ColorUtils(Provider<ExchangeService> provider, Provider<Resources> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4, Provider<ExchangeAveragePriceService> provider5, Provider<ExchangeBffService> provider6, Provider<Locale> provider7, Provider<CrashReporter> provider8, Provider<RemoteConfigRepository> provider9, Provider<CustomerCache> provider10, Provider<ExchangeQuoteService> provider11, Provider<Environments> provider12) {
        int i = 2 % 2;
        ExchangePositionDataSourceImpl_Factory exchangePositionDataSourceImpl_Factory = new ExchangePositionDataSourceImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 20 / 0;
        }
        return exchangePositionDataSourceImpl_Factory;
    }
}
