package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.productoperations.redemption.presentation.RedemptionFlowModule;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RedemptionFlowModule_Companion_ProvidesRiskGeniusModulesInitializerFactory implements Factory<RiskGeniusModulesInitializer> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<SuitabilityType> ColorUtils;
    private final RedemptionFlowModule.Companion ColorUtilsCompanion;
    private final Provider<RedemptionFlowActivity> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<FirebaseRemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializerColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 55;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
        return riskGeniusModulesInitializerColorUtilsCompanion;
    }

    private RiskGeniusModulesInitializer ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializerFlutterError = FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i4 = ToggleMessageCompanion + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return riskGeniusModulesInitializerFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RiskGeniusModulesInitializer FlutterError(RedemptionFlowModule.Companion companion, FirebaseRemoteConfig firebaseRemoteConfig, SuitabilityType suitabilityType, String str, RedemptionFlowActivity redemptionFlowActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializer = (RiskGeniusModulesInitializer) Preconditions.IsEnabledMessage(companion.ColorUtils(firebaseRemoteConfig, suitabilityType, str, redemptionFlowActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusModulesInitializer;
    }
}
