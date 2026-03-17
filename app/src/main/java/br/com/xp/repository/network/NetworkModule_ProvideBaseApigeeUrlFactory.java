package br.com.xp.repository.network;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_ProvideBaseApigeeUrlFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<SelectedEnvironment> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessageCompanion;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.FlutterError.get());
        }
        ColorUtils(this.FlutterError.get());
        throw null;
    }

    private static String ColorUtils(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(NetworkModule.FlutterError(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
