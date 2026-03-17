package br.com.xpinc.stock.trading.externalorder.domain;

import br.com.xpinc.stock.trading.externalorder.data.StockTradingExternalOrderRepository;
import br.com.xpinc.stock.trading.externalorder.domain.model.StockTradingExternalOrder;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderInteractorImpl;", "Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderInteractor;", "Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderRepository;)V", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/trading/externalorder/domain/model/StockTradingExternalOrder;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/externalorder/data/StockTradingExternalOrderRepository;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingExternalOrderInteractorImpl implements StockTradingExternalOrderInteractor {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTradingExternalOrderRepository ColorUtils;

    @Inject
    public StockTradingExternalOrderInteractorImpl(StockTradingExternalOrderRepository stockTradingExternalOrderRepository) {
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderRepository, "");
        this.ColorUtils = stockTradingExternalOrderRepository;
    }

    @Override // br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderInteractor
    public final Single<List<StockTradingExternalOrder>> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<List<StockTradingExternalOrder>> singleFlutterError = this.ColorUtils.FlutterError();
        int i4 = ColorUtils + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
