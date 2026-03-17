package br.com.xp.repository.network;

import br.com.xp.repository.network.NetworkModule;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_Companion_ProvideYieldAuthenticationRetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final NetworkModule.Companion ColorUtilsCompanion;
    private final Provider<Interceptor> IsEnabledMessage;
    private final Provider<CommonsNetworkWrapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private Retrofit ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtils = ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return retrofitColorUtils;
    }

    private static Retrofit ColorUtils(NetworkModule.Companion companion, CommonsNetworkWrapper commonsNetworkWrapper, Interceptor interceptor) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(commonsNetworkWrapper, interceptor), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return retrofit;
    }
}
