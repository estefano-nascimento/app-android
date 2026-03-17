package br.com.xp.carteira.splash.presentation;

import br.com.xp.carteira.splash.data.service.SplashService;
import br.com.xp.carteira.splash.presentation.SplashModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class SplashModule_Companion_ProvideServiceFactory implements Factory<SplashService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;
    private final SplashModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SplashService splashServiceFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return splashServiceFlutterError;
    }

    private SplashService FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SplashService splashServiceIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage, this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return splashServiceIsEnabledMessage;
    }

    private static SplashService IsEnabledMessage(SplashModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        SplashService splashService = (SplashService) objIsEnabledMessage;
        int i4 = IsEnabledMessageCompanion + 51;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return splashService;
        }
        obj.hashCode();
        throw null;
    }
}
