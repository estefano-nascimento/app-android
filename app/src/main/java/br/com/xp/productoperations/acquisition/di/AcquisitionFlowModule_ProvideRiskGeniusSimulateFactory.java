package br.com.xp.productoperations.acquisition.di;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowModule_ProvideRiskGeniusSimulateFactory implements Factory<DoRiskGeniusSimulate> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<XpRiskGeniusSdk> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DoRiskGeniusSimulate doRiskGeniusSimulateColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return doRiskGeniusSimulateColorUtils;
    }

    private AcquisitionFlowModule_ProvideRiskGeniusSimulateFactory(Provider<XpRiskGeniusSdk> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private DoRiskGeniusSimulate ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        }
        int i3 = 44 / 0;
        return IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
    }

    public static AcquisitionFlowModule_ProvideRiskGeniusSimulateFactory IsEnabledMessageCompanion(Provider<XpRiskGeniusSdk> provider) {
        int i = 2 % 2;
        AcquisitionFlowModule_ProvideRiskGeniusSimulateFactory acquisitionFlowModule_ProvideRiskGeniusSimulateFactory = new AcquisitionFlowModule_ProvideRiskGeniusSimulateFactory(provider);
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionFlowModule_ProvideRiskGeniusSimulateFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static DoRiskGeniusSimulate IsEnabledMessageCompanion(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DoRiskGeniusSimulate doRiskGeniusSimulate = (DoRiskGeniusSimulate) Preconditions.IsEnabledMessage(AcquisitionFlowModule.FlutterError(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return doRiskGeniusSimulate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
