package br.com.xpinc.finance.activation.feedback.presentation.analytics;

import br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountActivationFeedbackAnalytics_Factory implements Factory<DigitalAccountActivationFeedbackAnalytics> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<DigitalAccountActivationFeedbackActivity> FlutterError;
    private final Provider<IAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationFeedbackAnalytics digitalAccountActivationFeedbackAnalyticsIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountActivationFeedbackAnalyticsIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DigitalAccountActivationFeedbackAnalytics_Factory(Provider<DigitalAccountActivationFeedbackActivity> provider, Provider<IAnalytics> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private DigitalAccountActivationFeedbackAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        DigitalAccountActivationFeedbackAnalytics digitalAccountActivationFeedbackAnalytics = new DigitalAccountActivationFeedbackAnalytics(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 71 / 0;
        }
        return digitalAccountActivationFeedbackAnalytics;
    }

    public static DigitalAccountActivationFeedbackAnalytics_Factory ColorUtilsCompanion(Provider<DigitalAccountActivationFeedbackActivity> provider, Provider<IAnalytics> provider2) {
        int i = 2 % 2;
        DigitalAccountActivationFeedbackAnalytics_Factory digitalAccountActivationFeedbackAnalytics_Factory = new DigitalAccountActivationFeedbackAnalytics_Factory(provider, provider2);
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountActivationFeedbackAnalytics_Factory;
    }
}
