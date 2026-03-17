package br.com.xpinc.financeui.bankcontacts.di;

import br.com.xpinc.financeui.bankcontacts.service.IBankContactsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class BankContactsModuleBuilder_ProvidesBankContactsServiceFactory implements Factory<IBankContactsService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IBankContactsService iBankContactsServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return iBankContactsServiceIsEnabledMessage;
    }

    private BankContactsModuleBuilder_ProvidesBankContactsServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private IBankContactsService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IBankContactsService iBankContactsServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.get());
        int i4 = ColorUtils + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return iBankContactsServiceIsEnabledMessageCompanion;
    }

    public static BankContactsModuleBuilder_ProvidesBankContactsServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        BankContactsModuleBuilder_ProvidesBankContactsServiceFactory bankContactsModuleBuilder_ProvidesBankContactsServiceFactory = new BankContactsModuleBuilder_ProvidesBankContactsServiceFactory(provider);
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 67 / 0;
        }
        return bankContactsModuleBuilder_ProvidesBankContactsServiceFactory;
    }

    private static IBankContactsService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IBankContactsService iBankContactsService = (IBankContactsService) Preconditions.IsEnabledMessage(BankContactsModuleBuilder.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iBankContactsService;
    }
}
