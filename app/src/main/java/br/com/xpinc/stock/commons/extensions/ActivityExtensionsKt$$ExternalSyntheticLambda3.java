package br.com.xpinc.stock.commons.extensions;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ActivityExtensionsKt$$ExternalSyntheticLambda3 implements Consumer {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ActivityExtensionsKt.ColorUtilsCompanion(this.ColorUtilsCompanion, obj);
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
