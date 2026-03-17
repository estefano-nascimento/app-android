package br.com.xpinc.credit.rotativeloan.presentation.home.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanHomeAnalyticsImpl_Factory implements Factory<RotativeLoanHomeAnalyticsImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Analytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        RotativeLoanHomeAnalyticsImpl rotativeLoanHomeAnalyticsImplColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanHomeAnalyticsImplColorUtils;
    }

    private RotativeLoanHomeAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private RotativeLoanHomeAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        RotativeLoanHomeAnalyticsImpl rotativeLoanHomeAnalyticsImpl = new RotativeLoanHomeAnalyticsImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
        return rotativeLoanHomeAnalyticsImpl;
    }

    public static RotativeLoanHomeAnalyticsImpl_Factory ColorUtils(Provider<Analytics> provider) {
        int i = 2 % 2;
        RotativeLoanHomeAnalyticsImpl_Factory rotativeLoanHomeAnalyticsImpl_Factory = new RotativeLoanHomeAnalyticsImpl_Factory(provider);
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanHomeAnalyticsImpl_Factory;
    }
}
