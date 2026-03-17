package br.com.xpinc.finance.transference.lobby.presentation;

import br.com.xpinc.finance.transference.lobby.domain.analytics.IBankTransferLobbyAnalytics;
import br.com.xpinc.finance.transference.lobby.domain.interactor.IBankTransferLobbyInteractor;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankTransferLobbyViewModel_Factory implements Factory<BankTransferLobbyViewModel> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final Provider<IBankTransferLobbyInteractor> ColorUtils;
    private final Provider<IBankTransferLobbyAnalytics> ColorUtilsCompanion;
    private final Provider<IReporter> FlutterError;
    private final Provider<SchedulerFacade> IsEnabledMessage;
    private final Provider<IBankTransferLobbyUIModel> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        BankTransferLobbyViewModel bankTransferLobbyViewModelColorUtils = ColorUtils();
        int i4 = Messages_gKt + 101;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
        return bankTransferLobbyViewModelColorUtils;
    }

    private BankTransferLobbyViewModel_Factory(Provider<IBankTransferLobbyInteractor> provider, Provider<IBankTransferLobbyAnalytics> provider2, Provider<SchedulerFacade> provider3, Provider<IReporter> provider4, Provider<IBankTransferLobbyUIModel> provider5) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.FlutterError = provider4;
        this.IsEnabledMessageCompanion = provider5;
    }

    private BankTransferLobbyViewModel ColorUtils() {
        int i = 2 % 2;
        BankTransferLobbyViewModel bankTransferLobbyViewModel = new BankTransferLobbyViewModel(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = Messages_gKt + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bankTransferLobbyViewModel;
    }

    public static BankTransferLobbyViewModel_Factory IsEnabledMessageCompanion(Provider<IBankTransferLobbyInteractor> provider, Provider<IBankTransferLobbyAnalytics> provider2, Provider<SchedulerFacade> provider3, Provider<IReporter> provider4, Provider<IBankTransferLobbyUIModel> provider5) {
        int i = 2 % 2;
        BankTransferLobbyViewModel_Factory bankTransferLobbyViewModel_Factory = new BankTransferLobbyViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return bankTransferLobbyViewModel_Factory;
        }
        throw null;
    }
}
