package br.com.xp.push.approvals.data;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ApprovalsAnalytics_Factory implements Factory<ApprovalsAnalytics> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<IAnalytics> ColorUtilsCompanion;
    private final Provider<IAnalyticsCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsAnalytics approvalsAnalyticsColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return approvalsAnalyticsColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ApprovalsAnalytics_Factory(Provider<IAnalytics> provider, Provider<IAnalyticsCache> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private ApprovalsAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        ApprovalsAnalytics approvalsAnalytics = new ApprovalsAnalytics(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return approvalsAnalytics;
    }

    public static ApprovalsAnalytics_Factory ColorUtils(Provider<IAnalytics> provider, Provider<IAnalyticsCache> provider2) {
        int i = 2 % 2;
        ApprovalsAnalytics_Factory approvalsAnalytics_Factory = new ApprovalsAnalytics_Factory(provider, provider2);
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return approvalsAnalytics_Factory;
    }
}
