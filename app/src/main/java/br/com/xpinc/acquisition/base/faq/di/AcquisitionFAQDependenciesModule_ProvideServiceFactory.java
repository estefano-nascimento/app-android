package br.com.xpinc.acquisition.base.faq.di;

import br.com.xpinc.acquisition.base.faq.data.AcquisitionFAQService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionFAQDependenciesModule_ProvideServiceFactory implements Factory<AcquisitionFAQService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFAQService acquisitionFAQServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFAQServiceIsEnabledMessageCompanion;
    }

    private AcquisitionFAQService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFAQService acquisitionFAQServiceFlutterError = FlutterError(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFAQServiceFlutterError;
    }

    private static AcquisitionFAQService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(AcquisitionFAQDependenciesModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        AcquisitionFAQService acquisitionFAQService = (AcquisitionFAQService) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFAQService;
    }
}
