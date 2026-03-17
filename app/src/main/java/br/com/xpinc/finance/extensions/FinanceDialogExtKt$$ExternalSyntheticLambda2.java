package br.com.xpinc.finance.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FinanceDialogExtKt$$ExternalSyntheticLambda2 implements Function0 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FinanceDialogExtKt.FlutterError();
        int i4 = IsEnabledMessageCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }
}
