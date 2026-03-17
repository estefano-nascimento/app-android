package br.com.xpinc.stock.analysis.watchlist.create.data;

import br.com.xpinc.stock.analysis.watchlist.create.data.model.WatchlistCreateRequest;
import br.com.xpinc.stock.analysis.watchlist.create.data.model.WatchlistCreateResponse;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateService;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateService;)V", "", "p1", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistCreateRepositoryImpl implements StockAnalysisWatchlistCreateRepository {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final StockAnalysisWatchlistCreateService ColorUtilsCompanion;

    @Inject
    public StockAnalysisWatchlistCreateRepositoryImpl(StockAnalysisWatchlistCreateService stockAnalysisWatchlistCreateService) {
        Intrinsics.checkNotNullParameter(stockAnalysisWatchlistCreateService, "");
        this.ColorUtilsCompanion = stockAnalysisWatchlistCreateService;
    }

    private static final Watchlist FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Watchlist) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepository
    public final Single<Watchlist> IsEnabledMessage(String p0, String p1, List<QuoteSearchItem> p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        StockAnalysisWatchlistCreateService stockAnalysisWatchlistCreateService = this.ColorUtilsCompanion;
        List<QuoteSearchItem> list = p2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i2 = ColorUtilsCompanion + 41;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(((QuoteSearchItem) it.next()).getName());
        }
        Single<Response<WatchlistCreateResponse>> singleColorUtils = stockAnalysisWatchlistCreateService.ColorUtils(new WatchlistCreateRequest(p0, p1, arrayList));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws TimeoutException {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 51;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Watchlist watchlistFlutterError = StockAnalysisWatchlistCreateRepositoryImpl.FlutterError((Response) obj);
                int i7 = ColorUtils + 101;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return watchlistFlutterError;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 29;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Watchlist watchlistIsEnabledMessage = StockAnalysisWatchlistCreateRepositoryImpl.IsEnabledMessage(function1, obj);
                int i7 = FlutterError + 33;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 23 / 0;
                }
                return watchlistIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i4 = FlutterError + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r3 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        r3 = r3.toDomain();
        r1 = br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepositoryImpl.FlutterError + 7;
        br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepositoryImpl.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
    
        if (r3 != null) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.stock.exchange.domain.model.Watchlist ColorUtils(retrofit2.Response r3) throws java.util.concurrent.TimeoutException {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            okhttp3.Response r1 = r3.rawResponse
            int r1 = r1.code()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L3e
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepositoryImpl.FlutterError
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepositoryImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L28
            T r3 = r3.body
            br.com.xpinc.stock.analysis.watchlist.create.data.model.WatchlistCreateResponse r3 = (br.com.xpinc.stock.analysis.watchlist.create.data.model.WatchlistCreateResponse) r3
            r1 = 88
            int r1 = r1 / 0
            if (r3 == 0) goto L3c
            goto L2e
        L28:
            T r3 = r3.body
            br.com.xpinc.stock.analysis.watchlist.create.data.model.WatchlistCreateResponse r3 = (br.com.xpinc.stock.analysis.watchlist.create.data.model.WatchlistCreateResponse) r3
            if (r3 == 0) goto L3c
        L2e:
            br.com.xpinc.stock.exchange.domain.model.Watchlist r3 = r3.toDomain()
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepositoryImpl.FlutterError
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepositoryImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            goto L3d
        L3c:
            r3 = 0
        L3d:
            return r3
        L3e:
            java.util.concurrent.TimeoutException r3 = new java.util.concurrent.TimeoutException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepositoryImpl.ColorUtils(retrofit2.Response):br.com.xpinc.stock.exchange.domain.model.Watchlist");
    }

    public static /* synthetic */ Watchlist FlutterError(Response response) throws TimeoutException {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Watchlist watchlistColorUtils = ColorUtils(response);
        int i4 = ColorUtilsCompanion + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return watchlistColorUtils;
    }

    public static /* synthetic */ Watchlist IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(function1, obj);
        }
        FlutterError(function1, obj);
        throw null;
    }
}
