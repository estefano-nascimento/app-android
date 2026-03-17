package br.com.xpinc.finance.financecomponents.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ToolbarExtKt$$ExternalSyntheticLambda0 implements Function0 {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ Function0 FlutterError;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = ToolbarExtKt.FlutterError(this.FlutterError);
        int i4 = ColorUtilsCompanion + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
