package br.com.xpinc.preferencecenter.channels.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterChannelsRepositoryImpl_Factory implements Factory<PreferenceCenterChannelsRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<PreferenceCenterChannelsService> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private PreferenceCenterChannelsRepositoryImpl_Factory(Provider<PreferenceCenterChannelsService> provider) {
        this.FlutterError = provider;
    }

    private PreferenceCenterChannelsRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PreferenceCenterChannelsRepositoryImpl preferenceCenterChannelsRepositoryImpl = new PreferenceCenterChannelsRepositoryImpl(this.FlutterError.get());
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return preferenceCenterChannelsRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PreferenceCenterChannelsRepositoryImpl_Factory FlutterError(Provider<PreferenceCenterChannelsService> provider) {
        int i = 2 % 2;
        PreferenceCenterChannelsRepositoryImpl_Factory preferenceCenterChannelsRepositoryImpl_Factory = new PreferenceCenterChannelsRepositoryImpl_Factory(provider);
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterChannelsRepositoryImpl_Factory;
    }
}
