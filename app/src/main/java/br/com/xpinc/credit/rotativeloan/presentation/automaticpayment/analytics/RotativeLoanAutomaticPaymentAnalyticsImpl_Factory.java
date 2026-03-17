package br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanAutomaticPaymentAnalyticsImpl_Factory implements Factory<RotativeLoanAutomaticPaymentAnalyticsImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanAutomaticPaymentAnalyticsImpl rotativeLoanAutomaticPaymentAnalyticsImplColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanAutomaticPaymentAnalyticsImplColorUtils;
    }

    private RotativeLoanAutomaticPaymentAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.IsEnabledMessage = provider;
    }

    private RotativeLoanAutomaticPaymentAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentAnalyticsImpl rotativeLoanAutomaticPaymentAnalyticsImpl = new RotativeLoanAutomaticPaymentAnalyticsImpl(this.IsEnabledMessage.get());
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanAutomaticPaymentAnalyticsImpl;
    }

    public static RotativeLoanAutomaticPaymentAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider) {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentAnalyticsImpl_Factory rotativeLoanAutomaticPaymentAnalyticsImpl_Factory = new RotativeLoanAutomaticPaymentAnalyticsImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 75 / 0;
        }
        return rotativeLoanAutomaticPaymentAnalyticsImpl_Factory;
    }
}
