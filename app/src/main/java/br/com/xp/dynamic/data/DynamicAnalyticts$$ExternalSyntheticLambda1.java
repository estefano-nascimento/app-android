package br.com.xp.dynamic.data;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DynamicAnalyticts$$ExternalSyntheticLambda1 implements Function1 {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ String FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            DynamicAnalyticts.$r8$lambda$QTe2uTr1DHfdehwNckb83yh0GYA(this.ColorUtils, this.FlutterError, (AnalyticsImpl.AnalyticsParams) obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParams$r8$lambda$QTe2uTr1DHfdehwNckb83yh0GYA = DynamicAnalyticts.$r8$lambda$QTe2uTr1DHfdehwNckb83yh0GYA(this.ColorUtils, this.FlutterError, (AnalyticsImpl.AnalyticsParams) obj);
        int i3 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 85 / 0;
        }
        return analyticsParams$r8$lambda$QTe2uTr1DHfdehwNckb83yh0GYA;
    }

    public /* synthetic */ DynamicAnalyticts$$ExternalSyntheticLambda1(String str, String str2) {
        this.ColorUtils = str;
        this.FlutterError = str2;
    }
}
