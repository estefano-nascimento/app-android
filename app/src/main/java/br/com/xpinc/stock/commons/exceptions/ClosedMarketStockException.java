package br.com.xpinc.stock.commons.exceptions;

import br.com.xpinc.stock.commons.data.model.StockErrorResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/commons/exceptions/ClosedMarketStockException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "Lbr/com/xpinc/stock/commons/data/model/StockErrorResponse;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/stock/commons/data/model/StockErrorResponse;Ljava/lang/Throwable;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/commons/data/model/StockErrorResponse;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/commons/data/model/StockErrorResponse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClosedMarketStockException extends Exception {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final StockErrorResponse IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ClosedMarketStockException(StockErrorResponse stockErrorResponse, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError + 81;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i3 = 2 % 2;
            th = null;
        }
        this(stockErrorResponse, th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ClosedMarketStockException(StockErrorResponse stockErrorResponse, Throwable th) {
        super(th);
        Intrinsics.checkNotNullParameter(stockErrorResponse, "");
        this.IsEnabledMessage = stockErrorResponse;
    }

    public final StockErrorResponse ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        StockErrorResponse stockErrorResponse = this.IsEnabledMessage;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return stockErrorResponse;
    }
}
