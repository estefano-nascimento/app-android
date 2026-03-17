package br.com.xpinc.stock.exchange.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import rico.com.br.library.bull.socketsdk.BullSdk;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideSocketSDKFactory implements Factory<BullSdk> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<SocketConfig> ColorUtilsCompanion;
    private final Provider<SocketConfig> FlutterError;
    private final SocketModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        BullSdk bullSdkFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return bullSdkFlutterError;
    }

    private SocketModule_ProvideSocketSDKFactory(SocketModule socketModule, Provider<SocketConfig> provider, Provider<SocketConfig> provider2) {
        this.IsEnabledMessageCompanion = socketModule;
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private BullSdk FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get(), this.ColorUtilsCompanion.get());
            throw null;
        }
        BullSdk bullSdkIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i3 = ColorUtils + 41;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return bullSdkIsEnabledMessage;
        }
        throw null;
    }

    public static SocketModule_ProvideSocketSDKFactory IsEnabledMessage(SocketModule socketModule, Provider<SocketConfig> provider, Provider<SocketConfig> provider2) {
        int i = 2 % 2;
        SocketModule_ProvideSocketSDKFactory socketModule_ProvideSocketSDKFactory = new SocketModule_ProvideSocketSDKFactory(socketModule, provider, provider2);
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return socketModule_ProvideSocketSDKFactory;
    }

    private static BullSdk IsEnabledMessage(SocketModule socketModule, SocketConfig socketConfig, SocketConfig socketConfig2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BullSdk bullSdk = (BullSdk) Preconditions.IsEnabledMessage(socketModule.ColorUtils(socketConfig, socketConfig2), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bullSdk;
    }
}
