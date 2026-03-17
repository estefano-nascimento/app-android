package br.com.xp.notificationdata.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationCacheImp_Factory implements Factory<NotificationCacheImp> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<ICache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        NotificationCacheImp notificationCacheImpIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return notificationCacheImpIsEnabledMessageCompanion;
    }

    private NotificationCacheImp_Factory(Provider<ICache> provider) {
        this.IsEnabledMessage = provider;
    }

    private NotificationCacheImp IsEnabledMessageCompanion() {
        int i = 2 % 2;
        NotificationCacheImp notificationCacheImp = new NotificationCacheImp(this.IsEnabledMessage.get());
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return notificationCacheImp;
    }

    public static NotificationCacheImp_Factory IsEnabledMessageCompanion(Provider<ICache> provider) {
        int i = 2 % 2;
        NotificationCacheImp_Factory notificationCacheImp_Factory = new NotificationCacheImp_Factory(provider);
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return notificationCacheImp_Factory;
        }
        throw null;
    }
}
