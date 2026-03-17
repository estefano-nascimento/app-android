package br.com.xpinc.stock.exchange.data.signalr;

import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.StockConnectionResult;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004H&J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H&J*\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\r\u001a\u00020\u000eH&J\u001a\u0010\u000f\u001a\u00020\u00102\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0004H&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H&J\b\u0010\u0014\u001a\u00020\u0010H&J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\tH&J\b\u0010\u0016\u001a\u00020\u000eH&J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H&¨\u0006\u001a"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSource;", "", "subscribe", "Lio/reactivex/Maybe;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "securityListResponse", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "subscribeQuote", "Lio/reactivex/Flowable;", "subscribeWithDetail", "symbols", "", "subscribePosition", "", "unsubscribe", "Lio/reactivex/Completable;", "connect", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/StockConnectionResult;", "disconnect", "registerPublication", "isConnected", "listenConnectionEvents", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;", "exchange_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExchangeQuoteSignalRDataSource {
    Completable ColorUtils(List<String> list);

    Single<StockConnectionResult> ColorUtils();

    boolean ColorUtilsCompanion();

    Maybe<List<Quote>> FlutterError(List<String> list, boolean z);

    Observable<StockConnectionStateResult> FlutterError();

    Completable IsEnabledMessage();

    Maybe<List<Quote>> IsEnabledMessage(List<SecurityListResponse> list);

    Flowable<Quote> IsEnabledMessageCompanion();

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        public static /* synthetic */ Completable FlutterError(ExchangeQuoteSignalRDataSource exchangeQuoteSignalRDataSource) {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Completable completableColorUtils = exchangeQuoteSignalRDataSource.ColorUtils(null);
            int i4 = IsEnabledMessage + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return completableColorUtils;
        }
    }
}
