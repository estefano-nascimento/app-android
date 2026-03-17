package br.com.xpinc.credit.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class CreditAnalyticsImpl$$ExternalSyntheticLambda1 implements Function1 {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    public final /* synthetic */ Pair ColorUtils;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ String IsEnabledMessage;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = this.IsEnabledMessage;
        if (i3 != 0) {
            return CreditAnalyticsImpl.FlutterError(str, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ColorUtils, (AnalyticsImpl.AnalyticsParams) obj);
        }
        CreditAnalyticsImpl.FlutterError(str, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ColorUtils, (AnalyticsImpl.AnalyticsParams) obj);
        throw null;
    }
}
