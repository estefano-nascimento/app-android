package br.com.xpinc.treasury.checkout.domain;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate;
import br.com.xpinc.treasury.checkout.data.ITreasuryCheckoutRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryCheckoutInteractor_Factory implements Factory<TreasuryCheckoutInteractor> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DoRiskGeniusSimulate> ColorUtils;
    private final Provider<IMapper<AcquisitionConfigResponse, AcquisitionScreenVO>> ColorUtilsCompanion;
    private final Provider<ITreasuryCheckoutRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private TreasuryCheckoutInteractor ColorUtils() {
        int i = 2 % 2;
        TreasuryCheckoutInteractor treasuryCheckoutInteractor = new TreasuryCheckoutInteractor(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return treasuryCheckoutInteractor;
    }
}
