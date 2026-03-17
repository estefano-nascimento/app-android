package br.com.xpinc.mobile.commons.configuration.data;

import br.com.xpinc.mobile.commons.configuration.data.service.ConfigurationService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ConfigurationRepositoryImpl_Factory implements Factory<ConfigurationRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ConfigurationService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConfigurationRepositoryImpl configurationRepositoryImplIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        return configurationRepositoryImplIsEnabledMessage;
    }

    private ConfigurationRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        ConfigurationRepositoryImpl configurationRepositoryImpl = new ConfigurationRepositoryImpl(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return configurationRepositoryImpl;
    }
}
