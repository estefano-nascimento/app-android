package br.com.xp.productoperations.suitability.presentation;

import br.com.xp.productoperations.suitability.data.service.SuitabilityService;
import br.com.xp.productoperations.suitability.presentation.SuitabilityChangeDependencyModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class SuitabilityChangeDependencyModule_Companion_ProvideServiceFactory implements Factory<SuitabilityService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;
    private final SuitabilityChangeDependencyModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityService suitabilityServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return suitabilityServiceColorUtilsCompanion;
    }

    private SuitabilityService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.IsEnabledMessage, this.FlutterError.get());
            throw null;
        }
        SuitabilityService suitabilityServiceFlutterError = FlutterError(this.IsEnabledMessage, this.FlutterError.get());
        int i3 = ColorUtilsCompanion + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 53 / 0;
        }
        return suitabilityServiceFlutterError;
    }

    private static SuitabilityService FlutterError(SuitabilityChangeDependencyModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityService suitabilityService = (SuitabilityService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return suitabilityService;
        }
        throw null;
    }
}
