package br.com.xp.push.shoppingCart.presentation.fragment.order.domain;

import br.com.xp.dynamic.data.model.OrderVO;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\u0006\u0010\t"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/domain/PushOrderInteractor;", "", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "p0", "", "Lbr/com/xp/dynamic/data/model/OrderVO;", "FlutterError", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;)Ljava/util/List;", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PushOrderInteractor {
    List<OrderVO> FlutterError(XPDynamicPushOrder p0);

    List<OrderVO> FlutterError(XPDynamicPushRolloutOrder p0);
}
