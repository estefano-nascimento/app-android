package br.com.xpinc.pix.pix_service.model.exceptions;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/exceptions/NetworkException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkException extends Exception {
    private static int FlutterError = 1;
    public static final NetworkException INSTANCE = new NetworkException();
    private static int IsEnabledMessageCompanion;

    private NetworkException() {
        super("You should not pass! You should verify your connection.");
    }

    static {
        int i = IsEnabledMessageCompanion + 19;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 57 / 0;
        }
    }
}
