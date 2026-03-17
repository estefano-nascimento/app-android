package br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentResumeAnalyticsImpl_Factory implements Factory<RotativeLoanPaymentResumeAnalyticsImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        RotativeLoanPaymentResumeAnalyticsImpl rotativeLoanPaymentResumeAnalyticsImplColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 68 / 0;
        }
        return rotativeLoanPaymentResumeAnalyticsImplColorUtilsCompanion;
    }

    private RotativeLoanPaymentResumeAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private RotativeLoanPaymentResumeAnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        RotativeLoanPaymentResumeAnalyticsImpl rotativeLoanPaymentResumeAnalyticsImpl = new RotativeLoanPaymentResumeAnalyticsImpl(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanPaymentResumeAnalyticsImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static RotativeLoanPaymentResumeAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider) {
        int i = 2 % 2;
        RotativeLoanPaymentResumeAnalyticsImpl_Factory rotativeLoanPaymentResumeAnalyticsImpl_Factory = new RotativeLoanPaymentResumeAnalyticsImpl_Factory(provider);
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentResumeAnalyticsImpl_Factory;
    }
}
