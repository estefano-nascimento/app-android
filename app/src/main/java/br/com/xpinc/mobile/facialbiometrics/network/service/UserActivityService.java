package br.com.xpinc.mobile.facialbiometrics.network.service;

import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/network/service/UserActivityService;", "", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Ljava/lang/Void;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;)Lio/reactivex/Single;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UserActivityService {
    @POST(ColorUtilsCompanion = "api/v3/users/activity")
    Single<Response<Void>> ColorUtilsCompanion(@Body UserActivity p0);

    @POST(ColorUtilsCompanion = "api/v3/not-logged/users/activity")
    Single<Response<Void>> IsEnabledMessage(@Body UserActivity p0);
}
