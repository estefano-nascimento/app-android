package br.com.xp.push.summary.domain;

import android.content.Intent;
import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.base.BaseMvpView;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.notificationcenter.domain.model.XPNotificationContent;
import br.com.xp.push.summary.domain.model.PendingItem;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005"}, d2 = {"Lbr/com/xp/push/summary/domain/PushSummaryContract;", "", "IView", "IPresenter", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PushSummaryContract {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/push/summary/domain/PushSummaryContract$IInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        Single<Pair<Integer, List<PendingItem>>> IsEnabledMessageCompanion(String p0);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\r\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\r\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H&¢\u0006\u0004\b\r\u0010\u0015"}, d2 = {"Lbr/com/xp/push/summary/domain/PushSummaryContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;", "Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;", "p0", "", "ColorUtils", "(Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;)V", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "p1", "ColorUtilsCompanion", "(Ljava/util/List;Ljava/util/ArrayList;)V", "", "Landroid/content/Intent;", "p2", "IsEnabledMessageCompanion", "(IILandroid/content/Intent;)V", "", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
        void ColorUtils(XPNotificationContent p0);

        void ColorUtilsCompanion(List<PendingItem> p0);

        void ColorUtilsCompanion(List<PendingItem> p0, ArrayList<Key> p1);

        void IsEnabledMessageCompanion(int p0, int p1, Intent p2);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/push/summary/domain/PushSummaryContract$IRepository;", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Single<Response<List<PendingItem>>> ColorUtils(String p0);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\rJ'\u0010\u000b\u001a\u00020\u00052\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010H&¢\u0006\u0004\b\u000b\u0010\u0011J\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\rJ\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u0012\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0012\u0010\u0007"}, d2 = {"Lbr/com/xp/push/summary/domain/PushSummaryContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "", "FlutterError", "(Ljava/lang/String;)V", "IsEnabledMessage", "ColorUtilsCompanion", "()V", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void ColorUtils(List<PendingItem> p0);

        void ColorUtilsCompanion();

        void FlutterError();

        void FlutterError(String p0);

        void IsEnabledMessage(String p0);

        void IsEnabledMessage(ArrayList<Key> p0);

        void IsEnabledMessage(List<PendingItem> p0);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(List<PendingItem> p0);
    }
}
