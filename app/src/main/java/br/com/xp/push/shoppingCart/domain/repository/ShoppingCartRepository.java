package br.com.xp.push.shoppingCart.domain.repository;

import br.com.xp.notificationcenter.domain.model.XPAnswers;
import br.com.xp.push.shoppingCart.data.model.XPPushShoppingCart;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.Pair;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\n0\u00042\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010\f"}, d2 = {"Lbr/com/xp/push/shoppingCart/domain/repository/ShoppingCartRepository;", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/push/shoppingCart/data/model/XPPushShoppingCart;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "Lkotlin/Pair;", "", "(Lbr/com/xp/notificationcenter/domain/model/XPAnswers;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ShoppingCartRepository {
    Single<Pair<Integer, String>> FlutterError(XPAnswers p0);

    Single<Response<XPPushShoppingCart>> FlutterError(String p0);
}
