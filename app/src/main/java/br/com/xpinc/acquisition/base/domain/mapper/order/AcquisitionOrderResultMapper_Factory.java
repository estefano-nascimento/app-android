package br.com.xpinc.acquisition.base.domain.mapper.order;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultActionResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultActionVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionOrderResultMapper_Factory implements Factory<AcquisitionOrderResultMapper> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<IMapper<AcquisitionOrderResultActionResponse, AcquisitionOrderResultActionVO>> ColorUtils;
    private final Provider<IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO>> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AcquisitionOrderResultMapper acquisitionOrderResultMapperIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            acquisitionOrderResultMapperIsEnabledMessage = IsEnabledMessage();
            int i3 = 88 / 0;
        } else {
            acquisitionOrderResultMapperIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionOrderResultMapperIsEnabledMessage;
    }

    private AcquisitionOrderResultMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionOrderResultMapper acquisitionOrderResultMapper = new AcquisitionOrderResultMapper(this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionOrderResultMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
