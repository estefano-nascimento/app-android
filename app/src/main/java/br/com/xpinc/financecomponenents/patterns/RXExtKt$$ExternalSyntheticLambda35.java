package br.com.xpinc.financecomponenents.patterns;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda35 implements Consumer {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            RXExtKt.ArtificialStackFrames(this.IsEnabledMessage, obj);
            throw null;
        }
        RXExtKt.ArtificialStackFrames(this.IsEnabledMessage, obj);
        int i3 = FlutterError + 65;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }
}
