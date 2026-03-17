package br.com.xpinc.financecomponenents.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ToolbarExtKt$$ExternalSyntheticLambda0 implements Function0 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function0 ColorUtils;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ToolbarExtKt.ColorUtils(this.ColorUtils);
        int i4 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }
}
