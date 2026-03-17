package br.com.xpinc.financecomponenents.patterns;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda28 implements Consumer {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            RXExtKt.WakelockPlusApi(this.IsEnabledMessage, obj);
            throw null;
        }
        RXExtKt.WakelockPlusApi(this.IsEnabledMessage, obj);
        int i3 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }
}
