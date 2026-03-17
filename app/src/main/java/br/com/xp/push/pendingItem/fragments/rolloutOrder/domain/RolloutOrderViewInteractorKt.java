package br.com.xp.push.pendingItem.fragments.rolloutOrder.domain;

import br.com.xp.push.summary.domain.model.PendingRolloutOrderItem;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a%\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lretrofit2/Response;", "Lbr/com/xp/push/summary/domain/model/PendingRolloutOrderItem;", "Lkotlin/Pair;", "", "IsEnabledMessageCompanion", "(Lretrofit2/Response;)Lkotlin/Pair;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RolloutOrderViewInteractorKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static final /* synthetic */ Pair access$toPendingOrderPair(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(response);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Pair<Integer, PendingRolloutOrderItem> pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(response);
        int i3 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 27 / 0;
        }
        return pairIsEnabledMessageCompanion;
    }

    private static final Pair<Integer, PendingRolloutOrderItem> IsEnabledMessageCompanion(Response<PendingRolloutOrderItem> response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            PendingRolloutOrderItem pendingRolloutOrderItem = response.body;
            if (pendingRolloutOrderItem != null) {
                return new Pair<>(Integer.valueOf(response.rawResponse.code()), pendingRolloutOrderItem);
            }
            Pair<Integer, PendingRolloutOrderItem> pair = new Pair<>(Integer.valueOf(response.rawResponse.code()), new PendingRolloutOrderItem("", CollectionsKt.emptyList(), ""));
            int i3 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return pair;
            }
            obj.hashCode();
            throw null;
        }
        PendingRolloutOrderItem pendingRolloutOrderItem2 = response.body;
        throw null;
    }
}
