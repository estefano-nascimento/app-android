package br.com.xpinc.mobile.commons.firestore;

import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FirestoreImpl$$ExternalSyntheticLambda0 implements SingleOnSubscribe {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ FirestoreImpl IsEnabledMessageCompanion;

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FirestoreImpl.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.FlutterError, singleEmitter);
        int i4 = IsEnabledMessage + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
