package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.logging.HttpLoggingInterceptor;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;
import rico.com.br.library.bull.socketsdk.data.model.CustomerConfig;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideConfigQuoteFactory implements Factory<SocketConfig> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Integer> ColorUtils;
    private final Provider<CustomerConfig> ColorUtilsCompanion;
    private final SocketModule FlutterError;
    private final Provider<BearerProviderSession> IsEnabledMessage;
    private final Provider<HttpLoggingInterceptor.Level> IsEnabledMessageCompanion;
    private final Provider<SocketEnvironment> Messages_gKt;
    private final Provider<Integer> WakelockPlusApi;
    private final Provider<UserSessionManager> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        SocketConfig socketConfigColorUtils = ColorUtils();
        int i3 = ToggleMessage + 123;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return socketConfigColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private SocketModule_ProvideConfigQuoteFactory(SocketModule socketModule, Provider<UserSessionManager> provider, Provider<BearerProviderSession> provider2, Provider<Integer> provider3, Provider<HttpLoggingInterceptor.Level> provider4, Provider<Integer> provider5, Provider<SocketEnvironment> provider6, Provider<CustomerConfig> provider7) {
        this.FlutterError = socketModule;
        this.WakelockPlusApiCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.WakelockPlusApi = provider5;
        this.Messages_gKt = provider6;
        this.ColorUtilsCompanion = provider7;
    }

    private SocketConfig ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SocketConfig socketConfigColorUtils = ColorUtils(this.FlutterError, this.WakelockPlusApiCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get().intValue(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApi.get().intValue(), this.Messages_gKt.get(), this.ColorUtilsCompanion.get());
        int i4 = ToggleMessageCompanion + 95;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return socketConfigColorUtils;
    }

    public static SocketModule_ProvideConfigQuoteFactory FlutterError(SocketModule socketModule, Provider<UserSessionManager> provider, Provider<BearerProviderSession> provider2, Provider<Integer> provider3, Provider<HttpLoggingInterceptor.Level> provider4, Provider<Integer> provider5, Provider<SocketEnvironment> provider6, Provider<CustomerConfig> provider7) {
        int i = 2 % 2;
        SocketModule_ProvideConfigQuoteFactory socketModule_ProvideConfigQuoteFactory = new SocketModule_ProvideConfigQuoteFactory(socketModule, provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return socketModule_ProvideConfigQuoteFactory;
    }

    private static SocketConfig ColorUtils(SocketModule socketModule, UserSessionManager userSessionManager, BearerProviderSession bearerProviderSession, int i, HttpLoggingInterceptor.Level level, int i2, SocketEnvironment socketEnvironment, CustomerConfig customerConfig) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 89;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        SocketConfig socketConfig = (SocketConfig) Preconditions.IsEnabledMessage(socketModule.FlutterError(userSessionManager, bearerProviderSession, i, level, i2, socketEnvironment, customerConfig), "Cannot return null from a non-@Nullable @Provides method");
        int i6 = ToggleMessageCompanion + 89;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
        return socketConfig;
    }
}
