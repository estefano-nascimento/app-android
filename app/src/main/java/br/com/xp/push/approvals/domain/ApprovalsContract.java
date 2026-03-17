package br.com.xp.push.approvals.domain;

import br.com.xp.base.BaseMvpView;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.push.summary.domain.model.PendingItem;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006"}, d2 = {"Lbr/com/xp/push/approvals/domain/ApprovalsContract;", "", "IView", "IInteractor", "IRepository", "IAnalyticsApproval", "OnTrackingListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ApprovalsContract {

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/push/approvals/domain/ApprovalsContract$IAnalyticsApproval;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IAnalyticsApproval {
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/push/approvals/domain/ApprovalsContract$IInteractor;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/push/approvals/domain/ApprovalsContract$IRepository;", "", "Lbr/com/xp/notificationcenter/domain/model/CentralVersion;", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Single<Response<List<PendingItem>>> IsEnabledMessage(CentralVersion p0);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/push/approvals/domain/ApprovalsContract$IView;", "Lbr/com/xp/base/BaseMvpView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/push/approvals/domain/ApprovalsContract$OnTrackingListener;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "", "FlutterError", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnTrackingListener {
        void FlutterError(PendingItem p0);
    }
}
