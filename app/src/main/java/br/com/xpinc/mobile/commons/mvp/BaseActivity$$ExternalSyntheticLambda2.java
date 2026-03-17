package br.com.xpinc.mobile.commons.mvp;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class BaseActivity$$ExternalSyntheticLambda2 implements View.OnClickListener {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ BaseActivity IsEnabledMessage;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BaseActivity.FlutterError(this.IsEnabledMessage, view);
        int i4 = FlutterError + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
