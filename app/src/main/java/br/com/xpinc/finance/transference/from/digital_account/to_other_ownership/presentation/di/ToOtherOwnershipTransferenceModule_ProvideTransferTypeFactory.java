package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.di;

import br.com.xpinc.finance.transference.commons.model.TransferType;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ToOtherOwnershipTransferenceModule_ProvideTransferTypeFactory implements Factory<TransferType> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ToOtherOwnershipTransferenceActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TransferType transferTypeIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 96 / 0;
        }
        return transferTypeIsEnabledMessageCompanion;
    }

    private TransferType IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(this.FlutterError.get());
            throw null;
        }
        TransferType transferTypeIsEnabledMessage = IsEnabledMessage(this.FlutterError.get());
        int i3 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return transferTypeIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private static TransferType IsEnabledMessage(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TransferType transferType = (TransferType) Preconditions.IsEnabledMessage(ToOtherOwnershipTransferenceModule.ColorUtils(toOtherOwnershipTransferenceActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return transferType;
    }
}
