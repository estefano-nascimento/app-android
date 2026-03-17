package rico.com.br.library.bull.socketsdk.data.mapper;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.Graph;
import rico.com.br.library.bull.socketsdk.data.model.GraphPoint;
import rico.com.br.library.bull.socketsdk.data.model.GraphPointResponse;
import rico.com.br.library.bull.socketsdk.data.model.GraphResponse;
import rico.com.br.library.bull.socketsdk.extentions.DateExtentionKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/GraphResponse;", "Lrico/com/br/library/bull/socketsdk/data/model/Graph;", "toGraph", "(Lrico/com/br/library/bull/socketsdk/data/model/GraphResponse;)Lrico/com/br/library/bull/socketsdk/data/model/Graph;", "Lrico/com/br/library/bull/socketsdk/data/model/GraphPointResponse;", "Lrico/com/br/library/bull/socketsdk/data/model/GraphPoint;", "toGraphPoint", "(Lrico/com/br/library/bull/socketsdk/data/model/GraphPointResponse;)Lrico/com/br/library/bull/socketsdk/data/model/GraphPoint;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GraphMapperKt {
    public static final Graph toGraph(GraphResponse graphResponse) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(graphResponse, "");
        Integer code = graphResponse.getCode();
        String piece = graphResponse.getPiece();
        String strIsLastPiece = graphResponse.isLastPiece();
        Integer requestId = graphResponse.getRequestId();
        String codeMsg = graphResponse.getCodeMsg();
        String candleTimeFec = graphResponse.getCandleTimeFec();
        List<GraphPointResponse> candles = graphResponse.getCandles();
        if (candles != null) {
            List<GraphPointResponse> list = candles;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(toGraphPoint((GraphPointResponse) it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new Graph(code, codeMsg, strIsLastPiece, piece, requestId, candleTimeFec, arrayList);
    }

    public static final GraphPoint toGraphPoint(GraphPointResponse graphPointResponse) {
        Intrinsics.checkNotNullParameter(graphPointResponse, "");
        double close = graphPointResponse.getClose();
        double high = graphPointResponse.getHigh();
        double low = graphPointResponse.getLow();
        double open = graphPointResponse.getOpen();
        Double amountVolume = graphPointResponse.getAmountVolume();
        Double financialVolume = graphPointResponse.getFinancialVolume();
        Long tradeDateTimeUnix = graphPointResponse.getTradeDateTimeUnix();
        String dateAndTime = graphPointResponse.getDateAndTime();
        Long tradeDateTimeUnix2 = graphPointResponse.getTradeDateTimeUnix();
        return new GraphPoint(close, dateAndTime, tradeDateTimeUnix2 != null ? DateExtentionKt.ColorUtilsCompanion(tradeDateTimeUnix2.longValue()) : null, tradeDateTimeUnix, high, low, open, amountVolume, financialVolume);
    }
}
