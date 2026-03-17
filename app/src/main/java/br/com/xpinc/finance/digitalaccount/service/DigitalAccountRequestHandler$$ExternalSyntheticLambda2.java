package br.com.xpinc.finance.digitalaccount.service;

import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DigitalAccountRequestHandler$$ExternalSyntheticLambda2 implements Function {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = DigitalAccountRequestHandler.ColorUtils((Throwable) obj);
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtils;
    }
}
