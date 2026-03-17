package br.com.xp.notificationdata.data;

import br.com.xp.notificationcenter.domain.model.XPNotification;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00058'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/notificationdata/data/NotificationCache;", "", "", "IsEnabledMessageCompanion", "()V", "Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "ColorUtils", "()Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/XPNotification;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NotificationCache {
    XPNotification ColorUtils();

    void IsEnabledMessage(XPNotification xPNotification);

    void IsEnabledMessageCompanion();
}
