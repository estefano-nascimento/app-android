package br.com.xpinc.acquisition.checkout.fixedincome.main.domain;

import br.com.xpinc.acquisition.base.domain.mapper.action.AcquisitionActionMapper;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeErrorMapper_Factory implements Factory<FixedIncomeErrorMapper> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<IMapper<AcquisitionConfigResponse, AcquisitionErrorVO>> ColorUtilsCompanion;
    private final Provider<AcquisitionActionMapper> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeErrorMapper fixedIncomeErrorMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeErrorMapperIsEnabledMessageCompanion;
    }

    private FixedIncomeErrorMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FixedIncomeErrorMapper fixedIncomeErrorMapper = new FixedIncomeErrorMapper(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return fixedIncomeErrorMapper;
    }
}
