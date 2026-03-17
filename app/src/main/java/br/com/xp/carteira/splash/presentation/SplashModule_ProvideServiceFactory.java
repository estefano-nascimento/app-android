package br.com.xp.carteira.splash.presentation;

import br.com.xp.carteira.splash.data.service.SplashService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes2.dex */
public final class SplashModule_ProvideServiceFactory implements Factory<SplashService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        SplashService splashServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return splashServiceColorUtilsCompanion;
        }
        throw null;
    }

    private SplashService ColorUtilsCompanion() {
        SplashService splashServiceColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            splashServiceColorUtils = ColorUtils(this.FlutterError.get());
            int i3 = 89 / 0;
        } else {
            splashServiceColorUtils = ColorUtils(this.FlutterError.get());
        }
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return splashServiceColorUtils;
    }

    public static SplashService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SplashService splashService = (SplashService) Preconditions.IsEnabledMessage(SplashModule.provideService(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return splashService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
