package br.com.xpinc.stock.services.cancellation.di;

import br.com.xpinc.stock.services.cancellation.data.CancellationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationModule_ProvideServiceFactory implements Factory<CancellationService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private CancellationModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private CancellationService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CancellationService cancellationServiceColorUtils = ColorUtils(this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return cancellationServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static CancellationModule_ProvideServiceFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        CancellationModule_ProvideServiceFactory cancellationModule_ProvideServiceFactory = new CancellationModule_ProvideServiceFactory(provider);
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return cancellationModule_ProvideServiceFactory;
    }

    private static CancellationService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CancellationService cancellationService = (CancellationService) Preconditions.IsEnabledMessage(CancellationModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return cancellationService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
