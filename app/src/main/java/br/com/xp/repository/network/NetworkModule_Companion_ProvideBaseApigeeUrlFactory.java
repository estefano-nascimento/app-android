package br.com.xp.repository.network;

import br.com.xp.repository.network.NetworkModule;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_Companion_ProvideBaseApigeeUrlFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<SelectedEnvironment> FlutterError;
    private final NetworkModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private static String ColorUtilsCompanion(NetworkModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        int i5 = ColorUtils + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
