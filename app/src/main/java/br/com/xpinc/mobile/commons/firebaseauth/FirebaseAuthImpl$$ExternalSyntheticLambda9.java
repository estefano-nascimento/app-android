package br.com.xpinc.mobile.commons.firebaseauth;

import io.reactivex.CompletableSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FirebaseAuthImpl$$ExternalSyntheticLambda9 implements Function1 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ String IsEnabledMessage;
    public final /* synthetic */ FirebaseAuthImpl IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceFlutterError = FirebaseAuthImpl.FlutterError(this.IsEnabledMessageCompanion, this.FlutterError, this.IsEnabledMessage, (FirebaseAuthResult) obj);
        int i4 = ColorUtilsCompanion + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSourceFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
