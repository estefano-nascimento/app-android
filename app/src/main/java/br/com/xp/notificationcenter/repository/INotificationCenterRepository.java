package br.com.xp.notificationcenter.repository;

import br.com.xp.notificationcenter.domain.model.BadgeCount;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.notificationcenter.domain.model.ToggleNotification;
import br.com.xp.notificationcenter.domain.model.XPAnswers;
import io.reactivex.Flowable;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J5\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0013J+\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\u0015"}, d2 = {"Lbr/com/xp/notificationcenter/repository/INotificationCenterRepository;", "", "", "p0", "p1", "Lbr/com/xp/notificationcenter/domain/model/CentralVersion;", "p2", "Lio/reactivex/Flowable;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/ToggleNotification;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/ToggleNotification;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/BadgeCount;", "FlutterError", "(Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "(Lbr/com/xp/notificationcenter/domain/model/XPAnswers;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "", "(Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface INotificationCenterRepository {
    Flowable<Response<Boolean>> ColorUtilsCompanion(String p0, CentralVersion p1);

    Flowable<Response<ResponseBody>> ColorUtilsCompanion(String p0, String p1, CentralVersion p2);

    Flowable<Response<BadgeCount>> FlutterError(CentralVersion p0);

    Flowable<Response<ResponseBody>> FlutterError(XPAnswers p0, CentralVersion p1);

    Flowable<Response<ResponseBody>> IsEnabledMessage(ToggleNotification p0, CentralVersion p1);
}
