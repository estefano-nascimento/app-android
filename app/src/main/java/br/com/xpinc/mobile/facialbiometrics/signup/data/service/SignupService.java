package br.com.xpinc.mobile.facialbiometrics.signup.data.service;

import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.SignupRequest;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.response.SignupResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\u0004H'¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\u0004H'¢\u0006\u0004\b\r\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/data/service/SignupService;", "", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/SignupRequest;", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/response/SignupResponse;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/SignupRequest;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SignupService {
    @POST(ColorUtilsCompanion = "api/v3/not-logged/users")
    Single<Response<SignupResponse>> ColorUtils(@Body SignupRequest p0);

    @GET(ColorUtilsCompanion = "api/v3/initialize/MOBILE/register")
    Single<Response<InitializeDataResponse>> ColorUtilsCompanion();

    @POST(ColorUtilsCompanion = "api/v3/users")
    Single<Response<SignupResponse>> IsEnabledMessage(@Body SignupRequest p0);

    @GET(ColorUtilsCompanion = "api/v3/not-logged/initialize/MOBILE/register")
    Single<Response<InitializeDataResponse>> IsEnabledMessageCompanion();
}
