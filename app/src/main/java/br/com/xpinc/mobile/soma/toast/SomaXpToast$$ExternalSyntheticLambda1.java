package br.com.xpinc.mobile.soma.toast;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class SomaXpToast$$ExternalSyntheticLambda1 implements View.OnClickListener {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ SomaXpToast FlutterError;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaXpToast.IsEnabledMessageCompanion(this.FlutterError, view);
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
    }
}
