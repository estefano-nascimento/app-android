package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenDinamoRegistration$$ExternalSyntheticLambda10 implements Function {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceToggleMessageCompanion = XpTokenDinamoRegistration.ToggleMessageCompanion(this.IsEnabledMessageCompanion, obj);
        int i4 = ColorUtils + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceToggleMessageCompanion;
    }
}
