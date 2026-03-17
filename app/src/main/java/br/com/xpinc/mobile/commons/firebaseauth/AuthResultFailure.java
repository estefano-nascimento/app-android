package br.com.xpinc.mobile.commons.firebaseauth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0007\u001a\u00060\u0002j\u0002`\u00038\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/commons/firebaseauth/AuthResultFailure;", "Lbr/com/xpinc/mobile/commons/firebaseauth/FirebaseAuthResult;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p0", "<init>", "(Ljava/lang/Exception;)V", "FlutterError", "Ljava/lang/Exception;", "ColorUtilsCompanion", "()Ljava/lang/Exception;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthResultFailure extends FirebaseAuthResult {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Exception FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthResultFailure(Exception exc) {
        super(null);
        Intrinsics.checkNotNullParameter(exc, "");
        this.FlutterError = exc;
    }

    public final Exception ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Exception exc = this.FlutterError;
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return exc;
        }
        throw null;
    }
}
