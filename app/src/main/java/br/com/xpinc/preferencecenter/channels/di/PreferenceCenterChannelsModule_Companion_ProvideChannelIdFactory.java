package br.com.xpinc.preferencecenter.channels.di;

import br.com.xpinc.preferencecenter.channels.di.PreferenceCenterChannelsModule;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PreferenceCenterChannelsModule_Companion_ProvideChannelIdFactory implements Factory<String> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final PreferenceCenterChannelsModule.Companion ColorUtils;
    private final Provider<PreferenceCenterChannelsActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private String FlutterError() {
        String strColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            strColorUtils = ColorUtils(this.ColorUtils, this.FlutterError.get());
            int i3 = 76 / 0;
        } else {
            strColorUtils = ColorUtils(this.ColorUtils, this.FlutterError.get());
        }
        int i4 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return strColorUtils;
    }

    private static String ColorUtils(PreferenceCenterChannelsModule.Companion companion, PreferenceCenterChannelsActivity preferenceCenterChannelsActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = companion.IsEnabledMessageCompanion(preferenceCenterChannelsActivity);
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
