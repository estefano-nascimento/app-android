package br.com.xpinc.mobile.commons.environment;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class SelectedEnvironmentImpl_Factory implements Factory<SelectedEnvironmentImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Environments> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SelectedEnvironmentImpl selectedEnvironmentImplColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return selectedEnvironmentImplColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SelectedEnvironmentImpl_Factory(Provider<Environments> provider) {
        this.IsEnabledMessage = provider;
    }

    private SelectedEnvironmentImpl ColorUtils() {
        int i = 2 % 2;
        SelectedEnvironmentImpl selectedEnvironmentImpl = new SelectedEnvironmentImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return selectedEnvironmentImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SelectedEnvironmentImpl_Factory FlutterError(Provider<Environments> provider) {
        int i = 2 % 2;
        SelectedEnvironmentImpl_Factory selectedEnvironmentImpl_Factory = new SelectedEnvironmentImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return selectedEnvironmentImpl_Factory;
        }
        throw null;
    }
}
