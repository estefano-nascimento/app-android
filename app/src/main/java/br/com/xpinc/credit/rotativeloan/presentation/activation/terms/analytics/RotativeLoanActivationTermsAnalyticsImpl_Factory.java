package br.com.xpinc.credit.rotativeloan.presentation.activation.terms.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationTermsAnalyticsImpl_Factory implements Factory<RotativeLoanActivationTermsAnalyticsImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Analytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationTermsAnalyticsImpl rotativeLoanActivationTermsAnalyticsImplColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanActivationTermsAnalyticsImplColorUtils;
        }
        throw null;
    }

    private RotativeLoanActivationTermsAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.FlutterError = provider;
    }

    private RotativeLoanActivationTermsAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        RotativeLoanActivationTermsAnalyticsImpl rotativeLoanActivationTermsAnalyticsImpl = new RotativeLoanActivationTermsAnalyticsImpl(this.FlutterError.get());
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationTermsAnalyticsImpl;
    }

    public static RotativeLoanActivationTermsAnalyticsImpl_Factory IsEnabledMessage(Provider<Analytics> provider) {
        int i = 2 % 2;
        RotativeLoanActivationTermsAnalyticsImpl_Factory rotativeLoanActivationTermsAnalyticsImpl_Factory = new RotativeLoanActivationTermsAnalyticsImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanActivationTermsAnalyticsImpl_Factory;
        }
        throw null;
    }
}
