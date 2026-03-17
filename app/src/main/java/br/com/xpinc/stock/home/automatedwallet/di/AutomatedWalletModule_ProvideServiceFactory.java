package br.com.xpinc.stock.home.automatedwallet.di;

import br.com.xpinc.stock.home.automatedwallet.data.AutomatedWalletService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class AutomatedWalletModule_ProvideServiceFactory implements Factory<AutomatedWalletService> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AutomatedWalletService automatedWalletServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return automatedWalletServiceColorUtilsCompanion;
        }
        throw null;
    }

    private AutomatedWalletModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private AutomatedWalletService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.FlutterError.get());
        }
        IsEnabledMessage(this.FlutterError.get());
        throw null;
    }

    public static AutomatedWalletModule_ProvideServiceFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        AutomatedWalletModule_ProvideServiceFactory automatedWalletModule_ProvideServiceFactory = new AutomatedWalletModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 40 / 0;
        }
        return automatedWalletModule_ProvideServiceFactory;
    }

    private static AutomatedWalletService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(AutomatedWalletModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AutomatedWalletService automatedWalletService = (AutomatedWalletService) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return automatedWalletService;
    }
}
