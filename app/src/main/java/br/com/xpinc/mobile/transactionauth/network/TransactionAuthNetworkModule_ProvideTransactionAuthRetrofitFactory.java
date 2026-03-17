package br.com.xpinc.mobile.transactionauth.network;

import br.com.xpinc.mobile.transactionauth.network.enviroment.BiometricEnviroment;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class TransactionAuthNetworkModule_ProvideTransactionAuthRetrofitFactory implements Factory<Retrofit> {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<OkHttpClient> ColorUtils;
    private final TransactionAuthNetworkModule ColorUtilsCompanion;
    private final Provider<Moshi> IsEnabledMessage;
    private final Provider<BiometricEnviroment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private Retrofit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion, this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i4 = FlutterError + 71;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofitColorUtilsCompanion;
        }
        throw null;
    }

    private static Retrofit ColorUtilsCompanion(TransactionAuthNetworkModule transactionAuthNetworkModule, OkHttpClient okHttpClient, BiometricEnviroment biometricEnviroment, Moshi moshi) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(transactionAuthNetworkModule.ColorUtils(okHttpClient, biometricEnviroment, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        Retrofit retrofit = (Retrofit) objIsEnabledMessage;
        int i4 = FlutterError + 63;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return retrofit;
    }
}
