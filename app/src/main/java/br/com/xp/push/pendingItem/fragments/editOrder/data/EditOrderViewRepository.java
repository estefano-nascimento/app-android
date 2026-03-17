package br.com.xp.push.pendingItem.fragments.editOrder.data;

import br.com.xp.push.pendingItem.fragments.editOrder.data.service.EditOrderViewService;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract;
import br.com.xp.push.summary.domain.model.PendingEditOrderItem;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/data/EditOrderViewRepository;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IRepository;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/data/service/EditOrderViewService;", "p0", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/editOrder/data/service/EditOrderViewService;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xp/push/pendingItem/fragments/editOrder/data/service/EditOrderViewService;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditOrderViewRepository implements EditOrderViewContract.IRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final EditOrderViewService IsEnabledMessageCompanion;

    @Inject
    public EditOrderViewRepository(EditOrderViewService editOrderViewService) {
        Intrinsics.checkNotNullParameter(editOrderViewService, "");
        this.IsEnabledMessageCompanion = editOrderViewService;
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IRepository
    public final Single<Response<PendingEditOrderItem>> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.IsEnabledMessageCompanion.ColorUtils(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 2 / 0;
        return this.IsEnabledMessageCompanion.ColorUtils(p0);
    }
}
