package br.com.xp.productoperations.suitability.presentation;

import br.com.xp.productoperations.suitability.data.service.SuitabilityService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class SuitabilityChangeDependencyModule_ProvideServiceFactory implements Factory<SuitabilityService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityService suitabilityServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return suitabilityServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SuitabilityService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityService suitabilityServiceColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return suitabilityServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SuitabilityService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(SuitabilityChangeDependencyModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        SuitabilityService suitabilityService = (SuitabilityService) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return suitabilityService;
    }
}
