package br.com.xpinc.acquisition.base.domain.mapper.step;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionStepMapper_Factory implements Factory<AcquisitionStepMapper> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<AcquisitionComponentStylesMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionStepMapper acquisitionStepMapperFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionStepMapperFlutterError;
    }

    private AcquisitionStepMapper FlutterError() {
        int i = 2 % 2;
        AcquisitionStepMapper acquisitionStepMapper = new AcquisitionStepMapper(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 21 / 0;
        }
        return acquisitionStepMapper;
    }
}
