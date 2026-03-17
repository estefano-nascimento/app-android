package br.com.xpinc.credit.rotativeloan.presentation.feedback.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentFeedbackAnalyticsImpl_Factory implements Factory<RotativeLoanPaymentFeedbackAnalyticsImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RotativeLoanPaymentFeedbackAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.IsEnabledMessage = provider;
    }

    private RotativeLoanPaymentFeedbackAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        RotativeLoanPaymentFeedbackAnalyticsImpl rotativeLoanPaymentFeedbackAnalyticsImpl = new RotativeLoanPaymentFeedbackAnalyticsImpl(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentFeedbackAnalyticsImpl;
    }

    public static RotativeLoanPaymentFeedbackAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider) {
        int i = 2 % 2;
        RotativeLoanPaymentFeedbackAnalyticsImpl_Factory rotativeLoanPaymentFeedbackAnalyticsImpl_Factory = new RotativeLoanPaymentFeedbackAnalyticsImpl_Factory(provider);
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentFeedbackAnalyticsImpl_Factory;
    }
}
