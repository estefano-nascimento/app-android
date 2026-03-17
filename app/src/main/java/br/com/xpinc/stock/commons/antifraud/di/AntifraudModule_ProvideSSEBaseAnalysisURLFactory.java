package br.com.xpinc.stock.commons.antifraud.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AntifraudModule_ProvideSSEBaseAnalysisURLFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<SelectedEnvironment> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    private AntifraudModule_ProvideSSEBaseAnalysisURLFactory(Provider<SelectedEnvironment> provider) {
        this.FlutterError = provider;
    }

    private String IsEnabledMessageCompanion() {
        String strFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            strFlutterError = FlutterError(this.FlutterError.get());
            int i3 = 80 / 0;
        } else {
            strFlutterError = FlutterError(this.FlutterError.get());
        }
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return strFlutterError;
    }

    public static AntifraudModule_ProvideSSEBaseAnalysisURLFactory IsEnabledMessage(Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        AntifraudModule_ProvideSSEBaseAnalysisURLFactory antifraudModule_ProvideSSEBaseAnalysisURLFactory = new AntifraudModule_ProvideSSEBaseAnalysisURLFactory(provider);
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antifraudModule_ProvideSSEBaseAnalysisURLFactory;
    }

    private static String FlutterError(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(AntifraudModule.FlutterError(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
