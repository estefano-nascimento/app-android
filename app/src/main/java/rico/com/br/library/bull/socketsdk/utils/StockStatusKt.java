package rico.com.br.library.bull.socketsdk.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lrico/com/br/library/bull/socketsdk/utils/StockStatus;", "FlutterError", "(I)Lrico/com/br/library/bull/socketsdk/utils/StockStatus;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockStatusKt {
    public static final StockStatus FlutterError(int i) {
        StockStatus stockStatus;
        StockStatus[] stockStatusArrValues = StockStatus.values();
        int length = stockStatusArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                stockStatus = null;
                break;
            }
            stockStatus = stockStatusArrValues[i2];
            if (Intrinsics.areEqual(stockStatus.name(), String.valueOf((char) i))) {
                break;
            }
            i2++;
        }
        return stockStatus == null ? StockStatus._BOUNDARY : stockStatus;
    }
}
