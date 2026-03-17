package br.com.xp.notificationcenter.providers;

import br.com.xp.notificationcenter.domain.AuthProvider;
import br.com.xp.notificationcenter.domain.model.BuildType;
import br.com.xp.notificationcenter.network.Environment;
import br.com.xp.notificationcenter.repository.INotificationCenterRepository;
import br.com.xp.notificationcenter.repository.NotificationCenterRepository;
import br.com.xp.notificationcenter.repository.NotificationCenterRepositoryMock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/notificationcenter/providers/NotificationCenterRepositoryProvider;", "", "<init>", "()V", "Lbr/com/xp/notificationcenter/network/Environment;", "p0", "Lbr/com/xp/notificationcenter/domain/AuthProvider;", "p1", "Lbr/com/xp/notificationcenter/repository/INotificationCenterRepository;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/network/Environment;Lbr/com/xp/notificationcenter/domain/AuthProvider;)Lbr/com/xp/notificationcenter/repository/INotificationCenterRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NotificationCenterRepositoryProvider {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public static final NotificationCenterRepositoryProvider INSTANCE = new NotificationCenterRepositoryProvider();
    private static int IsEnabledMessageCompanion;

    private NotificationCenterRepositoryProvider() {
    }

    public static INotificationCenterRepository IsEnabledMessage(Environment p0, AuthProvider p1) {
        NotificationCenterRepository notificationCenterRepository;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0.IsEnabledMessage() == BuildType.MOCK) {
            notificationCenterRepository = new NotificationCenterRepositoryMock();
        } else {
            NotificationCenterServiceProvider notificationCenterServiceProvider = NotificationCenterServiceProvider.INSTANCE;
            NotificationCenterRetrofitProvider notificationCenterRetrofitProvider = NotificationCenterRetrofitProvider.INSTANCE;
            notificationCenterRepository = new NotificationCenterRepository(NotificationCenterServiceProvider.IsEnabledMessageCompanion(NotificationCenterRetrofitProvider.FlutterError(p0, p1)));
            int i2 = IsEnabledMessageCompanion + 15;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = IsEnabledMessageCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return notificationCenterRepository;
    }

    static {
        int i = FlutterError + 99;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
