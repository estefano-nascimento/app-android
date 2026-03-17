package br.com.xpinc.stock.trading.trade.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.trading.settings.data.StockTradingSettingsRepository;
import br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings;
import br.com.xpinc.stock.trading.trade.domain.model.StockTrade;
import com.appsamurai.storyly.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 52\u00020\u0001:\u00015BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0012H\u0016¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010$J#\u0010#\u001a\u00020&2\b\u0010\u0003\u001a\u0004\u0018\u00010&2\b\u0010\u0005\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b#\u0010(J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0012H\u0016¢\u0006\u0004\b*\u0010\u0015J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020)0+H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010*\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010.R\u0014\u0010#\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010/R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00100R\u0014\u0010!\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00101R\u0014\u0010\u0014\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00102R\u0014\u0010\u001e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00103R\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00104"}, d2 = {"Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractorImpl;", "Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractor;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p0", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "p1", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "p2", "Lbr/com/xpinc/stock/trading/settings/data/StockTradingSettingsRepository;", "p3", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p4", "Landroid/content/res/Resources;", "p5", "", "p6", "<init>", "(Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;Lbr/com/xpinc/stock/trading/settings/data/StockTradingSettingsRepository;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Landroid/content/res/Resources;Ljava/lang/String;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "ColorUtils", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "", "ToggleMessage", "()Z", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "WakelockPlusApiCompanion", "()Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "ColorUtilsCompanion", "", "FlutterError", "()V", "WakelockPlusApi", "", "", "(Ljava/lang/Double;Ljava/lang/Integer;)D", "Lbr/com/xpinc/stock/trading/trade/domain/model/StockTrade;", "IsEnabledMessage", "Lio/reactivex/Flowable;", "Messages_gKt", "()Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "Lbr/com/xpinc/stock/trading/settings/data/StockTradingSettingsRepository;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Landroid/content/res/Resources;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingInteractorImpl implements StockTradingInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ExchangeOrderDataSource FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ExchangeBookingDataSource IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CustomerCache ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Resources WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final StockTradingSettingsRepository ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i6);
        int i9 = (~(i | i4)) | i8;
        int i10 = (~(i4 | (~i6))) | (~((~i) | i7)) | i8;
        int i11 = i7 | i | i6;
        int i12 = i + i6 + i2 + (1050315579 * i5) + (2086215248 * i3);
        int i13 = i12 * i12;
        int i14 = (i * (-1156115713)) + 1671168000 + ((-1156115713) * i6) + ((-1856302338) * i9) + (i10 * 1856302338) + (1856302338 * i11) + (700186624 * i2) + ((-1303117824) * i5) + (314572800 * i3) + (431423488 * i13);
        int i15 = ((i * (-961373039)) - 1316831794) + (i6 * (-961373039)) + (i9 * (-990)) + (i10 * 990) + (i11 * 990) + (i2 * (-961372049)) + (i5 * 755842709) + (i3 * (-1858722640)) + (i13 * (-2040987648));
        int i16 = i14 + (i15 * i15 * 1361641472);
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? IsEnabledMessage(objArr) : ColorUtils(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public StockTradingInteractorImpl(ExchangeQuoteDataSource exchangeQuoteDataSource, ExchangeOrderDataSource exchangeOrderDataSource, ExchangeBookingDataSource exchangeBookingDataSource, StockTradingSettingsRepository stockTradingSettingsRepository, CustomerCache customerCache, Resources resources, String str) {
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeOrderDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeBookingDataSource, "");
        Intrinsics.checkNotNullParameter(stockTradingSettingsRepository, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = exchangeQuoteDataSource;
        this.FlutterError = exchangeOrderDataSource;
        this.IsEnabledMessageCompanion = exchangeBookingDataSource;
        this.ColorUtilsCompanion = stockTradingSettingsRepository;
        this.ColorUtils = customerCache;
        this.WakelockPlusApiCompanion = resources;
        this.WakelockPlusApi = str;
    }

    @Override // br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor
    public final Single<ConnectionResult> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<ConnectionResult> singleMessages_gKt = this.IsEnabledMessage.Messages_gKt();
        int i4 = ToggleMessage + 7;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleMessages_gKt;
    }

    @Override // br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor
    public final Completable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Completable completableColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
        int i3 = ToggleMessageCompanion + 101;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 64 / 0;
        }
        return completableColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor
    public final boolean ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage.IsEnabledMessage();
        }
        int i3 = 50 / 0;
        return this.IsEnabledMessage.IsEnabledMessage();
    }

    @Override // br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor
    public final Observable<StockExchangeConnectionStateResult> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.WakelockPlusApiCompanion();
        }
        int i3 = 74 / 0;
        return this.IsEnabledMessage.WakelockPlusApiCompanion();
    }

    @Override // br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor
    public final Single<StockTradingSettings> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            throw null;
        }
        Single<StockTradingSettings> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        int i3 = ToggleMessageCompanion + 45;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return singleColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.IsEnabledMessageCompanion();
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 33;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ColorUtilsCompanion();
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.ColorUtilsCompanion();
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        int i3 = ToggleMessageCompanion + 21;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 61 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        double dFlutterError;
        int iIntValue;
        Double d = (Double) objArr[1];
        Integer num = (Integer) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (num != null) {
                int i3 = ToggleMessageCompanion + 49;
                ToggleMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    num.intValue();
                    throw null;
                }
                iIntValue = num.intValue();
            } else {
                int i4 = ToggleMessageCompanion + 117;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                iIntValue = 2;
            }
            dFlutterError = KotlinExtensionsKt.FlutterError(dDoubleValue, iIntValue);
            int i6 = ToggleMessage + 87;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            dFlutterError = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        return Double.valueOf(dFlutterError);
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ToggleMessage + 7;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTradingInteractorImpl stockTradingInteractorImpl = (StockTradingInteractorImpl) objArr[0];
        int i = 2 % 2;
        Maybe<Quote> maybeColorUtilsCompanion = stockTradingInteractorImpl.IsEnabledMessage.ColorUtilsCompanion(stockTradingInteractorImpl.WakelockPlusApi);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.trade.domain.StockTradingInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                ColorUtilsCompanion = i3 % 128;
                Quote quote = (Quote) obj;
                Object[] objArr2 = new Object[1];
                if (i3 % 2 == 0) {
                    objArr2[0] = quote;
                    int iColorUtils = j.ColorUtils();
                    return (SingleSource) StockTradingInteractorImpl.ColorUtilsCompanion(-1258047477, j.ColorUtils(), j.ColorUtils(), iColorUtils, j.ColorUtils(), objArr2, 1258047480);
                }
                objArr2[0] = quote;
                int iColorUtils2 = j.ColorUtils();
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        SingleSource singleSourceFlatMapSingle = maybeColorUtilsCompanion.flatMapSingle(new Function() { // from class: br.com.xpinc.stock.trading.trade.domain.StockTradingInteractorImpl$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingInteractorImpl.ColorUtilsCompanion(function1, obj);
                    throw null;
                }
                SingleSource singleSourceColorUtilsCompanion = StockTradingInteractorImpl.ColorUtilsCompanion(function1, obj);
                int i4 = ColorUtilsCompanion + 43;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleSourceFlatMapSingle, "");
        int i2 = ToggleMessage + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleSourceFlatMapSingle;
    }

    private static final SingleSource FlutterError(final Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.stock.trading.trade.domain.StockTradingInteractorImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTrade stockTradeColorUtilsCompanion = StockTradingInteractorImpl.ColorUtilsCompanion(quote);
                int i5 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 26 / 0;
                }
                return stockTradeColorUtilsCompanion;
            }
        });
        int i2 = ToggleMessageCompanion + 119;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFromCallable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final StockTrade ColorUtils(Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        StockTrade stockTrade = new StockTrade(quote, null, null, null, 14, null);
        int i2 = ToggleMessageCompanion + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTrade;
    }

    private static final boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        ToggleMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            ((Boolean) function1.invoke(obj)).booleanValue();
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = ToggleMessageCompanion + 11;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return zBooleanValue;
        }
        obj2.hashCode();
        throw null;
    }

    private static final boolean IsEnabledMessage(StockTradingInteractorImpl stockTradingInteractorImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingInteractorImpl, "");
            Intrinsics.checkNotNullParameter(quote, "");
            Intrinsics.areEqual(quote.getName(), stockTradingInteractorImpl.WakelockPlusApi);
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingInteractorImpl, "");
        Intrinsics.checkNotNullParameter(quote, "");
        boolean zAreEqual = Intrinsics.areEqual(quote.getName(), stockTradingInteractorImpl.WakelockPlusApi);
        int i3 = ToggleMessageCompanion + 17;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 6 / 0;
        }
        return zAreEqual;
    }

    private static final StockTrade WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockTrade stockTrade = (StockTrade) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 51;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTrade;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor
    public final Flowable<StockTrade> Messages_gKt() {
        int i = 2 % 2;
        Flowable<Quote> flowableColorUtils = this.IsEnabledMessage.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.trade.domain.StockTradingInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.IsEnabledMessageCompanion, (Quote) obj};
                Boolean boolValueOf = Boolean.valueOf(((Boolean) StockTradingInteractorImpl.ColorUtilsCompanion(1068467066, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr, -1068467065)).booleanValue());
                int i5 = ColorUtilsCompanion + 53;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return boolValueOf;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable<Quote> flowableFilter = flowableColorUtils.filter(new Predicate() { // from class: br.com.xpinc.stock.trading.trade.domain.StockTradingInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 71;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return StockTradingInteractorImpl.FlutterError(function12, obj);
                }
                StockTradingInteractorImpl.FlutterError(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.trade.domain.StockTradingInteractorImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 93;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTrade stockTradeIsEnabledMessage = StockTradingInteractorImpl.IsEnabledMessage((Quote) obj);
                int i5 = FlutterError + 49;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return stockTradeIsEnabledMessage;
            }
        };
        Flowable map = flowableFilter.map(new Function() { // from class: br.com.xpinc.stock.trading.trade.domain.StockTradingInteractorImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function1 function13 = function12;
                if (i4 != 0) {
                    return StockTradingInteractorImpl.IsEnabledMessageCompanion(function13, obj);
                }
                StockTradingInteractorImpl.IsEnabledMessageCompanion(function13, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessage + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final StockTrade Messages_gKt(Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        StockTrade stockTrade = new StockTrade(quote, null, null, null, 14, null);
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTrade;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Quote quote = (Quote) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(quote);
        int i4 = ToggleMessage + 65;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return singleSourceFlutterError;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingInteractorImpl stockTradingInteractorImpl = (StockTradingInteractorImpl) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(stockTradingInteractorImpl, quote);
        int i4 = ToggleMessageCompanion + 63;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(zIsEnabledMessage);
        }
        int i5 = 79 / 0;
        return Boolean.valueOf(zIsEnabledMessage);
    }

    @Override // br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor
    public final double FlutterError(Double p0, Integer p1) {
        Object[] objArr = {this, p0, p1};
        return ((Double) ColorUtilsCompanion(-97420600, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr, 97420602)).doubleValue();
    }

    @Override // br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor
    public final Single<StockTrade> IsEnabledMessage() {
        Object[] objArr = {this};
        return (Single) ColorUtilsCompanion(1969801426, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr, -1969801426);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCodec + 5;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = ToggleMessage + 89;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ StockTrade ColorUtilsCompanion(Quote quote) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTrade stockTradeColorUtils = ColorUtils(quote);
        int i4 = ToggleMessage + 121;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return stockTradeColorUtils;
    }

    public static /* synthetic */ boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(function1, obj);
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
        int i5 = ToggleMessageCompanion + 99;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return zColorUtils;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(StockTradingInteractorImpl stockTradingInteractorImpl, Quote quote) {
        Object[] objArr = {stockTradingInteractorImpl, quote};
        return ((Boolean) ColorUtilsCompanion(1068467066, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr, -1068467065)).booleanValue();
    }

    public static /* synthetic */ StockTrade IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTrade stockTradeWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = ToggleMessage + 79;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradeWakelockPlusApi;
    }

    public static /* synthetic */ StockTrade IsEnabledMessage(Quote quote) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return Messages_gKt(quote);
        }
        Messages_gKt(quote);
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Quote quote) {
        Object[] objArr = {quote};
        return (SingleSource) ColorUtilsCompanion(-1258047477, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), objArr, 1258047480);
    }
}
