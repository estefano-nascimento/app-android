package br.com.xpinc.riskgenius.library.retrofit;

import br.com.xpinc.riskgenius.library.retrofit.interceptor.LoggingInterceptorKt;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "p0", "Lokhttp3/OkHttpClient;", "ColorUtils", "(Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;)Lokhttp3/OkHttpClient;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class OkHttpClientBuilderKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final OkHttpClient ColorUtils(XpRiskGeniusConfig xpRiskGeniusConfig) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xpRiskGeniusConfig, "");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.readTimeout(xpRiskGeniusConfig.ColorUtils().ColorUtilsCompanion(), TimeUnit.SECONDS);
        builder.connectTimeout(xpRiskGeniusConfig.ColorUtils().ColorUtils(), TimeUnit.SECONDS);
        Iterator<T> it = xpRiskGeniusConfig.ColorUtils().IsEnabledMessageCompanion().iterator();
        while (it.hasNext()) {
            int i2 = IsEnabledMessageCompanion + 3;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                builder.addInterceptor((Interceptor) it.next());
                int i3 = 62 / 0;
            } else {
                builder.addInterceptor((Interceptor) it.next());
            }
        }
        builder.addInterceptor(LoggingInterceptorKt.ColorUtilsCompanion(xpRiskGeniusConfig.IsEnabledMessage()));
        OkHttpClient okHttpClientBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "");
        return okHttpClientBuild;
    }
}
