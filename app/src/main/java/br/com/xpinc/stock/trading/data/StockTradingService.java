package br.com.xpinc.stock.trading.data;

import br.com.xpinc.stock.trading.data.model.ChangeStatusRequest;
import io.reactivex.Completable;
import kotlin.Metadata;
import retrofit2.http.Body;
import retrofit2.http.PATCH;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/trading/data/StockTradingService;", "", "Lbr/com/xpinc/stock/trading/data/model/ChangeStatusRequest;", "p0", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/data/model/ChangeStatusRequest;)Lio/reactivex/Completable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingService {
    public static final String API_VERSION_HEADER = "X-Api-Version: v1";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtils;

    @PATCH(IsEnabledMessage = "/xpinc-mobile-rv-trading-bff/v1/Trading/external/orders")
    Completable IsEnabledMessageCompanion(@Body ChangeStatusRequest p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/data/StockTradingService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtils = new Companion();
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        static {
            int i = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
