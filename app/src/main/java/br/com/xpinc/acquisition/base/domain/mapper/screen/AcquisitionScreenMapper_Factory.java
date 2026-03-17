package br.com.xpinc.acquisition.base.domain.mapper.screen;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionDocumentViewResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse;
import br.com.xpinc.acquisition.base.model.terms.TermsDataResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO;
import br.com.xpinc.acquisition.components.header.model.AcquisitionHeaderVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionScreenMapper_Factory implements Factory<AcquisitionScreenMapper> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<IMapper<AcquisitionRiskGeniusWidgetResponse, AcquisitionRiskGeniusWidgetVO>> ColorUtils;
    private final Provider<IMapper<AcquisitionComponentResponse, AcquisitionComponentVO>> ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO>> FlutterError;
    private final Provider<IMapper<AcquisitionDocumentViewResponse, AcquisitionDocumentViewVO>> IsEnabledMessage;
    private final Provider<IMapper<AcquisitionConfigResponse, AcquisitionHeaderVO>> IsEnabledMessageCompanion;
    private final Provider<IMapper<TermsDataResponse, AcquisitionTermsVO>> Messages_gKt;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenMapper acquisitionScreenMapperFlutterError = FlutterError();
        int i4 = WakelockPlusApi + 53;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionScreenMapperFlutterError;
    }

    private AcquisitionScreenMapper FlutterError() {
        int i = 2 % 2;
        AcquisitionScreenMapper acquisitionScreenMapper = new AcquisitionScreenMapper(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get(), this.Messages_gKt.get());
        int i2 = WakelockPlusApi + 9;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionScreenMapper;
        }
        throw null;
    }
}
