package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.analytics;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepTransferenceSummaryAnalytics_Factory implements Factory<StepTransferenceSummaryAnalytics> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IAnalytics> ColorUtils;
    private final Provider<ToOtherOwnershipTransferenceActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryAnalytics stepTransferenceSummaryAnalyticsFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stepTransferenceSummaryAnalyticsFlutterError;
    }

    private StepTransferenceSummaryAnalytics_Factory(Provider<ToOtherOwnershipTransferenceActivity> provider, Provider<IAnalytics> provider2) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
    }

    private StepTransferenceSummaryAnalytics FlutterError() {
        int i = 2 % 2;
        StepTransferenceSummaryAnalytics stepTransferenceSummaryAnalytics = new StepTransferenceSummaryAnalytics(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stepTransferenceSummaryAnalytics;
    }

    public static StepTransferenceSummaryAnalytics_Factory FlutterError(Provider<ToOtherOwnershipTransferenceActivity> provider, Provider<IAnalytics> provider2) {
        int i = 2 % 2;
        StepTransferenceSummaryAnalytics_Factory stepTransferenceSummaryAnalytics_Factory = new StepTransferenceSummaryAnalytics_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stepTransferenceSummaryAnalytics_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
