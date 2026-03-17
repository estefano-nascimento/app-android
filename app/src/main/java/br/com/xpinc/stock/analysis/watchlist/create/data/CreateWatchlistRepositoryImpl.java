package br.com.xpinc.stock.analysis.watchlist.create.data;

import br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f*\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistService;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistService;)V", "", "p1", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p2", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lio/reactivex/Single;", "Lretrofit2/Response;", "FlutterError", "(Lretrofit2/Response;)Lkotlin/Pair;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CreateWatchlistRepositoryImpl implements CreateWatchlistRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CreateWatchlistService ColorUtilsCompanion;

    @Inject
    public CreateWatchlistRepositoryImpl(CreateWatchlistService createWatchlistService) {
        Intrinsics.checkNotNullParameter(createWatchlistService, "");
        this.ColorUtilsCompanion = createWatchlistService;
    }

    private static final Pair FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i3 = ColorUtils + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 53 / 0;
        }
        return pair;
    }

    private static final Pair IsEnabledMessageCompanion(CreateWatchlistRepositoryImpl createWatchlistRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(createWatchlistRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Boolean, Watchlist> pairFlutterError = FlutterError(response);
        int i4 = ColorUtils + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return pairFlutterError;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.data.CreateWatchlistRepository
    public final Single<Pair<Boolean, Watchlist>> ColorUtils(String p0, String p1, List<QuoteSearchItem> p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        CreateWatchlistService createWatchlistService = this.ColorUtilsCompanion;
        List<QuoteSearchItem> list = p2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((QuoteSearchItem) it.next()).getName());
            int i2 = IsEnabledMessage + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }
        Single<Response<Watchlist>> singleFlutterError = createWatchlistService.FlutterError(new CreateWatchlistRequest(p0, p1, arrayList));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.data.CreateWatchlistRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 53;
                ColorUtils = i5 % 128;
                Object obj2 = null;
                if (i5 % 2 == 0) {
                    CreateWatchlistRepositoryImpl.ColorUtilsCompanion(this.FlutterError, (Response) obj);
                    throw null;
                }
                Pair pairColorUtilsCompanion = CreateWatchlistRepositoryImpl.ColorUtilsCompanion(this.FlutterError, (Response) obj);
                int i6 = ColorUtils + 61;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    return pairColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.create.data.CreateWatchlistRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 45;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Pair pairIsEnabledMessage = CreateWatchlistRepositoryImpl.IsEnabledMessage(function1, obj);
                int i7 = ColorUtils + 93;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return pairIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Pair<Boolean, Watchlist> FlutterError(Response<Watchlist> response) {
        int i = 2 % 2;
        boolean zIsSuccessful = response.rawResponse.isSuccessful();
        Watchlist watchlist = response.body;
        Intrinsics.checkNotNull(watchlist);
        Pair<Boolean, Watchlist> pair = new Pair<>(Boolean.valueOf(zIsSuccessful), watchlist);
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pair;
    }

    public static /* synthetic */ Pair ColorUtilsCompanion(CreateWatchlistRepositoryImpl createWatchlistRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(createWatchlistRepositoryImpl, response);
            obj.hashCode();
            throw null;
        }
        Pair pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(createWatchlistRepositoryImpl, response);
        int i3 = IsEnabledMessage + 25;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return pairIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        int i5 = ColorUtils + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return pairFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
