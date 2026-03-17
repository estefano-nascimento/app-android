package br.com.xpinc.antifraud.network;

import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.antifraud.AntifraudEnvironment;
import br.com.xpinc.antifraud.data.models.SSEData;
import br.com.xpinc.antifraud.network.interceptors.AuthenticationInterceptor;
import br.com.xpinc.antifraud.network.interceptors.HeadersInterceptor;
import br.com.xpinc.antifraud.sse.RxJavaSseCallAdapterFactory;
import br.com.xpinc.antifraud.sse.processor.SSEMoshiMessageProcessor;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import com.jakewharton.retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.CallAdapter;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\u00118GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\f\u0010\u0013R\u0018\u0010\n\u001a\u0006*\u00020\u00150\u00158\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0018\u0010\u0018\u001a\u0006*\u00020\u00150\u00158\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u0006*\u00020\u001c0\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0017\u001a\u0006*\u00020\u001c0\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001e"}, d2 = {"Lbr/com/xpinc/antifraud/network/AntifraudNetwork;", "", "Lbr/com/xpinc/antifraud/AntifraudEnvironment;", "p0", "<init>", "(Lbr/com/xpinc/antifraud/AntifraudEnvironment;)V", "Lbr/com/xpinc/antifraud/network/interceptors/AuthenticationInterceptor;", "ColorUtils", "Lbr/com/xpinc/antifraud/network/interceptors/AuthenticationInterceptor;", "Lbr/com/xpinc/antifraud/network/interceptors/HeadersInterceptor;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/antifraud/network/interceptors/HeadersInterceptor;", "ColorUtilsCompanion", "", "Lokhttp3/Interceptor;", "IsEnabledMessage", "Ljava/util/List;", "Lcom/squareup/moshi/Moshi;", "Lkotlin/Lazy;", "()Lcom/squareup/moshi/Moshi;", "FlutterError", "Lokhttp3/OkHttpClient;", "Lokhttp3/OkHttpClient;", "ToggleMessage", "ToggleMessageCompanion", "Lbr/com/xpinc/antifraud/sse/RxJavaSseCallAdapterFactory;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/antifraud/sse/RxJavaSseCallAdapterFactory;", "Lretrofit2/Retrofit;", "WakelockPlusApi", "Lretrofit2/Retrofit;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudNetwork {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final AuthenticationInterceptor ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final OkHttpClient IsEnabledMessageCompanion;
    private List<? extends Interceptor> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final HeadersInterceptor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final OkHttpClient ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Retrofit ToggleMessage;
    private Retrofit WakelockPlusApi;
    private final RxJavaSseCallAdapterFactory WakelockPlusApiCompanion;

    public AntifraudNetwork(AntifraudEnvironment antifraudEnvironment) {
        String str;
        Intrinsics.checkNotNullParameter(antifraudEnvironment, "");
        String str2 = (String) AntifraudEnvironment.ColorUtilsCompanion(1613687255, a.IsEnabledMessageCompanion(), -1613687255, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{antifraudEnvironment});
        String strFlutterError = antifraudEnvironment.FlutterError();
        BearerProviderSession bearerProviderSessionIsEnabledMessage = antifraudEnvironment.IsEnabledMessage();
        String strMessages_gKt = antifraudEnvironment.Messages_gKt();
        if (strMessages_gKt == null) {
            int i = 2 % 2;
            str = "";
        } else {
            str = strMessages_gKt;
        }
        String strToggleMessage = antifraudEnvironment.ToggleMessage();
        AuthenticationInterceptor authenticationInterceptor = new AuthenticationInterceptor(bearerProviderSessionIsEnabledMessage, str2, strFlutterError, str, strToggleMessage == null ? "" : strToggleMessage);
        this.ColorUtils = authenticationInterceptor;
        HeadersInterceptor headersInterceptor = new HeadersInterceptor();
        this.ColorUtilsCompanion = headersInterceptor;
        this.IsEnabledMessage = CollectionsKt.emptyList();
        this.IsEnabledMessage = antifraudEnvironment.IsEnabledMessageCompanion();
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.antifraud.network.AntifraudNetwork$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Moshi moshiColorUtils = AntifraudNetwork.ColorUtils();
                int i5 = IsEnabledMessageCompanion + 69;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return moshiColorUtils;
            }
        });
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().connectTimeout(60L, TimeUnit.SECONDS).writeTimeout(60L, TimeUnit.SECONDS).readTimeout(60L, TimeUnit.SECONDS).addNetworkInterceptor(headersInterceptor).addInterceptor(authenticationInterceptor);
        Iterator<T> it = this.IsEnabledMessage.iterator();
        int i2 = 2 % 2;
        while (!(!it.hasNext())) {
            builderAddInterceptor.addInterceptor((Interceptor) it.next());
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 4 % 5;
            }
        }
        this.IsEnabledMessageCompanion = builderAddInterceptor.build();
        OkHttpClient.Builder builderAddInterceptor2 = new OkHttpClient.Builder().connectTimeout(10L, TimeUnit.MINUTES).writeTimeout(10L, TimeUnit.MINUTES).readTimeout(10L, TimeUnit.MINUTES).addInterceptor(this.ColorUtils);
        Iterator<T> it2 = this.IsEnabledMessage.iterator();
        while (it2.hasNext()) {
            int i5 = Messages_gKt + 77;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            builderAddInterceptor2.addInterceptor((Interceptor) it2.next());
        }
        OkHttpClient okHttpClientBuild = builderAddInterceptor2.build();
        this.ToggleMessageCompanion = okHttpClientBuild;
        Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        RxJavaSseCallAdapterFactory rxJavaSseCallAdapterFactory = new RxJavaSseCallAdapterFactory(schedulerColorUtilsCompanion, new SSEMoshiMessageProcessor(ColorUtilsCompanion(), new SSEData(null, 0, null, null, null, null, 63, null)));
        this.WakelockPlusApiCompanion = rxJavaSseCallAdapterFactory;
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(this.IsEnabledMessageCompanion, "client == null"), "factory == null");
        String strColorUtils = antifraudEnvironment.ColorUtils();
        Objects.requireNonNull(strColorUtils, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strColorUtils));
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(ColorUtilsCompanion()), "factory == null"));
        builderIsEnabledMessage.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
        this.WakelockPlusApi = builderIsEnabledMessage.ColorUtilsCompanion();
        Retrofit.Builder builder2 = new Retrofit.Builder();
        builder2.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(okHttpClientBuild, "client == null"), "factory == null");
        String strColorUtilsCompanion = antifraudEnvironment.ColorUtilsCompanion();
        Objects.requireNonNull(strColorUtilsCompanion, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage2 = builder2.IsEnabledMessage(HttpUrl.get(strColorUtilsCompanion));
        builderIsEnabledMessage2.ColorUtils.add(rxJavaSseCallAdapterFactory);
        this.ToggleMessage = builderIsEnabledMessage2.ColorUtilsCompanion();
    }

    public static final /* synthetic */ Retrofit ColorUtilsCompanion(AntifraudNetwork antifraudNetwork) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 115;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Retrofit retrofit = antifraudNetwork.ToggleMessage;
        if (i4 != 0) {
            int i5 = 89 / 0;
        }
        int i6 = i2 + 79;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return retrofit;
    }

    public static final /* synthetic */ Retrofit FlutterError(AntifraudNetwork antifraudNetwork) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        Retrofit retrofit = antifraudNetwork.WakelockPlusApi;
        int i5 = i3 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return retrofit;
    }

    private Moshi ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object value = this.FlutterError.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        Moshi moshi = (Moshi) value;
        int i4 = Messages_gKt + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return moshi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Moshi FlutterError() {
        int i = 2 % 2;
        Moshi moshiBuild = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
        int i2 = Messages_gKt + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return moshiBuild;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/network/AntifraudNetwork$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Object obj = null;
        int i = ArtificialStackFrames + 117;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Moshi ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Moshi moshiFlutterError = FlutterError();
        int i4 = Messages_gKt + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return moshiFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
