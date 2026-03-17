package br.com.xpinc.finance.digitalaccount.home.presentation.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PaymentActionsAnalyticsDelegateImpl_Factory implements Factory<PaymentActionsAnalyticsDelegateImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PaymentActionsAnalyticsDelegateImpl paymentActionsAnalyticsDelegateImplFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            paymentActionsAnalyticsDelegateImplFlutterError = FlutterError();
            int i3 = 23 / 0;
        } else {
            paymentActionsAnalyticsDelegateImplFlutterError = FlutterError();
        }
        int i4 = ColorUtilsCompanion + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return paymentActionsAnalyticsDelegateImplFlutterError;
    }

    private PaymentActionsAnalyticsDelegateImpl_Factory(Provider<Analytics> provider) {
        this.IsEnabledMessage = provider;
    }

    private PaymentActionsAnalyticsDelegateImpl FlutterError() {
        int i = 2 % 2;
        PaymentActionsAnalyticsDelegateImpl paymentActionsAnalyticsDelegateImpl = new PaymentActionsAnalyticsDelegateImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return paymentActionsAnalyticsDelegateImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PaymentActionsAnalyticsDelegateImpl_Factory IsEnabledMessageCompanion(Provider<Analytics> provider) {
        int i = 2 % 2;
        PaymentActionsAnalyticsDelegateImpl_Factory paymentActionsAnalyticsDelegateImpl_Factory = new PaymentActionsAnalyticsDelegateImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return paymentActionsAnalyticsDelegateImpl_Factory;
    }
}
