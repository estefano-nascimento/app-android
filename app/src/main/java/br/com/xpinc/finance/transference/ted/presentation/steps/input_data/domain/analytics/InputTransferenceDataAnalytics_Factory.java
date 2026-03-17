package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.analytics;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InputTransferenceDataAnalytics_Factory implements Factory<InputTransferenceDataAnalytics> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<IAnalytics> FlutterError;
    private final Provider<TransferenceUsingAgencyAndAccountActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InputTransferenceDataAnalytics inputTransferenceDataAnalyticsColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return inputTransferenceDataAnalyticsColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InputTransferenceDataAnalytics_Factory(Provider<IAnalytics> provider, Provider<TransferenceUsingAgencyAndAccountActivity> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private InputTransferenceDataAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        InputTransferenceDataAnalytics inputTransferenceDataAnalytics = new InputTransferenceDataAnalytics(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return inputTransferenceDataAnalytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InputTransferenceDataAnalytics_Factory IsEnabledMessage(Provider<IAnalytics> provider, Provider<TransferenceUsingAgencyAndAccountActivity> provider2) {
        int i = 2 % 2;
        InputTransferenceDataAnalytics_Factory inputTransferenceDataAnalytics_Factory = new InputTransferenceDataAnalytics_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return inputTransferenceDataAnalytics_Factory;
    }
}
