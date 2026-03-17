package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.analytics;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InputTransferenceValueAnalytics_Factory implements Factory<InputTransferenceValueAnalytics> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<TransferenceUsingAgencyAndAccountActivity> ColorUtilsCompanion;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InputTransferenceValueAnalytics inputTransferenceValueAnalyticsIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        return inputTransferenceValueAnalyticsIsEnabledMessage;
    }

    private InputTransferenceValueAnalytics_Factory(Provider<TransferenceUsingAgencyAndAccountActivity> provider, Provider<Analytics> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private InputTransferenceValueAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        InputTransferenceValueAnalytics inputTransferenceValueAnalytics = new InputTransferenceValueAnalytics(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return inputTransferenceValueAnalytics;
        }
        throw null;
    }

    public static InputTransferenceValueAnalytics_Factory FlutterError(Provider<TransferenceUsingAgencyAndAccountActivity> provider, Provider<Analytics> provider2) {
        int i = 2 % 2;
        InputTransferenceValueAnalytics_Factory inputTransferenceValueAnalytics_Factory = new InputTransferenceValueAnalytics_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return inputTransferenceValueAnalytics_Factory;
    }
}
