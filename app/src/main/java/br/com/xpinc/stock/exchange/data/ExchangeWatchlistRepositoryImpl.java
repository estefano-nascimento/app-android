package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.model.QuoteSnapshotResponse;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\b0\u000b0\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\b0\u000b0\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeWatchlistRepositoryImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangeWatchlistRepository;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "p0", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "p1", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;)V", "", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "ColorUtilsCompanion", "(Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/data/model/QuoteSnapshotResponse;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeWatchlistRepositoryImpl implements ExchangeWatchlistRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ExchangeSecurityListService ColorUtilsCompanion;
    private final ExchangeQuoteService IsEnabledMessageCompanion;

    @Inject
    public ExchangeWatchlistRepositoryImpl(ExchangeSecurityListService exchangeSecurityListService, ExchangeQuoteService exchangeQuoteService) {
        Intrinsics.checkNotNullParameter(exchangeSecurityListService, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteService, "");
        this.ColorUtilsCompanion = exchangeSecurityListService;
        this.IsEnabledMessageCompanion = exchangeQuoteService;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeWatchlistRepository
    public final Single<Response<List<SecurityListResponse>>> ColorUtilsCompanion(List<String> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<List<SecurityListResponse>>> singleColorUtils = this.ColorUtilsCompanion.ColorUtils(p0);
        int i4 = IsEnabledMessage + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return singleColorUtils;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeWatchlistRepository
    public final Single<Response<List<QuoteSnapshotResponse>>> IsEnabledMessageCompanion(List<String> p0) {
        Single<Response<List<QuoteSnapshotResponse>>> singleColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils(p0);
            int i3 = 58 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils(p0);
        }
        int i4 = FlutterError + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
