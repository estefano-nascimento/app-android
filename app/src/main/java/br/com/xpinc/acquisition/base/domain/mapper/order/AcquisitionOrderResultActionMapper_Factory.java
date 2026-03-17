package br.com.xpinc.acquisition.base.domain.mapper.order;

import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionOrderResultActionMapper_Factory implements Factory<AcquisitionOrderResultActionMapper> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<IMapper<AcquisitionActionResponse, AcquisitionActionVO>> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionOrderResultActionMapper acquisitionOrderResultActionMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionOrderResultActionMapperColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionOrderResultActionMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        AcquisitionOrderResultActionMapper acquisitionOrderResultActionMapper = new AcquisitionOrderResultActionMapper(this.ColorUtils.get());
        int i2 = FlutterError + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionOrderResultActionMapper;
    }
}
