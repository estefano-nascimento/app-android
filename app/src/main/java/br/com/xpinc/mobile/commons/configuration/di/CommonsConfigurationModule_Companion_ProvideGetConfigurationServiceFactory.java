package br.com.xpinc.mobile.commons.configuration.di;

import br.com.xpinc.mobile.commons.configuration.data.service.ConfigurationService;
import br.com.xpinc.mobile.commons.configuration.di.CommonsConfigurationModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class CommonsConfigurationModule_Companion_ProvideGetConfigurationServiceFactory implements Factory<ConfigurationService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final CommonsConfigurationModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConfigurationService configurationServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return configurationServiceColorUtils;
    }

    private ConfigurationService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConfigurationService configurationServiceColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return configurationServiceColorUtilsCompanion;
    }

    private static ConfigurationService ColorUtilsCompanion(CommonsConfigurationModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConfigurationService configurationService = (ConfigurationService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return configurationService;
    }
}
