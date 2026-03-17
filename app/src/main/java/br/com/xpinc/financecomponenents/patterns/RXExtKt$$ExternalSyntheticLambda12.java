package br.com.xpinc.financecomponenents.patterns;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda12 implements Consumer {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RXExtKt.WakelockPlusApiCompanion(this.IsEnabledMessage, obj);
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
