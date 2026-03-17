package br.com.xpinc.stock.commons.antifraud.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AntifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<SelectedEnvironment> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    private AntifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory(Provider<SelectedEnvironment> provider) {
        this.ColorUtils = provider;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessage;
        }
        throw null;
    }

    public static AntifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory ColorUtilsCompanion(Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        AntifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory antifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory = new AntifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory(provider);
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return antifraudModule_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory;
    }

    private static String IsEnabledMessage(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(AntifraudModule.IsEnabledMessage(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
