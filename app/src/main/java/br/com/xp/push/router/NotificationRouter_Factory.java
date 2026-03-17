package br.com.xp.push.router;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationRouter_Factory implements Factory<NotificationRouter> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<IAnalytics> ColorUtils;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private NotificationRouter_Factory(Provider<IReporter> provider, Provider<IAnalytics> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
    }

    private NotificationRouter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        NotificationRouter notificationRouter = new NotificationRouter(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return notificationRouter;
    }

    public static NotificationRouter_Factory ColorUtils(Provider<IReporter> provider, Provider<IAnalytics> provider2) {
        int i = 2 % 2;
        NotificationRouter_Factory notificationRouter_Factory = new NotificationRouter_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return notificationRouter_Factory;
        }
        throw null;
    }
}
