package br.com.xpinc.credit.network.security;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CreditAntifraudModule_ProvideSSEBaseAnalysisURLFactory implements Factory<String> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<SelectedEnvironment> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        String strFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            strFlutterError = FlutterError();
            int i3 = 92 / 0;
        } else {
            strFlutterError = FlutterError();
        }
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(this.ColorUtils.get());
        int i4 = IsEnabledMessage + 77;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String FlutterError(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(CreditAntifraudModule.IsEnabledMessageCompanion(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
