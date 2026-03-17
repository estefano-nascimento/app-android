package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;
import rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideQuoteWebsocketEnvironmentFactory implements Factory<WebSocketEnvironment> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<StringValueProvider> ColorUtilsCompanion;
    private final SocketModule FlutterError;
    private final Provider<SelectedEnvironment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WebSocketEnvironment webSocketEnvironmentIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return webSocketEnvironmentIsEnabledMessage;
    }

    private SocketModule_ProvideQuoteWebsocketEnvironmentFactory(SocketModule socketModule, Provider<SelectedEnvironment> provider, Provider<StringValueProvider> provider2) {
        this.FlutterError = socketModule;
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private WebSocketEnvironment IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WebSocketEnvironment webSocketEnvironmentIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return webSocketEnvironmentIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static SocketModule_ProvideQuoteWebsocketEnvironmentFactory FlutterError(SocketModule socketModule, Provider<SelectedEnvironment> provider, Provider<StringValueProvider> provider2) {
        int i = 2 % 2;
        SocketModule_ProvideQuoteWebsocketEnvironmentFactory socketModule_ProvideQuoteWebsocketEnvironmentFactory = new SocketModule_ProvideQuoteWebsocketEnvironmentFactory(socketModule, provider, provider2);
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return socketModule_ProvideQuoteWebsocketEnvironmentFactory;
    }

    private static WebSocketEnvironment IsEnabledMessageCompanion(SocketModule socketModule, SelectedEnvironment selectedEnvironment, StringValueProvider stringValueProvider) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WebSocketEnvironment webSocketEnvironment = (WebSocketEnvironment) Preconditions.IsEnabledMessage(socketModule.ColorUtilsCompanion(selectedEnvironment, stringValueProvider), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return webSocketEnvironment;
    }
}
