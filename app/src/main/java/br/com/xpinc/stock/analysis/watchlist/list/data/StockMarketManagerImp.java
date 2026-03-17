package br.com.xpinc.stock.analysis.watchlist.list.data;

import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import com.google.android.gms.internal.measurement.zzbd;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\n\u0010\u0011R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/data/StockMarketManagerImp;", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/StockMarketManager;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p0", "<init>", "(Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;)V", "", "", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "ColorUtilsCompanion", "(Ljava/util/List;)Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "FlutterError", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "()Lio/reactivex/Observable;", "ColorUtils", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "", "Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockMarketManagerImp implements StockMarketManager {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<Quote> IsEnabledMessage;
    private final List<String> FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i5);
        int i9 = (~(i7 | i)) | i8 | (~(i5 | i));
        int i10 = (~(i7 | (~i))) | i8;
        int i11 = (~(i | i2)) | (~((~i5) | i2));
        int i12 = i2 + i5 + i6 + (929125522 * i4) + (1849324972 * i3);
        int i13 = i12 * i12;
        int i14 = (1419820811 * i2) + 1146290176 + ((-1462591364) * i5) + (i9 * 470851707) + (470851707 * i10) + ((-470851707) * i11) + ((-1933443072) * i6) + ((-291241984) * i4) + (1012400128 * i3) + ((-1810169856) * i13);
        int i15 = ((i2 * (-2058557531)) - 518432259) + (i5 * (-2058559676)) + (i9 * (-715)) + (i10 * (-715)) + (i11 * 715) + (i6 * (-2058558961)) + (i4 * 548722830) + (i3 * 1549712660) + (i13 * (-2087387136));
        int i16 = i14 + (i15 * i15 * (-343605248));
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public StockMarketManagerImp(ExchangeQuoteDataSource exchangeQuoteDataSource) {
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        this.ColorUtilsCompanion = exchangeQuoteDataSource;
        this.FlutterError = new ArrayList();
        this.IsEnabledMessage = new ArrayList();
    }

    private static final Publisher WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        Publisher publisher;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            publisher = (Publisher) function1.invoke(obj);
            int i3 = 14 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            publisher = (Publisher) function1.invoke(obj);
        }
        int i4 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
        return publisher;
    }

    private static final ConnectionResult WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ConnectionResult connectionResult = (ConnectionResult) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return connectionResult;
    }

    private static final ConnectionResult IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        ConnectionResult connectionResult = new ConnectionResult(false, null, th, 2, null);
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return connectionResult;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return publisher;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Flowable flowableAndThen;
        StockMarketManagerImp stockMarketManagerImp = (StockMarketManagerImp) objArr[0];
        ConnectionResult connectionResult = (ConnectionResult) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockMarketManagerImp, "");
        Intrinsics.checkNotNullParameter(connectionResult, "");
        if (!(!connectionResult.getConnected())) {
            flowableAndThen = Flowable.just(connectionResult);
            int i4 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                flowableAndThen = stockMarketManagerImp.ColorUtilsCompanion.ToggleMessage().andThen(Flowable.error(connectionResult.getThrowable()));
                int i7 = 33 / 0;
            } else {
                flowableAndThen = stockMarketManagerImp.ColorUtilsCompanion.ToggleMessage().andThen(Flowable.error(connectionResult.getThrowable()));
            }
        }
        Flowable flowable = flowableAndThen;
        int i8 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return flowable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Publisher IsEnabledMessage(final StockMarketManagerImp stockMarketManagerImp, Boolean bool) {
        Flowable flowableJust;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockMarketManagerImp, "");
            Intrinsics.checkNotNullParameter(bool, "");
            bool.booleanValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockMarketManagerImp, "");
        Intrinsics.checkNotNullParameter(bool, "");
        if (bool.booleanValue()) {
            flowableJust = Flowable.just(bool);
        } else {
            Flowable<ConnectionResult> flowable = stockMarketManagerImp.ColorUtilsCompanion.Messages_gKt().toFlowable();
            final StockMarketManagerImp$$ExternalSyntheticLambda5 stockMarketManagerImp$$ExternalSyntheticLambda5 = new StockMarketManagerImp$$ExternalSyntheticLambda5();
            Flowable<ConnectionResult> flowableOnErrorReturn = flowable.onErrorReturn(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda6
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 77;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    Function1 function1 = stockMarketManagerImp$$ExternalSyntheticLambda5;
                    if (i5 != 0) {
                        return StockMarketManagerImp.ColorUtilsCompanion(function1, obj2);
                    }
                    StockMarketManagerImp.ColorUtilsCompanion(function1, obj2);
                    throw null;
                }
            });
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda7
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 119;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        StockMarketManagerImp.ColorUtils(this.IsEnabledMessage, (ConnectionResult) obj2);
                        throw null;
                    }
                    Publisher publisherColorUtils = StockMarketManagerImp.ColorUtils(this.IsEnabledMessage, (ConnectionResult) obj2);
                    int i5 = FlutterError + 69;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return publisherColorUtils;
                }
            };
            flowableJust = flowableOnErrorReturn.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda8
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 55;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 != 0) {
                        StockMarketManagerImp.FlutterError(function1, obj2);
                        Object obj3 = null;
                        obj3.hashCode();
                        throw null;
                    }
                    Publisher publisherFlutterError = StockMarketManagerImp.FlutterError(function1, obj2);
                    int i5 = IsEnabledMessage + 35;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return publisherFlutterError;
                }
            }).timeout(20L, TimeUnit.SECONDS);
        }
        Flowable flowable2 = flowableJust;
        int i3 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 68 / 0;
        }
        return flowable2;
    }

    private static final Publisher FlutterError(final StockMarketManagerImp stockMarketManagerImp, final List list, Object obj) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockMarketManagerImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Completable completableFlutterError = stockMarketManagerImp.ColorUtilsCompanion.FlutterError(stockMarketManagerImp.FlutterError);
        Single<List<Quote>> singleSwitchIfEmpty = stockMarketManagerImp.ColorUtilsCompanion.IsEnabledMessageCompanion((List<String>) list).switchIfEmpty(Single.just(CollectionsKt.emptyList()));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtils = StockMarketManagerImp.ColorUtils(this.IsEnabledMessage, list, (List) obj2);
                int i5 = ColorUtilsCompanion + 47;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return listColorUtils;
                }
                throw null;
            }
        };
        Flowable flowableAndThen = completableFlutterError.andThen(singleSwitchIfEmpty.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    StockMarketManagerImp.ColorUtils(function1, obj2);
                    throw null;
                }
                List listColorUtils = StockMarketManagerImp.ColorUtils(function1, obj2);
                int i4 = IsEnabledMessage + 67;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return listColorUtils;
            }
        }).toFlowable());
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return flowableAndThen;
        }
        throw null;
    }

    private static final List WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i3 = 43 / 0;
        return list;
    }

    private static final List ColorUtilsCompanion(StockMarketManagerImp stockMarketManagerImp, List list, List list2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockMarketManagerImp, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(list2, "");
            stockMarketManagerImp.FlutterError.clear();
            stockMarketManagerImp.FlutterError.addAll(list);
            return list2;
        }
        Intrinsics.checkNotNullParameter(stockMarketManagerImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        stockMarketManagerImp.FlutterError.clear();
        stockMarketManagerImp.FlutterError.addAll(list);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Publisher) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i3 = 6 / 0;
        return publisher;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManager
    public final Flowable<List<Quote>> ColorUtilsCompanion(final List<String> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable flowable = Single.just(Boolean.valueOf(this.ColorUtilsCompanion.IsEnabledMessage())).toFlowable();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherColorUtilsCompanion = StockMarketManagerImp.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Boolean) obj);
                int i5 = IsEnabledMessage + 39;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return publisherColorUtilsCompanion;
            }
        };
        Flowable flowableFlatMap = flowable.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 123;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockMarketManagerImp.WakelockPlusApi(function1, obj);
                    throw null;
                }
                Publisher publisherWakelockPlusApi = StockMarketManagerImp.WakelockPlusApi(function1, obj);
                int i4 = ColorUtils + 81;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return publisherWakelockPlusApi;
            }
        }).flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.IsEnabledMessage, p0, obj};
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Object[] objArr2 = {this.IsEnabledMessage, p0, obj};
                Publisher publisher = (Publisher) StockMarketManagerImp.ColorUtilsCompanion(zzbd.IsEnabledMessageCompanion(), objArr2, 241384697, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -241384693, zzbd.IsEnabledMessageCompanion());
                int i4 = FlutterError + 27;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 83 / 0;
                }
                return publisher;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda12
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherFlutterError = StockMarketManagerImp.FlutterError(this.ColorUtilsCompanion, (List) obj);
                int i5 = IsEnabledMessageCompanion + 31;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return publisherFlutterError;
            }
        };
        Flowable<List<Quote>> flowableFlatMap2 = flowableFlatMap.flatMap(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherIsEnabledMessageCompanion = StockMarketManagerImp.IsEnabledMessageCompanion(function12, obj);
                int i5 = IsEnabledMessageCompanion + 57;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return publisherIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMap2, "");
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return flowableFlatMap2;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final List FlutterError(StockMarketManagerImp stockMarketManagerImp, Quote quote) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        Integer num = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockMarketManagerImp, "");
            Intrinsics.checkNotNullParameter(quote, "");
            Integer.valueOf(stockMarketManagerImp.IsEnabledMessage.indexOf(quote)).intValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockMarketManagerImp, "");
        Intrinsics.checkNotNullParameter(quote, "");
        Integer numValueOf = Integer.valueOf(stockMarketManagerImp.IsEnabledMessage.indexOf(quote));
        if (numValueOf.intValue() < 0) {
            int i3 = IsEnabledMessage + 53;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 37;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        } else {
            num = numValueOf;
        }
        if (num != null) {
            stockMarketManagerImp.IsEnabledMessage.set(num.intValue(), quote);
        }
        return CollectionsKt.toList(stockMarketManagerImp.IsEnabledMessage);
    }

    private static final Publisher ColorUtils(final StockMarketManagerImp stockMarketManagerImp, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockMarketManagerImp, "");
        Intrinsics.checkNotNullParameter(list, "");
        stockMarketManagerImp.IsEnabledMessage.clear();
        stockMarketManagerImp.IsEnabledMessage.addAll(list);
        stockMarketManagerImp.ColorUtilsCompanion.ColorUtilsCompanion();
        Flowable<Quote> flowableColorUtils = stockMarketManagerImp.ColorUtilsCompanion.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessage = StockMarketManagerImp.IsEnabledMessage(this.ColorUtilsCompanion, (Quote) obj);
                if (i4 != 0) {
                    int i5 = 17 / 0;
                }
                return listIsEnabledMessage;
            }
        };
        Flowable flowableStartWith = flowableColorUtils.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockMarketManagerImp.IsEnabledMessage(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                List listIsEnabledMessage = StockMarketManagerImp.IsEnabledMessage(function1, obj);
                int i4 = IsEnabledMessageCompanion + 37;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 / 0;
                }
                return listIsEnabledMessage;
            }
        }).startWith(list);
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return flowableStartWith;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManager
    public final Completable FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion.FlutterError(this.FlutterError);
        }
        this.ColorUtilsCompanion.FlutterError(this.FlutterError);
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManager
    public final Observable<StockExchangeConnectionState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Observable<StockExchangeConnectionState> observableToggleMessageCompanion = this.ColorUtilsCompanion.ToggleMessageCompanion();
        int i4 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return observableToggleMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockMarketManagerImp stockMarketManagerImp = (StockMarketManagerImp) objArr[0];
        List list = (List) objArr[1];
        Object obj = objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherFlutterError = FlutterError(stockMarketManagerImp, list, obj);
        int i4 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publisherFlutterError;
        }
        throw null;
    }

    private static final Publisher ToggleMessageCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (Publisher) ColorUtilsCompanion(zzbd.IsEnabledMessageCompanion(), objArr, -1554764320, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1554764320, zzbd.IsEnabledMessageCompanion());
    }

    private static final Publisher ColorUtilsCompanion(StockMarketManagerImp stockMarketManagerImp, ConnectionResult connectionResult) {
        Object[] objArr = {stockMarketManagerImp, connectionResult};
        return (Publisher) ColorUtilsCompanion(zzbd.IsEnabledMessageCompanion(), objArr, 1670338598, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1670338596, zzbd.IsEnabledMessageCompanion());
    }

    private static final Publisher ToggleMessage(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (Publisher) ColorUtilsCompanion(zzbd.IsEnabledMessageCompanion(), objArr, -2129787046, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 2129787047, zzbd.IsEnabledMessageCompanion());
    }

    private static final List Messages_gKt(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (List) ColorUtilsCompanion(zzbd.IsEnabledMessageCompanion(), objArr, -711080209, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 711080212, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Publisher WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return publisherWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ Publisher ColorUtils(StockMarketManagerImp stockMarketManagerImp, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {stockMarketManagerImp, connectionResult};
            return (Publisher) ColorUtilsCompanion(zzbd.IsEnabledMessageCompanion(), objArr, 1670338598, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1670338596, zzbd.IsEnabledMessageCompanion());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ List IsEnabledMessage(StockMarketManagerImp stockMarketManagerImp, Quote quote) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List listFlutterError = FlutterError(stockMarketManagerImp, quote);
        int i4 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 79 / 0;
        }
        return listFlutterError;
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCodec(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        List listWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        int i3 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return listWakelockPlusApiCodec;
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(StockMarketManagerImp stockMarketManagerImp, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIsEnabledMessage = IsEnabledMessage(stockMarketManagerImp, bool);
        int i4 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publisherIsEnabledMessage;
    }

    public static /* synthetic */ List ColorUtils(StockMarketManagerImp stockMarketManagerImp, List list, List list2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtilsCompanion = ColorUtilsCompanion(stockMarketManagerImp, list, list2);
        int i4 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listColorUtilsCompanion;
    }

    public static /* synthetic */ ConnectionResult ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanion(function1, obj);
            throw null;
        }
        ConnectionResult connectionResultWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i3 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 56 / 0;
        }
        return connectionResultWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Publisher FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisher = (Publisher) ColorUtilsCompanion(zzbd.IsEnabledMessageCompanion(), new Object[]{function1, obj}, -1554764320, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1554764320, zzbd.IsEnabledMessageCompanion());
        int i4 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(StockMarketManagerImp stockMarketManagerImp, List list, Object obj) {
        Object[] objArr = {stockMarketManagerImp, list, obj};
        return (Publisher) ColorUtilsCompanion(zzbd.IsEnabledMessageCompanion(), objArr, 241384697, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -241384693, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Publisher FlutterError(StockMarketManagerImp stockMarketManagerImp, List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherColorUtils = ColorUtils(stockMarketManagerImp, list);
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return publisherColorUtils;
    }

    public static /* synthetic */ ConnectionResult ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConnectionResult connectionResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(th);
        int i4 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return connectionResultIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {function1, obj};
            return (List) ColorUtilsCompanion(zzbd.IsEnabledMessageCompanion(), objArr, -711080209, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 711080212, zzbd.IsEnabledMessageCompanion());
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisher = (Publisher) ColorUtilsCompanion(zzbd.IsEnabledMessageCompanion(), new Object[]{function1, obj}, -2129787046, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 2129787047, zzbd.IsEnabledMessageCompanion());
        int i4 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }
}
