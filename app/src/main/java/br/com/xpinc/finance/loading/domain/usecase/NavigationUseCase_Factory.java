package br.com.xpinc.finance.loading.domain.usecase;

import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import br.com.xpinc.finance.loading.data.repository.ILoadingHomeRepository;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.InfoDigitalAccountProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class NavigationUseCase_Factory implements Factory<NavigationUseCase> {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<InfoDigitalAccountProvider> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<SchedulerFacade> FlutterError;
    private final Provider<IDigitalAccountFeatureToggle> IsEnabledMessage;
    private final Provider<ILoadingHomeRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        NavigationUseCase navigationUseCaseIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            navigationUseCaseIsEnabledMessage = IsEnabledMessage();
            int i3 = 26 / 0;
        } else {
            navigationUseCaseIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ToggleMessageCompanion + 121;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return navigationUseCaseIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private NavigationUseCase_Factory(Provider<InfoDigitalAccountProvider> provider, Provider<ILoadingHomeRepository> provider2, Provider<SchedulerFacade> provider3, Provider<IDigitalAccountFeatureToggle> provider4, Provider<CustomerCache> provider5) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessage = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private NavigationUseCase IsEnabledMessage() {
        int i = 2 % 2;
        NavigationUseCase navigationUseCase = new NavigationUseCase(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = Messages_gKt + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return navigationUseCase;
    }

    public static NavigationUseCase_Factory ColorUtilsCompanion(Provider<InfoDigitalAccountProvider> provider, Provider<ILoadingHomeRepository> provider2, Provider<SchedulerFacade> provider3, Provider<IDigitalAccountFeatureToggle> provider4, Provider<CustomerCache> provider5) {
        int i = 2 % 2;
        NavigationUseCase_Factory navigationUseCase_Factory = new NavigationUseCase_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return navigationUseCase_Factory;
    }
}
