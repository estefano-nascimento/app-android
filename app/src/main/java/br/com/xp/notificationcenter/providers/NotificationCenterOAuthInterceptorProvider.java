package br.com.xp.notificationcenter.providers;

import br.com.xp.notificationcenter.domain.AuthProvider;
import br.com.xp.notificationcenter.service.OAuthInterceptor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/notificationcenter/providers/NotificationCenterOAuthInterceptorProvider;", "", "<init>", "()V", "Lbr/com/xp/notificationcenter/domain/AuthProvider;", "p0", "Lbr/com/xp/notificationcenter/service/OAuthInterceptor;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/AuthProvider;)Lbr/com/xp/notificationcenter/service/OAuthInterceptor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NotificationCenterOAuthInterceptorProvider {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    public static final NotificationCenterOAuthInterceptorProvider INSTANCE = new NotificationCenterOAuthInterceptorProvider();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    private NotificationCenterOAuthInterceptorProvider() {
    }

    public static OAuthInterceptor IsEnabledMessage(AuthProvider p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        OAuthInterceptor oAuthInterceptor = new OAuthInterceptor(p0);
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return oAuthInterceptor;
    }

    static {
        int i = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
