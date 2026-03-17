package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideWebsocketQuoteUrlFactory implements Factory<StringValueProvider> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Environments> ColorUtils;
    private final SocketModule FlutterError;
    private final Provider<RemoteConfigRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StringValueProvider stringValueProviderFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stringValueProviderFlutterError;
    }

    private SocketModule_ProvideWebsocketQuoteUrlFactory(SocketModule socketModule, Provider<RemoteConfigRepository> provider, Provider<Environments> provider2) {
        this.FlutterError = socketModule;
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
    }

    private StringValueProvider FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StringValueProvider stringValueProviderIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i4 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return stringValueProviderIsEnabledMessageCompanion;
    }

    public static SocketModule_ProvideWebsocketQuoteUrlFactory ColorUtils(SocketModule socketModule, Provider<RemoteConfigRepository> provider, Provider<Environments> provider2) {
        int i = 2 % 2;
        SocketModule_ProvideWebsocketQuoteUrlFactory socketModule_ProvideWebsocketQuoteUrlFactory = new SocketModule_ProvideWebsocketQuoteUrlFactory(socketModule, provider, provider2);
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return socketModule_ProvideWebsocketQuoteUrlFactory;
    }

    private static StringValueProvider IsEnabledMessageCompanion(SocketModule socketModule, RemoteConfigRepository remoteConfigRepository, Environments environments) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StringValueProvider stringValueProvider = (StringValueProvider) Preconditions.IsEnabledMessage(socketModule.ColorUtils(remoteConfigRepository, environments), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stringValueProvider;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
