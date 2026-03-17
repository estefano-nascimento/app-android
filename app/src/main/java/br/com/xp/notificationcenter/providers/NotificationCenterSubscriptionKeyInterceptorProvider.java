package br.com.xp.notificationcenter.providers;

import br.com.xp.notificationcenter.network.Environment;
import br.com.xp.notificationcenter.service.SubscriptionKeyInterceptor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/notificationcenter/providers/NotificationCenterSubscriptionKeyInterceptorProvider;", "", "<init>", "()V", "Lbr/com/xp/notificationcenter/network/Environment;", "p0", "Lokhttp3/Interceptor;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/network/Environment;)Lokhttp3/Interceptor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NotificationCenterSubscriptionKeyInterceptorProvider {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final NotificationCenterSubscriptionKeyInterceptorProvider INSTANCE = new NotificationCenterSubscriptionKeyInterceptorProvider();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private NotificationCenterSubscriptionKeyInterceptorProvider() {
    }

    public static Interceptor IsEnabledMessage(Environment p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        NotificationCenterSubscriptionKeyProvider notificationCenterSubscriptionKeyProvider = NotificationCenterSubscriptionKeyProvider.INSTANCE;
        SubscriptionKeyInterceptor subscriptionKeyInterceptor = new SubscriptionKeyInterceptor(NotificationCenterSubscriptionKeyProvider.FlutterError(p0));
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return subscriptionKeyInterceptor;
    }

    static {
        int i = ColorUtilsCompanion + 23;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
