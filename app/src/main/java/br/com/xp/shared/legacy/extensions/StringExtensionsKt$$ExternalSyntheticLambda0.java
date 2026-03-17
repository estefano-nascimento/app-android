package br.com.xp.shared.legacy.extensions;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class StringExtensionsKt$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CharSequence charSequence$r8$lambda$ewM4ycfBWS0u1k5pDOkFiTTQxnA = StringExtensionsKt.$r8$lambda$ewM4ycfBWS0u1k5pDOkFiTTQxnA((String) obj);
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return charSequence$r8$lambda$ewM4ycfBWS0u1k5pDOkFiTTQxnA;
    }
}
