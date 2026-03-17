package br.com.xpinc.financecomponenents.patterns;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda30 implements Consumer {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RXExtKt.ICustomTabsCallback(this.FlutterError, obj);
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
