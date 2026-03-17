package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R/\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\r8\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleTimeInterval;", "", "<init>", "()V", "", "DAY", "Ljava/lang/String;", "WEEK", "MONTH", "QUARTER", "SEMESTER", "YEAR", "TWO_YEARS", "", "Lkotlin/Pair;", "", "mapCandleIntervalTime", "Ljava/util/Map;", "getMapCandleIntervalTime", "()Ljava/util/Map;", "candleIntervalDefault", "Lkotlin/Pair;", "getCandleIntervalDefault", "()Lkotlin/Pair;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CandleTimeInterval {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final CandleTimeInterval INSTANCE = new CandleTimeInterval();
    private static final String DAY = "1D";
    private static final String WEEK = "1S";
    private static final String MONTH = "1M";
    private static final String QUARTER = "3M";
    private static final String SEMESTER = "6M";
    private static final String YEAR = "12M";
    private static final String TWO_YEARS = "24M";
    private static final Map<String, Pair<Integer, Integer>> mapCandleIntervalTime = MapsKt.mapOf(TuplesKt.to(DAY, new Pair(5, 1)), TuplesKt.to(WEEK, new Pair(5, 7)), TuplesKt.to(MONTH, new Pair(2, 1)), TuplesKt.to(QUARTER, new Pair(2, 3)), TuplesKt.to(SEMESTER, new Pair(2, 6)), TuplesKt.to(YEAR, new Pair(1, 1)), TuplesKt.to(TWO_YEARS, new Pair(1, 2)));
    private static final Pair<Integer, Integer> candleIntervalDefault = new Pair<>(5, 1);

    private CandleTimeInterval() {
    }

    static {
        int i = FlutterError + 35;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final Map<String, Pair<Integer, Integer>> getMapCandleIntervalTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Map<String, Pair<Integer, Integer>> map = mapCandleIntervalTime;
        int i4 = i2 + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    public final Pair<Integer, Integer> getCandleIntervalDefault() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return candleIntervalDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
