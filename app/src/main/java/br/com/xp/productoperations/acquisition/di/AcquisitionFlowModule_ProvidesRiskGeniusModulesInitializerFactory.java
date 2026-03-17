package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowModule_ProvidesRiskGeniusModulesInitializerFactory implements Factory<RiskGeniusModulesInitializer> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<SuitabilityType> ColorUtils;
    private final Provider<AcquisitionFlowActivity> ColorUtilsCompanion;
    private final Provider<FirebaseRemoteConfig> FlutterError;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionFlowModule_ProvidesRiskGeniusModulesInitializerFactory(Provider<FirebaseRemoteConfig> provider, Provider<SuitabilityType> provider2, Provider<String> provider3, Provider<AcquisitionFlowActivity> provider4) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtilsCompanion = provider4;
    }

    private RiskGeniusModulesInitializer ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializerColorUtils = ColorUtils(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 63;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return riskGeniusModulesInitializerColorUtils;
    }

    public static AcquisitionFlowModule_ProvidesRiskGeniusModulesInitializerFactory FlutterError(Provider<FirebaseRemoteConfig> provider, Provider<SuitabilityType> provider2, Provider<String> provider3, Provider<AcquisitionFlowActivity> provider4) {
        int i = 2 % 2;
        AcquisitionFlowModule_ProvidesRiskGeniusModulesInitializerFactory acquisitionFlowModule_ProvidesRiskGeniusModulesInitializerFactory = new AcquisitionFlowModule_ProvidesRiskGeniusModulesInitializerFactory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessageCompanion + 29;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionFlowModule_ProvidesRiskGeniusModulesInitializerFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RiskGeniusModulesInitializer ColorUtils(FirebaseRemoteConfig firebaseRemoteConfig, SuitabilityType suitabilityType, String str, AcquisitionFlowActivity acquisitionFlowActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializer = (RiskGeniusModulesInitializer) Preconditions.IsEnabledMessage(AcquisitionFlowModule.ColorUtilsCompanion(firebaseRemoteConfig, suitabilityType, str, acquisitionFlowActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = WakelockPlusApiCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusModulesInitializer;
    }
}
