package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.di;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.di.ToOtherOwnershipTransferenceModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class ToOtherOwnershipTransferenceModule_Companion_ProvideBuilderFactory implements Factory<IUsingXPAccountTransferenceBuilder> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ToOtherOwnershipTransferenceModule.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iUsingXPAccountTransferenceBuilderIsEnabledMessageCompanion;
    }

    private IUsingXPAccountTransferenceBuilder IsEnabledMessageCompanion() {
        IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilderIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            iUsingXPAccountTransferenceBuilderIsEnabledMessage = IsEnabledMessage(this.ColorUtils);
            int i3 = 45 / 0;
        } else {
            iUsingXPAccountTransferenceBuilderIsEnabledMessage = IsEnabledMessage(this.ColorUtils);
        }
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return iUsingXPAccountTransferenceBuilderIsEnabledMessage;
    }

    private static IUsingXPAccountTransferenceBuilder IsEnabledMessage(ToOtherOwnershipTransferenceModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilder = (IUsingXPAccountTransferenceBuilder) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return iUsingXPAccountTransferenceBuilder;
    }
}
