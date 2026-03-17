package br.com.xpinc.mobile.commons.network.data;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class NetworkProxyHelperImpl_Factory implements Factory<NetworkProxyHelperImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RemoteConfig> ColorUtils;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        NetworkProxyHelperImpl networkProxyHelperImplIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return networkProxyHelperImplIsEnabledMessage;
    }

    private NetworkProxyHelperImpl IsEnabledMessage() {
        int i = 2 % 2;
        NetworkProxyHelperImpl networkProxyHelperImpl = new NetworkProxyHelperImpl(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 74 / 0;
        }
        return networkProxyHelperImpl;
    }
}
