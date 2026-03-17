package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.stock.services.list.data.NewServicesTabService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServiceModule_ProvideServiceFactory implements Factory<NewServicesTabService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabService newServicesTabServiceFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return newServicesTabServiceFlutterError;
        }
        throw null;
    }

    private NewServiceModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private NewServicesTabService FlutterError() {
        NewServicesTabService newServicesTabServiceIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            newServicesTabServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion.get());
            int i3 = 92 / 0;
        } else {
            newServicesTabServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion.get());
        }
        int i4 = IsEnabledMessageCompanion + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 83 / 0;
        }
        return newServicesTabServiceIsEnabledMessage;
    }

    public static NewServiceModule_ProvideServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        NewServiceModule_ProvideServiceFactory newServiceModule_ProvideServiceFactory = new NewServiceModule_ProvideServiceFactory(provider);
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return newServiceModule_ProvideServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static NewServicesTabService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabService newServicesTabService = (NewServicesTabService) Preconditions.IsEnabledMessage(NewServiceModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return newServicesTabService;
        }
        throw null;
    }
}
