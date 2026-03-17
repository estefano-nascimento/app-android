package br.com.xp.push.pendingItem.fragments.editOrder.domain;

import br.com.xp.push.summary.domain.model.EditPendingOrder;
import br.com.xp.push.summary.domain.model.PendingEditOrderItem;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a%\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lretrofit2/Response;", "Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "Lkotlin/Pair;", "", "FlutterError", "(Lretrofit2/Response;)Lkotlin/Pair;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EditOrderViewInteractorKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public static final /* synthetic */ Pair access$toPendingOrderPair(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(response);
        }
        FlutterError(response);
        throw null;
    }

    private static final Pair<Integer, PendingEditOrderItem> FlutterError(Response<PendingEditOrderItem> response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PendingEditOrderItem pendingEditOrderItem = response.body;
        if (pendingEditOrderItem != null) {
            Pair<Integer, PendingEditOrderItem> pair = new Pair<>(Integer.valueOf(response.rawResponse.code()), pendingEditOrderItem);
            int i4 = FlutterError + 31;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 49 / 0;
            }
            return pair;
        }
        int iCode = response.rawResponse.code();
        return new Pair<>(Integer.valueOf(iCode), new PendingEditOrderItem("", CollectionsKt.emptyList(), new EditPendingOrder("", 0, "", "", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, 128, null)));
    }
}
