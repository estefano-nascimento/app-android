package br.com.xpinc.mobile.commons.firebaseauth;

import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FirebaseAuthImpl$$ExternalSyntheticLambda3 implements SingleOnSubscribe {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ FirebaseAuthImpl ColorUtils;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ String IsEnabledMessage;

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirebaseAuthImpl.IsEnabledMessage(this.ColorUtils, this.IsEnabledMessage, this.FlutterError, singleEmitter);
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
