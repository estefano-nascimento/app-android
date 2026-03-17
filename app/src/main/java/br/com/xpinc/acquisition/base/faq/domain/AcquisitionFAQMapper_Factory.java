package br.com.xpinc.acquisition.base.faq.domain;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.base.faq.data.model.AcquisitionFAQItemResponse;
import br.com.xpinc.acquisition.base.faq.presentation.model.AcquisitionFAQItemVO;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionFAQMapper_Factory implements Factory<AcquisitionFAQMapper> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO>> ColorUtils;
    private final Provider<IMapper<AcquisitionFAQItemResponse, AcquisitionFAQItemVO>> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        AcquisitionFAQMapper acquisitionFAQMapperFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return acquisitionFAQMapperFlutterError;
        }
        throw null;
    }

    private AcquisitionFAQMapper FlutterError() {
        int i = 2 % 2;
        AcquisitionFAQMapper acquisitionFAQMapper = new AcquisitionFAQMapper(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFAQMapper;
    }
}
