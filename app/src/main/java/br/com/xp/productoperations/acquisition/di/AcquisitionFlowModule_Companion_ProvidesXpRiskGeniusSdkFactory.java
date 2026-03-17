package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_Companion_ProvidesXpRiskGeniusSdkFactory implements Factory<XpRiskGeniusSdk> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<RiskGeniusModulesInitializer> ColorUtilsCompanion;
    private final AcquisitionFlowModule.Companion FlutterError;
    private final Provider<RiskGeniusModulesInitializer> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusSdk xpRiskGeniusSdkColorUtils = ColorUtils();
        int i4 = ColorUtils + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return xpRiskGeniusSdkColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private XpRiskGeniusSdk ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusSdk xpRiskGeniusSdkColorUtils = ColorUtils(this.FlutterError, this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xpRiskGeniusSdkColorUtils;
    }

    private static XpRiskGeniusSdk ColorUtils(AcquisitionFlowModule.Companion companion, RiskGeniusModulesInitializer riskGeniusModulesInitializer, RiskGeniusModulesInitializer riskGeniusModulesInitializer2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusSdk xpRiskGeniusSdk = (XpRiskGeniusSdk) Preconditions.IsEnabledMessage(companion.ColorUtils(riskGeniusModulesInitializer, riskGeniusModulesInitializer2), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return xpRiskGeniusSdk;
    }
}
