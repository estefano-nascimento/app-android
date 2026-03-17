package br.com.xp.repository.network;

import br.com.xp.repository.network.NetworkModule;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_Companion_ProvideSubscriptionKeyFactory implements Factory<String> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SelectedEnvironment> ColorUtils;
    private final NetworkModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 37;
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
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils.get());
        int i4 = FlutterError + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    private static String IsEnabledMessageCompanion(NetworkModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.FlutterError(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return str;
    }
}
