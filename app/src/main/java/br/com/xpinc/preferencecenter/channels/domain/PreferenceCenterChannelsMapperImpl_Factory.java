package br.com.xpinc.preferencecenter.channels.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterChannelsMapperImpl_Factory implements Factory<PreferenceCenterChannelsMapperImpl> {
    private static final PreferenceCenterChannelsMapperImpl_Factory ColorUtils = new PreferenceCenterChannelsMapperImpl_Factory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterChannelsMapperImpl preferenceCenterChannelsMapperImplFlutterError = FlutterError();
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return preferenceCenterChannelsMapperImplFlutterError;
    }

    static {
        int i = FlutterError + 39;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PreferenceCenterChannelsMapperImpl FlutterError() {
        int i = 2 % 2;
        PreferenceCenterChannelsMapperImpl preferenceCenterChannelsMapperImpl = new PreferenceCenterChannelsMapperImpl();
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterChannelsMapperImpl;
    }

    public static PreferenceCenterChannelsMapperImpl_Factory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PreferenceCenterChannelsMapperImpl_Factory preferenceCenterChannelsMapperImpl_Factory = ColorUtils;
        int i5 = i2 + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 84 / 0;
        }
        return preferenceCenterChannelsMapperImpl_Factory;
    }
}
