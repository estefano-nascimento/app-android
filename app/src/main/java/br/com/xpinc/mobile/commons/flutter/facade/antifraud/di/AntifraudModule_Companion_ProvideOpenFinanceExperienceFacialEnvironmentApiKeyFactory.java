package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class AntifraudModule_Companion_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final AntifraudModule.Companion module;
    private final Provider<SelectedEnvironment> selectedEnvironmentProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = get();
        int i4 = ColorUtils + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public AntifraudModule_Companion_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory(AntifraudModule.Companion companion, Provider<SelectedEnvironment> provider) {
        this.module = companion;
        this.selectedEnvironmentProvider = provider;
    }

    @Override // javax.inject.Provider
    public final String get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            provideOpenFinanceExperienceFacialEnvironmentApiKey(this.module, this.selectedEnvironmentProvider.get());
            obj.hashCode();
            throw null;
        }
        String strProvideOpenFinanceExperienceFacialEnvironmentApiKey = provideOpenFinanceExperienceFacialEnvironmentApiKey(this.module, this.selectedEnvironmentProvider.get());
        int i3 = IsEnabledMessageCompanion + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return strProvideOpenFinanceExperienceFacialEnvironmentApiKey;
        }
        throw null;
    }

    public static AntifraudModule_Companion_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory create(AntifraudModule.Companion companion, Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        AntifraudModule_Companion_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory antifraudModule_Companion_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory = new AntifraudModule_Companion_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory(companion, provider);
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return antifraudModule_Companion_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory;
    }

    public static String provideOpenFinanceExperienceFacialEnvironmentApiKey(AntifraudModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.provideOpenFinanceExperienceFacialEnvironmentApiKey(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return str;
    }
}
