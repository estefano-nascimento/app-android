package br.com.xp.notificationcenter.providers;

import br.com.xp.notificationcenter.domain.AuthProvider;
import br.com.xp.notificationcenter.network.Environment;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/notificationcenter/providers/NotificationCenterOkHttpProvider;", "", "<init>", "()V", "Lbr/com/xp/notificationcenter/network/Environment;", "p0", "Lbr/com/xp/notificationcenter/domain/AuthProvider;", "p1", "Lokhttp3/OkHttpClient;", "ColorUtilsCompanion", "(Lbr/com/xp/notificationcenter/network/Environment;Lbr/com/xp/notificationcenter/domain/AuthProvider;)Lokhttp3/OkHttpClient;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NotificationCenterOkHttpProvider {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    public static final NotificationCenterOkHttpProvider INSTANCE = new NotificationCenterOkHttpProvider();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private NotificationCenterOkHttpProvider() {
    }

    public static OkHttpClient ColorUtilsCompanion(Environment p0, AuthProvider p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        NotificationCenterSubscriptionKeyInterceptorProvider notificationCenterSubscriptionKeyInterceptorProvider = NotificationCenterSubscriptionKeyInterceptorProvider.INSTANCE;
        OkHttpClient.Builder builderAddInterceptor = builder.addInterceptor(NotificationCenterSubscriptionKeyInterceptorProvider.IsEnabledMessage(p0));
        NotificationCenterOAuthInterceptorProvider notificationCenterOAuthInterceptorProvider = NotificationCenterOAuthInterceptorProvider.INSTANCE;
        OkHttpClient.Builder builderAddInterceptor2 = builderAddInterceptor.addInterceptor(NotificationCenterOAuthInterceptorProvider.IsEnabledMessage(p1));
        NotificationCenterLoggingInterceptorProvider notificationCenterLoggingInterceptorProvider = NotificationCenterLoggingInterceptorProvider.INSTANCE;
        OkHttpClient.Builder builderAddInterceptor3 = builderAddInterceptor2.addInterceptor(NotificationCenterLoggingInterceptorProvider.ColorUtils(p0));
        Iterator<T> it = p0.FlutterError().iterator();
        while (!(!it.hasNext())) {
            int i2 = ColorUtilsCompanion + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            builderAddInterceptor3.addInterceptor((Interceptor) it.next());
            int i4 = FlutterError + 67;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        OkHttpClient okHttpClientBuild = builderAddInterceptor3.readTimeout(60L, TimeUnit.SECONDS).connectTimeout(60L, TimeUnit.SECONDS).build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "");
        return okHttpClientBuild;
    }

    static {
        int i = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
