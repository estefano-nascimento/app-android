package br.com.xpinc.mobile.commons.configuration.domain;

import br.com.xpinc.mobile.commons.configuration.data.ConfigRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ConfigurationInteractorImpl_Factory implements Factory<ConfigurationInteractorImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<ConfigRepository> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConfigurationInteractorImpl configurationInteractorImplFlutterError = FlutterError();
        int i4 = FlutterError + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return configurationInteractorImplFlutterError;
        }
        throw null;
    }

    private ConfigurationInteractorImpl FlutterError() {
        int i = 2 % 2;
        ConfigurationInteractorImpl configurationInteractorImpl = new ConfigurationInteractorImpl(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return configurationInteractorImpl;
    }
}
