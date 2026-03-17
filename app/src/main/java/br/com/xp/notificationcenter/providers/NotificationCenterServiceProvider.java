package br.com.xp.notificationcenter.providers;

import br.com.xp.notificationcenter.service.NotificationCenterService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/notificationcenter/providers/NotificationCenterServiceProvider;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/notificationcenter/service/NotificationCenterService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xp/notificationcenter/service/NotificationCenterService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NotificationCenterServiceProvider {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    public static final NotificationCenterServiceProvider INSTANCE = new NotificationCenterServiceProvider();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private NotificationCenterServiceProvider() {
    }

    public static NotificationCenterService IsEnabledMessageCompanion(Retrofit p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object objIsEnabledMessage = p0.IsEnabledMessage(NotificationCenterService.class);
        Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
        NotificationCenterService notificationCenterService = (NotificationCenterService) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return notificationCenterService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 59;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
