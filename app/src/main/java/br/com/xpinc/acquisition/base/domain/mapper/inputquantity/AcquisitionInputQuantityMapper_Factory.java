package br.com.xpinc.acquisition.base.domain.mapper.inputquantity;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.inputquantity.model.AcquisitionInputQuantityRulesVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionInputQuantityMapper_Factory implements Factory<AcquisitionInputQuantityMapper> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<AcquisitionComponentStylesMapper> ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionRulesResponse, AcquisitionInputQuantityRulesVO>> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInputQuantityMapper acquisitionInputQuantityMapperColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionInputQuantityMapperColorUtils;
        }
        throw null;
    }

    private AcquisitionInputQuantityMapper ColorUtils() {
        int i = 2 % 2;
        AcquisitionInputQuantityMapper acquisitionInputQuantityMapper = new AcquisitionInputQuantityMapper(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionInputQuantityMapper;
    }
}
