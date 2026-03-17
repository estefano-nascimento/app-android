package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.SymbolsSearch;
import br.com.xpinc.stock.exchange.domain.Exchange;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import java.util.List;
import kotlin.Metadata;
import rico.com.br.library.bull.socketsdk.data.model.SymbolSearch;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H&¢\u0006\u0004\b\u0004\u0010\fJ)\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00060\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0014H&¢\u0006\u0004\b\r\u0010\u0016J#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00060\u000b2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u0018J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u001d8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Lbr/com/xpinc/stock/exchange/domain/Exchange;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "ColorUtils", "()Lio/reactivex/Flowable;", "", "", "p0", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "p1", "Lio/reactivex/Maybe;", "(Ljava/util/List;Ljava/util/List;)Lio/reactivex/Maybe;", "IsEnabledMessageCompanion", "(Ljava/util/List;)Lio/reactivex/Maybe;", "Lio/reactivex/Completable;", "FlutterError", "(Ljava/util/List;)Lio/reactivex/Completable;", "WakelockPlusApi", "()Lio/reactivex/Completable;", "", "Lrico/com/br/library/bull/socketsdk/data/model/SymbolSearch;", "(Ljava/lang/String;I)Lio/reactivex/Maybe;", "Lbr/com/xpinc/stock/exchange/data/model/SymbolsSearch;", "(Ljava/lang/String;)Lio/reactivex/Maybe;", "ColorUtilsCompanion", "", "IsEnabledMessage", "()Z", "", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExchangeQuoteDataSource extends Exchange {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Flowable<Quote> ColorUtils();

    Maybe<List<Quote>> ColorUtils(List<String> p0, List<SecurityListResponse> p1);

    Maybe<Quote> ColorUtilsCompanion(String p0);

    Completable FlutterError(List<String> p0);

    List<Quote> FlutterError();

    boolean IsEnabledMessage();

    Maybe<List<SymbolsSearch>> IsEnabledMessageCompanion(String p0);

    Maybe<List<SymbolSearch>> IsEnabledMessageCompanion(String p0, int p1);

    Maybe<List<Quote>> IsEnabledMessageCompanion(List<String> p0);

    Completable WakelockPlusApi();
}
