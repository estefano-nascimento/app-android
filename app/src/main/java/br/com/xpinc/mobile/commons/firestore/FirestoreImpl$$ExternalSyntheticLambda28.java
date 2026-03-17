package br.com.xpinc.mobile.commons.firestore;

import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FirestoreImpl$$ExternalSyntheticLambda28 implements FlowableOnSubscribe {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ FirestoreImpl FlutterError;
    public final /* synthetic */ String IsEnabledMessage;

    @Override // io.reactivex.FlowableOnSubscribe
    public final void subscribe(FlowableEmitter flowableEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirestoreImpl.FlutterError(this.FlutterError, this.IsEnabledMessage, flowableEmitter);
        int i4 = ColorUtils + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
