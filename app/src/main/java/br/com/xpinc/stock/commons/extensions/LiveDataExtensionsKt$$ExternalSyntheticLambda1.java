package br.com.xpinc.stock.commons.extensions;

import androidx.view.Observer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class LiveDataExtensionsKt$$ExternalSyntheticLambda1 implements Observer {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Override // androidx.view.Observer
    public final void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LiveDataExtensionsKt.IsEnabledMessageCompanion();
        if (i3 == 0) {
            throw null;
        }
    }
}
