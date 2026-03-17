package br.com.xpinc.stock.commons.antifraud.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.stock.commons.antifraud.di.AntifraudModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class AntifraudModule_Companion_ProvideSSEBaseAnalysisURLFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<SelectedEnvironment> FlutterError;
    private final AntifraudModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.IsEnabledMessageCompanion, this.FlutterError.get());
        }
        FlutterError(this.IsEnabledMessageCompanion, this.FlutterError.get());
        throw null;
    }

    private static String FlutterError(AntifraudModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtils(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
