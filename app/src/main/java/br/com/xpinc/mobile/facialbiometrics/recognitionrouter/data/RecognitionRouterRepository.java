package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data;

import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.request.VerifyRequest;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.UserStatusResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.VerifyResponse;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0002H&¢\u0006\u0004\b\r\u0010\u0006J\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H&¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\r\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u000fH&¢\u0006\u0004\b\r\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/RecognitionRouterRepository;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/request/VerifyRequest;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/VerifyResponse;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/request/VerifyRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserStatusResponse;", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RecognitionRouterRepository {
    Single<UserStatusResponse> ColorUtils();

    Completable ColorUtilsCompanion(UserActivity p0);

    Single<Response<UserStatusResponse>> ColorUtilsCompanion();

    Single<Response<VerifyResponse>> FlutterError(VerifyRequest p0);

    Single<Response<InitializeDataResponse>> IsEnabledMessage();
}
