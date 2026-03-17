package br.com.xpinc.acquisition.base.domain.mapper.actioncell;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEventResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionCompAnalyticsMapper_Factory implements Factory<AcquisitionCompAnalyticsMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<IMapper<AcquisitionAnalyticsEventResponse, AcquisitionAnalyticsEventVO>> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        AcquisitionCompAnalyticsMapper acquisitionCompAnalyticsMapperIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return acquisitionCompAnalyticsMapperIsEnabledMessage;
        }
        throw null;
    }

    private AcquisitionCompAnalyticsMapper IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionCompAnalyticsMapper acquisitionCompAnalyticsMapper = new AcquisitionCompAnalyticsMapper(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 24 / 0;
        }
        return acquisitionCompAnalyticsMapper;
    }
}
