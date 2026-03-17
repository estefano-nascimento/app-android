package br.com.xpinc.treasury.main.domain;

import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryErrorMapper_Factory implements Factory<TreasuryErrorMapper> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<IMapper<AcquisitionConfigResponse, AcquisitionErrorVO>> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryErrorMapper treasuryErrorMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return treasuryErrorMapperIsEnabledMessage;
    }

    private TreasuryErrorMapper IsEnabledMessage() {
        int i = 2 % 2;
        TreasuryErrorMapper treasuryErrorMapper = new TreasuryErrorMapper(this.FlutterError.get());
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return treasuryErrorMapper;
    }
}
