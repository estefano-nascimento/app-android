package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowModule_ProvideServiceFactory implements Factory<AcquisitionFlowService> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowService acquisitionFlowServiceColorUtils = ColorUtils();
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFlowServiceColorUtils;
    }

    private AcquisitionFlowService ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        }
        int i3 = 53 / 0;
        return ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
    }

    public static AcquisitionFlowService ColorUtilsCompanion(Retrofit retrofit) {
        AcquisitionFlowService acquisitionFlowService;
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(AcquisitionFlowModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            acquisitionFlowService = (AcquisitionFlowService) objIsEnabledMessage;
            int i4 = 92 / 0;
        } else {
            acquisitionFlowService = (AcquisitionFlowService) objIsEnabledMessage;
        }
        int i5 = ColorUtils + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionFlowService;
    }
}
