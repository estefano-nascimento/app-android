package br.com.xp.notificationcenter.providers;

import br.com.xp.notificationcenter.network.Environment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/notificationcenter/providers/BaseURLProvider;", "", "<init>", "()V", "Lbr/com/xp/notificationcenter/network/Environment;", "p0", "", "FlutterError", "(Lbr/com/xp/notificationcenter/network/Environment;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class BaseURLProvider {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final BaseURLProvider INSTANCE = new BaseURLProvider();
    private static int IsEnabledMessageCompanion;

    private BaseURLProvider() {
    }

    public static String FlutterError(Environment p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strColorUtilsCompanion = p0.ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 113;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 98 / 0;
        }
    }
}
