package br.com.xpinc.stock.management.position.positiontab.data;

import br.com.xpinc.stock.management.position.positiontab.data.model.StockPositionSSE;
import io.reactivex.Flowable;
import kotlin.Metadata;
import retrofit2.http.GET;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSEService;", "", "", "p0", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/management/position/positiontab/data/model/StockPositionSSE;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockPositionSSEService {
    @Streaming
    @GET
    Flowable<StockPositionSSE<Object>> IsEnabledMessageCompanion(@Url String p0);
}
