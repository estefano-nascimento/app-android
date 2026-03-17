package br.com.xpinc.credit.network.security;

import br.com.xpinc.credit.network.security.CreditAntifraudModule;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CreditAntifraudModule_Companion_ProvideDigitalAccountFacialEnvironmentApiKeyFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final CreditAntifraudModule.Companion ColorUtilsCompanion;
    private final Provider<SelectedEnvironment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        String strFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            strFlutterError = FlutterError();
            int i3 = 92 / 0;
        } else {
            strFlutterError = FlutterError();
        }
        int i4 = ColorUtils + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strFlutterError;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        }
        int i3 = 21 / 0;
        return ColorUtilsCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
    }

    private static String ColorUtilsCompanion(CreditAntifraudModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
