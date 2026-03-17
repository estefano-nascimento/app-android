package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.model.QuoteSnapshotResponse;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import br.com.xpinc.stock.exchange.domain.mapper.QuoteSnapshotMapperKt;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b0\r2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00178\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDetailDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDetailDataSource;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "p0", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "ColorUtils", "(Ljava/util/List;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "", "IsEnabledMessageCompanion", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeQuoteDetailDataSourceImpl implements ExchangeQuoteDetailDataSource {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;
    private final ExchangeQuoteService ColorUtilsCompanion;
    private final ExchangeSecurityListService FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtils;
    public List<Quote> IsEnabledMessageCompanion;

    @Inject
    public ExchangeQuoteDetailDataSourceImpl(ExchangeSecurityListService exchangeSecurityListService, ExchangeQuoteService exchangeQuoteService, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(exchangeSecurityListService, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteService, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.FlutterError = exchangeSecurityListService;
        this.ColorUtilsCompanion = exchangeQuoteService;
        this.IsEnabledMessage = scheduler;
        this.ColorUtils = scheduler2;
        this.IsEnabledMessageCompanion = new ArrayList();
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = WakelockPlusApi + 67;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 33 / 0;
        }
        return singleSource;
    }

    private static final SingleSource IsEnabledMessage(ExchangeQuoteDetailDataSourceImpl exchangeQuoteDetailDataSourceImpl, Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(exchangeQuoteDetailDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(response, "");
            return exchangeQuoteDetailDataSourceImpl.ColorUtils((List) response.body);
        }
        Intrinsics.checkNotNullParameter(exchangeQuoteDetailDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        Single<List<Quote>> singleColorUtils = exchangeQuoteDetailDataSourceImpl.ColorUtils((List) response.body);
        int i3 = 54 / 0;
        return singleColorUtils;
    }

    private Single<List<Quote>> ColorUtils(final List<SecurityListResponse> p0) {
        ArrayList arrayListEmptyList;
        int i;
        int i2 = 2 % 2;
        ExchangeQuoteService exchangeQuoteService = this.ColorUtilsCompanion;
        if (p0 != null) {
            List<SecurityListResponse> list = p0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String stock = ((SecurityListResponse) it.next()).getStock();
                if (stock == null) {
                    stock = "";
                }
                arrayList.add(stock);
            }
            arrayListEmptyList = arrayList;
            i = WakelockPlusApi + 89;
            ToggleMessage = i % 128;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
            i = ToggleMessage + 73;
            WakelockPlusApi = i % 128;
        }
        int i3 = i % 2;
        Single<Response<List<QuoteSnapshotResponse>>> singleSubscribeOn = exchangeQuoteService.ColorUtils(arrayListEmptyList).observeOn(this.IsEnabledMessage).subscribeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDetailDataSourceImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 97;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                SingleSource singleSourceColorUtilsCompanion = ExchangeQuoteDetailDataSourceImpl.ColorUtilsCompanion(this.IsEnabledMessage, p0, (Response) obj);
                int i7 = FlutterError + 109;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 98 / 0;
                }
                return singleSourceColorUtilsCompanion;
            }
        };
        Single singleFlatMap = singleSubscribeOn.flatMap(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeQuoteDetailDataSourceImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                SingleSource singleSourceIsEnabledMessage;
                int i4 = 2 % 2;
                int i5 = ColorUtils + 75;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    singleSourceIsEnabledMessage = ExchangeQuoteDetailDataSourceImpl.IsEnabledMessage(function1, obj);
                    int i6 = 17 / 0;
                } else {
                    singleSourceIsEnabledMessage = ExchangeQuoteDetailDataSourceImpl.IsEnabledMessage(function1, obj);
                }
                int i7 = ColorUtilsCompanion + 23;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    return singleSourceIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i4 = WakelockPlusApi + 123;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleFlatMap;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ToggleMessage + 29;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(ExchangeQuoteDetailDataSourceImpl exchangeQuoteDetailDataSourceImpl, List list, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangeQuoteDetailDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        List list2 = (List) response.body;
        if (list2 != null) {
            List<QuoteSnapshotResponse> list3 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (QuoteSnapshotResponse quoteSnapshotResponse : list3) {
                SecurityListResponse securityListResponse = null;
                Object obj = null;
                if (list != null) {
                    boolean z = false;
                    for (Object obj2 : list) {
                        int i4 = ToggleMessage + 69;
                        WakelockPlusApi = i4 % 128;
                        int i5 = i4 % 2;
                        if (!(!Intrinsics.areEqual(((SecurityListResponse) obj2).getStock(), quoteSnapshotResponse.getName()))) {
                            if (!(!z)) {
                                throw new IllegalArgumentException("Collection contains more than one matching element.");
                            }
                            obj = obj2;
                            z = true;
                        }
                    }
                    if (!z) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    securityListResponse = (SecurityListResponse) obj;
                }
                arrayList.add(Boolean.valueOf(exchangeQuoteDetailDataSourceImpl.IsEnabledMessageCompanion.add(QuoteSnapshotMapperKt.IsEnabledMessage(quoteSnapshotResponse, securityListResponse))));
            }
            int i6 = WakelockPlusApi + 85;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return Single.just(exchangeQuoteDetailDataSourceImpl.IsEnabledMessageCompanion);
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(function1, obj);
            throw null;
        }
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i3 = WakelockPlusApi + 81;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApi + 93;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtils(ExchangeQuoteDetailDataSourceImpl exchangeQuoteDetailDataSourceImpl, Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(exchangeQuoteDetailDataSourceImpl, response);
            throw null;
        }
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(exchangeQuoteDetailDataSourceImpl, response);
        int i3 = ToggleMessage + 75;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 57 / 0;
        }
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(ExchangeQuoteDetailDataSourceImpl exchangeQuoteDetailDataSourceImpl, List list, Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(exchangeQuoteDetailDataSourceImpl, list, response);
        int i4 = ToggleMessage + 3;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }
}
