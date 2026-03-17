package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryResponse;", "", "", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistory;", "candles", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getCandles"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CandleHistoryResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final List<CandleHistory> candles;

    public CandleHistoryResponse(List<CandleHistory> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.candles = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<CandleHistory> list = this.candles;
        StringBuilder sb = new StringBuilder("CandleHistoryResponse(candles=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.candles.hashCode();
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return iHashCode;
    }

    public final List<CandleHistory> getCandles() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.candles;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 11;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof CandleHistoryResponse)) {
            int i3 = ColorUtils + 23;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.candles, ((CandleHistoryResponse) other).candles)) {
            return true;
        }
        int i5 = IsEnabledMessage + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final CandleHistoryResponse copy(List<CandleHistory> candles) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(candles, "");
        CandleHistoryResponse candleHistoryResponse = new CandleHistoryResponse(candles);
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return candleHistoryResponse;
    }

    public final List<CandleHistory> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.candles;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CandleHistoryResponse copy$default(CandleHistoryResponse candleHistoryResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = candleHistoryResponse.candles;
            int i3 = ColorUtils + 37;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        CandleHistoryResponse candleHistoryResponseCopy = candleHistoryResponse.copy(list);
        int i5 = ColorUtils + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 56 / 0;
        }
        return candleHistoryResponseCopy;
    }
}
