package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenDinamoRegistration$$ExternalSyntheticLambda17 implements Function {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            XpTokenDinamoRegistration.IsEnabledMessageCompanion(this.IsEnabledMessage, obj);
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceIsEnabledMessageCompanion = XpTokenDinamoRegistration.IsEnabledMessageCompanion(this.IsEnabledMessage, obj);
        int i3 = ColorUtils + 7;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSourceIsEnabledMessageCompanion;
        }
        throw null;
    }
}
