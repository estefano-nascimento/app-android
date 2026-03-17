package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AntifraudModule_ProvideSSEBaseAnalysisURLFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<SelectedEnvironment> selectedEnvironmentProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return get();
        }
        get();
        throw null;
    }

    public AntifraudModule_ProvideSSEBaseAnalysisURLFactory(Provider<SelectedEnvironment> provider) {
        this.selectedEnvironmentProvider = provider;
    }

    @Override // javax.inject.Provider
    public final String get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strProvideSSEBaseAnalysisURL = provideSSEBaseAnalysisURL(this.selectedEnvironmentProvider.get());
        int i4 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strProvideSSEBaseAnalysisURL;
    }

    public static AntifraudModule_ProvideSSEBaseAnalysisURLFactory create(Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        AntifraudModule_ProvideSSEBaseAnalysisURLFactory antifraudModule_ProvideSSEBaseAnalysisURLFactory = new AntifraudModule_ProvideSSEBaseAnalysisURLFactory(provider);
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antifraudModule_ProvideSSEBaseAnalysisURLFactory;
    }

    public static String provideSSEBaseAnalysisURL(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(AntifraudModule.provideSSEBaseAnalysisURL(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (String) objIsEnabledMessage;
        }
        throw null;
    }
}
