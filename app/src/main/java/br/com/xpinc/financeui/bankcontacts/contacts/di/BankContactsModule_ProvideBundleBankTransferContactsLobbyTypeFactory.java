package br.com.xpinc.financeui.bankcontacts.contacts.di;

import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactsModule_ProvideBundleBankTransferContactsLobbyTypeFactory implements Factory<BankTransferContactsLobbyType> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<BankContactsActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankTransferContactsLobbyType bankTransferContactsLobbyTypeColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return bankTransferContactsLobbyTypeColorUtilsCompanion;
    }

    private BankContactsModule_ProvideBundleBankTransferContactsLobbyTypeFactory(Provider<BankContactsActivity> provider) {
        this.ColorUtils = provider;
    }

    private BankTransferContactsLobbyType ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankTransferContactsLobbyType bankTransferContactsLobbyTypeColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bankTransferContactsLobbyTypeColorUtilsCompanion;
        }
        throw null;
    }

    public static BankContactsModule_ProvideBundleBankTransferContactsLobbyTypeFactory ColorUtils(Provider<BankContactsActivity> provider) {
        int i = 2 % 2;
        BankContactsModule_ProvideBundleBankTransferContactsLobbyTypeFactory bankContactsModule_ProvideBundleBankTransferContactsLobbyTypeFactory = new BankContactsModule_ProvideBundleBankTransferContactsLobbyTypeFactory(provider);
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 81 / 0;
        }
        return bankContactsModule_ProvideBundleBankTransferContactsLobbyTypeFactory;
    }

    private static BankTransferContactsLobbyType ColorUtilsCompanion(BankContactsActivity bankContactsActivity) {
        BankTransferContactsLobbyType bankTransferContactsLobbyType;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(BankContactsModule.FlutterError(bankContactsActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            bankTransferContactsLobbyType = (BankTransferContactsLobbyType) objIsEnabledMessage;
            int i4 = 43 / 0;
        } else {
            bankTransferContactsLobbyType = (BankTransferContactsLobbyType) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bankTransferContactsLobbyType;
    }
}
