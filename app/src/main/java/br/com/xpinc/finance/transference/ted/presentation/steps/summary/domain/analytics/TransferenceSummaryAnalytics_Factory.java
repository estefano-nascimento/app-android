package br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.analytics;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceSummaryAnalytics_Factory implements Factory<TransferenceSummaryAnalytics> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<IAnalytics> ColorUtilsCompanion;
    private final Provider<TransferenceUsingAgencyAndAccountActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        TransferenceSummaryAnalytics transferenceSummaryAnalyticsIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            transferenceSummaryAnalyticsIsEnabledMessage = IsEnabledMessage();
            int i3 = 82 / 0;
        } else {
            transferenceSummaryAnalyticsIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessage + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return transferenceSummaryAnalyticsIsEnabledMessage;
        }
        throw null;
    }

    private TransferenceSummaryAnalytics_Factory(Provider<TransferenceUsingAgencyAndAccountActivity> provider, Provider<IAnalytics> provider2) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private TransferenceSummaryAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        TransferenceSummaryAnalytics transferenceSummaryAnalytics = new TransferenceSummaryAnalytics(this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return transferenceSummaryAnalytics;
    }

    public static TransferenceSummaryAnalytics_Factory ColorUtils(Provider<TransferenceUsingAgencyAndAccountActivity> provider, Provider<IAnalytics> provider2) {
        int i = 2 % 2;
        TransferenceSummaryAnalytics_Factory transferenceSummaryAnalytics_Factory = new TransferenceSummaryAnalytics_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return transferenceSummaryAnalytics_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
