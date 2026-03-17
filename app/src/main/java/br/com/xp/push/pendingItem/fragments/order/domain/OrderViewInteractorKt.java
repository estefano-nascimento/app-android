package br.com.xp.push.pendingItem.fragments.order.domain;

import br.com.xp.push.summary.domain.model.PendingOrderItem;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a%\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lretrofit2/Response;", "Lbr/com/xp/push/summary/domain/model/PendingOrderItem;", "Lkotlin/Pair;", "", "IsEnabledMessageCompanion", "(Lretrofit2/Response;)Lkotlin/Pair;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class OrderViewInteractorKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static final /* synthetic */ Pair access$toPendingOrderPair(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Pair<Integer, PendingOrderItem> pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(response);
        int i4 = FlutterError + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
        return pairIsEnabledMessageCompanion;
    }

    private static final Pair<Integer, PendingOrderItem> IsEnabledMessageCompanion(Response<PendingOrderItem> response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PendingOrderItem pendingOrderItem = response.body;
        if (pendingOrderItem != null) {
            Pair<Integer, PendingOrderItem> pair = new Pair<>(Integer.valueOf(response.rawResponse.code()), pendingOrderItem);
            int i4 = ColorUtilsCompanion + 89;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 18 / 0;
            }
            return pair;
        }
        return new Pair<>(Integer.valueOf(response.rawResponse.code()), new PendingOrderItem("", CollectionsKt.emptyList()));
    }
}
