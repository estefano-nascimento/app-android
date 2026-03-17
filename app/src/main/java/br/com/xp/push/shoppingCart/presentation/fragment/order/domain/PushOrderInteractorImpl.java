package br.com.xp.push.shoppingCart.presentation.fragment.order.domain;

import br.com.xp.dynamic.data.model.OrderVO;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import br.com.xp.push.shoppingCart.domain.mapper.ShoppingCartMapperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\b\u0010\u000b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/domain/PushOrderInteractorImpl;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/domain/PushOrderInteractor;", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "p0", "", "Lbr/com/xp/dynamic/data/model/OrderVO;", "FlutterError", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;)Ljava/util/List;", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushOrderInteractorImpl implements PushOrderInteractor {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public PushOrderInteractorImpl() {
    }

    @Override // br.com.xp.push.shoppingCart.presentation.fragment.order.domain.PushOrderInteractor
    public final List<OrderVO> FlutterError(XPDynamicPushOrder p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return CollectionsKt.listOf(ShoppingCartMapperKt.ColorUtils(p0));
        }
        Intrinsics.checkNotNullParameter(p0, "");
        CollectionsKt.listOf(ShoppingCartMapperKt.ColorUtils(p0));
        throw null;
    }

    @Override // br.com.xp.push.shoppingCart.presentation.fragment.order.domain.PushOrderInteractor
    public final List<OrderVO> FlutterError(XPDynamicPushRolloutOrder p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<XPDynamicPushOrder> operations = p0.getOperations();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(operations, 10));
        Iterator<T> it = operations.iterator();
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            arrayList.add(ShoppingCartMapperKt.ColorUtils((XPDynamicPushOrder) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        int i4 = ColorUtils + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return arrayList2;
    }
}
