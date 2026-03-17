package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InputTransferenceValueAnalytics_Factory implements Factory<InputTransferenceValueAnalytics> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IAnalytics> ColorUtils;
    private final Provider<ToOtherOwnershipTransferenceActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InputTransferenceValueAnalytics inputTransferenceValueAnalyticsColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return inputTransferenceValueAnalyticsColorUtilsCompanion;
    }

    private InputTransferenceValueAnalytics_Factory(Provider<ToOtherOwnershipTransferenceActivity> provider, Provider<IAnalytics> provider2) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
    }

    private InputTransferenceValueAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        InputTransferenceValueAnalytics inputTransferenceValueAnalytics = new InputTransferenceValueAnalytics(this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 16 / 0;
        }
        return inputTransferenceValueAnalytics;
    }

    public static InputTransferenceValueAnalytics_Factory IsEnabledMessageCompanion(Provider<ToOtherOwnershipTransferenceActivity> provider, Provider<IAnalytics> provider2) {
        int i = 2 % 2;
        InputTransferenceValueAnalytics_Factory inputTransferenceValueAnalytics_Factory = new InputTransferenceValueAnalytics_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return inputTransferenceValueAnalytics_Factory;
    }
}
