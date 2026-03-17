package br.com.xpinc.credit.network.security;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CreditAntifraudModule_ProvideDigitalAccountFacialEnvironmentApiKeyFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<SelectedEnvironment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String FlutterError(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(CreditAntifraudModule.IsEnabledMessage(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
