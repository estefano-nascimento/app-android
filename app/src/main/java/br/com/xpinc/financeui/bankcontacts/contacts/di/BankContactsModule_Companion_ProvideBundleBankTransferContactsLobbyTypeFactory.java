package br.com.xpinc.financeui.bankcontacts.contacts.di;

import br.com.xpinc.financeui.bankcontacts.contacts.di.BankContactsModule;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class BankContactsModule_Companion_ProvideBundleBankTransferContactsLobbyTypeFactory implements Factory<BankTransferContactsLobbyType> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<BankContactsActivity> ColorUtils;
    private final BankContactsModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankTransferContactsLobbyType bankTransferContactsLobbyTypeColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return bankTransferContactsLobbyTypeColorUtils;
        }
        throw null;
    }

    private BankTransferContactsLobbyType ColorUtils() {
        BankTransferContactsLobbyType bankTransferContactsLobbyTypeIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            bankTransferContactsLobbyTypeIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.ColorUtils.get());
            int i3 = 10 / 0;
        } else {
            bankTransferContactsLobbyTypeIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.ColorUtils.get());
        }
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return bankTransferContactsLobbyTypeIsEnabledMessage;
        }
        throw null;
    }

    private static BankTransferContactsLobbyType IsEnabledMessage(BankContactsModule.Companion companion, BankContactsActivity bankContactsActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankTransferContactsLobbyType bankTransferContactsLobbyType = (BankTransferContactsLobbyType) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(bankContactsActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bankTransferContactsLobbyType;
    }
}
