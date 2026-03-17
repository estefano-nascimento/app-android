package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideWebsocketTradeUrlFactory implements Factory<StringValueProvider> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<RemoteConfigRepository> ColorUtilsCompanion;
    private final Provider<Environments> FlutterError;
    private final SocketModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SocketModule_ProvideWebsocketTradeUrlFactory(SocketModule socketModule, Provider<RemoteConfigRepository> provider, Provider<Environments> provider2) {
        this.IsEnabledMessageCompanion = socketModule;
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
    }

    private StringValueProvider IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get(), this.FlutterError.get());
        }
        IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get(), this.FlutterError.get());
        throw null;
    }

    public static SocketModule_ProvideWebsocketTradeUrlFactory ColorUtilsCompanion(SocketModule socketModule, Provider<RemoteConfigRepository> provider, Provider<Environments> provider2) {
        int i = 2 % 2;
        SocketModule_ProvideWebsocketTradeUrlFactory socketModule_ProvideWebsocketTradeUrlFactory = new SocketModule_ProvideWebsocketTradeUrlFactory(socketModule, provider, provider2);
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 42 / 0;
        }
        return socketModule_ProvideWebsocketTradeUrlFactory;
    }

    private static StringValueProvider IsEnabledMessage(SocketModule socketModule, RemoteConfigRepository remoteConfigRepository, Environments environments) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StringValueProvider stringValueProvider = (StringValueProvider) Preconditions.IsEnabledMessage(socketModule.FlutterError(remoteConfigRepository, environments), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stringValueProvider;
    }
}
