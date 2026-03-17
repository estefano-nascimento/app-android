package br.com.xpinc.mobile.commons.firebaseauth;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/firebaseauth/AuthResultSuccess;", "Lbr/com/xpinc/mobile/commons/firebaseauth/FirebaseAuthResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthResultSuccess extends FirebaseAuthResult {
    private static int ColorUtils = 1;
    public static final AuthResultSuccess INSTANCE = new AuthResultSuccess();
    private static int IsEnabledMessage;

    private AuthResultSuccess() {
        super(null);
    }

    static {
        int i = ColorUtils + 23;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
