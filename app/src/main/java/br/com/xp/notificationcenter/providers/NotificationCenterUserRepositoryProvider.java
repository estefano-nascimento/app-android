package br.com.xp.notificationcenter.providers;

import android.content.Context;
import br.com.xp.notificationcenter.repository.IUserRepository;
import br.com.xp.notificationcenter.repository.UserRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/notificationcenter/providers/NotificationCenterUserRepositoryProvider;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xp/notificationcenter/repository/IUserRepository;", "IsEnabledMessageCompanion", "(Landroid/content/Context;)Lbr/com/xp/notificationcenter/repository/IUserRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NotificationCenterUserRepositoryProvider {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public static final NotificationCenterUserRepositoryProvider INSTANCE = new NotificationCenterUserRepositoryProvider();
    private static int IsEnabledMessageCompanion;

    private NotificationCenterUserRepositoryProvider() {
    }

    public static IUserRepository IsEnabledMessageCompanion(Context p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StorageProvider storageProvider = StorageProvider.INSTANCE;
        UserRepository userRepository = new UserRepository(StorageProvider.ColorUtils(p0));
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return userRepository;
    }

    static {
        int i = ColorUtils + 91;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 92 / 0;
        }
    }
}
