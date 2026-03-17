package br.com.xpinc.stock.exchange.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;
import rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideDefaultTradeEnvironmentFactory implements Factory<SocketEnvironment> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final SocketModule IsEnabledMessage;
    private final Provider<WebSocketEnvironment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SocketEnvironment socketEnvironmentIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return socketEnvironmentIsEnabledMessageCompanion;
    }

    private SocketModule_ProvideDefaultTradeEnvironmentFactory(SocketModule socketModule, Provider<WebSocketEnvironment> provider) {
        this.IsEnabledMessage = socketModule;
        this.IsEnabledMessageCompanion = provider;
    }

    private SocketEnvironment IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SocketEnvironment socketEnvironmentIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return socketEnvironmentIsEnabledMessageCompanion;
    }

    public static SocketModule_ProvideDefaultTradeEnvironmentFactory ColorUtilsCompanion(SocketModule socketModule, Provider<WebSocketEnvironment> provider) {
        int i = 2 % 2;
        SocketModule_ProvideDefaultTradeEnvironmentFactory socketModule_ProvideDefaultTradeEnvironmentFactory = new SocketModule_ProvideDefaultTradeEnvironmentFactory(socketModule, provider);
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return socketModule_ProvideDefaultTradeEnvironmentFactory;
    }

    private static SocketEnvironment IsEnabledMessageCompanion(SocketModule socketModule, WebSocketEnvironment webSocketEnvironment) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SocketEnvironment socketEnvironment = (SocketEnvironment) Preconditions.IsEnabledMessage(socketModule.ColorUtilsCompanion(webSocketEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return socketEnvironment;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
