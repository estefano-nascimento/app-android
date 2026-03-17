package br.com.xpinc.finance.activation.termsandcondition.presentation.analytics;

import br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity;
import br.com.xpinc.financecomponenents.biometric.base.IBiometryAnalytics;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountTermsAndConditionsAnalytics_Factory implements Factory<DigitalAccountTermsAndConditionsAnalytics> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IAnalytics> ColorUtils;
    private final Provider<IBiometryAnalytics> FlutterError;
    private final Provider<DigitalAccountTermsAndConditionsActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountTermsAndConditionsAnalytics digitalAccountTermsAndConditionsAnalyticsIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountTermsAndConditionsAnalyticsIsEnabledMessage;
        }
        throw null;
    }

    private DigitalAccountTermsAndConditionsAnalytics_Factory(Provider<IAnalytics> provider, Provider<IBiometryAnalytics> provider2, Provider<DigitalAccountTermsAndConditionsActivity> provider3) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
    }

    private DigitalAccountTermsAndConditionsAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        DigitalAccountTermsAndConditionsAnalytics digitalAccountTermsAndConditionsAnalytics = new DigitalAccountTermsAndConditionsAnalytics(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountTermsAndConditionsAnalytics;
    }

    public static DigitalAccountTermsAndConditionsAnalytics_Factory IsEnabledMessageCompanion(Provider<IAnalytics> provider, Provider<IBiometryAnalytics> provider2, Provider<DigitalAccountTermsAndConditionsActivity> provider3) {
        int i = 2 % 2;
        DigitalAccountTermsAndConditionsAnalytics_Factory digitalAccountTermsAndConditionsAnalytics_Factory = new DigitalAccountTermsAndConditionsAnalytics_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
        return digitalAccountTermsAndConditionsAnalytics_Factory;
    }
}
