package br.com.xpinc.acquisition.base.domain.mapper.inputvalue;

import br.com.xpinc.acquisition.base.domain.mapper.style.AcquisitionComponentStylesMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionActionsOptionsResponse;
import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionCarouselOptionsResponse;
import br.com.xpinc.acquisition.base.model.inputvalue.AcquisitionInformativeNotificationResponse;
import br.com.xpinc.acquisition.commons.mapper.IListMapper;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputActionsOptionsVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputCarouselOptionsVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputFeedbackVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionInputValueMapper_Factory implements Factory<AcquisitionInputValueMapper> {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<AcquisitionComponentStylesMapper> ColorUtils;
    private final Provider<IMapper<AcquisitionRulesResponse, AcquisitionInputValueRulesVO>> ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionCarouselOptionsResponse, AcquisitionInputCarouselOptionsVO>> FlutterError;
    private final Provider<IMapper<AcquisitionInformativeNotificationResponse, AcquisitionInputFeedbackVO>> IsEnabledMessage;
    private final Provider<IListMapper<AcquisitionActionsOptionsResponse, AcquisitionInputActionsOptionsVO>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInputValueMapper acquisitionInputValueMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 65;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionInputValueMapperIsEnabledMessageCompanion;
    }

    private AcquisitionInputValueMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionInputValueMapper acquisitionInputValueMapper = new AcquisitionInputValueMapper(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApi + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionInputValueMapper;
    }
}
