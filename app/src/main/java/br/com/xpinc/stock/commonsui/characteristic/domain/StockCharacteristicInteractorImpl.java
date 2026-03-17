package br.com.xpinc.stock.commonsui.characteristic.domain;

import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/domain/StockCharacteristicInteractorImpl;", "Lbr/com/xpinc/stock/commonsui/characteristic/domain/StockCharacteristicInteractor;", "", "p0", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p1", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p2", "<init>", "(Ljava/lang/String;Lio/reactivex/subjects/BehaviorSubject;Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;)V", "Lio/reactivex/Single;", "ColorUtils", "()Lio/reactivex/Single;", "Lio/reactivex/Observable;", "IsEnabledMessage", "()Lio/reactivex/Observable;", "", "IsEnabledMessageCompanion", "()V", "FlutterError", "Ljava/lang/String;", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockCharacteristicInteractorImpl implements StockCharacteristicInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> IsEnabledMessageCompanion;
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource ColorUtilsCompanion;

    @Inject
    public StockCharacteristicInteractorImpl(String str, BehaviorSubject<Quote> behaviorSubject, ExchangeQuoteDataSource exchangeQuoteDataSource) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = behaviorSubject;
        this.ColorUtilsCompanion = exchangeQuoteDataSource;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.stock.commonsui.characteristic.domain.StockCharacteristicInteractor
    public final Single<Quote> ColorUtils() {
        int i = 2 % 2;
        Maybe<Quote> maybeColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commonsui.characteristic.domain.StockCharacteristicInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                ColorUtilsCompanion = i3 % 128;
                Quote quote = (Quote) obj;
                if (i3 % 2 != 0) {
                    StockCharacteristicInteractorImpl.IsEnabledMessage(quote);
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = StockCharacteristicInteractorImpl.IsEnabledMessage(quote);
                int i4 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleSourceIsEnabledMessage;
                }
                throw null;
            }
        };
        Single singleFlatMapSingle = maybeColorUtilsCompanion.flatMapSingle(new Function() { // from class: br.com.xpinc.stock.commonsui.characteristic.domain.StockCharacteristicInteractorImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = StockCharacteristicInteractorImpl.ColorUtils(function1, obj);
                int i5 = IsEnabledMessageCompanion + 97;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMapSingle, "");
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMapSingle;
    }

    private static final SingleSource IsEnabledMessageCompanion(Quote quote) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(quote, "");
            return Single.just(quote);
        }
        Intrinsics.checkNotNullParameter(quote, "");
        Single.just(quote);
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.characteristic.domain.StockCharacteristicInteractor
    public final Observable<Quote> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        BehaviorSubject<Quote> behaviorSubject = this.IsEnabledMessageCompanion;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.characteristic.domain.StockCharacteristicInteractor
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        int i3 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 23 / 0;
        }
    }

    @Override // br.com.xpinc.stock.commonsui.characteristic.domain.StockCharacteristicInteractor
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Quote quote) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(quote);
        }
        IsEnabledMessageCompanion(quote);
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        int i3 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 34 / 0;
        }
        return singleSourceFlutterError;
    }
}
