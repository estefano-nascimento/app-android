package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.stock.exchange.data.service.AuthSignalRService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class DataSourceModule_ProvideAuthSignalRServiceFactory implements Factory<AuthSignalRService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AuthSignalRService authSignalRServiceColorUtils = ColorUtils();
        int i4 = FlutterError + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return authSignalRServiceColorUtils;
    }

    private DataSourceModule_ProvideAuthSignalRServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessage = provider;
    }

    private AuthSignalRService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AuthSignalRService authSignalRServiceIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return authSignalRServiceIsEnabledMessage;
    }

    public static DataSourceModule_ProvideAuthSignalRServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        DataSourceModule_ProvideAuthSignalRServiceFactory dataSourceModule_ProvideAuthSignalRServiceFactory = new DataSourceModule_ProvideAuthSignalRServiceFactory(provider);
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
        return dataSourceModule_ProvideAuthSignalRServiceFactory;
    }

    private static AuthSignalRService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AuthSignalRService authSignalRService = (AuthSignalRService) Preconditions.IsEnabledMessage(DataSourceModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        return authSignalRService;
    }
}
