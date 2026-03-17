package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService;
import br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_Companion_ProvideServiceFactory implements Factory<AcquisitionFlowService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final AcquisitionFlowModule.Companion ColorUtils;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        AcquisitionFlowService acquisitionFlowServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessageCompanion + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionFlowServiceIsEnabledMessageCompanion;
    }

    private AcquisitionFlowService IsEnabledMessageCompanion() {
        AcquisitionFlowService acquisitionFlowServiceColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            acquisitionFlowServiceColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
            int i3 = 86 / 0;
        } else {
            acquisitionFlowServiceColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        }
        int i4 = FlutterError + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFlowServiceColorUtilsCompanion;
    }

    private static AcquisitionFlowService ColorUtilsCompanion(AcquisitionFlowModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowService acquisitionFlowService = (AcquisitionFlowService) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionFlowService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
