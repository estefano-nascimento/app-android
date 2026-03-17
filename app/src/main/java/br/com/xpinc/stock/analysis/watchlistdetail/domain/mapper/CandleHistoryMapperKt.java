package br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper;

import br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistory;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistoryResponse;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0001*\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryResponse;", "", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/Candle;", "FlutterError", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryResponse;)Ljava/util/List;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryResponse;)[F", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p0", "Ljava/util/Locale;", "p1", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/ChartDescription;", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryResponse;Lbr/com/xpinc/stock/exchange/domain/model/Quote;Ljava/util/Locale;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CandleHistoryMapperKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public static final float[] IsEnabledMessageCompanion(CandleHistoryResponse candleHistoryResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(candleHistoryResponse, "");
        List<CandleHistory> candles = candleHistoryResponse.getCandles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(candles, 10));
        Iterator<T> it = candles.iterator();
        while (!(!it.hasNext())) {
            int i2 = FlutterError + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(Float.valueOf((float) ((CandleHistory) it.next()).getHigh()));
            int i4 = IsEnabledMessageCompanion + 117;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        return CollectionsKt.toFloatArray(arrayList);
    }

    public static final float[] ColorUtils(CandleHistoryResponse candleHistoryResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(candleHistoryResponse, "");
        List<CandleHistory> candles = candleHistoryResponse.getCandles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(candles, 10));
        Iterator<T> it = candles.iterator();
        while (it.hasNext()) {
            int i2 = FlutterError + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(Float.valueOf((float) ((CandleHistory) it.next()).getLow()));
            int i4 = FlutterError + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        float[] floatArray = CollectionsKt.toFloatArray(arrayList);
        int i6 = IsEnabledMessageCompanion + 109;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return floatArray;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final float[] IsEnabledMessage(CandleHistoryResponse candleHistoryResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(candleHistoryResponse, "");
        List<CandleHistory> candles = candleHistoryResponse.getCandles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(candles, 10));
        Iterator<T> it = candles.iterator();
        while (it.hasNext()) {
            int i2 = FlutterError + 9;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                arrayList.add(Float.valueOf((float) ((CandleHistory) it.next()).getClose()));
                int i3 = 5 / 0;
            } else {
                arrayList.add(Float.valueOf((float) ((CandleHistory) it.next()).getClose()));
            }
        }
        float[] floatArray = CollectionsKt.toFloatArray(arrayList);
        int i4 = FlutterError + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
        return floatArray;
    }

    public static final float[] ColorUtilsCompanion(CandleHistoryResponse candleHistoryResponse) {
        float fDoubleValue;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(candleHistoryResponse, "");
        List<CandleHistory> candles = candleHistoryResponse.getCandles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(candles, 10));
        Iterator<T> it = candles.iterator();
        while (it.hasNext()) {
            Double tradeVolume = ((CandleHistory) it.next()).getTradeVolume();
            if (tradeVolume != null) {
                fDoubleValue = (float) tradeVolume.doubleValue();
                int i2 = IsEnabledMessageCompanion + 45;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
            } else {
                fDoubleValue = 0.0f;
            }
            arrayList.add(Float.valueOf(fDoubleValue));
        }
        float[] floatArray = CollectionsKt.toFloatArray(arrayList);
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return floatArray;
        }
        throw null;
    }

    public static final List<Candle> FlutterError(CandleHistoryResponse candleHistoryResponse) {
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(candleHistoryResponse, "");
        List<CandleHistory> candles = candleHistoryResponse.getCandles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(candles, 10));
        for (CandleHistory candleHistory : candles) {
            int i2 = FlutterError + 69;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            float low = (float) candleHistory.getLow();
            float high = (float) candleHistory.getHigh();
            float close = (float) candleHistory.getClose();
            float open = (float) candleHistory.getOpen();
            if (candleHistory.getClose() >= candleHistory.getOpen()) {
                int i4 = FlutterError;
                int i5 = i4 + 13;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = i4 + 53;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                z = true;
            } else {
                z = false;
            }
            arrayList.add(new Candle(low, high, close, open, z));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049 A[PHI: r3
      0x0049: PHI (r3v8 br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistory) = 
      (r3v7 br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistory)
      (r3v18 br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistory)
     binds: [B:11:0x0047, B:8:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0052 A[PHI: r3
      0x0052: PHI (r3v16 br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistory) = 
      (r3v7 br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistory)
      (r3v18 br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistory)
     binds: [B:11:0x0047, B:8:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List<br.com.xpinc.stock.analysis.watchlistdetail.data.model.ChartDescription> ColorUtilsCompanion(br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistoryResponse r13, br.com.xpinc.stock.exchange.domain.model.Quote r14, java.util.Locale r15) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.CandleHistoryMapperKt.ColorUtilsCompanion(br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistoryResponse, br.com.xpinc.stock.exchange.domain.model.Quote, java.util.Locale):java.util.List");
    }
}
