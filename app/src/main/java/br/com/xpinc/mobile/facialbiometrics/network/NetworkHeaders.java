package br.com.xpinc.mobile.facialbiometrics.network;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/network/NetworkHeaders;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkHeaders {
    private static int FlutterError = 1;
    public static final NetworkHeaders INSTANCE = new NetworkHeaders();
    private static int IsEnabledMessageCompanion;

    private NetworkHeaders() {
    }

    static {
        int i = FlutterError + 51;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 67 / 0;
        }
    }
}
