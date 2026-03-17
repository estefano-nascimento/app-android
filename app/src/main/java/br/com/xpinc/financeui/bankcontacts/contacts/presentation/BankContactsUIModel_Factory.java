package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactsUIModel_Factory implements Factory<BankContactsUIModel> {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private final Provider<Resources> ColorUtils;
    private final Provider<String> ColorUtilsCompanion;
    private final Provider<IRunningAppStrategy> FlutterError;
    private final Provider<BankTransferContactsLobbyType> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BankContactsUIModel bankContactsUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 1;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return bankContactsUIModelIsEnabledMessageCompanion;
        }
        throw null;
    }

    private BankContactsUIModel_Factory(Provider<Resources> provider, Provider<BankTransferContactsLobbyType> provider2, Provider<IRunningAppStrategy> provider3, Provider<String> provider4) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
        this.ColorUtilsCompanion = provider4;
    }

    private BankContactsUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BankContactsUIModel bankContactsUIModel = new BankContactsUIModel(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = Messages_gKt + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return bankContactsUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static BankContactsUIModel_Factory ColorUtilsCompanion(Provider<Resources> provider, Provider<BankTransferContactsLobbyType> provider2, Provider<IRunningAppStrategy> provider3, Provider<String> provider4) {
        int i = 2 % 2;
        BankContactsUIModel_Factory bankContactsUIModel_Factory = new BankContactsUIModel_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessage + 31;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return bankContactsUIModel_Factory;
        }
        throw null;
    }
}
