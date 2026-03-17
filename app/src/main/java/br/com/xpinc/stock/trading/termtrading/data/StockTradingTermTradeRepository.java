package br.com.xpinc.stock.trading.termtrading.data;

import br.com.xpinc.stock.trading.termtrading.data.model.SendTermOrderResponse;
import br.com.xpinc.stock.trading.termtrading.data.model.StockTradingTermTradeListResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J3\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepository;", "", "", "p0", "", "p1", "p2", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/trading/termtrading/data/model/StockTradingTermTradeListResponse;", "IsEnabledMessage", "(Ljava/lang/String;DD)Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/trading/termtrading/data/model/SendTermOrderResponse;", "IsEnabledMessageCompanion", "(JDD)Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingTermTradeRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;

    Single<List<StockTradingTermTradeListResponse>> IsEnabledMessage(String p0, double p1, double p2);

    Single<SendTermOrderResponse> IsEnabledMessageCompanion(long p0, double p1, double p2);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepository$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        static {
            int i = ColorUtilsCompanion + 33;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
