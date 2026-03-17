package br.com.xpinc.credit.rotativeloan.presentation.payment.partial.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentPartialAnalyticsImpl_Factory implements Factory<RotativeLoanPaymentPartialAnalyticsImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private RotativeLoanPaymentPartialAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.ColorUtils = provider;
    }

    private RotativeLoanPaymentPartialAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        RotativeLoanPaymentPartialAnalyticsImpl rotativeLoanPaymentPartialAnalyticsImpl = new RotativeLoanPaymentPartialAnalyticsImpl(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanPaymentPartialAnalyticsImpl;
        }
        throw null;
    }

    public static RotativeLoanPaymentPartialAnalyticsImpl_Factory ColorUtils(Provider<Analytics> provider) {
        int i = 2 % 2;
        RotativeLoanPaymentPartialAnalyticsImpl_Factory rotativeLoanPaymentPartialAnalyticsImpl_Factory = new RotativeLoanPaymentPartialAnalyticsImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentPartialAnalyticsImpl_Factory;
    }
}
