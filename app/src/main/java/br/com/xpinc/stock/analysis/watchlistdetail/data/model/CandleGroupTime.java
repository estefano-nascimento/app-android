package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R/\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00120\u00118\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R&\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleGroupTime;", "", "<init>", "()V", "", "TIME_1MIN", "I", "TIME_5MIN", "TIME_10MIN", "TIME_15MIN", "TIME_30MIN", "TIME_60MIN", "TIME_1D", "TIME_1S", "TIME_1M", "TIME_3M", "TIME_1A", "", "Lkotlin/Pair;", "mapIntervalTime", "Ljava/util/Map;", "getMapIntervalTime", "()Ljava/util/Map;", "periodicityIntervalDefault", "Lkotlin/Pair;", "getPeriodicityIntervalDefault", "()Lkotlin/Pair;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CandleGroupTime {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final int TIME_10MIN = 10;
    private static final int TIME_15MIN = 15;
    private static final int TIME_1MIN = 1;
    private static final int TIME_30MIN = 30;
    private static final int TIME_5MIN = 5;
    private static final int TIME_60MIN = 60;
    public static final CandleGroupTime INSTANCE = new CandleGroupTime();
    private static final int TIME_1D = 1440;
    private static final int TIME_1S = 10080;
    private static final int TIME_1M = 40320;
    private static final int TIME_3M = 120960;
    private static final int TIME_1A = 483840;
    private static final Map<Integer, Pair<Integer, Integer>> mapIntervalTime = MapsKt.mapOf(TuplesKt.to(1, new Pair(1, 1)), TuplesKt.to(5, new Pair(1, 5)), TuplesKt.to(10, new Pair(1, 10)), TuplesKt.to(15, new Pair(1, 15)), TuplesKt.to(30, new Pair(1, 30)), TuplesKt.to(60, new Pair(1, 60)), TuplesKt.to(Integer.valueOf(TIME_1D), new Pair(2, 1)), TuplesKt.to(Integer.valueOf(TIME_1S), new Pair(3, 1)), TuplesKt.to(Integer.valueOf(TIME_1M), new Pair(4, 1)), TuplesKt.to(Integer.valueOf(TIME_3M), new Pair(4, 3)), TuplesKt.to(Integer.valueOf(TIME_1A), new Pair(5, 1)));
    private static final Pair<Integer, Integer> periodicityIntervalDefault = new Pair<>(1, 5);

    private CandleGroupTime() {
    }

    static {
        int i = ColorUtilsCompanion + 51;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final Pair<Integer, Integer> getPeriodicityIntervalDefault() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Pair<Integer, Integer> pair = periodicityIntervalDefault;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return pair;
    }

    public final Map<Integer, Pair<Integer, Integer>> getMapIntervalTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Map<Integer, Pair<Integer, Integer>> map = mapIntervalTime;
        int i5 = i3 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }
}
