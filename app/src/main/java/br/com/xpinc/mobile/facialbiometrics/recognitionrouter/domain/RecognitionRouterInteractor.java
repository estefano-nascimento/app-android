package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain;

import br.com.xpinc.mobile.facialbiometrics.network.RequestResult;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.UserStatusResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.VerifyResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.InitializeDetailsVO;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0002H&¢\u0006\u0004\b\b\u0010\u0006JC\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0005\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0013H&¢\u0006\u0004\b\u0005\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserStatusResponse;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "ColorUtilsCompanion", "", "p0", "p1", "p2", "", "p3", "p4", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/VerifyResponse;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RecognitionRouterInteractor {
    Single<RequestResult<InitializeDetailsVO>> ColorUtilsCompanion();

    Single<RequestResult<VerifyResponse>> FlutterError(String p0, String p1, String p2, long p3, String p4);

    Completable IsEnabledMessageCompanion(UserActivity p0);

    Single<RequestResult<UserStatusResponse>> IsEnabledMessageCompanion();
}
