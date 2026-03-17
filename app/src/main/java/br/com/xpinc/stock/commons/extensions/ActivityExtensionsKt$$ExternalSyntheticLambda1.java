package br.com.xpinc.stock.commons.extensions;

import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda1 implements Action {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ActivityExtensionsKt.ColorUtils();
        int i4 = FlutterError + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
