package br.com.xp.notificationcenter.domain.mapper;

import br.com.xp.notificationcenter.domain.model.BadgeCount;
import br.com.xp.notificationcenter.domain.model.XPNotification;
import br.com.xp.notificationcenter.domain.model.XPNotificationContent;
import br.com.xp.notificationcenter.domain.model.XPNotificationSimple;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\n\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lretrofit2/Response;", "Lbr/com/xp/notificationcenter/domain/model/BadgeCount;", "Lkotlin/Pair;", "", "ColorUtilsCompanion", "(Lretrofit2/Response;)Lkotlin/Pair;", "Lbr/com/xp/notificationcenter/domain/model/XPNotificationSimple;", "Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;", "p0", "Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/XPNotificationSimple;Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;)Lbr/com/xp/notificationcenter/domain/model/XPNotification;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NotificationCenterMapperKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final Pair<Integer, BadgeCount> ColorUtilsCompanion(Response<BadgeCount> response) {
        int count;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        BadgeCount badgeCount = response.body;
        if (badgeCount != null) {
            count = badgeCount.getCount();
            int i2 = ColorUtils + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        } else {
            int i4 = ColorUtilsCompanion + 107;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            count = 0;
        }
        return new Pair<>(Integer.valueOf(iCode), new BadgeCount(count));
    }

    public static final XPNotification IsEnabledMessage(XPNotificationSimple xPNotificationSimple, XPNotificationContent xPNotificationContent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (xPNotificationSimple == null) {
            return null;
        }
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        if (xPNotificationContent != null) {
            return new XPNotification(xPNotificationSimple.getNotificationId(), xPNotificationSimple.isTransaction(), xPNotificationSimple.getCategory(), xPNotificationSimple.getCustomerId(), xPNotificationContent);
        }
        return null;
    }
}
