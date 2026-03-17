package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenDinamoRegistration$$ExternalSyntheticLambda19 implements Function {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = XpTokenDinamoRegistration.ColorUtils(this.ColorUtilsCompanion, obj);
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceColorUtils;
    }
}
