package br.com.xpinc.stock.analysis.insight.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightsModule_ProvideInsightsBaseUrlFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static final InsightsModule_ProvideInsightsBaseUrlFactory ColorUtilsCompanion = new InsightsModule_ProvideInsightsBaseUrlFactory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return strColorUtils;
    }

    static {
        int i = FlutterError + 19;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    private static String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (String) Preconditions.IsEnabledMessage(InsightsModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InsightsModule_ProvideInsightsBaseUrlFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        InsightsModule_ProvideInsightsBaseUrlFactory insightsModule_ProvideInsightsBaseUrlFactory = ColorUtilsCompanion;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return insightsModule_ProvideInsightsBaseUrlFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
