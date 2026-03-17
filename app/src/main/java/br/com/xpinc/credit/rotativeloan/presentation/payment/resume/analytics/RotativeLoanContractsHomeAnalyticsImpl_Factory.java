package br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsHomeAnalyticsImpl_Factory implements Factory<RotativeLoanContractsHomeAnalyticsImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsHomeAnalyticsImpl rotativeLoanContractsHomeAnalyticsImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanContractsHomeAnalyticsImplIsEnabledMessage;
    }

    private RotativeLoanContractsHomeAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.FlutterError = provider;
    }

    private RotativeLoanContractsHomeAnalyticsImpl IsEnabledMessage() {
        int i = 2 % 2;
        RotativeLoanContractsHomeAnalyticsImpl rotativeLoanContractsHomeAnalyticsImpl = new RotativeLoanContractsHomeAnalyticsImpl(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanContractsHomeAnalyticsImpl;
        }
        throw null;
    }

    public static RotativeLoanContractsHomeAnalyticsImpl_Factory ColorUtils(Provider<Analytics> provider) {
        int i = 2 % 2;
        RotativeLoanContractsHomeAnalyticsImpl_Factory rotativeLoanContractsHomeAnalyticsImpl_Factory = new RotativeLoanContractsHomeAnalyticsImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanContractsHomeAnalyticsImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
