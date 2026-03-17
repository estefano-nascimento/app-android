package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain;

import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeOrderErrorMapper_Factory implements Factory<FixedIncomeOrderErrorMapper> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IMapper<AcquisitionConfigResponse, AcquisitionErrorVO>> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeOrderErrorMapper fixedIncomeOrderErrorMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return fixedIncomeOrderErrorMapperIsEnabledMessage;
    }

    private FixedIncomeOrderErrorMapper IsEnabledMessage() {
        int i = 2 % 2;
        FixedIncomeOrderErrorMapper fixedIncomeOrderErrorMapper = new FixedIncomeOrderErrorMapper(this.FlutterError.get());
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return fixedIncomeOrderErrorMapper;
    }
}
