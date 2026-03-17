package br.com.xpinc.finance.transference.scheduled_list.presentation;

import br.com.xpinc.finance.transference.scheduled_list.domain.interactor.ITransferenceScheduledListInteractor;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceScheduledListViewModel_Factory implements Factory<TransferenceScheduledListViewModel> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<ITransferenceScheduledListInteractor> ColorUtils;
    private final Provider<ITransferenceScheduledListUIModel> ColorUtilsCompanion;
    private final Provider<IReporter> FlutterError;
    private final Provider<SchedulerFacade> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TransferenceScheduledListViewModel_Factory(Provider<SchedulerFacade> provider, Provider<ITransferenceScheduledListInteractor> provider2, Provider<IReporter> provider3, Provider<ITransferenceScheduledListUIModel> provider4) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
        this.ColorUtilsCompanion = provider4;
    }

    private TransferenceScheduledListViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        TransferenceScheduledListViewModel transferenceScheduledListViewModel = new TransferenceScheduledListViewModel(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApi + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceScheduledListViewModel;
    }

    public static TransferenceScheduledListViewModel_Factory ColorUtils(Provider<SchedulerFacade> provider, Provider<ITransferenceScheduledListInteractor> provider2, Provider<IReporter> provider3, Provider<ITransferenceScheduledListUIModel> provider4) {
        int i = 2 % 2;
        TransferenceScheduledListViewModel_Factory transferenceScheduledListViewModel_Factory = new TransferenceScheduledListViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessageCompanion + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return transferenceScheduledListViewModel_Factory;
    }
}
