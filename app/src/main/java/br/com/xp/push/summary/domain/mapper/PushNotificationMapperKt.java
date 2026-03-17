package br.com.xp.push.summary.domain.mapper;

import br.com.xp.notificationcenter.domain.model.XPNotification;
import br.com.xp.notificationcenter.domain.model.XPNotificationContent;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "FlutterError", "(Lbr/com/xp/notificationcenter/domain/model/XPNotification;)Lbr/com/xp/push/summary/domain/model/PendingItem;", "Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;", "Lbr/com/xp/push/summary/domain/model/PendingItemContent;", "ColorUtilsCompanion", "(Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;)Lbr/com/xp/push/summary/domain/model/PendingItemContent;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PushNotificationMapperKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static final PendingItem FlutterError(XPNotification xPNotification) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPNotification, "");
        PendingItem pendingItem = new PendingItem(xPNotification.getNotificationId(), xPNotification.getCategory(), ColorUtilsCompanion(xPNotification.getContent()), 0, 8, null);
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 47 / 0;
        }
        return pendingItem;
    }

    private static PendingItemContent ColorUtilsCompanion(XPNotificationContent xPNotificationContent) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPNotificationContent, "");
        String title = xPNotificationContent.getTitle();
        String header = xPNotificationContent.getHeader();
        String documentType = xPNotificationContent.getDocumentType();
        String url = xPNotificationContent.getUrl();
        String rightButtonTitle = xPNotificationContent.getRightButtonTitle();
        String leftButtonTitle = xPNotificationContent.getLeftButtonTitle();
        Boolean shared = xPNotificationContent.getShared();
        if (shared != null) {
            int i4 = ColorUtilsCompanion + 47;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            boolean zBooleanValue = shared.booleanValue();
            int i6 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            z = zBooleanValue;
        } else {
            z = true;
        }
        return new PendingItemContent(title, header, documentType, url, rightButtonTitle, leftButtonTitle, z, xPNotificationContent.getValidateScroll());
    }
}
