package br.com.xpinc.finance.transference.scheduled_list.presentation.di;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceScheduledListModule_ProvidesFutureWithdrawalFactory implements Factory<FutureWithdrawalVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<TransferenceScheduledListActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FutureWithdrawalVO futureWithdrawalVOColorUtils = ColorUtils();
        int i4 = FlutterError + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return futureWithdrawalVOColorUtils;
        }
        throw null;
    }

    private TransferenceScheduledListModule_ProvidesFutureWithdrawalFactory(Provider<TransferenceScheduledListActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private FutureWithdrawalVO ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(this.IsEnabledMessageCompanion.get());
            throw null;
        }
        FutureWithdrawalVO futureWithdrawalVOIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion.get());
        int i3 = FlutterError + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return futureWithdrawalVOIsEnabledMessage;
    }

    public static TransferenceScheduledListModule_ProvidesFutureWithdrawalFactory FlutterError(Provider<TransferenceScheduledListActivity> provider) {
        int i = 2 % 2;
        TransferenceScheduledListModule_ProvidesFutureWithdrawalFactory transferenceScheduledListModule_ProvidesFutureWithdrawalFactory = new TransferenceScheduledListModule_ProvidesFutureWithdrawalFactory(provider);
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return transferenceScheduledListModule_ProvidesFutureWithdrawalFactory;
        }
        throw null;
    }

    private static FutureWithdrawalVO IsEnabledMessage(TransferenceScheduledListActivity transferenceScheduledListActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FutureWithdrawalVO futureWithdrawalVOIsEnabledMessageCompanion = TransferenceScheduledListModule.IsEnabledMessageCompanion(transferenceScheduledListActivity);
        int i4 = FlutterError + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return futureWithdrawalVOIsEnabledMessageCompanion;
    }
}
