package br.com.xpinc.credit.rotativeloan.presentation.contracts.details.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsDetailsAnalyticsImpl_Factory implements Factory<RotativeLoanContractsDetailsAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Analytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RotativeLoanContractsDetailsAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private RotativeLoanContractsDetailsAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        RotativeLoanContractsDetailsAnalyticsImpl rotativeLoanContractsDetailsAnalyticsImpl = new RotativeLoanContractsDetailsAnalyticsImpl(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsDetailsAnalyticsImpl;
    }

    public static RotativeLoanContractsDetailsAnalyticsImpl_Factory FlutterError(Provider<Analytics> provider) {
        int i = 2 % 2;
        RotativeLoanContractsDetailsAnalyticsImpl_Factory rotativeLoanContractsDetailsAnalyticsImpl_Factory = new RotativeLoanContractsDetailsAnalyticsImpl_Factory(provider);
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsDetailsAnalyticsImpl_Factory;
    }
}
