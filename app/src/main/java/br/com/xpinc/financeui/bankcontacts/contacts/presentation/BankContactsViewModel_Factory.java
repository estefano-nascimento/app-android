package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import br.com.xpinc.finance.remoteconfig.transfer.IBetweenMyAccountsFeatureToggle;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.IBankContactsInteractor;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics.IBankContactsAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactsViewModel_Factory implements Factory<BankContactsViewModel> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private final Provider<IBankContactsInteractor> ColorUtils;
    private final Provider<IBankContactsAnalytics> ColorUtilsCompanion;
    private final Provider<IBetweenMyAccountsFeatureToggle> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<SchedulerFacade> IsEnabledMessageCompanion;
    private final Provider<IBankContactsUIModel> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        BankContactsViewModel bankContactsViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 57;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return bankContactsViewModelColorUtilsCompanion;
    }

    private BankContactsViewModel_Factory(Provider<IBankContactsInteractor> provider, Provider<IBankContactsUIModel> provider2, Provider<SchedulerFacade> provider3, Provider<IReporter> provider4, Provider<IBankContactsAnalytics> provider5, Provider<IBetweenMyAccountsFeatureToggle> provider6) {
        this.ColorUtils = provider;
        this.WakelockPlusApiCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.IsEnabledMessage = provider4;
        this.ColorUtilsCompanion = provider5;
        this.FlutterError = provider6;
    }

    private BankContactsViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        BankContactsViewModel bankContactsViewModel = new BankContactsViewModel(this.ColorUtils.get(), this.WakelockPlusApiCompanion.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessage + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return bankContactsViewModel;
    }

    public static BankContactsViewModel_Factory IsEnabledMessage(Provider<IBankContactsInteractor> provider, Provider<IBankContactsUIModel> provider2, Provider<SchedulerFacade> provider3, Provider<IReporter> provider4, Provider<IBankContactsAnalytics> provider5, Provider<IBetweenMyAccountsFeatureToggle> provider6) {
        int i = 2 % 2;
        BankContactsViewModel_Factory bankContactsViewModel_Factory = new BankContactsViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessage + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return bankContactsViewModel_Factory;
    }
}
