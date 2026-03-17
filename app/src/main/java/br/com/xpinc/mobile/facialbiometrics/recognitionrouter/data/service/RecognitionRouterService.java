package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.service;

import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.request.VerifyRequest;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.UserStatusResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.VerifyResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0002H'¢\u0006\u0004\b\r\u0010\u0006J\u001b\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u000e\u0010\u0006J\u001b\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0002H'¢\u0006\u0004\b\u000f\u0010\u0006J%\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0005\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/service/RecognitionRouterService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/request/VerifyRequest;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/VerifyResponse;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/request/VerifyRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserStatusResponse;", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RecognitionRouterService {
    @GET(ColorUtilsCompanion = "api/v3/initialize/MOBILE/validation")
    Single<Response<InitializeDataResponse>> ColorUtils();

    @POST(ColorUtilsCompanion = "api/v3/not-logged/users/validate")
    Single<Response<VerifyResponse>> ColorUtils(@Body VerifyRequest p0);

    @GET(ColorUtilsCompanion = "api/v3/not-logged/users/status")
    Single<Response<UserStatusResponse>> ColorUtilsCompanion();

    @POST(ColorUtilsCompanion = "api/v3/users/validate")
    Single<Response<VerifyResponse>> FlutterError(@Body VerifyRequest p0);

    @GET(ColorUtilsCompanion = "api/v3/users/status")
    Single<Response<UserStatusResponse>> IsEnabledMessage();

    @GET(ColorUtilsCompanion = "api/v3/not-logged/initialize/MOBILE/validation")
    Single<Response<InitializeDataResponse>> IsEnabledMessageCompanion();
}
