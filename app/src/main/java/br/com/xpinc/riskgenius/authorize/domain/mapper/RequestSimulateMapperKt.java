package br.com.xpinc.riskgenius.authorize.domain.mapper;

import br.com.xpinc.riskgenius.simulate.domain.model.RequestSimulate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;", "", "", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;)Ljava/util/Map;", "", "p0", "FlutterError", "(Ljava/util/Map;Z)Ljava/util/Map;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RequestSimulateMapperKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final Map<String, Object> ColorUtilsCompanion(RequestSimulate requestSimulate) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(requestSimulate, "");
        Map<String, Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("ticker", requestSimulate.getTicker()), TuplesKt.to("termClass", requestSimulate.getTermClass()), TuplesKt.to("investedAmount", Double.valueOf(requestSimulate.getInvestedAmount())), TuplesKt.to("isScheduledOrder", Boolean.valueOf(requestSimulate.isScheduledOrder())));
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return mapMapOf;
    }

    public static final Map<String, Object> FlutterError(Map<String, ? extends Object> map, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            Map<String, Object> mutableMap = MapsKt.toMutableMap(map);
            mutableMap.put("isScheduledOrder", Boolean.valueOf(z));
            return mutableMap;
        }
        Intrinsics.checkNotNullParameter(map, "");
        Map<String, Object> mutableMap2 = MapsKt.toMutableMap(map);
        mutableMap2.put("isScheduledOrder", Boolean.valueOf(z));
        int i3 = 82 / 0;
        return mutableMap2;
    }
}
