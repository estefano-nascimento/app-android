package br.com.xpinc.stock.services.cancellation.di;

import br.com.xpinc.stock.services.cancellation.data.CancellationService;
import br.com.xpinc.stock.services.cancellation.di.CancellationModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class CancellationModule_Companion_ProvideServiceFactory implements Factory<CancellationService> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final CancellationModule.Companion IsEnabledMessage;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CancellationService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CancellationService cancellationServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return cancellationServiceColorUtilsCompanion;
        }
        throw null;
    }

    private static CancellationService ColorUtilsCompanion(CancellationModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CancellationService cancellationService = (CancellationService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        int i5 = FlutterError + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return cancellationService;
    }
}
