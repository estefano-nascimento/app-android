package br.com.xpinc.acquisition.base.faq.di;

import br.com.xpinc.acquisition.base.faq.data.AcquisitionFAQService;
import br.com.xpinc.acquisition.base.faq.di.AcquisitionFAQDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionFAQDependenciesModule_Companion_ProvideServiceFactory implements Factory<AcquisitionFAQService> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final AcquisitionFAQDependenciesModule.Companion IsEnabledMessage;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFAQService acquisitionFAQServiceColorUtils = ColorUtils();
        int i4 = FlutterError + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return acquisitionFAQServiceColorUtils;
    }

    private AcquisitionFAQService ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static AcquisitionFAQService ColorUtilsCompanion(AcquisitionFAQDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        AcquisitionFAQService acquisitionFAQService = (AcquisitionFAQService) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return acquisitionFAQService;
    }
}
