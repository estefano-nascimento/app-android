package br.com.xpinc.stock.commonsui.booking.domain;

import br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.model.Booking;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#R\u0011\u0010\u001f\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010$"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/domain/StockBookingInteractorImpl;", "Lbr/com/xpinc/stock/commonsui/booking/domain/StockBookingInteractor;", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "p0", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p1", "", "p2", "<init>", "(Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;Ljava/lang/String;)V", "Lio/reactivex/Flowable;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Booking;", "ToggleMessageCompanion", "()Lio/reactivex/Flowable;", "Lio/reactivex/Single;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "IsEnabledMessage", "", "IsEnabledMessageCompanion", "()Z", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "ColorUtils", "()Lio/reactivex/Observable;", "Lio/reactivex/Completable;", "Messages_gKt", "()Lio/reactivex/Completable;", "", "FlutterError", "()V", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockBookingInteractorImpl implements StockBookingInteractor {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final ExchangeBookingDataSource ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = i7 | i5;
        int i9 = (~i8) | (~(i7 | i6));
        int i10 = (~((~i6) | i7 | (~i5))) | (~(i | i5));
        int i11 = i + i5 + i2 + ((-540997959) * i3) + (162607451 * i4);
        int i12 = i11 * i11;
        int i13 = ((-612843245) * i) + 1723858944 + (1667710703 * i5) + (i9 * (-1007206674)) + (1007206674 * i8) + ((-1007206674) * i10) + ((-1620049920) * i2) + ((-672137216) * i3) + (483393536 * i4) + (377683968 * i12);
        int i14 = (i * 228155117) + 240245784 + (i5 * 228155665) + (i9 * 274) + (i8 * (-274)) + (i10 * 274) + (i2 * 228155391) + (i3 * (-329950905)) + (i4 * (-2026639707)) + (i12 * 159186944);
        if (i13 + (i14 * i14 * (-1451425792)) == 1) {
            return FlutterError(objArr);
        }
        StockBookingInteractorImpl stockBookingInteractorImpl = (StockBookingInteractorImpl) objArr[0];
        int i15 = 2 % 2;
        int i16 = FlutterError + 99;
        IsEnabledMessage = i16 % 128;
        int i17 = i16 % 2;
        Observable<StockExchangeConnectionState> observableToggleMessageCompanion = stockBookingInteractorImpl.IsEnabledMessage.ToggleMessageCompanion();
        int i18 = FlutterError + 125;
        IsEnabledMessage = i18 % 128;
        int i19 = i18 % 2;
        return observableToggleMessageCompanion;
    }

    @Inject
    public StockBookingInteractorImpl(ExchangeBookingDataSource exchangeBookingDataSource, ExchangeQuoteDataSource exchangeQuoteDataSource, String str) {
        Intrinsics.checkNotNullParameter(exchangeBookingDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = exchangeBookingDataSource;
        this.IsEnabledMessage = exchangeQuoteDataSource;
        this.FlutterError = str;
    }

    @Override // br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor
    public final Flowable<List<Booking>> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.ColorUtils();
            throw null;
        }
        Flowable<List<Booking>> flowableColorUtils = this.ColorUtils.ColorUtils();
        int i3 = FlutterError + 1;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 84 / 0;
        }
        return flowableColorUtils;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 31 / 0;
        return singleSource;
    }

    @Override // br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor
    public final Single<List<Booking>> ColorUtilsCompanion() {
        int i = 2 % 2;
        Completable completableFlutterError = this.ColorUtils.FlutterError();
        Maybe<List<Booking>> maybeIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(CollectionsKt.listOf(this.FlutterError));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = StockBookingInteractorImpl.IsEnabledMessageCompanion((List) obj);
                int i5 = ColorUtils + 57;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        };
        Single<List<Booking>> singleAndThen = completableFlutterError.andThen(maybeIsEnabledMessageCompanion.flatMapSingle(new Function() { // from class: br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    StockBookingInteractorImpl.IsEnabledMessage(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = StockBookingInteractorImpl.IsEnabledMessage(function1, obj);
                int i4 = IsEnabledMessage + 79;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceIsEnabledMessage;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(singleAndThen, "");
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return singleAndThen;
    }

    private static final SingleSource IsEnabledMessage(List list) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            Single.just(list);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        Single singleJust = Single.just(list);
        int i3 = IsEnabledMessage + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return singleJust;
    }

    @Override // br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor
    public final Single<ConnectionResult> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<ConnectionResult> singleMessages_gKt = this.IsEnabledMessage.Messages_gKt();
        int i4 = IsEnabledMessage + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleMessages_gKt;
    }

    @Override // br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage.IsEnabledMessage();
        }
        int i3 = 24 / 0;
        return this.IsEnabledMessage.IsEnabledMessage();
    }

    @Override // br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor
    public final Completable Messages_gKt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Completable completableFlutterError = this.ColorUtils.FlutterError();
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return completableFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessageCompanion();
        int i4 = FlutterError + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockBookingInteractorImpl stockBookingInteractorImpl = (StockBookingInteractorImpl) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            stockBookingInteractorImpl.ColorUtils.ColorUtilsCompanion();
            throw null;
        }
        stockBookingInteractorImpl.ColorUtils.ColorUtilsCompanion();
        int i3 = FlutterError + 19;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor
    public final void WakelockPlusApiCompanion() {
        ColorUtils(new Object[]{this}, 226038973, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), -226038972, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor
    public final Observable<StockExchangeConnectionState> ColorUtils() {
        return (Observable) ColorUtils(new Object[]{this}, 307582065, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), -307582065, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage());
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(function1, obj);
        }
        IsEnabledMessageCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(List list) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(list);
        }
        IsEnabledMessage(list);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
