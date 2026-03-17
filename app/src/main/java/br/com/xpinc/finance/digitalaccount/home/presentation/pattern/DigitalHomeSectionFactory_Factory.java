package br.com.xpinc.finance.digitalaccount.home.presentation.pattern;

import android.content.res.Resources;
import br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.payment.vehiculardebts.IVehicularDebtsFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.transference.portability.ISalaryPortabilityFeatureToggle;
import br.com.xpinc.finance.digitalaccount.home.data.datasource.IDigitalAccountShortcutDataSource;
import br.com.xpinc.finance.financecomponents.allowlist.insurance.IInsuranceFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.ICreditCardFeatureFlag;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalHomeSectionFactory_Factory implements Factory<DigitalHomeSectionFactory> {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final Provider<Resources> ColorUtils;
    private final Provider<RemoteConfig> ColorUtilsCompanion;
    private final Provider<IOverdraftFeatureToggle> FlutterError;
    private final Provider<ICreditCardFeatureFlag> IsEnabledMessage;
    private final Provider<IInsuranceFeatureFlag> IsEnabledMessageCompanion;
    private final Provider<String> Messages_gKt;
    private final Provider<ISalaryPortabilityFeatureToggle> ToggleMessage;
    private final Provider<IDigitalAccountShortcutDataSource> ToggleMessageCompanion;
    private final Provider<IVehicularDebtsFeatureToggle> WakelockPlusApi;
    private final Provider<IRunningAppStrategy> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        DigitalHomeSectionFactory digitalHomeSectionFactoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalHomeSectionFactoryColorUtilsCompanion;
        }
        throw null;
    }

    private DigitalHomeSectionFactory_Factory(Provider<Resources> provider, Provider<IRunningAppStrategy> provider2, Provider<String> provider3, Provider<IDigitalAccountShortcutDataSource> provider4, Provider<IVehicularDebtsFeatureToggle> provider5, Provider<ISalaryPortabilityFeatureToggle> provider6, Provider<IInsuranceFeatureFlag> provider7, Provider<ICreditCardFeatureFlag> provider8, Provider<RemoteConfig> provider9, Provider<IOverdraftFeatureToggle> provider10) {
        this.ColorUtils = provider;
        this.WakelockPlusApiCompanion = provider2;
        this.Messages_gKt = provider3;
        this.ToggleMessageCompanion = provider4;
        this.WakelockPlusApi = provider5;
        this.ToggleMessage = provider6;
        this.IsEnabledMessageCompanion = provider7;
        this.IsEnabledMessage = provider8;
        this.ColorUtilsCompanion = provider9;
        this.FlutterError = provider10;
    }

    private DigitalHomeSectionFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        DigitalHomeSectionFactory digitalHomeSectionFactory = new DigitalHomeSectionFactory(this.ColorUtils.get(), this.WakelockPlusApiCompanion.get(), this.Messages_gKt.get(), this.ToggleMessageCompanion.get(), this.WakelockPlusApi.get(), this.ToggleMessage.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 96 / 0;
        }
        return digitalHomeSectionFactory;
    }

    public static DigitalHomeSectionFactory_Factory FlutterError(Provider<Resources> provider, Provider<IRunningAppStrategy> provider2, Provider<String> provider3, Provider<IDigitalAccountShortcutDataSource> provider4, Provider<IVehicularDebtsFeatureToggle> provider5, Provider<ISalaryPortabilityFeatureToggle> provider6, Provider<IInsuranceFeatureFlag> provider7, Provider<ICreditCardFeatureFlag> provider8, Provider<RemoteConfig> provider9, Provider<IOverdraftFeatureToggle> provider10) {
        int i = 2 % 2;
        DigitalHomeSectionFactory_Factory digitalHomeSectionFactory_Factory = new DigitalHomeSectionFactory_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalHomeSectionFactory_Factory;
        }
        throw null;
    }
}
