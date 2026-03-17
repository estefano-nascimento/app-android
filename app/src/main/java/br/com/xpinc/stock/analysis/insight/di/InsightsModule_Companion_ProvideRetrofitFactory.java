package br.com.xpinc.stock.analysis.insight.di;

import br.com.xpinc.stock.analysis.insight.di.InsightsModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class InsightsModule_Companion_ProvideRetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<String> ColorUtils;
    private final Provider<Moshi> FlutterError;
    private final Provider<OkHttpClient> IsEnabledMessage;
    private final InsightsModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        Retrofit retrofitFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            retrofitFlutterError = FlutterError();
            int i3 = 14 / 0;
        } else {
            retrofitFlutterError = FlutterError();
        }
        int i4 = ColorUtilsCompanion + 75;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofitFlutterError;
    }

    private Retrofit FlutterError() {
        Retrofit retrofitFlutterError;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            retrofitFlutterError = FlutterError(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get());
            int i3 = 5 / 0;
        } else {
            retrofitFlutterError = FlutterError(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get());
        }
        int i4 = WakelockPlusApiCompanion + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
        return retrofitFlutterError;
    }

    private static Retrofit FlutterError(InsightsModule.Companion companion, OkHttpClient okHttpClient, Moshi moshi, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(okHttpClient, moshi, str), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 29 / 0;
        }
        int i5 = ColorUtilsCompanion + 77;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 76 / 0;
        }
        return retrofit;
    }
}
