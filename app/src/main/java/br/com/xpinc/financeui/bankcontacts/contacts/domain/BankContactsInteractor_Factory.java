package br.com.xpinc.financeui.bankcontacts.contacts.domain;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financecomponenents.patterns.IListMapper;
import br.com.xpinc.financeui.bankcontacts.contacts.data.IBankContactsRepository;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import br.com.xpinc.financeui.bankcontacts.service.model.BankContactResponse;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactsInteractor_Factory implements Factory<BankContactsInteractor> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IBankContactsRepository> ColorUtilsCompanion;
    private final Provider<IListMapper<BankContactResponse, BankContact>> FlutterError;
    private final Provider<BankTransferContactsLobbyType> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        BankContactsInteractor bankContactsInteractorIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            bankContactsInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 16 / 0;
        } else {
            bankContactsInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtils + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bankContactsInteractorIsEnabledMessageCompanion;
    }

    private BankContactsInteractor_Factory(Provider<IBankContactsRepository> provider, Provider<IListMapper<BankContactResponse, BankContact>> provider2, Provider<BankTransferContactsLobbyType> provider3) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private BankContactsInteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BankContactsInteractor bankContactsInteractor = new BankContactsInteractor(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return bankContactsInteractor;
    }

    public static BankContactsInteractor_Factory IsEnabledMessage(Provider<IBankContactsRepository> provider, Provider<IListMapper<BankContactResponse, BankContact>> provider2, Provider<BankTransferContactsLobbyType> provider3) {
        int i = 2 % 2;
        BankContactsInteractor_Factory bankContactsInteractor_Factory = new BankContactsInteractor_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return bankContactsInteractor_Factory;
    }
}
