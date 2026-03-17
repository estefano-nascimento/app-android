package br.com.xp.productoperations.acquisition.data;

import br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowRepository_Factory implements Factory<AcquisitionFlowRepository> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<AcquisitionFlowService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowRepository acquisitionFlowRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionFlowRepositoryColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionFlowRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        AcquisitionFlowRepository acquisitionFlowRepository = new AcquisitionFlowRepository(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFlowRepository;
    }
}
