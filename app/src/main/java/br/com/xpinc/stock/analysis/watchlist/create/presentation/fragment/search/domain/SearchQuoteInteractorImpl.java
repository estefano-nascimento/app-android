package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain;

import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.SymbolsSearch;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import com.qualtrics.digital.u;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.SymbolSearch;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\f\u0010\u0014J#\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SearchQuoteInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/domain/SearchQuoteActivityInteractor;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p0", "<init>", "(Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "FlutterError", "()Lio/reactivex/Single;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "ColorUtilsCompanion", "()Lio/reactivex/Observable;", "", "", "p1", "Lio/reactivex/Maybe;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "(Ljava/lang/String;I)Lio/reactivex/Maybe;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Maybe;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchQuoteInteractorImpl implements SearchQuoteActivityInteractor {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = ~i4;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i4 | i5);
        int i12 = i10 | i11;
        int i13 = (~(i7 | i5)) | (~(i7 | i9)) | (~(i9 | i5));
        int i14 = i5 + i + i6 + (669352129 * i3) + (266941808 * i2);
        int i15 = i14 * i14;
        int i16 = (720661947 * i5) + 1572077568 + ((-1243901369) * i) + (1165201990 * i12) + (i11 * (-1165201990)) + ((-1165201990) * i13) + (1885863936 * i6) + ((-1100480512) * i3) + ((-1249902592) * i2) + ((-491520000) * i15);
        int i17 = (i5 * 1617402437) + 56426783 + (i * 1617401273) + (i12 * (-582)) + (i11 * 582) + (i13 * 582) + (i6 * 1617401855) + (i3 * 1244927807) + (i2 * (-404665712)) + (i15 * (-45350912));
        return i16 + ((i17 * i17) * 1565261824) != 1 ? FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public SearchQuoteInteractorImpl(ExchangeQuoteDataSource exchangeQuoteDataSource) {
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        this.FlutterError = exchangeQuoteDataSource;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteActivityInteractor
    public final Single<ConnectionResult> FlutterError() {
        Single<ConnectionResult> singleMessages_gKt;
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this.FlutterError.IsEnabledMessage()) {
            singleMessages_gKt = Single.just(new ConnectionResult(true, null, null, 6, null));
            Intrinsics.checkNotNull(singleMessages_gKt);
        } else {
            singleMessages_gKt = this.FlutterError.Messages_gKt();
        }
        int i4 = ColorUtils + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleMessages_gKt;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteActivityInteractor
    public final Observable<StockExchangeConnectionState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.ToggleMessageCompanion();
            throw null;
        }
        Observable<StockExchangeConnectionState> observableToggleMessageCompanion = this.FlutterError.ToggleMessageCompanion();
        int i3 = ColorUtils + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 85 / 0;
        }
        return observableToggleMessageCompanion;
    }

    private static final List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteActivityInteractor
    public final Maybe<List<QuoteSearchItem>> ColorUtilsCompanion(String p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Maybe<List<SymbolSearch>> maybeIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p0, p1);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 99;
                IsEnabledMessageCompanion = i3 % 128;
                List list = (List) obj;
                if (i3 % 2 != 0) {
                    return SearchQuoteInteractorImpl.ColorUtils(list);
                }
                SearchQuoteInteractorImpl.ColorUtils(list);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Maybe map = maybeIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteInteractorImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                List listColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 41;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    listColorUtils = SearchQuoteInteractorImpl.ColorUtils(function1, obj);
                    int i4 = 67 / 0;
                } else {
                    listColorUtils = SearchQuoteInteractorImpl.ColorUtils(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 53;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return listColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final List FlutterError(Function1 function1, Object obj) {
        List list;
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
            int i3 = 42 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
        }
        int i4 = ColorUtils + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteActivityInteractor
    public final Maybe<List<QuoteSearchItem>> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Maybe<List<SymbolsSearch>> maybeIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 41;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                List list = (List) SearchQuoteInteractorImpl.ColorUtilsCompanion(-87877509, new Object[]{(List) obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 87877510, u.b.ColorUtilsCompanion());
                int i5 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return list;
            }
        };
        Maybe map = maybeIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List list = (List) SearchQuoteInteractorImpl.ColorUtilsCompanion(1000305474, new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1000305474, u.b.ColorUtilsCompanion());
                int i5 = ColorUtils + 41;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return list;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final List FlutterError(List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                ArrayList<SymbolSearch> arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (SymbolSearch symbolSearch : arrayList2) {
                    String symbol = symbolSearch.getSymbol();
                    Intrinsics.checkNotNull(symbol);
                    arrayList3.add(new QuoteSearchItem(symbol, symbolSearch.getDescription()));
                }
                ArrayList arrayList4 = arrayList3;
                int i2 = ColorUtils + 27;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return arrayList4;
                }
                throw null;
            }
            Object next = it.next();
            if (((SymbolSearch) next).getSymbol() != null) {
                int i3 = ColorUtils + 1;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    arrayList.add(next);
                    obj.hashCode();
                    throw null;
                }
                arrayList.add(next);
            }
        }
    }

    private static final List IsEnabledMessage(List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i2 = IsEnabledMessage + 5;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (((SymbolsSearch) obj).getSymbol() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList<SymbolsSearch> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (SymbolsSearch symbolsSearch : arrayList2) {
            arrayList3.add(new QuoteSearchItem(symbolsSearch.getSymbol(), symbolsSearch.getDescription()));
        }
        ArrayList arrayList4 = arrayList3;
        int i4 = IsEnabledMessage + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return arrayList4;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        List list = (List) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessage = IsEnabledMessage(list);
        int i4 = ColorUtils + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return listIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List listFlutterError = FlutterError(function1, obj);
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
        return listFlutterError;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (List) ColorUtilsCompanion(1000305474, new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1000305474, u.b.ColorUtilsCompanion());
    }

    public static /* synthetic */ List ColorUtils(List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List listFlutterError = FlutterError(list);
        if (i3 != 0) {
            int i4 = 54 / 0;
        }
        int i5 = IsEnabledMessage + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 89 / 0;
        }
        return listFlutterError;
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        List listIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = IsEnabledMessage + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return listIsEnabledMessage;
    }

    public static /* synthetic */ List ColorUtilsCompanion(List list) {
        return (List) ColorUtilsCompanion(-87877509, new Object[]{list}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 87877510, u.b.ColorUtilsCompanion());
    }
}
