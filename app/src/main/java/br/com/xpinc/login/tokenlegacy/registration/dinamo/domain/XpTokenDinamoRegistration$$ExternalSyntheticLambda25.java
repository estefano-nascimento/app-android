package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenDinamoRegistration$$ExternalSyntheticLambda25 implements Callable {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = XpTokenDinamoRegistration.IsEnabledMessage();
        int i4 = ColorUtils + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessage;
    }
}
