package br.com.xpinc.stock.management.position.positiontab.data;

import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection;
import io.reactivex.Flowable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSERepository;", "", "", "p0", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "Lio/reactivex/Single;", "ColorUtilsCompanion", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockPositionSSERepository {
    Single<String> ColorUtilsCompanion();

    Flowable<StockPositionSSEStateConnection> IsEnabledMessage(String p0);
}
