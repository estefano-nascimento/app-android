package br.com.xpinc.acquisition.base.domain.mapper.error;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO;
import br.com.xpinc.acquisition.base.model.AcquisitionComponentResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionToolbarResponse;
import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.base.model.error.AcquisitionErrorLinkTextResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionErrorMapper_Factory implements Factory<AcquisitionErrorMapper> {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<IMapper<AcquisitionToolbarResponse, AcquisitionToolbarVO>> ColorUtilsCompanion;
    private final Provider<IMapper<AcquisitionErrorLinkTextResponse, AcquisitionErrorLinkTextVO>> FlutterError;
    private final Provider<IMapper<AcquisitionComponentResponse, AcquisitionComponentVO>> IsEnabledMessage;
    private final Provider<IMapper<AcquisitionScreenAnalyticsResponse, AcquisitionScreenAnalyticsVO>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionErrorMapper acquisitionErrorMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return acquisitionErrorMapperIsEnabledMessageCompanion;
    }

    private AcquisitionErrorMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionErrorMapper acquisitionErrorMapper = new AcquisitionErrorMapper(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessageCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionErrorMapper;
        }
        throw null;
    }
}
