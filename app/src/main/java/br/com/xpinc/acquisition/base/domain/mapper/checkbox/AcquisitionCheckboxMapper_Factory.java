package br.com.xpinc.acquisition.base.domain.mapper.checkbox;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionCheckboxMapper_Factory implements Factory<AcquisitionCheckboxMapper> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<AcquisitionComponentStylesMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        AcquisitionCheckboxMapper acquisitionCheckboxMapperFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 13;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return acquisitionCheckboxMapperFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private AcquisitionCheckboxMapper FlutterError() {
        int i = 2 % 2;
        AcquisitionCheckboxMapper acquisitionCheckboxMapper = new AcquisitionCheckboxMapper(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionCheckboxMapper;
    }
}
