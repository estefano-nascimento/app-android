package br.com.xp.push.router;

import android.content.Context;
import br.com.xp.notificationcenter.domain.model.XPNotification;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/push/router/INotificationRouter;", "", "Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "p0", "Landroid/content/Context;", "p1", "", "p2", "", "ColorUtilsCompanion", "(Lbr/com/xp/notificationcenter/domain/model/XPNotification;Landroid/content/Context;Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface INotificationRouter {
    void ColorUtilsCompanion(XPNotification p0, Context p1, Integer p2);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        public static /* synthetic */ void ColorUtilsCompanion$default(INotificationRouter iNotificationRouter, XPNotification xPNotification, Context context, Integer num, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 123;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forwardNotification");
            }
            if ((i & 4) != 0) {
                int i6 = i4 + 71;
                int i7 = i6 % 128;
                ColorUtils = i7;
                int i8 = i6 % 2;
                int i9 = i7 + 1;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                num = null;
            }
            iNotificationRouter.ColorUtilsCompanion(xPNotification, context, num);
        }
    }
}
