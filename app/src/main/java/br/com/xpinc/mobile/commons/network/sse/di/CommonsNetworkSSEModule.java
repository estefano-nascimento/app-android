package br.com.xpinc.mobile.commons.network.sse.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.network.sse.di.qualifiers.SSEOkHttpQualifier;
import br.com.xpinc.mobile.commons.network.sse.di.qualifiers.SSERetrofitQualifier;
import br.com.xpinc.mobile.commons.network.sse.processor.SSEMoshiSSEMessageProcessor;
import com.squareup.moshi.Moshi;
import dagger.Module;
import dagger.Provides;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/sse/di/CommonsNetworkSSEModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p0", "Lokhttp3/OkHttpClient;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/environment/Environments;)Lokhttp3/OkHttpClient;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lretrofit2/Retrofit;", "IsEnabledMessage", "(Lokhttp3/OkHttpClient;Lbr/com/xpinc/mobile/commons/environment/Environments;Lcom/squareup/moshi/Moshi;)Lretrofit2/Retrofit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsNetworkSSEModule {
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    public static final CommonsNetworkSSEModule INSTANCE = new CommonsNetworkSSEModule();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private CommonsNetworkSSEModule() {
    }

    @Provides
    @JvmStatic
    @SSEOkHttpQualifier
    public static final OkHttpClient IsEnabledMessageCompanion(Environments p0) {
        HttpLoggingInterceptor.Level level;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        OkHttpClient.Builder builderConnectTimeout = new OkHttpClient.Builder().readTimeout(30L, TimeUnit.SECONDS).connectTimeout(30L, TimeUnit.SECONDS);
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        if (p0.WakelockPlusApiCompanion()) {
            int i2 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                level = HttpLoggingInterceptor.Level.BODY;
                int i3 = 58 / 0;
            } else {
                level = HttpLoggingInterceptor.Level.BODY;
            }
        } else {
            level = HttpLoggingInterceptor.Level.NONE;
            int i4 = IsEnabledMessage + 107;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        httpLoggingInterceptor.setLevel(level);
        OkHttpClient okHttpClientBuild = builderConnectTimeout.addInterceptor(httpLoggingInterceptor).build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "");
        return okHttpClientBuild;
    }

    @Provides
    @JvmStatic
    @SSERetrofitQualifier
    @Singleton
    public static final Retrofit IsEnabledMessage(@SSEOkHttpQualifier OkHttpClient p0, Environments p1, Moshi p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(p0, "client == null"), "factory == null");
        String strIsEnabledMessage = p1.IsEnabledMessage();
        Objects.requireNonNull(strIsEnabledMessage, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strIsEnabledMessage));
        Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        builderIsEnabledMessage.ColorUtils.add(new RxJavaSSECallAdapterFactory(schedulerColorUtilsCompanion, new SSEMoshiSSEMessageProcessor(p2, ""), BackpressureStrategy.LATEST));
        Retrofit retrofitColorUtilsCompanion = builderIsEnabledMessage.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 25 / 0;
        }
        return retrofitColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 65;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
