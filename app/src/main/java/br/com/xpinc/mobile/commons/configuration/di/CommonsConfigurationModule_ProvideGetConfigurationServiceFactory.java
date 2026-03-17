package br.com.xpinc.mobile.commons.configuration.di;

import br.com.xpinc.mobile.commons.configuration.data.service.ConfigurationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class CommonsConfigurationModule_ProvideGetConfigurationServiceFactory implements Factory<ConfigurationService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConfigurationService configurationServiceColorUtils = ColorUtils();
        int i4 = ColorUtils + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return configurationServiceColorUtils;
    }

    private ConfigurationService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConfigurationService configurationServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return configurationServiceColorUtilsCompanion;
    }

    private static ConfigurationService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConfigurationService configurationService = (ConfigurationService) Preconditions.IsEnabledMessage(CommonsConfigurationModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return configurationService;
        }
        throw null;
    }
}
