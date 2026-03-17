package br.com.xpinc.stock.analysis.insight.di;

import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightsModule_ProvideRetrofitFactory implements Factory<Retrofit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Moshi> ColorUtils;
    private final Provider<String> ColorUtilsCompanion;
    private final Provider<OkHttpClient> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InsightsModule_ProvideRetrofitFactory(Provider<OkHttpClient> provider, Provider<Moshi> provider2, Provider<String> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.ColorUtilsCompanion = provider3;
    }

    private Retrofit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InsightsModule_ProvideRetrofitFactory ColorUtilsCompanion(Provider<OkHttpClient> provider, Provider<Moshi> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        InsightsModule_ProvideRetrofitFactory insightsModule_ProvideRetrofitFactory = new InsightsModule_ProvideRetrofitFactory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 75 / 0;
        }
        return insightsModule_ProvideRetrofitFactory;
    }

    private static Retrofit IsEnabledMessage(OkHttpClient okHttpClient, Moshi moshi, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(InsightsModule.IsEnabledMessageCompanion(okHttpClient, moshi, str), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
        return retrofit;
    }
}
