package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import io.reactivex.SingleSource;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class XpTokenDinamoRegistration$$ExternalSyntheticLambda12 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ XpTokenDinamoRegistration ColorUtilsCompanion;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = XpTokenDinamoRegistration.IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, (Pair) obj);
        int i4 = ColorUtils + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return singleSourceIsEnabledMessage;
    }
}
