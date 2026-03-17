package br.com.xpinc.preferencecenter.channels.domain;

import br.com.xpinc.preferencecenter.channels.data.PreferenceCenterChannelsRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceCenterChannelsInteractorImpl_Factory implements Factory<PreferenceCenterChannelsInteractorImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<PreferenceCenterChannelsMapper> ColorUtils;
    private final Provider<String> IsEnabledMessage;
    private final Provider<PreferenceCenterChannelsRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterChannelsInteractorImpl preferenceCenterChannelsInteractorImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return preferenceCenterChannelsInteractorImplIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PreferenceCenterChannelsInteractorImpl_Factory(Provider<PreferenceCenterChannelsRepository> provider, Provider<String> provider2, Provider<PreferenceCenterChannelsMapper> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
    }

    private PreferenceCenterChannelsInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PreferenceCenterChannelsInteractorImpl preferenceCenterChannelsInteractorImpl = new PreferenceCenterChannelsInteractorImpl(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterChannelsInteractorImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PreferenceCenterChannelsInteractorImpl_Factory ColorUtilsCompanion(Provider<PreferenceCenterChannelsRepository> provider, Provider<String> provider2, Provider<PreferenceCenterChannelsMapper> provider3) {
        int i = 2 % 2;
        PreferenceCenterChannelsInteractorImpl_Factory preferenceCenterChannelsInteractorImpl_Factory = new PreferenceCenterChannelsInteractorImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterChannelsInteractorImpl_Factory;
    }
}
