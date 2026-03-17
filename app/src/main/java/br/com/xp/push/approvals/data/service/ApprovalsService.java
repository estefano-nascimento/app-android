package br.com.xp.push.approvals.data.service;

import br.com.xp.push.summary.domain.model.PendingItem;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H'¢\u0006\u0004\b\b\u0010\u0007"}, d2 = {"Lbr/com/xp/push/approvals/data/service/ApprovalsService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "ColorUtils", "()Lio/reactivex/Single;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ApprovalsService {
    @GET(ColorUtilsCompanion = "mobile-notification/v1/customers")
    Single<Response<List<PendingItem>>> ColorUtils();

    @GET(ColorUtilsCompanion = "notification-center/v1/customers")
    Single<Response<List<PendingItem>>> IsEnabledMessageCompanion();
}
