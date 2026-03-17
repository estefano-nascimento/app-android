package br.com.xp.carteira.messaging;

import br.com.xp.notificationdata.data.NotificationCache;
import br.com.xp.push.router.INotificationRouter;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class NotificationClickReceiver_MembersInjector implements MembersInjector<NotificationClickReceiver> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<NotificationCache> ColorUtils;
    private final Provider<INotificationRouter> ColorUtilsCompanion;
    private final Provider<FirebaseRemoteConfig> FlutterError;
    private final Provider<CustomerCache> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((NotificationClickReceiver) obj);
        int i4 = Messages_gKt + 121;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
    }

    private void ColorUtils(NotificationClickReceiver notificationClickReceiver) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(notificationClickReceiver, this.ColorUtilsCompanion.get());
        ColorUtils(notificationClickReceiver, this.ColorUtils.get());
        IsEnabledMessage(notificationClickReceiver, this.IsEnabledMessageCompanion.get());
        FlutterError(notificationClickReceiver, this.IsEnabledMessage.get());
        IsEnabledMessage(notificationClickReceiver, this.FlutterError.get());
        int i4 = WakelockPlusApi + 55;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessageCompanion(NotificationClickReceiver notificationClickReceiver, INotificationRouter iNotificationRouter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        notificationClickReceiver.notificationRouter = iNotificationRouter;
        int i4 = Messages_gKt + 43;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
    }

    public static void ColorUtils(NotificationClickReceiver notificationClickReceiver, NotificationCache notificationCache) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        notificationClickReceiver.notificationCache = notificationCache;
        int i4 = WakelockPlusApi + 17;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static void IsEnabledMessage(NotificationClickReceiver notificationClickReceiver, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        notificationClickReceiver.reporter = iReporter;
        int i4 = Messages_gKt + 81;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
    }

    public static void FlutterError(NotificationClickReceiver notificationClickReceiver, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        notificationClickReceiver.customerCache = customerCache;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void IsEnabledMessage(NotificationClickReceiver notificationClickReceiver, FirebaseRemoteConfig firebaseRemoteConfig) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        notificationClickReceiver.firebaseRemoteConfig = firebaseRemoteConfig;
        int i4 = WakelockPlusApi + 25;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }
}
