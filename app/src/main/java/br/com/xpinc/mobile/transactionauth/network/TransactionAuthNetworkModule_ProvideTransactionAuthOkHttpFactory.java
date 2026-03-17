package br.com.xpinc.mobile.transactionauth.network;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.transactionauth.network.enviroment.BiometricEnviroment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes8.dex */
public final class TransactionAuthNetworkModule_ProvideTransactionAuthOkHttpFactory implements Factory<OkHttpClient> {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private final Provider<BearerProviderSession> ColorUtils;
    private final TransactionAuthNetworkModule ColorUtilsCompanion;
    private final Provider<Interceptor> FlutterError;
    private final Provider<BiometricEnviroment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OkHttpClient okHttpClientColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = Messages_gKt + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return okHttpClientColorUtilsCompanion;
    }

    private OkHttpClient ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        OkHttpClient okHttpClientColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion, this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i4 = Messages_gKt + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return okHttpClientColorUtilsCompanion;
    }

    private static OkHttpClient ColorUtilsCompanion(TransactionAuthNetworkModule transactionAuthNetworkModule, Interceptor interceptor, BiometricEnviroment biometricEnviroment, BearerProviderSession bearerProviderSession) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OkHttpClient okHttpClient = (OkHttpClient) Preconditions.IsEnabledMessage(transactionAuthNetworkModule.ColorUtils(interceptor, biometricEnviroment, bearerProviderSession), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 9;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return okHttpClient;
    }
}
