package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.stock.services.list.data.NewServicesTabService;
import br.com.xpinc.stock.services.list.di.NewServiceModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class NewServiceModule_Companion_ProvideServiceFactory implements Factory<NewServicesTabService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtils;
    private final NewServiceModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        NewServicesTabService newServicesTabServiceIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            newServicesTabServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 44 / 0;
        } else {
            newServicesTabServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return newServicesTabServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private NewServicesTabService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.FlutterError, this.ColorUtils.get());
        }
        IsEnabledMessage(this.FlutterError, this.ColorUtils.get());
        throw null;
    }

    private static NewServicesTabService IsEnabledMessage(NewServiceModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabService newServicesTabService = (NewServicesTabService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
        return newServicesTabService;
    }
}
