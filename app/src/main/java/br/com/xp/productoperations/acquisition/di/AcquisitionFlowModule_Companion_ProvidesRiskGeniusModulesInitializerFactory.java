package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule;
import br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_Companion_ProvidesRiskGeniusModulesInitializerFactory implements Factory<RiskGeniusModulesInitializer> {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<FirebaseRemoteConfig> ColorUtils;
    private final Provider<SuitabilityType> ColorUtilsCompanion;
    private final Provider<String> FlutterError;
    private final Provider<AcquisitionFlowActivity> IsEnabledMessage;
    private final AcquisitionFlowModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return riskGeniusModulesInitializerIsEnabledMessageCompanion;
    }

    private RiskGeniusModulesInitializer IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializerColorUtils = ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i4 = WakelockPlusApiCompanion + 35;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusModulesInitializerColorUtils;
    }

    private static RiskGeniusModulesInitializer ColorUtils(AcquisitionFlowModule.Companion companion, FirebaseRemoteConfig firebaseRemoteConfig, SuitabilityType suitabilityType, String str, AcquisitionFlowActivity acquisitionFlowActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializer = (RiskGeniusModulesInitializer) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(firebaseRemoteConfig, suitabilityType, str, acquisitionFlowActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = WakelockPlusApiCompanion + 23;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusModulesInitializer;
    }
}
