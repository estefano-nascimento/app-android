package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes.dex */
public final class SocketModule_ProvideRestLevelLogFactory implements Factory<HttpLoggingInterceptor.Level> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final SocketModule ColorUtilsCompanion;
    private final Provider<SelectedEnvironment> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        HttpLoggingInterceptor.Level levelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
        return levelIsEnabledMessageCompanion;
    }

    private SocketModule_ProvideRestLevelLogFactory(SocketModule socketModule, Provider<SelectedEnvironment> provider) {
        this.ColorUtilsCompanion = socketModule;
        this.FlutterError = provider;
    }

    private HttpLoggingInterceptor.Level IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.ColorUtilsCompanion, this.FlutterError.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        HttpLoggingInterceptor.Level levelColorUtils = ColorUtils(this.ColorUtilsCompanion, this.FlutterError.get());
        int i3 = IsEnabledMessageCompanion + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return levelColorUtils;
    }

    public static SocketModule_ProvideRestLevelLogFactory ColorUtilsCompanion(SocketModule socketModule, Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        SocketModule_ProvideRestLevelLogFactory socketModule_ProvideRestLevelLogFactory = new SocketModule_ProvideRestLevelLogFactory(socketModule, provider);
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 73 / 0;
        }
        return socketModule_ProvideRestLevelLogFactory;
    }

    private static HttpLoggingInterceptor.Level ColorUtils(SocketModule socketModule, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage();
        HttpLoggingInterceptor.Level level = (HttpLoggingInterceptor.Level) Preconditions.IsEnabledMessage((HttpLoggingInterceptor.Level) SocketModule.FlutterError(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1564450676, iIsEnabledMessage, 1564450676, new Object[]{socketModule, selectedEnvironment}), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return level;
    }
}
