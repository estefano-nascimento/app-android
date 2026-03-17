package br.com.xp.push.pendingItem.fragments.rolloutOrder.data;

import br.com.xp.push.pendingItem.fragments.rolloutOrder.data.service.RolloutOrderViewService;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import br.com.xp.push.summary.domain.model.PendingRolloutOrderItem;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/data/RolloutOrderViewRepository;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IRepository;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/data/service/RolloutOrderViewService;", "p0", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/data/service/RolloutOrderViewService;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/push/summary/domain/model/PendingRolloutOrderItem;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/data/service/RolloutOrderViewService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RolloutOrderViewRepository implements RolloutOrderViewContract.IRepository {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RolloutOrderViewService IsEnabledMessage;

    @Inject
    public RolloutOrderViewRepository(RolloutOrderViewService rolloutOrderViewService) {
        Intrinsics.checkNotNullParameter(rolloutOrderViewService, "");
        this.IsEnabledMessage = rolloutOrderViewService;
    }

    @Override // br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract.IRepository
    public final Single<Response<PendingRolloutOrderItem>> ColorUtilsCompanion(String p0) {
        Single<Response<PendingRolloutOrderItem>> singleIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p0);
            int i3 = 15 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p0);
        }
        int i4 = ColorUtilsCompanion + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }
}
