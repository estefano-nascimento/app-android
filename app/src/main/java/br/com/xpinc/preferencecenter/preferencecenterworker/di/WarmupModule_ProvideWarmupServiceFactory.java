package br.com.xpinc.preferencecenter.preferencecenterworker.di;

import br.com.xpinc.preferencecenter.preferencecenterworker.data.WarmupService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class WarmupModule_ProvideWarmupServiceFactory implements Factory<WarmupService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WarmupService warmupServiceFlutterError = FlutterError();
        int i4 = ColorUtils + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return warmupServiceFlutterError;
    }

    private WarmupModule_ProvideWarmupServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private WarmupService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.FlutterError.get());
        }
        int i3 = 18 / 0;
        return FlutterError(this.FlutterError.get());
    }

    public static WarmupModule_ProvideWarmupServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        WarmupModule_ProvideWarmupServiceFactory warmupModule_ProvideWarmupServiceFactory = new WarmupModule_ProvideWarmupServiceFactory(provider);
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return warmupModule_ProvideWarmupServiceFactory;
        }
        throw null;
    }

    private static WarmupService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WarmupService warmupService = (WarmupService) Preconditions.IsEnabledMessage(WarmupModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return warmupService;
    }
}
