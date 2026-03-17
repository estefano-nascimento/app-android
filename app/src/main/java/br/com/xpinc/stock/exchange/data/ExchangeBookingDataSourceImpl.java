package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.riskgenius.library.R;
import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import br.com.xpinc.stock.exchange.domain.ExchangeDataSource;
import br.com.xpinc.stock.exchange.domain.mapper.BookingMapperKt;
import br.com.xpinc.stock.exchange.domain.model.Booking;
import br.com.xpinc.stock.exchange.domain.model.BookingTopPriceBuySell;
import br.com.xpinc.stock.exchange.model.OfferBookEntity;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0016\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0016\u0010\u0019J\u000f\u0010\u0012\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0012\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\t\u0010\u001dR\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u001e\u0010\u0012\u001a\f\u0012\b\u0012\u0006*\u00020\b0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/domain/ExchangeDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "p0", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;)V", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/BookingTopPriceBuySell;", "IsEnabledMessage", "()Lio/reactivex/subjects/BehaviorSubject;", "Lio/reactivex/Flowable;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Booking;", "ColorUtils", "()Lio/reactivex/Flowable;", "", "Lio/reactivex/Maybe;", "IsEnabledMessageCompanion", "(Ljava/util/List;)Lio/reactivex/Maybe;", "Lio/reactivex/Single;", "", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lio/reactivex/Completable;", "()Lio/reactivex/Completable;", "", "()V", "ColorUtilsCompanion", "(Ljava/util/List;)Lbr/com/xpinc/stock/exchange/domain/model/BookingTopPriceBuySell;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "Lio/reactivex/subjects/BehaviorSubject;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeBookingDataSourceImpl extends ExchangeDataSource implements ExchangeBookingDataSource {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BehaviorSubject<BookingTopPriceBuySell> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ExchangeService IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = i2 | i7 | (~i6);
        int i9 = ~i2;
        int i10 = (~(i6 | i7)) | (~(i7 | i9));
        int i11 = i4 + i2 + i3 + ((-92689393) * i5) + (1942122663 * i);
        int i12 = i11 * i11;
        int i13 = (((-665130586) * i4) - 357761024) + ((-674687396) * i2) + (4778405 * i8) + (i9 * (-4778405)) + ((-4778405) * i10) + ((-669908992) * i3) + ((-1056047104) * i5) + ((-742522880) * i) + ((-592117760) * i12);
        int i14 = (i4 * 1048061654) + 1366922925 + (i2 * 1048062268) + (i8 * (-307)) + (i9 * StatusLine.HTTP_TEMP_REDIRECT) + (i10 * StatusLine.HTTP_TEMP_REDIRECT) + (i3 * 1048061961) + (i5 * 439444615) + (i * (-1279783457)) + (i12 * 173867008);
        switch (i13 + (i14 * i14 * (-1898250240))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return ToggleMessage(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    @Inject
    public ExchangeBookingDataSourceImpl(ExchangeService exchangeService) {
        Intrinsics.checkNotNullParameter(exchangeService, "");
        this.IsEnabledMessage = exchangeService;
        BehaviorSubject<BookingTopPriceBuySell> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        this.IsEnabledMessageCompanion = behaviorSubjectFlutterError;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return Boolean.valueOf(zBooleanValue);
        }
        int i5 = 24 / 0;
        return Boolean.valueOf(zBooleanValue);
    }

    private static final boolean IsEnabledMessageCompanion(ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangeBookingDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(pair, "");
        boolean z = !exchangeBookingDataSourceImpl.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i4 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource
    public final Flowable<List<Booking>> ColorUtils() {
        int i = 2 % 2;
        Flowable<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> flowableMessages_gKt = this.IsEnabledMessage.Messages_gKt();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(ExchangeBookingDataSourceImpl.ColorUtilsCompanion(this.FlutterError, (Pair) obj));
                int i5 = IsEnabledMessage + 89;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return boolValueOf;
                }
                throw null;
            }
        };
        Flowable<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> flowableFilter = flowableMessages_gKt.filter(new Predicate() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 67;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                boolean zIsEnabledMessage = ExchangeBookingDataSourceImpl.IsEnabledMessage(function1, obj);
                int i5 = ColorUtilsCompanion + 109;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return zIsEnabledMessage;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessage = ExchangeBookingDataSourceImpl.IsEnabledMessage(this.ColorUtils, (Pair) obj);
                int i5 = ColorUtilsCompanion + 3;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return listIsEnabledMessage;
            }
        };
        Flowable map = flowableFilter.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda15
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function1 function13 = function12;
                if (i4 != 0) {
                    return ExchangeBookingDataSourceImpl.WakelockPlusApi(function13, obj);
                }
                ExchangeBookingDataSourceImpl.WakelockPlusApi(function13, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl = (ExchangeBookingDataSourceImpl) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(exchangeBookingDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(pair, "");
            List<Booking> listIsEnabledMessageCompanion = BookingMapperKt.IsEnabledMessageCompanion((Pair<? extends List<OfferBookEntity>, ? extends List<OfferBookEntity>>) pair);
            exchangeBookingDataSourceImpl.IsEnabledMessageCompanion.onNext(IsEnabledMessage(listIsEnabledMessageCompanion));
            return listIsEnabledMessageCompanion;
        }
        Intrinsics.checkNotNullParameter(exchangeBookingDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(pair, "");
        exchangeBookingDataSourceImpl.IsEnabledMessageCompanion.onNext(IsEnabledMessage(BookingMapperKt.IsEnabledMessageCompanion((Pair<? extends List<OfferBookEntity>, ? extends List<OfferBookEntity>>) pair)));
        throw null;
    }

    private static final void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeBookingDataSourceImpl, "");
        exchangeBookingDataSourceImpl.IsEnabledMessageCompanion.onNext(new BookingTopPriceBuySell(null, null, null, null, 15, null));
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        boolean z = false;
        Pair pair = (Pair) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        if (!(!((Collection) pair.getFirst()).isEmpty()) || ((Collection) pair.getSecond()).isEmpty()) {
            int i4 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            z = true;
        }
        int i6 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return Boolean.valueOf(z);
    }

    private static final boolean _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final List ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource
    public final Maybe<List<Booking>> IsEnabledMessageCompanion(List<String> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Maybe<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> maybeIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda16
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    return ExchangeBookingDataSourceImpl.FlutterError(exchangeBookingDataSourceImpl);
                }
                ExchangeBookingDataSourceImpl.FlutterError(exchangeBookingDataSourceImpl);
                throw null;
            }
        };
        Maybe<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> maybeDoOnSubscribe = maybeIsEnabledMessageCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda17
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 19;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    ExchangeBookingDataSourceImpl.FlutterError(new Object[]{function1, obj}, R.drawable.ColorUtils(), -1803313005, R.drawable.ColorUtils(), 1803313008, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                } else {
                    ExchangeBookingDataSourceImpl.FlutterError(new Object[]{function1, obj}, R.drawable.ColorUtils(), -1803313005, R.drawable.ColorUtils(), 1803313008, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean zIsEnabledMessage = ExchangeBookingDataSourceImpl.IsEnabledMessage((Pair) obj);
                if (i4 != 0) {
                    return Boolean.valueOf(zIsEnabledMessage);
                }
                Boolean.valueOf(zIsEnabledMessage);
                throw null;
            }
        };
        Maybe<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> maybeFilter = maybeDoOnSubscribe.filter(new Predicate() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    ExchangeBookingDataSourceImpl.ColorUtilsCompanion(function12, obj);
                    throw null;
                }
                boolean zColorUtilsCompanion = ExchangeBookingDataSourceImpl.ColorUtilsCompanion(function12, obj);
                int i4 = ColorUtilsCompanion + 85;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return zColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listFlutterError = ExchangeBookingDataSourceImpl.FlutterError(this.ColorUtils, (Pair) obj);
                int i5 = IsEnabledMessageCompanion + 105;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return listFlutterError;
            }
        };
        Maybe map = maybeFilter.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                List list = (List) ExchangeBookingDataSourceImpl.FlutterError(new Object[]{function13, obj}, R.drawable.ColorUtils(), -217336917, R.drawable.ColorUtils(), 217336918, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                int i4 = IsEnabledMessageCompanion + 27;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return list;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl = (ExchangeBookingDataSourceImpl) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(exchangeBookingDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(pair, "");
            List<Booking> listIsEnabledMessageCompanion = BookingMapperKt.IsEnabledMessageCompanion((Pair<? extends List<OfferBookEntity>, ? extends List<OfferBookEntity>>) pair);
            exchangeBookingDataSourceImpl.IsEnabledMessageCompanion.onNext(IsEnabledMessage(listIsEnabledMessageCompanion));
            return listIsEnabledMessageCompanion;
        }
        Intrinsics.checkNotNullParameter(exchangeBookingDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(pair, "");
        exchangeBookingDataSourceImpl.IsEnabledMessageCompanion.onNext(IsEnabledMessage(BookingMapperKt.IsEnabledMessageCompanion((Pair<? extends List<OfferBookEntity>, ? extends List<OfferBookEntity>>) pair)));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean Messages_gKt(Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        boolean z = !((Collection) pair.getFirst()).isEmpty();
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
        return z;
    }

    private static final boolean WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final Double WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Double d = (Double) function1.invoke(obj);
        int i3 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return d;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource
    public final Single<Double> FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Maybe<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> maybeIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(CollectionsKt.listOf(p0));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(ExchangeBookingDataSourceImpl.FlutterError((Pair) obj));
                if (i4 == 0) {
                    int i5 = 53 / 0;
                }
                return boolValueOf;
            }
        };
        Maybe<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> maybeFilter = maybeIsEnabledMessageCompanion.filter(new Predicate() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                boolean zWakelockPlusApiCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    zWakelockPlusApiCompanion = ExchangeBookingDataSourceImpl.WakelockPlusApiCompanion(function1, obj);
                    int i4 = 12 / 0;
                } else {
                    zWakelockPlusApiCompanion = ExchangeBookingDataSourceImpl.WakelockPlusApiCompanion(function1, obj);
                }
                int i5 = FlutterError + 83;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return zWakelockPlusApiCompanion;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                FlutterError = i3 % 128;
                Pair pair = (Pair) obj;
                Object[] objArr = new Object[1];
                if (i3 % 2 != 0) {
                    objArr[0] = pair;
                    int iColorUtils = R.drawable.ColorUtils();
                    return (Double) ExchangeBookingDataSourceImpl.FlutterError(objArr, R.drawable.ColorUtils(), -1239618311, R.drawable.ColorUtils(), 1239618316, R.drawable.ColorUtils(), iColorUtils);
                }
                objArr[0] = pair;
                int iColorUtils2 = R.drawable.ColorUtils();
                throw null;
            }
        };
        Single<Double> single = maybeFilter.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda11
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Double dFlutterError = ExchangeBookingDataSourceImpl.FlutterError(function12, obj);
                int i5 = FlutterError + 23;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return dFlutterError;
            }
        }).toSingle();
        Intrinsics.checkNotNullExpressionValue(single, "");
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return single;
        }
        throw null;
    }

    private static final Double ToggleMessage(Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Double price = ((OfferBookEntity) CollectionsKt.first((List) pair.getFirst())).getPrice();
        Intrinsics.checkNotNull(price);
        int i4 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return price;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(zBooleanValue);
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean WakelockPlusApi(Pair pair) {
        boolean zIsEmpty;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pair, "");
            zIsEmpty = ((Collection) pair.getSecond()).isEmpty();
        } else {
            Intrinsics.checkNotNullParameter(pair, "");
            zIsEmpty = !((Collection) pair.getSecond()).isEmpty();
        }
        int i3 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 20 / 0;
        }
        return zIsEmpty;
    }

    private static final Double ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Double d = (Double) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    private static final Double WakelockPlusApiCompanion(Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pair, "");
            Double price = ((OfferBookEntity) CollectionsKt.first((List) pair.getSecond())).getPrice();
            Intrinsics.checkNotNull(price);
            return price;
        }
        Intrinsics.checkNotNullParameter(pair, "");
        Intrinsics.checkNotNull(((OfferBookEntity) CollectionsKt.first((List) pair.getSecond())).getPrice());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource
    public final Completable FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Completable completableToggleMessage = this.IsEnabledMessage.ToggleMessage();
        int i4 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return completableToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.domain.ExchangeListeners
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.WakelockPlusApiCompanioncodec2();
        int i4 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.exchange.domain.ExchangeListeners
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.WakelockPlusApiCodec();
        int i4 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static BookingTopPriceBuySell IsEnabledMessage(List<Booking> p0) {
        int i = 2 % 2;
        BookingTopPriceBuySell bookingTopPriceBuySell = new BookingTopPriceBuySell(((Booking) CollectionsKt.first((List) p0)).getBuyPrice(), ((Booking) CollectionsKt.first((List) p0)).getSellPrice(), ((Booking) CollectionsKt.first((List) p0)).getBuyPriceDouble(), ((Booking) CollectionsKt.first((List) p0)).getSellPriceDouble());
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return bookingTopPriceBuySell;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Pair pair = (Pair) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessage(pair);
        }
        ToggleMessage(pair);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback(function1, obj);
        int i4 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsCallbackDefault(function1, obj);
            throw null;
        }
        List listICustomTabsCallbackDefault = ICustomTabsCallbackDefault(function1, obj);
        int i3 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return listICustomTabsCallbackDefault;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource
    public final BehaviorSubject<BookingTopPriceBuySell> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List ToggleMessage(ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl, Pair pair) {
        return (List) FlutterError(new Object[]{exchangeBookingDataSourceImpl, pair}, R.drawable.ColorUtils(), -1024187232, R.drawable.ColorUtils(), 1024187238, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    private static final boolean ToggleMessageCompanion(Pair pair) {
        return ((Boolean) FlutterError(new Object[]{pair}, R.drawable.ColorUtils(), 1734113245, R.drawable.ColorUtils(), -1734113241, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
    }

    private static final List ColorUtils(ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl, Pair pair) {
        return (List) FlutterError(new Object[]{exchangeBookingDataSourceImpl, pair}, R.drawable.ColorUtils(), 845843290, R.drawable.ColorUtils(), -845843283, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    private static final boolean WakelockPlusApiCodec(Function1 function1, Object obj) {
        return ((Boolean) FlutterError(new Object[]{function1, obj}, R.drawable.ColorUtils(), 975379638, R.drawable.ColorUtils(), -975379638, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
    }

    private static final boolean ToggleMessageCompanion(Function1 function1, Object obj) {
        return ((Boolean) FlutterError(new Object[]{function1, obj}, R.drawable.ColorUtils(), 512778120, R.drawable.ColorUtils(), -512778118, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(exchangeBookingDataSourceImpl, pair);
        int i4 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Double ColorUtilsCompanion(Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double dWakelockPlusApiCompanion = WakelockPlusApiCompanion(pair);
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return dWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Double ColorUtils(Pair pair) {
        return (Double) FlutterError(new Object[]{pair}, R.drawable.ColorUtils(), -1239618311, R.drawable.ColorUtils(), 1239618316, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApi(pair);
        }
        WakelockPlusApi(pair);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(exchangeBookingDataSourceImpl);
        int i4 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return zWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ List WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return listWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ List FlutterError(ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List list = (List) FlutterError(new Object[]{exchangeBookingDataSourceImpl, pair}, R.drawable.ColorUtils(), -1024187232, R.drawable.ColorUtils(), 1024187238, R.drawable.ColorUtils(), R.drawable.ColorUtils());
        int i3 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return list;
    }

    public static /* synthetic */ Double Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double dArtificialStackFrames = ArtificialStackFrames(function1, obj);
        if (i3 != 0) {
            int i4 = 66 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return dArtificialStackFrames;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) FlutterError(new Object[]{function1, obj}, R.drawable.ColorUtils(), 512778120, R.drawable.ColorUtils(), -512778118, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
        int i4 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ((Boolean) FlutterError(new Object[]{function1, obj}, R.drawable.ColorUtils(), 975379638, R.drawable.ColorUtils(), -975379638, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
        }
        ((Boolean) FlutterError(new Object[]{function1, obj}, R.drawable.ColorUtils(), 975379638, R.drawable.ColorUtils(), -975379638, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
        throw null;
    }

    public static /* synthetic */ List IsEnabledMessage(ExchangeBookingDataSourceImpl exchangeBookingDataSourceImpl, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = exchangeBookingDataSourceImpl;
            objArr[1] = pair;
            int iColorUtils = R.drawable.ColorUtils();
            throw null;
        }
        objArr[0] = exchangeBookingDataSourceImpl;
        objArr[1] = pair;
        int iColorUtils2 = R.drawable.ColorUtils();
        List list = (List) FlutterError(objArr, R.drawable.ColorUtils(), 845843290, R.drawable.ColorUtils(), -845843283, R.drawable.ColorUtils(), iColorUtils2);
        int i3 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessage(Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) FlutterError(new Object[]{pair}, R.drawable.ColorUtils(), 1734113245, R.drawable.ColorUtils(), -1734113241, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
        int i4 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return zBooleanValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Double FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Double dWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i3 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 12 / 0;
        }
        return dWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z_BOUNDARY = _BOUNDARY(function1, obj);
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        return z_BOUNDARY;
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        return (List) FlutterError(new Object[]{function1, obj}, R.drawable.ColorUtils(), -217336917, R.drawable.ColorUtils(), 217336918, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public static /* synthetic */ boolean FlutterError(Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zMessages_gKt = Messages_gKt(pair);
        int i4 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zMessages_gKt;
    }
}
