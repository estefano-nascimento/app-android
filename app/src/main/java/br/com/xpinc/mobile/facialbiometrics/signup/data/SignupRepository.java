package br.com.xpinc.mobile.facialbiometrics.signup.data;

import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.SignupRequest;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.response.SignupResponse;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00050\u0004H&¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/data/SignupRepository;", "", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/SignupRequest;", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/response/SignupResponse;", "ColorUtils", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/SignupRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "Lio/reactivex/Completable;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;)Lio/reactivex/Completable;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SignupRepository {
    Single<Response<SignupResponse>> ColorUtils(SignupRequest p0);

    Single<Response<InitializeDataResponse>> ColorUtilsCompanion();

    Completable FlutterError(UserActivity p0);
}
