package br.com.xp.carteira.domain;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class XPCleanUserSessionUseCase_Factory implements Factory<XPCleanUserSessionUseCase> {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<ExchangeOrderDataSource> ColorUtilsCompanion;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<CompositeDisposable> IsEnabledMessage;
    private final Provider<ExchangeQuoteDataSource> IsEnabledMessageCompanion;
    private final Provider<IReporter> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        XPCleanUserSessionUseCase xPCleanUserSessionUseCaseColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessageCompanion + 11;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return xPCleanUserSessionUseCaseColorUtilsCompanion;
    }

    private XPCleanUserSessionUseCase_Factory(Provider<CustomerCache> provider, Provider<ExchangeOrderDataSource> provider2, Provider<ExchangeQuoteDataSource> provider3, Provider<IReporter> provider4, Provider<Scheduler> provider5, Provider<CompositeDisposable> provider6) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.WakelockPlusApi = provider4;
        this.ColorUtils = provider5;
        this.IsEnabledMessage = provider6;
    }

    private XPCleanUserSessionUseCase ColorUtilsCompanion() {
        int i = 2 % 2;
        XPCleanUserSessionUseCase xPCleanUserSessionUseCase = new XPCleanUserSessionUseCase(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApi.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessage + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return xPCleanUserSessionUseCase;
    }

    public static XPCleanUserSessionUseCase_Factory ColorUtilsCompanion(Provider<CustomerCache> provider, Provider<ExchangeOrderDataSource> provider2, Provider<ExchangeQuoteDataSource> provider3, Provider<IReporter> provider4, Provider<Scheduler> provider5, Provider<CompositeDisposable> provider6) {
        int i = 2 % 2;
        XPCleanUserSessionUseCase_Factory xPCleanUserSessionUseCase_Factory = new XPCleanUserSessionUseCase_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessage + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 69 / 0;
        }
        return xPCleanUserSessionUseCase_Factory;
    }
}
