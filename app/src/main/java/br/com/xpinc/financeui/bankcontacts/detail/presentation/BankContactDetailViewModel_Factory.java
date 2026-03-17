package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IDeleteContactUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IGetBankContactUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IGetTransferenceActionUseCase;
import br.com.xpinc.financeui.bankcontacts.detail.domain.IGetTransferenceNavigationUseCase;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactDetailViewModel_Factory implements Factory<BankContactDetailViewModel> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<IGetTransferenceActionUseCase> ColorUtils;
    private final Provider<IGetBankContactUseCase> ColorUtilsCompanion;
    private final Provider<IDeleteContactUseCase> FlutterError;
    private final Provider<IGetTransferenceNavigationUseCase> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;
    private final Provider<IBankContactDetailUIModel> Messages_gKt;
    private final Provider<SchedulerFacade> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private BankContactDetailViewModel_Factory(Provider<IDeleteContactUseCase> provider, Provider<IGetBankContactUseCase> provider2, Provider<IGetTransferenceNavigationUseCase> provider3, Provider<IGetTransferenceActionUseCase> provider4, Provider<IBankContactDetailUIModel> provider5, Provider<SchedulerFacade> provider6, Provider<IReporter> provider7) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtils = provider4;
        this.Messages_gKt = provider5;
        this.WakelockPlusApi = provider6;
        this.IsEnabledMessageCompanion = provider7;
    }

    private BankContactDetailViewModel IsEnabledMessage() {
        int i = 2 % 2;
        BankContactDetailViewModel bankContactDetailViewModel = new BankContactDetailViewModel(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.Messages_gKt.get(), this.WakelockPlusApi.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bankContactDetailViewModel;
    }

    public static BankContactDetailViewModel_Factory IsEnabledMessageCompanion(Provider<IDeleteContactUseCase> provider, Provider<IGetBankContactUseCase> provider2, Provider<IGetTransferenceNavigationUseCase> provider3, Provider<IGetTransferenceActionUseCase> provider4, Provider<IBankContactDetailUIModel> provider5, Provider<SchedulerFacade> provider6, Provider<IReporter> provider7) {
        int i = 2 % 2;
        BankContactDetailViewModel_Factory bankContactDetailViewModel_Factory = new BankContactDetailViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = WakelockPlusApiCompanion + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return bankContactDetailViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
