package br.com.xpinc.finance.transference.scheduled_list.presentation.di;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity;
import br.com.xpinc.finance.transference.scheduled_list.presentation.di.TransferenceScheduledListModule;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TransferenceScheduledListModule_Companion_ProvidesFutureWithdrawalFactory implements Factory<FutureWithdrawalVO> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<TransferenceScheduledListActivity> ColorUtils;
    private final TransferenceScheduledListModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FutureWithdrawalVO futureWithdrawalVOIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 13 / 0;
        }
        return futureWithdrawalVOIsEnabledMessageCompanion;
    }

    private FutureWithdrawalVO IsEnabledMessageCompanion() {
        FutureWithdrawalVO futureWithdrawalVOFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            futureWithdrawalVOFlutterError = FlutterError(this.IsEnabledMessage, this.ColorUtils.get());
            int i3 = 90 / 0;
        } else {
            futureWithdrawalVOFlutterError = FlutterError(this.IsEnabledMessage, this.ColorUtils.get());
        }
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return futureWithdrawalVOFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static FutureWithdrawalVO FlutterError(TransferenceScheduledListModule.Companion companion, TransferenceScheduledListActivity transferenceScheduledListActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FutureWithdrawalVO futureWithdrawalVOFlutterError = companion.FlutterError(transferenceScheduledListActivity);
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return futureWithdrawalVOFlutterError;
        }
        throw null;
    }
}
