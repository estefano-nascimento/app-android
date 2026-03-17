package br.com.xp.carteira.splash.data.service;

import br.com.xp.base.UserIp;
import br.com.xp.carteira.domain.WaitingRoomRequest;
import br.com.xp.carteira.domain.WaitingRoomResponse;
import io.reactivex.Flowable;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0002H'¢\u0006\u0004\b\b\u0010\u0006J%\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00030\u00022\b\b\u0001\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/carteira/splash/data/service/SplashService;", "", "Lio/reactivex/Flowable;", "Lretrofit2/Response;", "Lbr/com/xp/base/UserIp;", "getUserIp", "()Lio/reactivex/Flowable;", "Lokhttp3/ResponseBody;", "isUserAuthorized", "Lbr/com/xp/carteira/domain/WaitingRoomRequest;", "waitingRoomRequest", "Lbr/com/xp/carteira/domain/WaitingRoomResponse;", "isWaitingRoomEnabled", "(Lbr/com/xp/carteira/domain/WaitingRoomRequest;)Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SplashService {
    @GET(ColorUtilsCompanion = "http://www.ip-api.com/json")
    Flowable<Response<UserIp>> getUserIp();

    @GET(ColorUtilsCompanion = "client/security/accesstokens")
    Flowable<Response<ResponseBody>> isUserAuthorized();

    @POST(ColorUtilsCompanion = "/waiting-room/v1/status")
    Flowable<Response<WaitingRoomResponse>> isWaitingRoomEnabled(@Body WaitingRoomRequest waitingRoomRequest);
}
