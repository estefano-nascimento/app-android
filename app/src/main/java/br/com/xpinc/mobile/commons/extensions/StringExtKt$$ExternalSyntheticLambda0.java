package br.com.xpinc.mobile.commons.extensions;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class StringExtKt$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CharSequence charSequenceColorUtils = StringExtKt.ColorUtils((String) obj);
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return charSequenceColorUtils;
    }
}
