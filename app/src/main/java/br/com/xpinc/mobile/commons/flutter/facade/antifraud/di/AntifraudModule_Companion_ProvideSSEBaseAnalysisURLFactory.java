package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class AntifraudModule_Companion_ProvideSSEBaseAnalysisURLFactory implements Factory<String> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final AntifraudModule.Companion module;
    private final Provider<SelectedEnvironment> selectedEnvironmentProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            str = get();
            int i3 = 98 / 0;
        } else {
            str = get();
        }
        int i4 = FlutterError + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public AntifraudModule_Companion_ProvideSSEBaseAnalysisURLFactory(AntifraudModule.Companion companion, Provider<SelectedEnvironment> provider) {
        this.module = companion;
        this.selectedEnvironmentProvider = provider;
    }

    @Override // javax.inject.Provider
    public final String get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strProvideSSEBaseAnalysisURL = provideSSEBaseAnalysisURL(this.module, this.selectedEnvironmentProvider.get());
        int i4 = IsEnabledMessage + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strProvideSSEBaseAnalysisURL;
    }

    public static AntifraudModule_Companion_ProvideSSEBaseAnalysisURLFactory create(AntifraudModule.Companion companion, Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        AntifraudModule_Companion_ProvideSSEBaseAnalysisURLFactory antifraudModule_Companion_ProvideSSEBaseAnalysisURLFactory = new AntifraudModule_Companion_ProvideSSEBaseAnalysisURLFactory(companion, provider);
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudModule_Companion_ProvideSSEBaseAnalysisURLFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static String provideSSEBaseAnalysisURL(AntifraudModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.provideSSEBaseAnalysisURL(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (String) objIsEnabledMessage;
        }
        throw null;
    }
}
