package br.com.xpinc.antifraud;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class AntifraudSDK$$ExternalSyntheticLambda0 implements Action {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public final /* synthetic */ CompositeDisposable IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK.FlutterError(this.IsEnabledMessageCompanion);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ AntifraudSDK$$ExternalSyntheticLambda0(CompositeDisposable compositeDisposable) {
        this.IsEnabledMessageCompanion = compositeDisposable;
    }
}
