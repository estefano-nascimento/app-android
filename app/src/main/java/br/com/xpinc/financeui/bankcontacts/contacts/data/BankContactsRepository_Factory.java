package br.com.xpinc.financeui.bankcontacts.contacts.data;

import br.com.xpinc.financeui.bankcontacts.service.IBankContactsService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactsRepository_Factory implements Factory<BankContactsRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<IBankContactsService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankContactsRepository bankContactsRepositoryFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return bankContactsRepositoryFlutterError;
        }
        throw null;
    }

    private BankContactsRepository_Factory(Provider<IBankContactsService> provider) {
        this.IsEnabledMessage = provider;
    }

    private BankContactsRepository FlutterError() {
        int i = 2 % 2;
        BankContactsRepository bankContactsRepository = new BankContactsRepository(this.IsEnabledMessage.get());
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return bankContactsRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static BankContactsRepository_Factory IsEnabledMessageCompanion(Provider<IBankContactsService> provider) {
        int i = 2 % 2;
        BankContactsRepository_Factory bankContactsRepository_Factory = new BankContactsRepository_Factory(provider);
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bankContactsRepository_Factory;
    }
}
