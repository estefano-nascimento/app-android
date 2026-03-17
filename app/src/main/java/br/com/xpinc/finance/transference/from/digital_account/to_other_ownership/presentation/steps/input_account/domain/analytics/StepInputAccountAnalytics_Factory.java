package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.analytics;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputAccountAnalytics_Factory implements Factory<StepInputAccountAnalytics> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<IAnalytics> FlutterError;
    private final Provider<ToOtherOwnershipTransferenceActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StepInputAccountAnalytics stepInputAccountAnalyticsColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stepInputAccountAnalyticsColorUtils;
    }

    private StepInputAccountAnalytics_Factory(Provider<IAnalytics> provider, Provider<ToOtherOwnershipTransferenceActivity> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessage = provider2;
    }

    private StepInputAccountAnalytics ColorUtils() {
        int i = 2 % 2;
        StepInputAccountAnalytics stepInputAccountAnalytics = new StepInputAccountAnalytics(this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stepInputAccountAnalytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StepInputAccountAnalytics_Factory IsEnabledMessage(Provider<IAnalytics> provider, Provider<ToOtherOwnershipTransferenceActivity> provider2) {
        int i = 2 % 2;
        StepInputAccountAnalytics_Factory stepInputAccountAnalytics_Factory = new StepInputAccountAnalytics_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stepInputAccountAnalytics_Factory;
    }
}
