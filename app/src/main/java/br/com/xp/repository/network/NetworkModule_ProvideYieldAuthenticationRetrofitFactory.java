package br.com.xp.repository.network;

import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import kotlinx.serialization.json.internal.JsonToStringWriter;
import okhttp3.Interceptor;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkModule_ProvideYieldAuthenticationRetrofitFactory implements Factory<Retrofit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Interceptor> ColorUtils;
    private final Provider<CommonsNetworkWrapper> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return retrofitColorUtils;
    }

    private Retrofit ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError.get(), this.ColorUtils.get());
        int i4 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofitColorUtilsCompanion;
    }

    private static Retrofit ColorUtilsCompanion(CommonsNetworkWrapper commonsNetworkWrapper, Interceptor interceptor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (Retrofit) Preconditions.IsEnabledMessage((Retrofit) NetworkModule.ColorUtils(-986420726, new Object[]{commonsNetworkWrapper, interceptor}, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), 986420727), "Cannot return null from a non-@Nullable @Provides method");
        }
        Object[] objArr = {commonsNetworkWrapper, interceptor};
        int i3 = 78 / 0;
        return (Retrofit) Preconditions.IsEnabledMessage((Retrofit) NetworkModule.ColorUtils(-986420726, objArr, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), 986420727), "Cannot return null from a non-@Nullable @Provides method");
    }
}
