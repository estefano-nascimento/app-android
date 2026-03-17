package br.com.xp.productoperations.redemption.presentation;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RedemptionFlowModule_ProvidesXpRiskGeniusSdkFactory implements Factory<XpRiskGeniusSdk> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<RiskGeniusModulesInitializer> FlutterError;
    private final Provider<RiskGeniusModulesInitializer> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusSdk xpRiskGeniusSdkColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 14 / 0;
        }
        return xpRiskGeniusSdkColorUtilsCompanion;
    }

    private RedemptionFlowModule_ProvidesXpRiskGeniusSdkFactory(Provider<RiskGeniusModulesInitializer> provider, Provider<RiskGeniusModulesInitializer> provider2) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
    }

    private XpRiskGeniusSdk ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage.get(), this.FlutterError.get());
        }
        int i3 = 93 / 0;
        return ColorUtilsCompanion(this.IsEnabledMessage.get(), this.FlutterError.get());
    }

    public static RedemptionFlowModule_ProvidesXpRiskGeniusSdkFactory ColorUtils(Provider<RiskGeniusModulesInitializer> provider, Provider<RiskGeniusModulesInitializer> provider2) {
        int i = 2 % 2;
        RedemptionFlowModule_ProvidesXpRiskGeniusSdkFactory redemptionFlowModule_ProvidesXpRiskGeniusSdkFactory = new RedemptionFlowModule_ProvidesXpRiskGeniusSdkFactory(provider, provider2);
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return redemptionFlowModule_ProvidesXpRiskGeniusSdkFactory;
        }
        throw null;
    }

    private static XpRiskGeniusSdk ColorUtilsCompanion(RiskGeniusModulesInitializer riskGeniusModulesInitializer, RiskGeniusModulesInitializer riskGeniusModulesInitializer2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusSdk xpRiskGeniusSdk = (XpRiskGeniusSdk) Preconditions.IsEnabledMessage(RedemptionFlowModule.IsEnabledMessage(riskGeniusModulesInitializer, riskGeniusModulesInitializer2), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return xpRiskGeniusSdk;
        }
        throw null;
    }
}
