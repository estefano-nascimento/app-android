package br.com.xp.notificationcenter.domain;

import br.com.xp.notificationcenter.domain.model.BadgeCount;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.notificationcenter.domain.model.XPAnswers;
import io.reactivex.Flowable;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ/\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\u00100\u00062\u0006\u0010\u0003\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\u000fJ%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\u0013"}, d2 = {"Lbr/com/xp/notificationcenter/domain/INotificationCenterInteractor;", "", "", "p0", "Lbr/com/xp/notificationcenter/domain/model/CentralVersion;", "p1", "Lio/reactivex/Flowable;", "", "ColorUtilsCompanion", "(Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "p2", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lkotlin/Pair;", "Lbr/com/xp/notificationcenter/domain/model/BadgeCount;", "Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "(Lbr/com/xp/notificationcenter/domain/model/XPAnswers;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface INotificationCenterInteractor {
    Flowable<Pair<Integer, BadgeCount>> ColorUtils(CentralVersion p0);

    Flowable<Integer> ColorUtils(XPAnswers p0, CentralVersion p1);

    Flowable<Integer> ColorUtils(String p0, String p1, CentralVersion p2);

    Flowable<Boolean> ColorUtilsCompanion(String p0, CentralVersion p1);

    Flowable<Integer> IsEnabledMessage(CentralVersion centralVersion);
}
