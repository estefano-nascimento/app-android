package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.di;

import br.com.xpinc.finance.transference.commons.model.TransferType;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.di.ToOtherOwnershipTransferenceModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ToOtherOwnershipTransferenceModule_Companion_ProvideTransferTypeFactory implements Factory<TransferType> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ToOtherOwnershipTransferenceModule.Companion ColorUtilsCompanion;
    private final Provider<ToOtherOwnershipTransferenceActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private TransferType IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TransferType transferTypeColorUtils = ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return transferTypeColorUtils;
    }

    private static TransferType ColorUtils(ToOtherOwnershipTransferenceModule.Companion companion, ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferType transferType = (TransferType) Preconditions.IsEnabledMessage(companion.ColorUtils(toOtherOwnershipTransferenceActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return transferType;
    }
}
