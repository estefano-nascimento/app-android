package br.com.xp.repository.network;

import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkModule_ProvidesOkHttpClientFactory implements Factory<OkHttpClient> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<CommonsNetworkWrapper> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OkHttpClient okHttpClientIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        return okHttpClientIsEnabledMessage;
    }

    private NetworkModule_ProvidesOkHttpClientFactory(Provider<CommonsNetworkWrapper> provider) {
        this.FlutterError = provider;
    }

    private OkHttpClient IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.FlutterError.get());
        }
        FlutterError(this.FlutterError.get());
        throw null;
    }

    public static NetworkModule_ProvidesOkHttpClientFactory FlutterError(Provider<CommonsNetworkWrapper> provider) {
        int i = 2 % 2;
        NetworkModule_ProvidesOkHttpClientFactory networkModule_ProvidesOkHttpClientFactory = new NetworkModule_ProvidesOkHttpClientFactory(provider);
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
        }
        return networkModule_ProvidesOkHttpClientFactory;
    }

    private static OkHttpClient FlutterError(CommonsNetworkWrapper commonsNetworkWrapper) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OkHttpClient okHttpClient = (OkHttpClient) Preconditions.IsEnabledMessage(NetworkModule.IsEnabledMessage(commonsNetworkWrapper), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return okHttpClient;
    }
}
