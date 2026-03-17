package br.com.xpinc.stock.exchange.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;
import rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideDefaultQuoteEnvironmentFactory implements Factory<SocketEnvironment> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<WebSocketEnvironment> ColorUtils;
    private final SocketModule ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SocketEnvironment socketEnvironmentIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return socketEnvironmentIsEnabledMessage;
    }

    private SocketModule_ProvideDefaultQuoteEnvironmentFactory(SocketModule socketModule, Provider<WebSocketEnvironment> provider) {
        this.ColorUtilsCompanion = socketModule;
        this.ColorUtils = provider;
    }

    private SocketEnvironment IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.ColorUtilsCompanion, this.ColorUtils.get());
        }
        int i3 = 59 / 0;
        return ColorUtilsCompanion(this.ColorUtilsCompanion, this.ColorUtils.get());
    }

    public static SocketModule_ProvideDefaultQuoteEnvironmentFactory FlutterError(SocketModule socketModule, Provider<WebSocketEnvironment> provider) {
        int i = 2 % 2;
        SocketModule_ProvideDefaultQuoteEnvironmentFactory socketModule_ProvideDefaultQuoteEnvironmentFactory = new SocketModule_ProvideDefaultQuoteEnvironmentFactory(socketModule, provider);
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return socketModule_ProvideDefaultQuoteEnvironmentFactory;
    }

    private static SocketEnvironment ColorUtilsCompanion(SocketModule socketModule, WebSocketEnvironment webSocketEnvironment) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SocketEnvironment socketEnvironment = (SocketEnvironment) Preconditions.IsEnabledMessage(socketModule.IsEnabledMessage(webSocketEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return socketEnvironment;
        }
        throw null;
    }
}
