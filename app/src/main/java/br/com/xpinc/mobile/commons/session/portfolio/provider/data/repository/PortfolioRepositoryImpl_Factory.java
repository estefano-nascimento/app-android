package br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.UserPortfolioAPIService;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.WlUserPortfolioAPIService;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PortfolioRepositoryImpl_Factory implements Factory<PortfolioRepositoryImpl> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<IReporter> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<FirebaseRemoteConfig> FlutterError;
    private final Provider<UserPortfolioAPIService> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<WlUserPortfolioAPIService> ToggleMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private PortfolioRepositoryImpl_Factory(Provider<UserPortfolioAPIService> provider, Provider<WlUserPortfolioAPIService> provider2, Provider<CustomerCache> provider3, Provider<Scheduler> provider4, Provider<IReporter> provider5, Provider<FirebaseRemoteConfig> provider6) {
        this.IsEnabledMessage = provider;
        this.ToggleMessage = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.ColorUtils = provider5;
        this.FlutterError = provider6;
    }

    private PortfolioRepositoryImpl FlutterError() {
        int i = 2 % 2;
        PortfolioRepositoryImpl portfolioRepositoryImpl = new PortfolioRepositoryImpl(this.IsEnabledMessage.get(), this.ToggleMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return portfolioRepositoryImpl;
    }

    public static PortfolioRepositoryImpl_Factory FlutterError(Provider<UserPortfolioAPIService> provider, Provider<WlUserPortfolioAPIService> provider2, Provider<CustomerCache> provider3, Provider<Scheduler> provider4, Provider<IReporter> provider5, Provider<FirebaseRemoteConfig> provider6) {
        int i = 2 % 2;
        PortfolioRepositoryImpl_Factory portfolioRepositoryImpl_Factory = new PortfolioRepositoryImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return portfolioRepositoryImpl_Factory;
        }
        throw null;
    }
}
