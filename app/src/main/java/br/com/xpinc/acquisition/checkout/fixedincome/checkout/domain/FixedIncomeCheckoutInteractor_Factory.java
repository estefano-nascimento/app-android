package br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain;

import br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.data.FixedIncomeCheckoutRepository;
import br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeCheckoutInteractor_Factory implements Factory<FixedIncomeCheckoutInteractor> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<AcquisitionScreenMapper> ColorUtilsCompanion;
    private final Provider<FixedIncomeCheckoutRepository> FlutterError;
    private final Provider<DoRiskGeniusSimulate> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutInteractor fixedIncomeCheckoutInteractorColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeCheckoutInteractorColorUtils;
    }

    private FixedIncomeCheckoutInteractor ColorUtils() {
        int i = 2 % 2;
        FixedIncomeCheckoutInteractor fixedIncomeCheckoutInteractor = new FixedIncomeCheckoutInteractor(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return fixedIncomeCheckoutInteractor;
        }
        throw null;
    }
}
