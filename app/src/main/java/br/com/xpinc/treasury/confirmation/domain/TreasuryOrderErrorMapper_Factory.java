package br.com.xpinc.treasury.confirmation.domain;

import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryOrderErrorMapper_Factory implements Factory<TreasuryOrderErrorMapper> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IReporter> ColorUtils;
    private final Provider<IMapper<AcquisitionConfigResponse, AcquisitionErrorVO>> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOrderErrorMapper treasuryOrderErrorMapperFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return treasuryOrderErrorMapperFlutterError;
    }

    private TreasuryOrderErrorMapper FlutterError() {
        int i = 2 % 2;
        TreasuryOrderErrorMapper treasuryOrderErrorMapper = new TreasuryOrderErrorMapper(this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
        return treasuryOrderErrorMapper;
    }
}
