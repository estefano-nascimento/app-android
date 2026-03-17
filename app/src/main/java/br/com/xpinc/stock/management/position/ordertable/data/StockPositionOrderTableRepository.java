package br.com.xpinc.stock.management.position.ordertable.data;

import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001`\tH&¢\u0006\u0004\b\u0005\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H&¢\u0006\u0004\b\r\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/data/StockPositionOrderTableRepository;", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Ljava/util/HashMap;", "", "Lkotlin/collections/IsEnabledMessage;", "p0", "", "(Ljava/util/HashMap;)Lio/reactivex/Single;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockPositionOrderTableRepository {
    Single<Boolean> ColorUtils();

    Single<List<StockPositionTypeColumnEnum>> ColorUtilsCompanion();

    Single<Boolean> ColorUtilsCompanion(HashMap<String, Object> p0);
}
