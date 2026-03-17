package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_Companion_ProvideRiskGeniusSimulateFactory implements Factory<DoRiskGeniusSimulate> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final AcquisitionFlowModule.Companion ColorUtilsCompanion;
    private final Provider<XpRiskGeniusSdk> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DoRiskGeniusSimulate doRiskGeniusSimulateFlutterError = FlutterError();
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return doRiskGeniusSimulateFlutterError;
    }

    private DoRiskGeniusSimulate FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        }
        int i3 = 75 / 0;
        return IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
    }

    private static DoRiskGeniusSimulate IsEnabledMessage(AcquisitionFlowModule.Companion companion, XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DoRiskGeniusSimulate doRiskGeniusSimulate = (DoRiskGeniusSimulate) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return doRiskGeniusSimulate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
