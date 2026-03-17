package br.com.xpinc.acquisition.base.domain.mapper.order;

import br.com.xpinc.acquisition.base.domain.mapper.analytics.AcquisitionAnalyticsEcommerceMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultActionResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultActionVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionOrderMultiItemResultMapper_Factory implements Factory<AcquisitionOrderMultiItemResultMapper> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<AcquisitionAnalyticsEcommerceMapper> ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionOrderResultActionResponse, AcquisitionOrderResultActionVO>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        AcquisitionOrderMultiItemResultMapper acquisitionOrderMultiItemResultMapperColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionOrderMultiItemResultMapperColorUtils;
    }

    private AcquisitionOrderMultiItemResultMapper ColorUtils() {
        int i = 2 % 2;
        AcquisitionOrderMultiItemResultMapper acquisitionOrderMultiItemResultMapper = new AcquisitionOrderMultiItemResultMapper(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionOrderMultiItemResultMapper;
    }
}
