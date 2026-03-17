package br.com.xpinc.mobile.commons.network.sse.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonsNetworkSSEModule_ProvideXiginiteRetrofitFactory implements Factory<Retrofit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Moshi> ColorUtils;
    private final Provider<OkHttpClient> ColorUtilsCompanion;
    private final Provider<Environments> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        Retrofit retrofitIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return retrofitIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private Retrofit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        }
        ColorUtilsCompanion(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Retrofit ColorUtilsCompanion(OkHttpClient okHttpClient, Environments environments, Moshi moshi) {
        Retrofit retrofit;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(CommonsNetworkSSEModule.IsEnabledMessage(okHttpClient, environments, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            retrofit = (Retrofit) objIsEnabledMessage;
            int i4 = 81 / 0;
        } else {
            retrofit = (Retrofit) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
        return retrofit;
    }
}
