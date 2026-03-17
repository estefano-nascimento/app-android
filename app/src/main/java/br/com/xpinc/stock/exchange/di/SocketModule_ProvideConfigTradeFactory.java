package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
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
public final class SocketModule_ProvideConfigTradeFactory implements Factory<SocketConfig> {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<CustomerConfig> ColorUtils;
    private final Provider<BearerProviderSession> ColorUtilsCompanion;
    private final SocketModule FlutterError;
    private final Provider<Integer> IsEnabledMessage;
    private final Provider<HttpLoggingInterceptor.Level> IsEnabledMessageCompanion;
    private final Provider<SocketEnvironment> ToggleMessage;
    private final Provider<Integer> WakelockPlusApi;
    private final Provider<UserSessionManager> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SocketModule_ProvideConfigTradeFactory(SocketModule socketModule, Provider<UserSessionManager> provider, Provider<BearerProviderSession> provider2, Provider<Integer> provider3, Provider<HttpLoggingInterceptor.Level> provider4, Provider<Integer> provider5, Provider<SocketEnvironment> provider6, Provider<CustomerConfig> provider7) {
        this.FlutterError = socketModule;
        this.WakelockPlusApiCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.WakelockPlusApi = provider5;
        this.ToggleMessage = provider6;
        this.ColorUtils = provider7;
    }

    private SocketConfig ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SocketConfig socketConfigColorUtils = ColorUtils(this.FlutterError, this.WakelockPlusApiCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get().intValue(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApi.get().intValue(), this.ToggleMessage.get(), this.ColorUtils.get());
        int i4 = ToggleMessageCompanion + 119;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return socketConfigColorUtils;
        }
        throw null;
    }

    public static SocketModule_ProvideConfigTradeFactory FlutterError(SocketModule socketModule, Provider<UserSessionManager> provider, Provider<BearerProviderSession> provider2, Provider<Integer> provider3, Provider<HttpLoggingInterceptor.Level> provider4, Provider<Integer> provider5, Provider<SocketEnvironment> provider6, Provider<CustomerConfig> provider7) {
        int i = 2 % 2;
        SocketModule_ProvideConfigTradeFactory socketModule_ProvideConfigTradeFactory = new SocketModule_ProvideConfigTradeFactory(socketModule, provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = Messages_gKt + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return socketModule_ProvideConfigTradeFactory;
    }

    private static SocketConfig ColorUtils(SocketModule socketModule, UserSessionManager userSessionManager, BearerProviderSession bearerProviderSession, int i, HttpLoggingInterceptor.Level level, int i2, SocketEnvironment socketEnvironment, CustomerConfig customerConfig) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 119;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        Object[] objArr = {socketModule, userSessionManager, bearerProviderSession, Integer.valueOf(i), level, Integer.valueOf(i2), socketEnvironment, customerConfig};
        SocketConfig socketConfig = (SocketConfig) Preconditions.IsEnabledMessage((SocketConfig) SocketModule.FlutterError(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -220423155, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 220423156, objArr), "Cannot return null from a non-@Nullable @Provides method");
        int i6 = ToggleMessageCompanion + 11;
        Messages_gKt = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 23 / 0;
        }
        return socketConfig;
    }
}
