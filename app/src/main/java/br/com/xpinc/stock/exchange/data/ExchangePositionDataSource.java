package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.domain.ExchangeListeners;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.SecurityList;
import br.com.xpinc.stock.exchange.domain.model.StockCustody;
import br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.exchange.domain.model.StockPositionAveragePrice;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u0007H&¢\u0006\u0004\b\t\u0010\nJK\u0010\t\u001a\"\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00030\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H&¢\u0006\u0004\b\t\u0010\u0010J)\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H&¢\u0006\u0004\b\t\u0010\u0012J)\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00030\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003H&¢\u0006\u0004\b\u0005\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00072\u0006\u0010\u000b\u001a\u00020\u0013H&¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u000b\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00072\u0006\u0010\u000b\u001a\u00020\u0013H&¢\u0006\u0004\b\u0005\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSource;", "Lbr/com/xpinc/stock/exchange/domain/ExchangeListeners;", "Lio/reactivex/Maybe;", "", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "ColorUtils", "()Lio/reactivex/Maybe;", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "p0", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "p1", "Lkotlin/Pair;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "(Ljava/util/List;Ljava/util/List;)Lkotlin/Pair;", "", "(Ljava/util/List;)Lio/reactivex/Maybe;", "", "Lio/reactivex/Completable;", "FlutterError", "(Ljava/util/List;)Lio/reactivex/Completable;", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustody;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/StockCustody;Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExchangePositionDataSource extends ExchangeListeners {
    Maybe<List<StockPosition>> ColorUtils();

    Maybe<List<Quote>> ColorUtils(List<String> p0);

    Single<StockPositionAveragePrice> ColorUtils(String p0);

    Single<StockPosition> ColorUtilsCompanion(StockCustody p0, SecurityList p1);

    Completable FlutterError(List<String> p0);

    Maybe<List<StockPosition>> IsEnabledMessage(List<StockPosition> p0);

    Single<List<StockCustodyResponse>> IsEnabledMessage();

    Pair<Single<List<StockPosition>>, List<Quote>> IsEnabledMessage(List<StockCustodyResponse> p0, List<SecurityListResponse> p1);

    Single<StockCustody> IsEnabledMessageCompanion(String p0);
}
