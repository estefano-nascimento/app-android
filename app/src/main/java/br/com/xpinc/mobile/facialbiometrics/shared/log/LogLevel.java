package br.com.xpinc.mobile.facialbiometrics.shared.log;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/log/LogLevel;", "", "<init>", "()V", "", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "p1", "", "IsEnabledMessage", "(II)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LogLevel {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    public static final LogLevel INSTANCE = new LogLevel();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    private LogLevel() {
    }

    public static boolean IsEnabledMessage(int p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if ((p0 & p1) == p1) {
            return true;
        }
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public static String IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0 ? p0 != 2 : p0 != 4) {
            return "INFO";
        }
        int i4 = i3 + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return "ERROR";
    }

    static {
        int i = ColorUtils + 113;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
