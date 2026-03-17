package br.com.xpinc.mobile.commons.extensions;

import android.net.Uri;
import android.view.View;
import br.com.xpinc.mobile.commons.extensions.model.BitmapConfig;
import java.io.IOException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BitmapExtKt$$ExternalSyntheticLambda0 implements Callable {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ BitmapConfig FlutterError;
    public final /* synthetic */ View IsEnabledMessage;

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Uri uriFlutterError = BitmapExtKt.FlutterError(this.IsEnabledMessage, this.FlutterError);
        int i4 = ColorUtilsCompanion + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return uriFlutterError;
    }
}
