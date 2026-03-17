package br.com.xp.notificationdata.data;

import br.com.xp.notificationcenter.domain.model.XPNotification;
import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR(\u0010\u0007\u001a\u0004\u0018\u00010\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\f8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/notificationdata/data/NotificationCacheImp;", "Lbr/com/xp/notificationdata/data/NotificationCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "FlutterError", "Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "ColorUtils", "()Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/XPNotification;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationCacheImp implements NotificationCache {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ICache FlutterError;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/notificationdata/data/NotificationCacheImp$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static /* synthetic */ void getNOTIFICATION$annotations() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 52 / 0;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Inject
    public NotificationCacheImp(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.FlutterError = iCache;
    }

    @Override // br.com.xp.notificationdata.data.NotificationCache
    public final XPNotification ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        XPNotification xPNotification = (XPNotification) this.FlutterError.ColorUtils("notification");
        int i3 = IsEnabledMessage + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return xPNotification;
    }

    @Override // br.com.xp.notificationdata.data.NotificationCache
    public final void IsEnabledMessage(XPNotification xPNotification) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (xPNotification != null) {
            this.FlutterError.ColorUtils("notification", xPNotification);
            int i3 = IsEnabledMessage + 91;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    @Override // br.com.xp.notificationdata.data.NotificationCache
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.IsEnabledMessageCompanion("notification");
        int i4 = ColorUtils + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 91;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
