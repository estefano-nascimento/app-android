package br.com.xp.carteira.di;

import br.com.xp.shared.environment.IEnvironmentConfig;
import br.com.xp.shared.repositories.model.LoginConfig;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseAppModule_ProvidesLoginConfigFactory implements Factory<LoginConfig> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<SelectedFlavor> ColorUtils;
    private final BaseAppModule ColorUtilsCompanion;
    private final Provider<IEnvironmentConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LoginConfig loginConfigColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return loginConfigColorUtilsCompanion;
    }

    private LoginConfig ColorUtilsCompanion() {
        LoginConfig loginConfigIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            loginConfigIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
            int i3 = 23 / 0;
        } else {
            loginConfigIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        }
        int i4 = FlutterError + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return loginConfigIsEnabledMessageCompanion;
    }

    private static LoginConfig IsEnabledMessageCompanion(BaseAppModule baseAppModule, SelectedFlavor selectedFlavor, IEnvironmentConfig iEnvironmentConfig) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LoginConfig loginConfig = (LoginConfig) Preconditions.IsEnabledMessage(baseAppModule.ColorUtilsCompanion(selectedFlavor, iEnvironmentConfig), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return loginConfig;
    }
}
