package br.com.xpinc.stock.commons.antifraud.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.stock.commons.antifraud.di.AntifraudModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class AntifraudModule_Companion_ProvideOpenFinanceExperienceFacialEnvironmentApiKeyFactory implements Factory<String> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<SelectedEnvironment> ColorUtilsCompanion;
    private final AntifraudModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        String strFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return strFlutterError;
        }
        throw null;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.FlutterError, this.ColorUtilsCompanion.get());
        }
        ColorUtils(this.FlutterError, this.ColorUtilsCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtils(AntifraudModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
