package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;
import rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideTradeWebsocketEnvironmentFactory implements Factory<WebSocketEnvironment> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final SocketModule ColorUtilsCompanion;
    private final Provider<StringValueProvider> IsEnabledMessage;
    private final Provider<SelectedEnvironment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        WebSocketEnvironment webSocketEnvironmentColorUtils = ColorUtils();
        int i3 = FlutterError + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return webSocketEnvironmentColorUtils;
    }

    private SocketModule_ProvideTradeWebsocketEnvironmentFactory(SocketModule socketModule, Provider<SelectedEnvironment> provider, Provider<StringValueProvider> provider2) {
        this.ColorUtilsCompanion = socketModule;
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private WebSocketEnvironment ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WebSocketEnvironment webSocketEnvironmentFlutterError = FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i4 = ColorUtils + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return webSocketEnvironmentFlutterError;
        }
        throw null;
    }

    public static SocketModule_ProvideTradeWebsocketEnvironmentFactory IsEnabledMessageCompanion(SocketModule socketModule, Provider<SelectedEnvironment> provider, Provider<StringValueProvider> provider2) {
        int i = 2 % 2;
        SocketModule_ProvideTradeWebsocketEnvironmentFactory socketModule_ProvideTradeWebsocketEnvironmentFactory = new SocketModule_ProvideTradeWebsocketEnvironmentFactory(socketModule, provider, provider2);
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
        return socketModule_ProvideTradeWebsocketEnvironmentFactory;
    }

    private static WebSocketEnvironment FlutterError(SocketModule socketModule, SelectedEnvironment selectedEnvironment, StringValueProvider stringValueProvider) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WebSocketEnvironment webSocketEnvironment = (WebSocketEnvironment) Preconditions.IsEnabledMessage(socketModule.ColorUtils(selectedEnvironment, stringValueProvider), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return webSocketEnvironment;
    }
}
