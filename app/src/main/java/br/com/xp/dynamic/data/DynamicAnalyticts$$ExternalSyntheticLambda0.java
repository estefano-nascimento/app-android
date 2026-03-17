package br.com.xp.dynamic.data;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DynamicAnalyticts$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ String IsEnabledMessage;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            DynamicAnalyticts.$r8$lambda$YpFSbhhGochx5NcuZumXgzvf0gc(this.FlutterError, this.IsEnabledMessageCompanion, this.IsEnabledMessage, (AnalyticsImpl.AnalyticsParams) obj);
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParams$r8$lambda$YpFSbhhGochx5NcuZumXgzvf0gc = DynamicAnalyticts.$r8$lambda$YpFSbhhGochx5NcuZumXgzvf0gc(this.FlutterError, this.IsEnabledMessageCompanion, this.IsEnabledMessage, (AnalyticsImpl.AnalyticsParams) obj);
        int i3 = ColorUtilsCompanion + 41;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return analyticsParams$r8$lambda$YpFSbhhGochx5NcuZumXgzvf0gc;
        }
        obj2.hashCode();
        throw null;
    }

    public /* synthetic */ DynamicAnalyticts$$ExternalSyntheticLambda0(String str, String str2, String str3) {
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = str2;
        this.IsEnabledMessage = str3;
    }
}
