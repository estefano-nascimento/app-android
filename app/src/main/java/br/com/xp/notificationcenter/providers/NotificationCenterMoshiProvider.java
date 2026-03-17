package br.com.xp.notificationcenter.providers;

import br.com.xp.notificationcenter.network.Environment;
import com.squareup.moshi.Moshi;
import com.xpinc.soma.progress.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/notificationcenter/providers/NotificationCenterMoshiProvider;", "", "<init>", "()V", "Lbr/com/xp/notificationcenter/network/Environment;", "p0", "Lcom/squareup/moshi/Moshi;", "FlutterError", "(Lbr/com/xp/notificationcenter/network/Environment;)Lcom/squareup/moshi/Moshi;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NotificationCenterMoshiProvider {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    public static final NotificationCenterMoshiProvider INSTANCE = new NotificationCenterMoshiProvider();
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    private NotificationCenterMoshiProvider() {
    }

    public static Moshi FlutterError(Environment p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int iColorUtilsCompanion = R.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = R.ColorUtilsCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int iColorUtilsCompanion3 = R.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = R.ColorUtilsCompanion();
        Moshi moshi = (Moshi) Environment.ColorUtilsCompanion(R.ColorUtilsCompanion(), -716574318, 716574318, R.ColorUtilsCompanion(), iColorUtilsCompanion3, new Object[]{p0}, iColorUtilsCompanion4);
        int i3 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return moshi;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 31;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
