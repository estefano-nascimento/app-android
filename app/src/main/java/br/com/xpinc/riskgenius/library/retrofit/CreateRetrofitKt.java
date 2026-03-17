package br.com.xpinc.riskgenius.library.retrofit;

import br.com.xpinc.mobile.commons.network.converter.NullOrEmptyConverter;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig;
import com.jakewharton.retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import com.squareup.moshi.Moshi;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import retrofit2.CallAdapter;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "p0", "Lokhttp3/OkHttpClient;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lretrofit2/Retrofit;", "ColorUtilsCompanion", "(Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;Lokhttp3/OkHttpClient;Lcom/squareup/moshi/Moshi;)Lretrofit2/Retrofit;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CreateRetrofitKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static final Retrofit ColorUtilsCompanion(XpRiskGeniusConfig.XpRiskGeniusNetworkConfig xpRiskGeniusNetworkConfig, OkHttpClient okHttpClient, Moshi moshi) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xpRiskGeniusNetworkConfig, "");
        Intrinsics.checkNotNullParameter(okHttpClient, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        Retrofit.Builder builder = new Retrofit.Builder();
        String strIsEnabledMessage = xpRiskGeniusNetworkConfig.FlutterError().IsEnabledMessage();
        Objects.requireNonNull(strIsEnabledMessage, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strIsEnabledMessage));
        builderIsEnabledMessage.IsEnabledMessageCompanion.add(new NullOrEmptyConverter());
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(moshi), "factory == null"));
        builderIsEnabledMessage.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
        builderIsEnabledMessage.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(okHttpClient, "client == null"), "factory == null");
        Retrofit retrofitColorUtilsCompanion = builderIsEnabledMessage.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return retrofitColorUtilsCompanion;
    }
}
