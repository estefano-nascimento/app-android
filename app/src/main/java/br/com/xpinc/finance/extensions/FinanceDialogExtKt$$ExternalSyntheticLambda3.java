package br.com.xpinc.finance.extensions;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FinanceDialogExtKt$$ExternalSyntheticLambda3 implements Function0 {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FinanceDialogExtKt.IsEnabledMessage();
        }
        FinanceDialogExtKt.IsEnabledMessage();
        throw null;
    }
}
