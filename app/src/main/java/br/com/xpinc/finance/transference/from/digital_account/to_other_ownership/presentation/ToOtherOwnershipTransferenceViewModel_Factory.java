package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor.IToOtherOwnershipTransferenceInteractor;
import br.com.xpinc.financecomponenents.otp.IRxOtpStopWatch;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ToOtherOwnershipTransferenceViewModel_Factory implements Factory<ToOtherOwnershipTransferenceViewModel> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<IReporter> ColorUtils;
    private final Provider<IToOtherOwnershipTransferenceInteractor> ColorUtilsCompanion;
    private final Provider<SchedulerFacade> FlutterError;
    private final Provider<IRxOtpStopWatch> IsEnabledMessage;
    private final Provider<IToOtherOwnershipTransferenceUIModel> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModelIsEnabledMessage = IsEnabledMessage();
        int i3 = ToggleMessageCompanion + 117;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return toOtherOwnershipTransferenceViewModelIsEnabledMessage;
        }
        throw null;
    }

    private ToOtherOwnershipTransferenceViewModel_Factory(Provider<SchedulerFacade> provider, Provider<IReporter> provider2, Provider<IToOtherOwnershipTransferenceUIModel> provider3, Provider<IRxOtpStopWatch> provider4, Provider<IToOtherOwnershipTransferenceInteractor> provider5) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.IsEnabledMessage = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private ToOtherOwnershipTransferenceViewModel IsEnabledMessage() {
        int i = 2 % 2;
        ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModel = new ToOtherOwnershipTransferenceViewModel(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessage + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toOtherOwnershipTransferenceViewModel;
    }

    public static ToOtherOwnershipTransferenceViewModel_Factory ColorUtils(Provider<SchedulerFacade> provider, Provider<IReporter> provider2, Provider<IToOtherOwnershipTransferenceUIModel> provider3, Provider<IRxOtpStopWatch> provider4, Provider<IToOtherOwnershipTransferenceInteractor> provider5) {
        int i = 2 % 2;
        ToOtherOwnershipTransferenceViewModel_Factory toOtherOwnershipTransferenceViewModel_Factory = new ToOtherOwnershipTransferenceViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessage + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toOtherOwnershipTransferenceViewModel_Factory;
    }
}
