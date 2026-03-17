package br.com.xpinc.stock.analysis.assetlist.domain;

import br.com.xpinc.stock.analysis.assetlist.data.StockAssetsListRepository;
import br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.model.QuoteSnapshotResponse;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.domain.mapper.QuoteSnapshotMapperKt;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.widgets.tabbar.R;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0012\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u000f0\u000e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00110\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0012\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0012\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0014\u0010!\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010$"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListInteractorImp;", "Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListInteractor;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p0", "Ljava/util/Locale;", "p1", "Lbr/com/xpinc/stock/analysis/assetlist/data/StockAssetsListRepository;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "<init>", "(Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;Ljava/util/Locale;Lbr/com/xpinc/stock/analysis/assetlist/data/StockAssetsListRepository;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "ColorUtilsCompanion", "(Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "ColorUtils", "()Lio/reactivex/Single;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "IsEnabledMessage", "(Ljava/util/List;)Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "()Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Ljava/util/Locale;", "Lbr/com/xpinc/stock/analysis/assetlist/data/StockAssetsListRepository;", "FlutterError", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAssetsListInteractorImp implements StockAssetsListInteractor {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final StockAssetsListRepository ColorUtils;
    private final Locale ColorUtilsCompanion;
    private final RemoteConfigRepository FlutterError;
    private Map<String, Quote> IsEnabledMessage;
    private final ExchangeQuoteDataSource IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = ~i5;
        int i10 = (~(i7 | i8 | i9)) | (~(i4 | i5));
        int i11 = ~(i7 | i9);
        int i12 = i4 | i11;
        int i13 = (~(i5 | i3)) | i11 | (~(i8 | i3));
        int i14 = i3 + i4 + i2 + (296844165 * i6) + (1729652556 * i);
        int i15 = i14 * i14;
        int i16 = ((i3 * 599922083) - 580124672) + (599922083 * i4) + (2088888926 * i10) + ((-117189444) * i12) + ((-2088888926) * i13) + ((-1606156288) * i2) + ((-279707648) * i6) + ((-265289728) * i) + (2117271552 * i15);
        int i17 = (i3 * (-1181628991)) + 1322814002 + (i4 * (-1181628991)) + (i10 * (-118)) + (i12 * (-236)) + (i13 * 118) + (i2 * (-1181629109)) + (i6 * (-698251017)) + (i * 1773125444) + (i15 * 938541056);
        int i18 = i16 + (i17 * i17 * (-109772800));
        if (i18 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i18 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i18 == 3) {
            return IsEnabledMessage(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i19 = 2 % 2;
        int i20 = WakelockPlusApi + 25;
        ToggleMessageCompanion = i20 % 128;
        int i21 = i20 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i22 = WakelockPlusApi + 93;
        ToggleMessageCompanion = i22 % 128;
        int i23 = i22 % 2;
        return pair;
    }

    @Inject
    public StockAssetsListInteractorImp(ExchangeQuoteDataSource exchangeQuoteDataSource, Locale locale, StockAssetsListRepository stockAssetsListRepository, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(stockAssetsListRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.IsEnabledMessageCompanion = exchangeQuoteDataSource;
        this.ColorUtilsCompanion = locale;
        this.ColorUtils = stockAssetsListRepository;
        this.FlutterError = remoteConfigRepository;
        this.IsEnabledMessage = new LinkedHashMap();
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final StockAssetsListInteractorImp stockAssetsListInteractorImp = (StockAssetsListInteractorImp) objArr[0];
        List<String> list = (List) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        stockAssetsListInteractorImp.IsEnabledMessage.clear();
        Single<List<SecurityListResponse>> singleIsEnabledMessage = stockAssetsListInteractorImp.ColorUtils.IsEnabledMessage(list);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = StockAssetsListInteractorImp.IsEnabledMessage(this.ColorUtilsCompanion, (List) obj);
                if (i4 != 0) {
                    int i5 = 89 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        };
        SingleSource singleSourceFlatMap = singleIsEnabledMessage.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return StockAssetsListInteractorImp.IsEnabledMessage(function12, obj);
                }
                StockAssetsListInteractorImp.IsEnabledMessage(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleSourceFlatMap, "");
        int i2 = ToggleMessageCompanion + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 19 / 0;
        }
        return singleSourceFlatMap;
    }

    private static final SingleSource WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 13 / 0;
        return singleSource;
    }

    private static final SingleSource IsEnabledMessageCompanion(final StockAssetsListInteractorImp stockAssetsListInteractorImp, final List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetsListInteractorImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        StockAssetsListRepository stockAssetsListRepository = stockAssetsListInteractorImp.ColorUtils;
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (!(!it.hasNext())) {
            int i2 = ToggleMessageCompanion + 25;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            String stock = ((SecurityListResponse) it.next()).getStock();
            if (stock == null) {
                int i4 = WakelockPlusApi + 9;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                stock = "";
            }
            arrayList.add(stock);
            int i6 = ToggleMessageCompanion + 85;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
        }
        Single<List<QuoteSnapshotResponse>> singleFlutterError = stockAssetsListRepository.FlutterError(arrayList);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 89;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                Pair pairFlutterError = StockAssetsListInteractorImp.FlutterError(list, stockAssetsListInteractorImp, (List) obj);
                int i11 = IsEnabledMessageCompanion + 79;
                FlutterError = i11 % 128;
                int i12 = i11 % 2;
                return pairFlutterError;
            }
        };
        return singleFlutterError.map(new Function() { // from class: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 65;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    Object[] objArr = {function1, obj};
                    return (Pair) StockAssetsListInteractorImp.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1261613650, -1261613647, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage());
                }
                Object[] objArr2 = {function1, obj};
                throw null;
            }
        });
    }

    private static final Pair IsEnabledMessage(List list, StockAssetsListInteractorImp stockAssetsListInteractorImp, List list2) {
        QuoteSnapshotResponse quoteSnapshotResponse;
        Iterator it;
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(stockAssetsListInteractorImp, "");
        Intrinsics.checkNotNullParameter(list2, "");
        List list3 = list2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            int i2 = WakelockPlusApi + 11;
            ToggleMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                quoteSnapshotResponse = (QuoteSnapshotResponse) it2.next();
                it = list.iterator();
                z = true;
            } else {
                quoteSnapshotResponse = (QuoteSnapshotResponse) it2.next();
                it = list.iterator();
                z = false;
            }
            while (it.hasNext()) {
                int i3 = WakelockPlusApi + 47;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object next = it.next();
                if (Intrinsics.areEqual(((SecurityListResponse) next).getStock(), quoteSnapshotResponse.getName())) {
                    int i5 = WakelockPlusApi + 105;
                    ToggleMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    if (z) {
                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                    }
                    z = true;
                    obj = next;
                }
            }
            if (!z) {
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            Quote quoteConvertQuoteValueString = QuoteSnapshotMapperKt.IsEnabledMessage(quoteSnapshotResponse, (SecurityListResponse) obj).convertQuoteValueString(stockAssetsListInteractorImp.ColorUtilsCompanion);
            Map<String, Quote> map = stockAssetsListInteractorImp.IsEnabledMessage;
            String name = quoteConvertQuoteValueString.getName();
            if (name == null) {
                name = "";
            }
            map.put(name, quoteConvertQuoteValueString);
            arrayList.add(quoteConvertQuoteValueString);
        }
        return new Pair(arrayList, list);
    }

    @Override // br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractor
    public final Single<ConnectionResult> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<ConnectionResult> singleMessages_gKt = this.IsEnabledMessageCompanion.Messages_gKt();
        int i4 = WakelockPlusApi + 101;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
        return singleMessages_gKt;
    }

    private static final Publisher WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 47 / 0;
        }
        return publisher;
    }

    @Override // br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractor
    public final Flowable<StockAssetItemVO> IsEnabledMessage(List<SecurityListResponse> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ExchangeQuoteDataSource exchangeQuoteDataSource = this.IsEnabledMessageCompanion;
        List<SecurityListResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i2 = ToggleMessageCompanion + 83;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            String stock = ((SecurityListResponse) it.next()).getStock();
            if (stock == null) {
                int i4 = WakelockPlusApi + 35;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 95 / 0;
                }
                stock = "";
            }
            arrayList.add(stock);
        }
        Maybe<List<Quote>> maybeColorUtils = exchangeQuoteDataSource.ColorUtils(arrayList, p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Object[] objArr = {this.ColorUtilsCompanion, (List) obj};
                Publisher publisher = (Publisher) StockAssetsListInteractorImp.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 327990467, -327990466, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage());
                int i9 = IsEnabledMessage + 69;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                return publisher;
            }
        };
        Flowable flowableFlatMapPublisher = maybeColorUtils.flatMapPublisher(new Function() { // from class: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 79;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Publisher publisherFlutterError = StockAssetsListInteractorImp.FlutterError(function1, obj);
                int i9 = ColorUtils + 81;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                return publisherFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMapPublisher, "");
        return flowableFlatMapPublisher;
    }

    private static final boolean ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = ToggleMessageCompanion + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean ColorUtilsCompanion(StockAssetsListInteractorImp stockAssetsListInteractorImp, Quote quote) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(stockAssetsListInteractorImp, "");
        Intrinsics.checkNotNullParameter(quote, "");
        Map<String, Quote> map = stockAssetsListInteractorImp.IsEnabledMessage;
        String name = quote.getName();
        if (name == null) {
            int i4 = ToggleMessageCompanion + 101;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str = name;
        }
        return map.containsKey(str);
    }

    private static final Publisher ColorUtilsCompanion(final StockAssetsListInteractorImp stockAssetsListInteractorImp, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockAssetsListInteractorImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        Flowable<Quote> flowableColorUtils = stockAssetsListInteractorImp.IsEnabledMessageCompanion.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Boolean.valueOf(StockAssetsListInteractorImp.IsEnabledMessage(this.ColorUtils, (Quote) obj));
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(StockAssetsListInteractorImp.IsEnabledMessage(this.ColorUtils, (Quote) obj));
                int i4 = FlutterError + 61;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 69 / 0;
                }
                return boolValueOf;
            }
        };
        Flowable<Quote> flowableFilter = flowableColorUtils.filter(new Predicate() { // from class: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                boolean zColorUtilsCompanion = StockAssetsListInteractorImp.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtils + 39;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 34 / 0;
                }
                return zColorUtilsCompanion;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                StockAssetItemVO stockAssetItemVOFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    stockAssetItemVOFlutterError = StockAssetsListInteractorImp.FlutterError(this.IsEnabledMessageCompanion, (Quote) obj);
                    int i4 = 34 / 0;
                } else {
                    stockAssetItemVOFlutterError = StockAssetsListInteractorImp.FlutterError(this.IsEnabledMessageCompanion, (Quote) obj);
                }
                int i5 = ColorUtils + 59;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return stockAssetItemVOFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Publisher map = flowableFilter.map(new Function() { // from class: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockAssetItemVO stockAssetItemVOColorUtils = StockAssetsListInteractorImp.ColorUtils(function12, obj);
                int i5 = IsEnabledMessageCompanion + 25;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return stockAssetItemVOColorUtils;
            }
        });
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final StockAssetItemVO Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockAssetItemVO stockAssetItemVO = (StockAssetItemVO) function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 81;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return stockAssetItemVO;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003d A[PHI: r1
      0x003d: PHI (r1v7 br.com.xpinc.stock.exchange.domain.model.Quote) = (r1v6 br.com.xpinc.stock.exchange.domain.model.Quote), (r1v12 br.com.xpinc.stock.exchange.domain.model.Quote) binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO ColorUtils(br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp r3, br.com.xpinc.stock.exchange.domain.model.Quote r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp.ToggleMessageCompanion
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.util.Map<java.lang.String, br.com.xpinc.stock.exchange.domain.model.Quote> r1 = r3.IsEnabledMessage
            java.lang.String r2 = r4.getName()
            java.lang.Object r1 = r1.get(r2)
            br.com.xpinc.stock.exchange.domain.model.Quote r1 = (br.com.xpinc.stock.exchange.domain.model.Quote) r1
            r2 = 28
            int r2 = r2 / 0
            if (r1 == 0) goto L45
            goto L3d
        L29:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.util.Map<java.lang.String, br.com.xpinc.stock.exchange.domain.model.Quote> r1 = r3.IsEnabledMessage
            java.lang.String r2 = r4.getName()
            java.lang.Object r1 = r1.get(r2)
            br.com.xpinc.stock.exchange.domain.model.Quote r1 = (br.com.xpinc.stock.exchange.domain.model.Quote) r1
            if (r1 == 0) goto L45
        L3d:
            r1.merge(r4)
            java.util.Locale r2 = r3.ColorUtilsCompanion
            r1.convertQuoteValueString(r2)
        L45:
            br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListMapper r2 = br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListMapper.INSTANCE
            if (r1 == 0) goto L53
            int r4 = br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp.ToggleMessageCompanion
            int r4 = r4 + 83
            int r2 = r4 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp.WakelockPlusApi = r2
            int r4 = r4 % r0
            r4 = r1
        L53:
            java.util.Locale r3 = r3.ColorUtilsCompanion
            br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO r3 = br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListMapper.FlutterError(r4, r3)
            int r4 = br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp.ToggleMessageCompanion
            int r4 = r4 + 17
            int r1 = r4 % 128
            br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp.WakelockPlusApi = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp.ColorUtils(br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractorImp, br.com.xpinc.stock.exchange.domain.model.Quote):br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO");
    }

    @Override // br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractor
    public final Completable ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Completable completableWakelockPlusApi = this.IsEnabledMessageCompanion.WakelockPlusApi();
        int i4 = WakelockPlusApi + 97;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableWakelockPlusApi;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        Pair pair = (Pair) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1590947399, -1590947399, iIsEnabledMessage, new Object[]{function1, obj}, R.string.IsEnabledMessage());
        int i4 = ToggleMessageCompanion + 25;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return pair;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockAssetsListInteractorImp stockAssetsListInteractorImp = (StockAssetsListInteractorImp) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(stockAssetsListInteractorImp, list);
            throw null;
        }
        Publisher publisherColorUtilsCompanion = ColorUtilsCompanion(stockAssetsListInteractorImp, list);
        int i3 = ToggleMessageCompanion + 99;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return publisherColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractor
    public final Single<Pair<List<Quote>, List<SecurityListResponse>>> ColorUtilsCompanion(List<String> p0) {
        Object[] objArr = {this, p0};
        return (Single) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 698918885, -698918883, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage());
    }

    private static final Pair ToggleMessage(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (Pair) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1590947399, -1590947399, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage());
    }

    public static /* synthetic */ Pair FlutterError(List list, StockAssetsListInteractorImp stockAssetsListInteractorImp, List list2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessage = IsEnabledMessage(list, stockAssetsListInteractorImp, list2);
        int i4 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pairIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = ToggleMessageCompanion + 93;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApiCompanion;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(StockAssetsListInteractorImp stockAssetsListInteractorImp, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockAssetsListInteractorImp, list);
        int i4 = WakelockPlusApi + 125;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ StockAssetItemVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockAssetItemVO stockAssetItemVOMessages_gKt = Messages_gKt(function1, obj);
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        int i5 = WakelockPlusApi + 57;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return stockAssetItemVOMessages_gKt;
    }

    public static /* synthetic */ Publisher FlutterError(StockAssetsListInteractorImp stockAssetsListInteractorImp, List list) {
        Object[] objArr = {stockAssetsListInteractorImp, list};
        return (Publisher) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 327990467, -327990466, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage());
    }

    public static /* synthetic */ Publisher FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = ToggleMessageCompanion + 57;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return publisherWakelockPlusApi;
    }

    public static /* synthetic */ boolean IsEnabledMessage(StockAssetsListInteractorImp stockAssetsListInteractorImp, Quote quote) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(stockAssetsListInteractorImp, quote);
        int i4 = WakelockPlusApi + 9;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtilsCompanion;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        int i5 = ToggleMessageCompanion + 83;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return zToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Pair IsEnabledMessageCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (Pair) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1261613650, -1261613647, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage());
    }

    public static /* synthetic */ StockAssetItemVO FlutterError(StockAssetsListInteractorImp stockAssetsListInteractorImp, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockAssetItemVO stockAssetItemVOColorUtils = ColorUtils(stockAssetsListInteractorImp, quote);
        int i4 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockAssetItemVOColorUtils;
    }
}
