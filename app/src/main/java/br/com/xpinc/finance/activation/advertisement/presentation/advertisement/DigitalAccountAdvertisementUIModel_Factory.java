package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.finance.activation.advertisement.presentation.pattern.IDigitalAccountAdvertisementFeedbackBuilder;
import br.com.xpinc.finance.appconfig.firebase.activation.advertisement.IDigitalAccountAdvertisementFeatureToggle;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementUIModel_Factory implements Factory<DigitalAccountAdvertisementUIModel> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<String> ColorUtils;
    private final Provider<IRunningAppStrategy> FlutterError;
    private final Provider<IDigitalAccountAdvertisementFeedbackBuilder> IsEnabledMessage;
    private final Provider<IDigitalAccountAdvertisementFeatureToggle> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountAdvertisementUIModel digitalAccountAdvertisementUIModelColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanion + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountAdvertisementUIModelColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DigitalAccountAdvertisementUIModel_Factory(Provider<IDigitalAccountAdvertisementFeedbackBuilder> provider, Provider<IRunningAppStrategy> provider2, Provider<String> provider3, Provider<IDigitalAccountAdvertisementFeatureToggle> provider4) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessageCompanion = provider4;
    }

    private DigitalAccountAdvertisementUIModel ColorUtils() {
        int i = 2 % 2;
        DigitalAccountAdvertisementUIModel digitalAccountAdvertisementUIModel = new DigitalAccountAdvertisementUIModel(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApiCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountAdvertisementUIModel;
    }

    public static DigitalAccountAdvertisementUIModel_Factory ColorUtilsCompanion(Provider<IDigitalAccountAdvertisementFeedbackBuilder> provider, Provider<IRunningAppStrategy> provider2, Provider<String> provider3, Provider<IDigitalAccountAdvertisementFeatureToggle> provider4) {
        int i = 2 % 2;
        DigitalAccountAdvertisementUIModel_Factory digitalAccountAdvertisementUIModel_Factory = new DigitalAccountAdvertisementUIModel_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 43;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountAdvertisementUIModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
