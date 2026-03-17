package br.com.xpinc.stock.management.position.ordertable.domain;

import br.com.xpinc.stock.management.position.ordertable.domain.model.OrderTableItems;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H&¢\u0006\u0004\b\u0005\u0010\nJ\u001f\u0010\u000b\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractor;", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/management/position/ordertable/domain/model/OrderTableItems;", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "p0", "", "(Ljava/util/List;)Lio/reactivex/Single;", "FlutterError", "(Ljava/util/List;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockPositionOrderTableInteractor {
    boolean FlutterError(List<OrderTableItems> p0);

    Single<List<OrderTableItems>> IsEnabledMessage();

    Single<Boolean> IsEnabledMessage(List<OrderTableItems> p0);
}
