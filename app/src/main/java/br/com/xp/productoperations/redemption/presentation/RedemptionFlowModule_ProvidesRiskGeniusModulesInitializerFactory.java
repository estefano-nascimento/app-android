package br.com.xp.productoperations.redemption.presentation;

import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RedemptionFlowModule_ProvidesRiskGeniusModulesInitializerFactory implements Factory<RiskGeniusModulesInitializer> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<FirebaseRemoteConfig> ColorUtils;
    private final Provider<RedemptionFlowActivity> FlutterError;
    private final Provider<SuitabilityType> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 53;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return riskGeniusModulesInitializerIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RedemptionFlowModule_ProvidesRiskGeniusModulesInitializerFactory(Provider<FirebaseRemoteConfig> provider, Provider<SuitabilityType> provider2, Provider<String> provider3, Provider<RedemptionFlowActivity> provider4) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.FlutterError = provider4;
    }

    private RiskGeniusModulesInitializer IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializerIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i4 = WakelockPlusApiCompanion + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusModulesInitializerIsEnabledMessage;
    }

    public static RedemptionFlowModule_ProvidesRiskGeniusModulesInitializerFactory ColorUtilsCompanion(Provider<FirebaseRemoteConfig> provider, Provider<SuitabilityType> provider2, Provider<String> provider3, Provider<RedemptionFlowActivity> provider4) {
        int i = 2 % 2;
        RedemptionFlowModule_ProvidesRiskGeniusModulesInitializerFactory redemptionFlowModule_ProvidesRiskGeniusModulesInitializerFactory = new RedemptionFlowModule_ProvidesRiskGeniusModulesInitializerFactory(provider, provider2, provider3, provider4);
        int i2 = WakelockPlusApiCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return redemptionFlowModule_ProvidesRiskGeniusModulesInitializerFactory;
    }

    private static RiskGeniusModulesInitializer IsEnabledMessage(FirebaseRemoteConfig firebaseRemoteConfig, SuitabilityType suitabilityType, String str, RedemptionFlowActivity redemptionFlowActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializer = (RiskGeniusModulesInitializer) Preconditions.IsEnabledMessage(RedemptionFlowModule.IsEnabledMessage(firebaseRemoteConfig, suitabilityType, str, redemptionFlowActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 121;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
        return riskGeniusModulesInitializer;
    }
}
