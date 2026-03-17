package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.productoperations.redemption.presentation.RedemptionFlowModule;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RedemptionFlowModule_Companion_ProvidesXpRiskGeniusSdkFactory implements Factory<XpRiskGeniusSdk> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<RiskGeniusModulesInitializer> FlutterError;
    private final RedemptionFlowModule.Companion IsEnabledMessage;
    private final Provider<RiskGeniusModulesInitializer> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusSdk xpRiskGeniusSdkIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xpRiskGeniusSdkIsEnabledMessageCompanion;
    }

    private XpRiskGeniusSdk IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(this.IsEnabledMessage, this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
            throw null;
        }
        XpRiskGeniusSdk xpRiskGeniusSdkIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtils + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return xpRiskGeniusSdkIsEnabledMessageCompanion;
    }

    private static XpRiskGeniusSdk IsEnabledMessageCompanion(RedemptionFlowModule.Companion companion, RiskGeniusModulesInitializer riskGeniusModulesInitializer, RiskGeniusModulesInitializer riskGeniusModulesInitializer2) {
        XpRiskGeniusSdk xpRiskGeniusSdk;
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(riskGeniusModulesInitializer, riskGeniusModulesInitializer2), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            xpRiskGeniusSdk = (XpRiskGeniusSdk) objIsEnabledMessage;
            int i4 = 54 / 0;
        } else {
            xpRiskGeniusSdk = (XpRiskGeniusSdk) objIsEnabledMessage;
        }
        int i5 = ColorUtilsCompanion + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return xpRiskGeniusSdk;
    }
}
