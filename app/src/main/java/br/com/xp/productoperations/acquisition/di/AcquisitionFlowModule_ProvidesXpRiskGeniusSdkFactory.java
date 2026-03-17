package br.com.xp.productoperations.acquisition.di;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowModule_ProvidesXpRiskGeniusSdkFactory implements Factory<XpRiskGeniusSdk> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<RiskGeniusModulesInitializer> FlutterError;
    private final Provider<RiskGeniusModulesInitializer> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        XpRiskGeniusSdk xpRiskGeniusSdkFlutterError = FlutterError();
        int i3 = ColorUtils + 109;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return xpRiskGeniusSdkFlutterError;
        }
        throw null;
    }

    private AcquisitionFlowModule_ProvidesXpRiskGeniusSdkFactory(Provider<RiskGeniusModulesInitializer> provider, Provider<RiskGeniusModulesInitializer> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
    }

    private XpRiskGeniusSdk FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        XpRiskGeniusSdk xpRiskGeniusSdkIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i3 = ColorUtilsCompanion + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return xpRiskGeniusSdkIsEnabledMessage;
    }

    public static AcquisitionFlowModule_ProvidesXpRiskGeniusSdkFactory ColorUtilsCompanion(Provider<RiskGeniusModulesInitializer> provider, Provider<RiskGeniusModulesInitializer> provider2) {
        int i = 2 % 2;
        AcquisitionFlowModule_ProvidesXpRiskGeniusSdkFactory acquisitionFlowModule_ProvidesXpRiskGeniusSdkFactory = new AcquisitionFlowModule_ProvidesXpRiskGeniusSdkFactory(provider, provider2);
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionFlowModule_ProvidesXpRiskGeniusSdkFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static XpRiskGeniusSdk IsEnabledMessage(RiskGeniusModulesInitializer riskGeniusModulesInitializer, RiskGeniusModulesInitializer riskGeniusModulesInitializer2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusSdk xpRiskGeniusSdk = (XpRiskGeniusSdk) Preconditions.IsEnabledMessage(AcquisitionFlowModule.IsEnabledMessageCompanion(riskGeniusModulesInitializer, riskGeniusModulesInitializer2), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xpRiskGeniusSdk;
    }
}
