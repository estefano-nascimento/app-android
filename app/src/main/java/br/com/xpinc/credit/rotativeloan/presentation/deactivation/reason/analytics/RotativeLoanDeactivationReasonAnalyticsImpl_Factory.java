package br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanDeactivationReasonAnalyticsImpl_Factory implements Factory<RotativeLoanDeactivationReasonAnalyticsImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Analytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanDeactivationReasonAnalyticsImpl rotativeLoanDeactivationReasonAnalyticsImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanDeactivationReasonAnalyticsImplIsEnabledMessageCompanion;
    }

    private RotativeLoanDeactivationReasonAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private RotativeLoanDeactivationReasonAnalyticsImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RotativeLoanDeactivationReasonAnalyticsImpl rotativeLoanDeactivationReasonAnalyticsImpl = new RotativeLoanDeactivationReasonAnalyticsImpl(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 81 / 0;
        }
        return rotativeLoanDeactivationReasonAnalyticsImpl;
    }

    public static RotativeLoanDeactivationReasonAnalyticsImpl_Factory ColorUtils(Provider<Analytics> provider) {
        int i = 2 % 2;
        RotativeLoanDeactivationReasonAnalyticsImpl_Factory rotativeLoanDeactivationReasonAnalyticsImpl_Factory = new RotativeLoanDeactivationReasonAnalyticsImpl_Factory(provider);
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 91 / 0;
        }
        return rotativeLoanDeactivationReasonAnalyticsImpl_Factory;
    }
}
