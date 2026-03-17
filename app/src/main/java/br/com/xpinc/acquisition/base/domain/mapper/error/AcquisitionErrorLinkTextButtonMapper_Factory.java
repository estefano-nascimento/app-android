package br.com.xpinc.acquisition.base.domain.mapper.error;

import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionErrorLinkTextButtonMapper_Factory implements Factory<AcquisitionErrorLinkTextButtonMapper> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IMapper<AcquisitionActionResponse, AcquisitionActionVO>> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionErrorLinkTextButtonMapper acquisitionErrorLinkTextButtonMapperFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionErrorLinkTextButtonMapperFlutterError;
        }
        throw null;
    }

    private AcquisitionErrorLinkTextButtonMapper FlutterError() {
        int i = 2 % 2;
        AcquisitionErrorLinkTextButtonMapper acquisitionErrorLinkTextButtonMapper = new AcquisitionErrorLinkTextButtonMapper(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionErrorLinkTextButtonMapper;
    }
}
