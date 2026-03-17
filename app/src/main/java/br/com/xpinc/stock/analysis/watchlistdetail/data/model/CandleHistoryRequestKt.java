package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import java.util.Date;
import java.util.GregorianCalendar;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"", "p0", "WakelockPlusApi", "(Ljava/lang/String;)Ljava/lang/String;", "", "ColorUtils", "(Ljava/lang/String;)I", "IsEnabledMessage"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CandleHistoryRequestKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static final /* synthetic */ int ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = IsEnabledMessage(str);
        int i4 = FlutterError + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iIsEnabledMessage;
    }

    public static final /* synthetic */ int FlutterError(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = ColorUtils(str);
        int i4 = ColorUtilsCompanion + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iColorUtils;
    }

    public static final /* synthetic */ String IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strWakelockPlusApi = WakelockPlusApi(str);
        int i4 = ColorUtilsCompanion + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return strWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String WakelockPlusApi(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            CandleTimeInterval.INSTANCE.getMapCandleIntervalTime().get(str);
            throw null;
        }
        Pair<Integer, Integer> candleIntervalDefault = CandleTimeInterval.INSTANCE.getMapCandleIntervalTime().get(str);
        if (candleIntervalDefault == null) {
            candleIntervalDefault = CandleTimeInterval.INSTANCE.getCandleIntervalDefault();
            int i3 = FlutterError + 61;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(new Date());
        gregorianCalendar.add(candleIntervalDefault.getFirst().intValue(), -candleIntervalDefault.getSecond().intValue());
        Date time = gregorianCalendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "");
        String strColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(time);
        int i5 = ColorUtilsCompanion + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return strColorUtilsCompanion;
    }

    private static final int ColorUtils(String str) {
        int iIntValue;
        int i;
        int i2 = 2 % 2;
        Pair<Integer, Integer> pair = CandleGroupTime.INSTANCE.getMapIntervalTime().get(Integer.valueOf(Integer.parseInt(str)));
        if (pair != null) {
            int i3 = ColorUtilsCompanion + 5;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            iIntValue = pair.getSecond().intValue();
            i = FlutterError + 29;
        } else {
            iIntValue = CandleGroupTime.INSTANCE.getPeriodicityIntervalDefault().getSecond().intValue();
            i = FlutterError + 17;
        }
        ColorUtilsCompanion = i % 128;
        int i5 = i % 2;
        return iIntValue;
    }

    private static final int IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Pair<Integer, Integer> pair = CandleGroupTime.INSTANCE.getMapIntervalTime().get(Integer.valueOf(Integer.parseInt(str)));
        if (pair != null) {
            return pair.getFirst().intValue();
        }
        int iIntValue = CandleGroupTime.INSTANCE.getPeriodicityIntervalDefault().getFirst().intValue();
        int i4 = ColorUtilsCompanion + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iIntValue;
    }
}
