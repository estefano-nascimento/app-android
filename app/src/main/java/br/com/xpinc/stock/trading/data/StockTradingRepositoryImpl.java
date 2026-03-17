package br.com.xpinc.stock.trading.data;

import br.com.xpinc.stock.trading.data.model.ChangeStatusRequest;
import io.reactivex.Completable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/data/StockTradingRepositoryImpl;", "Lbr/com/xpinc/stock/trading/data/StockTradingRepository;", "Lbr/com/xpinc/stock/trading/data/StockTradingService;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/data/StockTradingService;)V", "", "", "p1", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Z)Lio/reactivex/Completable;", "ColorUtils", "Lbr/com/xpinc/stock/trading/data/StockTradingService;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingRepositoryImpl implements StockTradingRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockTradingService FlutterError;

    @Inject
    public StockTradingRepositoryImpl(StockTradingService stockTradingService) {
        Intrinsics.checkNotNullParameter(stockTradingService, "");
        this.FlutterError = stockTradingService;
    }

    @Override // br.com.xpinc.stock.trading.data.StockTradingRepository
    public final Completable IsEnabledMessageCompanion(String p0, boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(new ChangeStatusRequest(p0, p1, null, 4, null));
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return completableIsEnabledMessageCompanion;
    }
}
