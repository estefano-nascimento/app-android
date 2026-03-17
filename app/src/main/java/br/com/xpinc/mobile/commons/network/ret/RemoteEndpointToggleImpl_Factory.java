package br.com.xpinc.mobile.commons.network.ret;

import br.com.xpinc.mobile.commons.network.crypto.XPCipher;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteEndpointToggleImpl_Factory implements Factory<RemoteEndpointToggleImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<XPCipher> ColorUtils;
    private final Provider<RemoteConfig> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        RemoteEndpointToggleImpl remoteEndpointToggleImplIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            remoteEndpointToggleImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 96 / 0;
        } else {
            remoteEndpointToggleImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return remoteEndpointToggleImplIsEnabledMessageCompanion;
    }

    private RemoteEndpointToggleImpl_Factory(Provider<RemoteConfig> provider, Provider<XPCipher> provider2, Provider<IReporter> provider3) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
    }

    private RemoteEndpointToggleImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RemoteEndpointToggleImpl remoteEndpointToggleImpl = new RemoteEndpointToggleImpl(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 68 / 0;
        }
        return remoteEndpointToggleImpl;
    }

    public static RemoteEndpointToggleImpl_Factory IsEnabledMessage(Provider<RemoteConfig> provider, Provider<XPCipher> provider2, Provider<IReporter> provider3) {
        int i = 2 % 2;
        RemoteEndpointToggleImpl_Factory remoteEndpointToggleImpl_Factory = new RemoteEndpointToggleImpl_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return remoteEndpointToggleImpl_Factory;
    }
}
