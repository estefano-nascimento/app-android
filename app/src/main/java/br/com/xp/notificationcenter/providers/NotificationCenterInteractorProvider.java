package br.com.xp.notificationcenter.providers;

import android.content.Context;
import br.com.xp.notificationcenter.domain.AuthProvider;
import br.com.xp.notificationcenter.domain.INotificationCenterInteractor;
import br.com.xp.notificationcenter.domain.NotificationCenterInteractor;
import br.com.xp.notificationcenter.network.Environment;
import br.com.xp.notificationcenter.repository.IUserRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/notificationcenter/providers/NotificationCenterInteractorProvider;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xp/notificationcenter/network/Environment;", "p1", "Lbr/com/xp/notificationcenter/domain/AuthProvider;", "p2", "Lbr/com/xp/notificationcenter/domain/INotificationCenterInteractor;", "ColorUtils", "(Landroid/content/Context;Lbr/com/xp/notificationcenter/network/Environment;Lbr/com/xp/notificationcenter/domain/AuthProvider;)Lbr/com/xp/notificationcenter/domain/INotificationCenterInteractor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationCenterInteractorProvider {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    public static final NotificationCenterInteractorProvider INSTANCE = new NotificationCenterInteractorProvider();
    private static int IsEnabledMessageCompanion;

    private NotificationCenterInteractorProvider() {
    }

    public static INotificationCenterInteractor ColorUtils(Context p0, Environment p1, AuthProvider p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        NotificationCenterUserRepositoryProvider notificationCenterUserRepositoryProvider = NotificationCenterUserRepositoryProvider.INSTANCE;
        IUserRepository iUserRepositoryIsEnabledMessageCompanion = NotificationCenterUserRepositoryProvider.IsEnabledMessageCompanion(p0);
        NotificationCenterRepositoryProvider notificationCenterRepositoryProvider = NotificationCenterRepositoryProvider.INSTANCE;
        NotificationCenterInteractor notificationCenterInteractor = new NotificationCenterInteractor(iUserRepositoryIsEnabledMessageCompanion, NotificationCenterRepositoryProvider.IsEnabledMessage(p1, p2));
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return notificationCenterInteractor;
        }
        throw null;
    }

    static {
        int i = FlutterError + 29;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
