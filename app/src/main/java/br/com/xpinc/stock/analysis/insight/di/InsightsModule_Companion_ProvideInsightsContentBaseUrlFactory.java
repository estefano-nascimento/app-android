package br.com.xpinc.stock.analysis.insight.di;

import br.com.xpinc.stock.analysis.insight.di.InsightsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class InsightsModule_Companion_ProvideInsightsContentBaseUrlFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final InsightsModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return strFlutterError;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.FlutterError);
        }
        ColorUtilsCompanion(this.FlutterError);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtilsCompanion(InsightsModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
