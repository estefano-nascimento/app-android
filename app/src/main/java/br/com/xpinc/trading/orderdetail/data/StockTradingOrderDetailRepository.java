package br.com.xpinc.trading.orderdetail.data;

import br.com.xpinc.trading.orderdetail.data.model.QuoteDetailResponse;
import br.com.xpinc.trading.orderdetail.data.model.QuoteInfoResponse;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JG\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\f\u0010\rJW\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012Ja\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0017"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepository;", "", "", "p0", "p1", "", "p2", "p3", "p4", "p5", "Lio/reactivex/Single;", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "", "p6", "p7", "IsEnabledMessageCompanion", "(ILjava/lang/String;IILjava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "p8", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;DILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/trading/orderdetail/data/model/QuoteDetailResponse;", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/trading/orderdetail/data/model/QuoteInfoResponse;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingOrderDetailRepository {
    Single<Boolean> ColorUtilsCompanion(String p0, String p1, int p2, int p3, String p4, double p5, int p6, String p7, String p8);

    Single<QuoteInfoResponse> FlutterError(String p0);

    Single<Boolean> IsEnabledMessage(String p0, String p1, int p2, int p3, String p4, String p5);

    Single<Boolean> IsEnabledMessageCompanion(int p0, String p1, int p2, int p3, String p4, double p5, String p6, String p7);

    Single<QuoteDetailResponse> IsEnabledMessageCompanion(String p0);
}
