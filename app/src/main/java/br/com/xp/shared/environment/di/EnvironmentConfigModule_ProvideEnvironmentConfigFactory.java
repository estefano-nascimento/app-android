package br.com.xp.shared.environment.di;

import br.com.xp.shared.environment.IEnvironmentConfig;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class EnvironmentConfigModule_ProvideEnvironmentConfigFactory implements Factory<IEnvironmentConfig> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final EnvironmentConfigModule FlutterError;
    private final Provider<SelectedFlavor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private EnvironmentConfigModule_ProvideEnvironmentConfigFactory(EnvironmentConfigModule environmentConfigModule, Provider<SelectedFlavor> provider) {
        this.FlutterError = environmentConfigModule;
        this.IsEnabledMessageCompanion = provider;
    }

    private IEnvironmentConfig IsEnabledMessageCompanion() {
        IEnvironmentConfig iEnvironmentConfigColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            iEnvironmentConfigColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion.get());
            int i3 = 57 / 0;
        } else {
            iEnvironmentConfigColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion.get());
        }
        int i4 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iEnvironmentConfigColorUtils;
    }

    public static EnvironmentConfigModule_ProvideEnvironmentConfigFactory ColorUtilsCompanion(EnvironmentConfigModule environmentConfigModule, Provider<SelectedFlavor> provider) {
        int i = 2 % 2;
        EnvironmentConfigModule_ProvideEnvironmentConfigFactory environmentConfigModule_ProvideEnvironmentConfigFactory = new EnvironmentConfigModule_ProvideEnvironmentConfigFactory(environmentConfigModule, provider);
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return environmentConfigModule_ProvideEnvironmentConfigFactory;
    }

    private static IEnvironmentConfig ColorUtils(EnvironmentConfigModule environmentConfigModule, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IEnvironmentConfig iEnvironmentConfig = (IEnvironmentConfig) Preconditions.IsEnabledMessage(environmentConfigModule.IsEnabledMessage(selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iEnvironmentConfig;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
