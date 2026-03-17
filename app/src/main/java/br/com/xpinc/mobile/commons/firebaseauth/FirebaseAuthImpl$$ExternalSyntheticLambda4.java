package br.com.xpinc.mobile.commons.firebaseauth;

import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FirebaseAuthImpl$$ExternalSyntheticLambda4 implements Function {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        Throwable th = (Throwable) obj;
        if (i2 % 2 == 0) {
            FirebaseAuthImpl.FlutterError(th);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        FirebaseAuthResult firebaseAuthResultFlutterError = FirebaseAuthImpl.FlutterError(th);
        int i3 = ColorUtilsCompanion + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return firebaseAuthResultFlutterError;
    }
}
