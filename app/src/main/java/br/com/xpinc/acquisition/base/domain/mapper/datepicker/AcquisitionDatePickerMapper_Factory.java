package br.com.xpinc.acquisition.base.domain.mapper.datepicker;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsEcommerceResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionDatePickerMapper_Factory implements Factory<AcquisitionDatePickerMapper> {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private final Provider<AcquisitionDatePickerWarningsMapper> ColorUtils;
    private final Provider<AcquisitionComponentStylesMapper> ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionAnalyticsEcommerceResponse, AcquisitionAnalyticsEventVO>> IsEnabledMessage;
    private final Provider<AcquisitionActionMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionDatePickerMapper acquisitionDatePickerMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 97;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionDatePickerMapperIsEnabledMessageCompanion;
    }

    private AcquisitionDatePickerMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionDatePickerMapper acquisitionDatePickerMapper = new AcquisitionDatePickerMapper(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 89;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionDatePickerMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
