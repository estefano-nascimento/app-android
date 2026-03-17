package br.com.xpinc.stock.analysis.insight.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightsModule_ProvideInsightsContentBaseUrlFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final InsightsModule_ProvideInsightsContentBaseUrlFactory FlutterError = new InsightsModule_ProvideInsightsContentBaseUrlFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtils + 109;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (String) Preconditions.IsEnabledMessage(InsightsModule.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InsightsModule_ProvideInsightsContentBaseUrlFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InsightsModule_ProvideInsightsContentBaseUrlFactory insightsModule_ProvideInsightsContentBaseUrlFactory = FlutterError;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return insightsModule_ProvideInsightsContentBaseUrlFactory;
    }
}
