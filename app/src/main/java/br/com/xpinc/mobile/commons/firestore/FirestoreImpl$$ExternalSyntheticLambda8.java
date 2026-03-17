package br.com.xpinc.mobile.commons.firestore;

import com.google.firebase.firestore.Query;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FirestoreImpl$$ExternalSyntheticLambda8 implements SingleOnSubscribe {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    public final /* synthetic */ FirestoreImpl ColorUtils;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ Query.Direction IsEnabledMessage;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FirestoreImpl.FlutterError(this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, singleEmitter);
        int i4 = ToggleMessage + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
