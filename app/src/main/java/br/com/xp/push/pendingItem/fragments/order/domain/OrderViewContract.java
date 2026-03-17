package br.com.xp.push.pendingItem.fragments.order.domain;

import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.base.BaseMvpView;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.domain.model.PendingOrderItem;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.Pair;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract;", "", "IView", "IPresenter", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface OrderViewContract {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xp/push/summary/domain/model/PendingOrderItem;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        Single<Pair<Integer, PendingOrderItem>> IsEnabledMessage(String p0);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "", "IsEnabledMessage", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
        void ColorUtilsCompanion(String p0);

        void IsEnabledMessage(PendingItem p0);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IRepository;", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/push/summary/domain/model/PendingOrderItem;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Single<Response<PendingOrderItem>> ColorUtilsCompanion(String p0);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\n"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "", "p0", "p1", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/push/summary/domain/model/PendingOrderItem;", "(Lbr/com/xp/push/summary/domain/model/PendingOrderItem;)V", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void FlutterError();

        void FlutterError(PendingOrderItem p0);

        void FlutterError(String p0, String p1);
    }
}
