package br.com.xpinc.global.quickaccess.data;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class QuickAccessAnalyticsImpl_Factory implements Factory<QuickAccessAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<IAnalytics> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessAnalyticsImpl quickAccessAnalyticsImplColorUtils = ColorUtils();
        int i4 = ColorUtils + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 99 / 0;
        }
        return quickAccessAnalyticsImplColorUtils;
    }

    private QuickAccessAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        QuickAccessAnalyticsImpl quickAccessAnalyticsImpl = new QuickAccessAnalyticsImpl(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return quickAccessAnalyticsImpl;
    }
}
