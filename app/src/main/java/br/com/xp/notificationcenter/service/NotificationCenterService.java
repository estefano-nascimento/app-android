package br.com.xp.notificationcenter.service;

import br.com.xp.notificationcenter.domain.model.BadgeCount;
import br.com.xp.notificationcenter.domain.model.HashInfo;
import br.com.xp.notificationcenter.domain.model.ToggleNotification;
import br.com.xp.notificationcenter.domain.model.XPAnswers;
import io.reactivex.Flowable;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0004H'¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u000fH'¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0012H'¢\u0006\u0004\b\n\u0010\u0014J%\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\bJ%\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\tH'¢\u0006\u0004\b\r\u0010\u000bJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0004H'¢\u0006\u0004\b\u0010\u0010\u000eJ%\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u000fH'¢\u0006\u0004\b\n\u0010\u0011J%\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0012H'¢\u0006\u0004\b\u0015\u0010\u0014"}, d2 = {"Lbr/com/xp/notificationcenter/service/NotificationCenterService;", "", "Lbr/com/xp/notificationcenter/domain/model/HashInfo;", "p0", "Lio/reactivex/Flowable;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "FlutterError", "(Lbr/com/xp/notificationcenter/domain/model/HashInfo;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/ToggleNotification;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/ToggleNotification;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/BadgeCount;", "ColorUtilsCompanion", "()Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "ColorUtils", "(Lbr/com/xp/notificationcenter/domain/model/XPAnswers;)Lio/reactivex/Flowable;", "", "", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NotificationCenterService {
    @GET(ColorUtilsCompanion = "/notification-center/v1/customers/pending/count")
    Flowable<Response<BadgeCount>> ColorUtils();

    @POST(ColorUtilsCompanion = "mobile-notification/v1/answers")
    Flowable<Response<ResponseBody>> ColorUtils(@Body XPAnswers p0);

    @GET(ColorUtilsCompanion = "/mobile-notification/v1/customers/pending/count")
    Flowable<Response<BadgeCount>> ColorUtilsCompanion();

    @POST(ColorUtilsCompanion = "/notification-center/v1/customers/categories/block")
    Flowable<Response<ResponseBody>> ColorUtilsCompanion(@Body ToggleNotification p0);

    @POST(ColorUtilsCompanion = "/mobile-notification/v1/customers/hash")
    Flowable<Response<ResponseBody>> FlutterError(@Body HashInfo p0);

    @POST(ColorUtilsCompanion = "/notification-center/v1/customers/hash")
    Flowable<Response<ResponseBody>> IsEnabledMessage(@Body HashInfo p0);

    @POST(ColorUtilsCompanion = "/mobile-notification/v1/customers/categories/block")
    Flowable<Response<ResponseBody>> IsEnabledMessage(@Body ToggleNotification p0);

    @POST(ColorUtilsCompanion = "notification-center/v1/answers")
    Flowable<Response<ResponseBody>> IsEnabledMessage(@Body XPAnswers p0);

    @GET(ColorUtilsCompanion = "mobile-notification/v1/hash")
    Flowable<Response<Boolean>> IsEnabledMessage(@Query(ColorUtils = "hash") String p0);

    @GET(ColorUtilsCompanion = "notification-center/v1/hash")
    Flowable<Response<Boolean>> IsEnabledMessageCompanion(@Query(ColorUtils = "hash") String p0);
}
