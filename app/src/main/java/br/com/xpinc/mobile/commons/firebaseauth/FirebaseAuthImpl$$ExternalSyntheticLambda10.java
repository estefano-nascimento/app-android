package br.com.xpinc.mobile.commons.firebaseauth;

import io.reactivex.CompletableSource;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FirebaseAuthImpl$$ExternalSyntheticLambda10 implements Function {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        CompletableSource completableSourceFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            completableSourceFlutterError = FirebaseAuthImpl.FlutterError(this.ColorUtilsCompanion, obj);
            int i3 = 24 / 0;
        } else {
            completableSourceFlutterError = FirebaseAuthImpl.FlutterError(this.ColorUtilsCompanion, obj);
        }
        int i4 = FlutterError + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceFlutterError;
    }
}
