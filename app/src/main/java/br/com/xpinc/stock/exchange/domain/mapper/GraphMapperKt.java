package br.com.xpinc.stock.exchange.domain.mapper;

import br.com.xpinc.stock.exchange.domain.extension.DateExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.Graph;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import rico.com.br.library.bull.socketsdk.data.model.GraphPoint;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/Graph;", "Lbr/com/xpinc/stock/exchange/domain/model/Graph;", "IsEnabledMessage", "(Lrico/com/br/library/bull/socketsdk/data/model/Graph;)Lbr/com/xpinc/stock/exchange/domain/model/Graph;", "Lrico/com/br/library/bull/socketsdk/data/model/GraphPoint;", "Lbr/com/xpinc/stock/exchange/domain/model/GraphPoint;", "IsEnabledMessageCompanion", "(Lrico/com/br/library/bull/socketsdk/data/model/GraphPoint;)Lbr/com/xpinc/stock/exchange/domain/model/GraphPoint;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GraphMapperKt {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final Graph IsEnabledMessage(rico.com.br.library.bull.socketsdk.data.model.Graph graph) {
        Date dateIsEnabledMessage;
        List listEmptyList;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(graph, "");
        Integer code = graph.getCode();
        String piece = graph.getPiece();
        String strIsLastPiece = graph.isLastPiece();
        Integer requestId = graph.getRequestId();
        String codeMsg = graph.getCodeMsg();
        String candleTimeFec = graph.getCandleTimeFec();
        String candleTimeFec2 = graph.getCandleTimeFec();
        Object obj = null;
        if (candleTimeFec2 != null) {
            String strSubstring = new Regex("\\D+").replace(candleTimeFec2, "").substring(0, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            dateIsEnabledMessage = DateExtensionsKt.IsEnabledMessage(new Date(Long.parseLong(strSubstring) * 1000));
        } else {
            dateIsEnabledMessage = null;
        }
        List<GraphPoint> candles = graph.getCandles();
        if (candles != null) {
            List<GraphPoint> list = candles;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(IsEnabledMessageCompanion((GraphPoint) it.next()));
            }
            listEmptyList = arrayList;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Graph graph2 = new Graph(code, codeMsg, strIsLastPiece, piece, requestId, candleTimeFec, dateIsEnabledMessage, null, listEmptyList, 0, 640, null);
        int i4 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return graph2;
        }
        obj.hashCode();
        throw null;
    }

    private static br.com.xpinc.stock.exchange.domain.model.GraphPoint IsEnabledMessageCompanion(GraphPoint graphPoint) {
        Date dateIsEnabledMessage;
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(graphPoint, "");
        double close = graphPoint.getClose();
        double high = graphPoint.getHigh();
        double low = graphPoint.getLow();
        double open = graphPoint.getOpen();
        Double amountVolume = graphPoint.getAmountVolume();
        Double financialVolume = graphPoint.getFinancialVolume();
        Long tradeDateTimeUnix = graphPoint.getTradeDateTimeUnix();
        String dateAndTime = graphPoint.getDateAndTime();
        String tradeDateTimeUnixString = graphPoint.getTradeDateTimeUnixString();
        Long tradeDateTimeUnix2 = graphPoint.getTradeDateTimeUnix();
        if (tradeDateTimeUnix2 != null) {
            dateIsEnabledMessage = DateExtensionsKt.IsEnabledMessage(new Date(tradeDateTimeUnix2.longValue() * 1000));
        } else {
            int i2 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 / 2;
            }
            dateIsEnabledMessage = null;
        }
        Long tradeDateTimeUnix3 = graphPoint.getTradeDateTimeUnix();
        if (tradeDateTimeUnix3 != null) {
            String strColorUtils = DateExtensionsKt.ColorUtils(new Date(tradeDateTimeUnix3.longValue() * 1000));
            int i4 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str = strColorUtils;
        } else {
            str = null;
        }
        br.com.xpinc.stock.exchange.domain.model.GraphPoint graphPoint2 = new br.com.xpinc.stock.exchange.domain.model.GraphPoint(close, dateAndTime, tradeDateTimeUnixString, tradeDateTimeUnix, high, low, "", "", "", "", open, amountVolume, dateIsEnabledMessage, financialVolume, str);
        int i6 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 71 / 0;
        }
        return graphPoint2;
    }
}
