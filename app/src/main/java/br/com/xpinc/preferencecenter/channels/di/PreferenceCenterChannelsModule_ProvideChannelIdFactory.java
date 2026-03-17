package br.com.xpinc.preferencecenter.channels.di;

import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterChannelsModule_ProvideChannelIdFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PreferenceCenterChannelsActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private PreferenceCenterChannelsModule_ProvideChannelIdFactory(Provider<PreferenceCenterChannelsActivity> provider) {
        this.IsEnabledMessage = provider;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(this.IsEnabledMessage.get());
            throw null;
        }
        String strIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get());
        int i3 = ColorUtils + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return strIsEnabledMessage;
        }
        throw null;
    }

    public static PreferenceCenterChannelsModule_ProvideChannelIdFactory ColorUtils(Provider<PreferenceCenterChannelsActivity> provider) {
        int i = 2 % 2;
        PreferenceCenterChannelsModule_ProvideChannelIdFactory preferenceCenterChannelsModule_ProvideChannelIdFactory = new PreferenceCenterChannelsModule_ProvideChannelIdFactory(provider);
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterChannelsModule_ProvideChannelIdFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessage(PreferenceCenterChannelsActivity preferenceCenterChannelsActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = PreferenceCenterChannelsModule.ColorUtilsCompanion(preferenceCenterChannelsActivity);
        int i4 = ColorUtils + 19;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
