package br.com.xp.push.shoppingCart.domain.interactor;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.push.shoppingCart.data.model.DynamicPushStep;
import br.com.xp.push.shoppingCart.data.model.PushDocumentType;
import br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/push/shoppingCart/domain/interactor/ShoppingCartInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xp/push/shoppingCart/data/model/XPPushShoppingCart;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/push/shoppingCart/data/model/DynamicPushStep;", "Lbr/com/xp/push/shoppingCart/data/model/PushDocumentType;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/shoppingCart/data/model/DynamicPushStep;)Lbr/com/xp/push/shoppingCart/data/model/PushDocumentType;", "", "Lbr/com/xp/components/keyboard/model/Key;", "p1", "", "p2", "FlutterError", "(Ljava/util/List;Ljava/lang/String;Z)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ShoppingCartInteractor {
    Single<Boolean> FlutterError(List<Key> p0, String p1, boolean p2);

    Single<XPPushShoppingCart> IsEnabledMessage(String p0);

    PushDocumentType IsEnabledMessageCompanion(DynamicPushStep p0);
}
