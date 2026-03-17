package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepSelectTransferenceBankAnalytics_Factory implements Factory<StepSelectTransferenceBankAnalytics> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<TransferenceUsingAgencyAndAccountActivity> ColorUtils;
    private final Provider<IAnalytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepSelectTransferenceBankAnalytics stepSelectTransferenceBankAnalyticsColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stepSelectTransferenceBankAnalyticsColorUtils;
    }

    private StepSelectTransferenceBankAnalytics_Factory(Provider<IAnalytics> provider, Provider<TransferenceUsingAgencyAndAccountActivity> provider2) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
    }

    private StepSelectTransferenceBankAnalytics ColorUtils() {
        int i = 2 % 2;
        StepSelectTransferenceBankAnalytics stepSelectTransferenceBankAnalytics = new StepSelectTransferenceBankAnalytics(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return stepSelectTransferenceBankAnalytics;
    }

    public static StepSelectTransferenceBankAnalytics_Factory ColorUtils(Provider<IAnalytics> provider, Provider<TransferenceUsingAgencyAndAccountActivity> provider2) {
        int i = 2 % 2;
        StepSelectTransferenceBankAnalytics_Factory stepSelectTransferenceBankAnalytics_Factory = new StepSelectTransferenceBankAnalytics_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stepSelectTransferenceBankAnalytics_Factory;
    }
}
