package br.com.xpinc.stock.analysis.insight.di;

import br.com.xpinc.stock.analysis.insight.di.InsightsModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class InsightsModule_Companion_ProvideContentRetrofitFactory implements Factory<Retrofit> {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<String> ColorUtils;
    private final InsightsModule.Companion ColorUtilsCompanion;
    private final Provider<OkHttpClient> FlutterError;
    private final Provider<Moshi> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        return retrofitIsEnabledMessage;
    }

    private Retrofit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion, this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i4 = ToggleMessageCompanion + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return retrofitIsEnabledMessage;
    }

    private static Retrofit IsEnabledMessage(InsightsModule.Companion companion, OkHttpClient okHttpClient, Moshi moshi, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(companion.ColorUtils(okHttpClient, moshi, str), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return retrofit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
