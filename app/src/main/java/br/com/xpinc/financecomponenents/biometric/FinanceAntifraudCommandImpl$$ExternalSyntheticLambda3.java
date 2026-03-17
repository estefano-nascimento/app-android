package br.com.xpinc.financecomponenents.biometric;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FinanceAntifraudCommandImpl$$ExternalSyntheticLambda3 implements Consumer {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FinanceAntifraudCommandImpl.ColorUtils(this.IsEnabledMessage, obj);
        if (i3 == 0) {
            throw null;
        }
    }
}
