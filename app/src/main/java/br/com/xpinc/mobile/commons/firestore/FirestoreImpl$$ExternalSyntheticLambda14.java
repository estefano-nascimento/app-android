package br.com.xpinc.mobile.commons.firestore;

import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FirestoreImpl$$ExternalSyntheticLambda14 implements SingleOnSubscribe {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ FirestoreImpl ColorUtilsCompanion;

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FirestoreImpl.ColorUtils(this.ColorUtilsCompanion, singleEmitter);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FirestoreImpl.ColorUtils(this.ColorUtilsCompanion, singleEmitter);
        int i3 = ColorUtils + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }
}
