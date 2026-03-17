package br.com.xpinc.credit.rotativeloan.presentation.payment.options.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentOptionsAnalyticsImpl_Factory implements Factory<RotativeLoanPaymentOptionsAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Analytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentOptionsAnalyticsImpl rotativeLoanPaymentOptionsAnalyticsImplColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentOptionsAnalyticsImplColorUtils;
    }

    private RotativeLoanPaymentOptionsAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private RotativeLoanPaymentOptionsAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        RotativeLoanPaymentOptionsAnalyticsImpl rotativeLoanPaymentOptionsAnalyticsImpl = new RotativeLoanPaymentOptionsAnalyticsImpl(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanPaymentOptionsAnalyticsImpl;
        }
        throw null;
    }

    public static RotativeLoanPaymentOptionsAnalyticsImpl_Factory FlutterError(Provider<Analytics> provider) {
        int i = 2 % 2;
        RotativeLoanPaymentOptionsAnalyticsImpl_Factory rotativeLoanPaymentOptionsAnalyticsImpl_Factory = new RotativeLoanPaymentOptionsAnalyticsImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentOptionsAnalyticsImpl_Factory;
    }
}
