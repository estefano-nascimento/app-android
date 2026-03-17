package br.com.xp.notificationcenter.repository;

import br.com.xp.notificationcenter.domain.model.BadgeCount;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.notificationcenter.domain.model.ToggleNotification;
import br.com.xp.notificationcenter.domain.model.XPAnswers;
import io.reactivex.Flowable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0012J#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\t0\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\u0006\u0010\u0005\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0017"}, d2 = {"Lbr/com/xp/notificationcenter/repository/NotificationCenterRepositoryMock;", "Lbr/com/xp/notificationcenter/repository/INotificationCenterRepository;", "<init>", "()V", "", "p0", "Lbr/com/xp/notificationcenter/domain/model/CentralVersion;", "p1", "Lio/reactivex/Flowable;", "Lretrofit2/Response;", "", "ColorUtilsCompanion", "(Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/ToggleNotification;", "Lokhttp3/ResponseBody;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/ToggleNotification;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "p2", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/BadgeCount;", "FlutterError", "(Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "(Lbr/com/xp/notificationcenter/domain/model/XPAnswers;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationCenterRepositoryMock implements INotificationCenterRepository {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Override // br.com.xp.notificationcenter.repository.INotificationCenterRepository
    public final Flowable<Response<Boolean>> ColorUtilsCompanion(String p0, CentralVersion p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Flowable<Response<Boolean>> flowableJust = Flowable.just(Response.ColorUtilsCompanion(Boolean.FALSE));
            Intrinsics.checkNotNullExpressionValue(flowableJust, "");
            return flowableJust;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullExpressionValue(Flowable.just(Response.ColorUtilsCompanion(Boolean.FALSE)), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.notificationcenter.repository.INotificationCenterRepository
    public final Flowable<Response<ResponseBody>> IsEnabledMessage(ToggleNotification p0, CentralVersion p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<Response<ResponseBody>> flowableJust = Flowable.just(Response.ColorUtilsCompanion(ResponseBody.create(MediaType.parse(""), "")));
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i4 = ColorUtilsCompanion + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return flowableJust;
    }

    @Override // br.com.xp.notificationcenter.repository.INotificationCenterRepository
    public final Flowable<Response<ResponseBody>> ColorUtilsCompanion(String p0, String p1, CentralVersion p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Flowable<Response<ResponseBody>> flowableJust = Flowable.just(Response.ColorUtilsCompanion(ResponseBody.create(MediaType.parse(""), "")));
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i4 = FlutterError + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return flowableJust;
    }

    @Override // br.com.xp.notificationcenter.repository.INotificationCenterRepository
    public final Flowable<Response<BadgeCount>> FlutterError(CentralVersion p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable<Response<BadgeCount>> flowableJust = Flowable.just(Response.ColorUtilsCompanion(new BadgeCount(2)));
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return flowableJust;
    }

    @Override // br.com.xp.notificationcenter.repository.INotificationCenterRepository
    public final Flowable<Response<ResponseBody>> FlutterError(XPAnswers p0, CentralVersion p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<Response<ResponseBody>> flowableJust = Flowable.just(Response.ColorUtilsCompanion(ResponseBody.create(MediaType.parse(""), "")));
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i4 = ColorUtilsCompanion + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return flowableJust;
    }
}
