package br.com.xp.notificationcenter.providers;

import br.com.xp.notificationcenter.domain.model.BuildType;
import br.com.xp.notificationcenter.network.Environment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/notificationcenter/providers/NotificationCenterLoggingInterceptorProvider;", "", "<init>", "()V", "Lbr/com/xp/notificationcenter/network/Environment;", "p0", "Lokhttp3/logging/HttpLoggingInterceptor;", "ColorUtils", "(Lbr/com/xp/notificationcenter/network/Environment;)Lokhttp3/logging/HttpLoggingInterceptor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NotificationCenterLoggingInterceptorProvider {
    private static int ColorUtils = 0;
    private static int FlutterError = 0;
    public static final NotificationCenterLoggingInterceptorProvider INSTANCE = new NotificationCenterLoggingInterceptorProvider();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    private NotificationCenterLoggingInterceptorProvider() {
    }

    public static HttpLoggingInterceptor ColorUtils(Environment p0) {
        HttpLoggingInterceptor level;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.IsEnabledMessage() != BuildType.RELEASE) {
            level = new HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY);
            Intrinsics.checkNotNullExpressionValue(level, "");
        } else {
            level = new HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.NONE);
            Intrinsics.checkNotNullExpressionValue(level, "");
        }
        int i4 = FlutterError + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return level;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 19;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 46 / 0;
        }
    }
}
