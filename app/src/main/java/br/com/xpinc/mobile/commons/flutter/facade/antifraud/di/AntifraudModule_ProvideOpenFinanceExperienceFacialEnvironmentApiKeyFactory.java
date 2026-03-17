package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AntifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SelectedEnvironment> selectedEnvironmentProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            get();
            throw null;
        }
        String str = get();
        int i3 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    public AntifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory(Provider<SelectedEnvironment> provider) {
        this.selectedEnvironmentProvider = provider;
    }

    @Override // javax.inject.Provider
    public final String get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strProvideOpenFinanceExperienceFacialEnvironmentApiKey = provideOpenFinanceExperienceFacialEnvironmentApiKey(this.selectedEnvironmentProvider.get());
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strProvideOpenFinanceExperienceFacialEnvironmentApiKey;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AntifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory create(Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        AntifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory antifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory = new AntifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory(provider);
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static String provideOpenFinanceExperienceFacialEnvironmentApiKey(SelectedEnvironment selectedEnvironment) {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(AntifraudModule.provideOpenFinanceExperienceFacialEnvironmentApiKey(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            str = (String) objIsEnabledMessage;
            int i4 = 11 / 0;
        } else {
            str = (String) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
