package br.com.xpinc.acquisition.base.domain.mapper.analytics;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEventResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionScreenAnalyticsMapper_Factory implements Factory<AcquisitionScreenAnalyticsMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<IMapper<AcquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventVO>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenAnalyticsMapper acquisitionScreenAnalyticsMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionScreenAnalyticsMapperIsEnabledMessage;
    }

    private AcquisitionScreenAnalyticsMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionScreenAnalyticsMapper acquisitionScreenAnalyticsMapper = new AcquisitionScreenAnalyticsMapper(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionScreenAnalyticsMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
