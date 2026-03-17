package br.com.xpinc.acquisition.base.domain.mapper.header;

import br.com.xpinc.acquisition.base.model.AcquisitionToolbarResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionHeaderMapper_Factory implements Factory<AcquisitionHeaderMapper> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IMapper<AcquisitionToolbarResponse, AcquisitionToolbarVO>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionHeaderMapper acquisitionHeaderMapperFlutterError = FlutterError();
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionHeaderMapperFlutterError;
    }

    private AcquisitionHeaderMapper FlutterError() {
        int i = 2 % 2;
        AcquisitionHeaderMapper acquisitionHeaderMapper = new AcquisitionHeaderMapper(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionHeaderMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
