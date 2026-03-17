package br.com.xpinc.antifraud.network;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/network/NetworkHeaders;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkHeaders {
    private static int ColorUtilsCompanion = 1;
    public static final NetworkHeaders INSTANCE = new NetworkHeaders();
    private static int IsEnabledMessage;

    private NetworkHeaders() {
    }

    static {
        int i = ColorUtilsCompanion + 15;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
