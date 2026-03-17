package rico.com.br.library.bull.socketsdk.connection.rest;

import com.jakewharton.retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.CallAdapter;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;
import rico.com.br.library.bull.socketsdk.connection.rest.service.BullService;
import rico.com.br.library.bull.socketsdk.data.mapper.GraphMapperKt;
import rico.com.br.library.bull.socketsdk.data.model.Graph;
import rico.com.br.library.bull.socketsdk.data.model.GraphResponse;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/rest/RestConnection;", "", "", "p0", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "p1", "Lrico/com/br/library/bull/socketsdk/connection/rest/RetrofitConfig;", "p2", "Lrico/com/br/library/bull/socketsdk/connection/rest/service/BullService;", "p3", "<init>", "(Ljava/lang/String;Lokhttp3/logging/HttpLoggingInterceptor$Level;Lrico/com/br/library/bull/socketsdk/connection/rest/RetrofitConfig;Lrico/com/br/library/bull/socketsdk/connection/rest/service/BullService;)V", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "ColorUtilsCompanion", "Lrico/com/br/library/bull/socketsdk/connection/rest/RetrofitConfig;", "ColorUtils", "FlutterError", "Lrico/com/br/library/bull/socketsdk/connection/rest/service/BullService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RestConnection {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RetrofitConfig ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final BullService IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final HttpLoggingInterceptor.Level ColorUtilsCompanion;

    private RestConnection(String str, HttpLoggingInterceptor.Level level, RetrofitConfig retrofitConfig, BullService bullService) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(level, "");
        Intrinsics.checkNotNullParameter(retrofitConfig, "");
        Intrinsics.checkNotNullParameter(bullService, "");
        this.IsEnabledMessageCompanion = str;
        this.ColorUtilsCompanion = level;
        this.ColorUtils = retrofitConfig;
        this.IsEnabledMessage = bullService;
    }

    public /* synthetic */ RestConnection(String str, HttpLoggingInterceptor.Level level, RetrofitConfig retrofitConfig, BullService bullService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        retrofitConfig = (i & 4) != 0 ? new RetrofitConfig(level) : retrofitConfig;
        if ((i & 8) != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Retrofit.Builder builder = new Retrofit.Builder();
            builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(retrofitConfig.IsEnabledMessage, "client == null"), "factory == null");
            String strColorUtilsCompanion = RetrofitConfig.ColorUtilsCompanion(str);
            Objects.requireNonNull(strColorUtilsCompanion, "baseUrl == null");
            Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strColorUtilsCompanion));
            builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(retrofitConfig.FlutterError), "factory == null"));
            builderIsEnabledMessage.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
            Object objIsEnabledMessage = builderIsEnabledMessage.ColorUtilsCompanion().IsEnabledMessage(BullService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            bullService = (BullService) objIsEnabledMessage;
        }
        this(str, level, retrofitConfig, bullService);
    }

    public static /* synthetic */ Graph IsEnabledMessageCompanion(GraphResponse graphResponse) {
        Intrinsics.checkNotNullParameter(graphResponse, "");
        return GraphMapperKt.toGraph(graphResponse);
    }

    public static /* synthetic */ Graph FlutterError(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        return (Graph) function1.invoke(obj);
    }
}
