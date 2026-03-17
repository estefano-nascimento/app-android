package br.com.xpinc.financeui.bankcontacts.di;

import br.com.xpinc.financeui.bankcontacts.di.BankContactsModuleBuilder;
import br.com.xpinc.financeui.bankcontacts.service.IBankContactsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class BankContactsModuleBuilder_Companion_ProvidesBankContactsServiceFactory implements Factory<IBankContactsService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;
    private final BankContactsModuleBuilder.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IBankContactsService iBankContactsServiceIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iBankContactsServiceIsEnabledMessage;
    }

    private IBankContactsService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IBankContactsService iBankContactsServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iBankContactsServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static IBankContactsService IsEnabledMessageCompanion(BankContactsModuleBuilder.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        IBankContactsService iBankContactsService = (IBankContactsService) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iBankContactsService;
        }
        obj.hashCode();
        throw null;
    }
}
