package rico.com.br.library.bull.socketsdk.connection.rest;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.KotlinJsonAdapterFactory;
import com.squareup.moshi.Moshi;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0015\u0010\t\u001a\u00020\f8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u0006*\u00020\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0018\u0010\r\u001a\u0006*\u00020\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/rest/RetrofitConfig;", "", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "p0", "<init>", "(Lokhttp3/logging/HttpLoggingInterceptor$Level;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "IsEnabledMessageCompanion", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "ColorUtils", "Lokhttp3/logging/HttpLoggingInterceptor;", "FlutterError", "Lkotlin/Lazy;", "Lokhttp3/OkHttpClient;", "Lokhttp3/OkHttpClient;", "IsEnabledMessage", "Lcom/squareup/moshi/Moshi;", "Lcom/squareup/moshi/Moshi;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RetrofitConfig {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final OkHttpClient IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final Moshi FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final HttpLoggingInterceptor.Level ColorUtils;

    public RetrofitConfig(HttpLoggingInterceptor.Level level) {
        Intrinsics.checkNotNullParameter(level, "");
        this.ColorUtils = level;
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: rico.com.br.library.bull.socketsdk.connection.rest.RetrofitConfig$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RetrofitConfig.ColorUtils(this.IsEnabledMessage);
            }
        });
        this.IsEnabledMessageCompanion = lazy;
        this.IsEnabledMessage = new OkHttpClient.Builder().addInterceptor((HttpLoggingInterceptor) lazy.getValue()).readTimeout(20L, TimeUnit.SECONDS).connectTimeout(20L, TimeUnit.SECONDS).build();
        this.FlutterError = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
    }

    static String ColorUtilsCompanion(String p0) {
        String strReplace$default = StringsKt.replace$default(p0, "wss://", "", false, 4, (Object) null);
        StringBuilder sb = new StringBuilder("https://");
        sb.append(strReplace$default);
        return sb.toString();
    }

    public static /* synthetic */ HttpLoggingInterceptor ColorUtils(RetrofitConfig retrofitConfig) {
        Intrinsics.checkNotNullParameter(retrofitConfig, "");
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.setLevel(retrofitConfig.ColorUtils);
        return httpLoggingInterceptor;
    }
}
