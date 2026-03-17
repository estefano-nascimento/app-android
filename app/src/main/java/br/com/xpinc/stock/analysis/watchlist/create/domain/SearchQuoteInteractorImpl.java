package br.com.xpinc.stock.analysis.watchlist.create.domain;

import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.model.SymbolsSearch;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import io.reactivex.Maybe;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/domain/SearchQuoteInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/SearchQuoteActivityInteractor;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p0", "<init>", "(Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;)V", "", "Lio/reactivex/Maybe;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Maybe;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchQuoteInteractorImpl implements SearchQuoteActivityInteractor {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ExchangeQuoteDataSource ColorUtilsCompanion;

    @Inject
    public SearchQuoteInteractorImpl(ExchangeQuoteDataSource exchangeQuoteDataSource) {
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        this.ColorUtilsCompanion = exchangeQuoteDataSource;
    }

    private static final List ColorUtilsCompanion(Function1 function1, Object obj) {
        List list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
            int i3 = 71 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
        }
        int i4 = ColorUtils + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.create.domain.SearchQuoteActivityInteractor
    public final Maybe<List<QuoteSearchItem>> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Maybe<List<SymbolsSearch>> maybeIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.domain.SearchQuoteInteractorImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessage = SearchQuoteInteractorImpl.IsEnabledMessage((List) obj);
                int i5 = IsEnabledMessageCompanion + 95;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return listIsEnabledMessage;
            }
        };
        Maybe map = maybeIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.create.domain.SearchQuoteInteractorImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    SearchQuoteInteractorImpl.IsEnabledMessage(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                List listIsEnabledMessage = SearchQuoteInteractorImpl.IsEnabledMessage(function1, obj);
                int i4 = FlutterError + 33;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 20 / 0;
                }
                return listIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final List FlutterError(List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i2 = ColorUtils + 5;
            IsEnabledMessageCompanion = i2 % 128;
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
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return arrayList4;
    }

    public static /* synthetic */ List IsEnabledMessage(List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listFlutterError = FlutterError(list);
        int i4 = ColorUtils + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listFlutterError;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ColorUtils + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listColorUtilsCompanion;
    }
}
