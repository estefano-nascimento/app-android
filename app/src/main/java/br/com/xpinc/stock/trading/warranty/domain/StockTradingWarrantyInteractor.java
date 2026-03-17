package br.com.xpinc.stock.trading.warranty.domain;

import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.trading.warranty.domain.model.Warranty;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractor;", "", "", "p0", "Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "IsEnabledMessageCompanion", "(D)Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "Lio/reactivex/Single;", "ColorUtilsCompanion", "(D)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingWarrantyInteractor {
    Warranty ColorUtils(Quote p0);

    Single<Warranty> ColorUtilsCompanion(double p0);

    Warranty IsEnabledMessageCompanion(double p0);
}
