package br.com.xpinc.stock.analysis.insight.di;

import br.com.xpinc.stock.analysis.insight.di.InsightsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class InsightsModule_Companion_ProvideInsightsBaseUrlFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final InsightsModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 99 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(this.ColorUtilsCompanion);
        int i4 = ColorUtils + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strFlutterError;
        }
        throw null;
    }

    private static String FlutterError(InsightsModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
