package br.com.xpinc.financecomponenents.comingsoon.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import java.util.Random;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ComingSoonAnalytics$$ExternalSyntheticLambda0 implements Function1 {
    public static int ColorUtils = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static int IsEnabledMessageCompanion;
    public final /* synthetic */ ComingSoonAnalytics ColorUtilsCompanion;

    public static int FlutterError() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 9254280;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iNextInt = new Random().nextInt();
        ColorUtils = iNextInt;
        return iNextInt;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ComingSoonAnalytics comingSoonAnalytics = this.ColorUtilsCompanion;
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
        if (i3 != 0) {
            return ComingSoonAnalytics.ColorUtilsCompanion(comingSoonAnalytics, analyticsParams);
        }
        ComingSoonAnalytics.ColorUtilsCompanion(comingSoonAnalytics, analyticsParams);
        throw null;
    }

    public /* synthetic */ ComingSoonAnalytics$$ExternalSyntheticLambda0(ComingSoonAnalytics comingSoonAnalytics) {
        this.ColorUtilsCompanion = comingSoonAnalytics;
    }
}
