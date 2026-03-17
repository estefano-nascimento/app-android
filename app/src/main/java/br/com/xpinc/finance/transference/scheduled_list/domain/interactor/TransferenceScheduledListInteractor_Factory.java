package br.com.xpinc.finance.transference.scheduled_list.domain.interactor;

import br.com.xpinc.finance.transference.scheduled_list.data.repository.ITransferenceScheduledListRepository;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceScheduledListInteractor_Factory implements Factory<TransferenceScheduledListInteractor> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<ITransferenceScheduledListRepository> ColorUtils;
    private final Provider<FutureWithdrawalVO> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TransferenceScheduledListInteractor transferenceScheduledListInteractorColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        return transferenceScheduledListInteractorColorUtils;
    }

    private TransferenceScheduledListInteractor_Factory(Provider<ITransferenceScheduledListRepository> provider, Provider<FutureWithdrawalVO> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private TransferenceScheduledListInteractor ColorUtils() {
        int i = 2 % 2;
        TransferenceScheduledListInteractor transferenceScheduledListInteractor = new TransferenceScheduledListInteractor(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return transferenceScheduledListInteractor;
    }

    public static TransferenceScheduledListInteractor_Factory FlutterError(Provider<ITransferenceScheduledListRepository> provider, Provider<FutureWithdrawalVO> provider2) {
        int i = 2 % 2;
        TransferenceScheduledListInteractor_Factory transferenceScheduledListInteractor_Factory = new TransferenceScheduledListInteractor_Factory(provider, provider2);
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return transferenceScheduledListInteractor_Factory;
        }
        throw null;
    }
}
