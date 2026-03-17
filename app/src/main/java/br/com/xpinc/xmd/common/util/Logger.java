package br.com.xpinc.xmd.common.util;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/xmd/common/util/Logger;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Logger {
    private static int FlutterError = 1;
    public static final Logger INSTANCE = new Logger();
    private static int IsEnabledMessage;

    private Logger() {
    }

    static {
        int i = IsEnabledMessage + 81;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
