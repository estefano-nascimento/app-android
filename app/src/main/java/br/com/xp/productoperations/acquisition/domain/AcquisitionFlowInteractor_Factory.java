package br.com.xp.productoperations.acquisition.domain;

import android.content.SharedPreferences;
import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.PortfolioProvider;
import br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase;
import br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase;
import br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowInteractor_Factory implements Factory<AcquisitionFlowInteractor> {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final Provider<IReporter> ArtificialStackFrames;
    private final Provider<AuthorizeUseCase> ColorUtils;
    private final Provider<AcquisitionFlowValidationCache> ColorUtilsCompanion;
    private final Provider<DoRiskGeniusSimulate> FlutterError;
    private final Provider<IsRiskGeniusEnabledUseCase> IsEnabledMessage;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;
    private final Provider<RemoteConfig> Messages_gKt;
    private final Provider<Moshi> ToggleMessage;
    private final Provider<SharedPreferences> ToggleMessageCompanion;
    private final Provider<Boolean> WakelockPlusApi;
    private final Provider<PortfolioProvider> WakelockPlusApiCompanion;
    private final Provider<AcquisitionFlowContract.IRepository> WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionFlowInteractor IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionFlowInteractor acquisitionFlowInteractor = new AcquisitionFlowInteractor(this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(), this.WakelockPlusApiCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.WakelockPlusApi.get().booleanValue(), this.ColorUtilsCompanion.get(), this.ArtificialStackFrames.get(), this.ToggleMessage.get(), this.Messages_gKt.get(), this.ToggleMessageCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 0;
        }
        return acquisitionFlowInteractor;
    }
}
