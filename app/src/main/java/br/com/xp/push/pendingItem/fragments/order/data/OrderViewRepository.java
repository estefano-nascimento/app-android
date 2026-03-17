package br.com.xp.push.pendingItem.fragments.order.data;

import br.com.xp.push.pendingItem.fragments.order.data.service.OrderViewService;
import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract;
import br.com.xp.push.summary.domain.model.PendingOrderItem;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/data/OrderViewRepository;", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IRepository;", "Lbr/com/xp/push/pendingItem/fragments/order/data/service/OrderViewService;", "p0", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/order/data/service/OrderViewService;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/push/summary/domain/model/PendingOrderItem;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xp/push/pendingItem/fragments/order/data/service/OrderViewService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderViewRepository implements OrderViewContract.IRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final OrderViewService ColorUtilsCompanion;

    @Inject
    public OrderViewRepository(OrderViewService orderViewService) {
        Intrinsics.checkNotNullParameter(orderViewService, "");
        this.ColorUtilsCompanion = orderViewService;
    }

    @Override // br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract.IRepository
    public final Single<Response<PendingOrderItem>> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<PendingOrderItem>> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        int i4 = IsEnabledMessage + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }
}
