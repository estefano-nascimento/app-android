package br.com.xpinc.financeui.bankcontacts.contacts.data.mapper;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.ContactBankAccount;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact;
import br.com.xpinc.financecomponenents.patterns.IListMapper;
import br.com.xpinc.financeui.bankcontacts.service.model.BankAccountResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.PixKeyContactResponse;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactsMapper_Factory implements Factory<BankContactsMapper> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IListMapper<BankAccountResponse, ContactBankAccount>> IsEnabledMessage;
    private final Provider<IListMapper<PixKeyContactResponse, PixKeyContact>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        BankContactsMapper bankContactsMapperColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            bankContactsMapperColorUtils = ColorUtils();
            int i3 = 37 / 0;
        } else {
            bankContactsMapperColorUtils = ColorUtils();
        }
        int i4 = ColorUtils + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bankContactsMapperColorUtils;
    }

    private BankContactsMapper_Factory(Provider<IListMapper<PixKeyContactResponse, PixKeyContact>> provider, Provider<IListMapper<BankAccountResponse, ContactBankAccount>> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private BankContactsMapper ColorUtils() {
        int i = 2 % 2;
        BankContactsMapper bankContactsMapper = new BankContactsMapper(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return bankContactsMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static BankContactsMapper_Factory ColorUtils(Provider<IListMapper<PixKeyContactResponse, PixKeyContact>> provider, Provider<IListMapper<BankAccountResponse, ContactBankAccount>> provider2) {
        int i = 2 % 2;
        BankContactsMapper_Factory bankContactsMapper_Factory = new BankContactsMapper_Factory(provider, provider2);
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 85 / 0;
        }
        return bankContactsMapper_Factory;
    }
}
