package br.com.xpinc.riskgenius.authorizefallback.data.service;

import io.reactivex.Single;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J<\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u001f\b\u0001\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u00040\u0002j\u0002`\u0005H'¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/authorizefallback/data/service/AuthorizeFallbackApi;", "", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Lbr/com/xpinc/riskgenius/authorize/domain/model/exceptions/AuthorizeRequestBody;", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "ColorUtils", "(Ljava/util/Map;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AuthorizeFallbackApi {
    @POST(ColorUtilsCompanion = "mobile-xp-geniusbff/v1/unauthorized-order/single-order")
    Single<Response<ResponseBody>> ColorUtils(@Body Map<String, Object> p0);
}
