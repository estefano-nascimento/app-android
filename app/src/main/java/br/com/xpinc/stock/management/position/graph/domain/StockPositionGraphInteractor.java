package br.com.xpinc.stock.management.position.graph.domain;

import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph;
import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionMaxMinGraph;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractor;", "", "Lio/reactivex/Observable;", "Lkotlin/Pair;", "", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionGraph;", "Lbr/com/xpinc/stock/management/position/graph/domain/model/StockPositionMaxMinGraph;", "IsEnabledMessage", "()Lio/reactivex/Observable;", "p0", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockPositionGraphInteractor {
    Observable<Pair<List<StockPositionGraph>, StockPositionMaxMinGraph>> IsEnabledMessage();

    boolean IsEnabledMessageCompanion(List<StockPositionGraph> p0);
}
