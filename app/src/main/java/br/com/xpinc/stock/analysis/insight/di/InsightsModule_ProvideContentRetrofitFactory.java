package br.com.xpinc.stock.analysis.insight.di;

import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightsModule_ProvideContentRetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<OkHttpClient> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<Moshi> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return retrofitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InsightsModule_ProvideContentRetrofitFactory(Provider<OkHttpClient> provider, Provider<Moshi> provider2, Provider<String> provider3) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.IsEnabledMessage = provider3;
    }

    private Retrofit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessage = IsEnabledMessage(this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i4 = ColorUtils + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofitIsEnabledMessage;
    }

    public static InsightsModule_ProvideContentRetrofitFactory IsEnabledMessageCompanion(Provider<OkHttpClient> provider, Provider<Moshi> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        InsightsModule_ProvideContentRetrofitFactory insightsModule_ProvideContentRetrofitFactory = new InsightsModule_ProvideContentRetrofitFactory(provider, provider2, provider3);
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return insightsModule_ProvideContentRetrofitFactory;
        }
        throw null;
    }

    private static Retrofit IsEnabledMessage(OkHttpClient okHttpClient, Moshi moshi, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(InsightsModule.FlutterError(okHttpClient, moshi, str), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return retrofit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
