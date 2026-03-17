package br.com.xp.productoperations.suitability.domain;

import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache;
import br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SuitabilityChangeIteractor_Factory implements Factory<SuitabilityChangeIteractor> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private final Provider<IsRiskGeniusEnabledUseCase> ColorUtils;
    private final Provider<SuitabilityChangeContract.IRepository> ColorUtilsCompanion;
    private final Provider<IReporter> FlutterError;
    private final Provider<Boolean> IsEnabledMessage;
    private final Provider<AcquisitionFlowValidationCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityChangeIteractor suitabilityChangeIteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return suitabilityChangeIteractorIsEnabledMessageCompanion;
    }

    private SuitabilityChangeIteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SuitabilityChangeIteractor suitabilityChangeIteractor = new SuitabilityChangeIteractor(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get().booleanValue(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = Messages_gKt + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return suitabilityChangeIteractor;
    }
}
