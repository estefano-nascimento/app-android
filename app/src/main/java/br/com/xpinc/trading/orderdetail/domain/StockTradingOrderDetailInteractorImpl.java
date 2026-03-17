package br.com.xpinc.trading.orderdetail.domain;

import android.content.res.Resources;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepository;
import br.com.xpinc.trading.orderdetail.data.model.QuoteDetailResponse;
import br.com.xpinc.trading.orderdetail.data.model.QuoteInfoResponse;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailCancelDialog;
import br.com.xpinc.widgets.tabbar.R;
import com.dynatrace.android.agent.Global;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Predicate;
import java.util.Arrays;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010\"J'\u0010\u0018\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010%JG\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020&2\u0006\u0010\t\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0018\u0010(JW\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u0003\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020&2\u0006\u0010\t\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010'\u001a\u00020)2\u0006\u0010*\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010,Ja\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020&2\u0006\u0010\t\u001a\u00020&2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010'\u001a\u00020)2\u0006\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010.R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010/R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00100R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00101R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00102R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00103"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractorImpl;", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;", "Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepository;", "p0", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p1", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p2", "Landroid/content/res/Resources;", "p3", "", "p4", "<init>", "(Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepository;Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Landroid/content/res/Resources;Ljava/lang/String;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "", "ColorUtils", "()Z", "Lio/reactivex/Maybe;", "IsEnabledMessage", "()Lio/reactivex/Maybe;", "Lio/reactivex/Flowable;", "ToggleMessageCompanion", "()Lio/reactivex/Flowable;", "", "FlutterError", "()V", "WakelockPlusApiCompanion", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailCancelDialog;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailCancelDialog;", "", "p5", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "", "p6", "p7", "(ILjava/lang/String;IILjava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "p8", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;DILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepository;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Landroid/content/res/Resources;", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderDetailInteractorImpl implements StockTradingOrderDetailInteractor {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Resources IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTradingOrderDetailRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~((~i6) | i2);
        int i8 = (~((~i2) | (~i))) | i7;
        int i9 = i2 | i;
        int i10 = i2 + i + i4 + ((-39394691) * i5) + ((-2104995841) * i3);
        int i11 = i10 * i10;
        int i12 = (i2 * (-1880913482)) + 198443008 + ((-1880913482) * i) + ((-1126725195) * i7) + (i8 * 1126725195) + (1126725195 * i9) + ((-754188288) * i4) + ((-1529085952) * i5) + ((-319553536) * i3) + ((-289079296) * i11);
        int i13 = ((i2 * 1773844906) - 1404835566) + (i * 1773844906) + (i7 * (-613)) + (i8 * 613) + (i9 * 613) + (i4 * 1773845519) + (i5 * 1055723859) + (i3 * 1996616689) + (i11 * (-1450508288));
        int i14 = i12 + (i13 * i13 * (-778371072));
        if (i14 != 1) {
            return i14 != 2 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
        }
        StockTradingOrderDetailInteractorImpl stockTradingOrderDetailInteractorImpl = (StockTradingOrderDetailInteractorImpl) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i15 = 2 % 2;
        int i16 = WakelockPlusApiCompanion + 69;
        ToggleMessageCompanion = i16 % 128;
        int i17 = i16 % 2;
        boolean zColorUtils = ColorUtils(stockTradingOrderDetailInteractorImpl, quote);
        int i18 = ToggleMessageCompanion + 19;
        WakelockPlusApiCompanion = i18 % 128;
        int i19 = i18 % 2;
        return Boolean.valueOf(zColorUtils);
    }

    @Inject
    public StockTradingOrderDetailInteractorImpl(StockTradingOrderDetailRepository stockTradingOrderDetailRepository, ExchangeQuoteDataSource exchangeQuoteDataSource, RemoteConfigRepository remoteConfigRepository, Resources resources, String str) {
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailRepository, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = stockTradingOrderDetailRepository;
        this.ColorUtilsCompanion = exchangeQuoteDataSource;
        this.FlutterError = remoteConfigRepository;
        this.IsEnabledMessageCompanion = resources;
        this.ColorUtils = str;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final Single<Quote> ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Quote> singleZip = Single.zip(this.IsEnabledMessage.IsEnabledMessageCompanion(p0), this.IsEnabledMessage.FlutterError(p0), new BiFunction() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {p0, (QuoteDetailResponse) obj, (QuoteInfoResponse) obj2};
                Quote quote = (Quote) StockTradingOrderDetailInteractorImpl.FlutterError(1349185531, -1349185531, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), objArr);
                int i5 = FlutterError + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return quote;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleZip, "");
        int i2 = WakelockPlusApiCompanion + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleZip;
    }

    private static final Quote IsEnabledMessageCompanion(String str, QuoteDetailResponse quoteDetailResponse, QuoteInfoResponse quoteInfoResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(quoteDetailResponse, "");
        Intrinsics.checkNotNullParameter(quoteInfoResponse, "");
        Double netChange = quoteInfoResponse.getNetChange();
        String strIsEnabledMessage = KotlinExtensionsKt.IsEnabledMessage(quoteInfoResponse.getNetChange());
        if (strIsEnabledMessage == null) {
            int i2 = WakelockPlusApiCompanion + 13;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            strIsEnabledMessage = Global.HYPHEN;
        }
        Quote quote = new Quote(null, null, null, null, netChange, strIsEnabledMessage, str, null, null, KotlinExtensionsKt.IsEnabledMessageCompanion(Double.valueOf(quoteInfoResponse.getLastPrice())), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, quoteInfoResponse.getTradeTime(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, quoteDetailResponse.getMinOrderQuantity(), quoteDetailResponse.getShortSecurity(), null, null, null, null, null, null, -134218353, 518143, null);
        int i4 = ToggleMessageCompanion + 45;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return quote;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final Single<ConnectionResult> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.Messages_gKt();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Single<ConnectionResult> singleMessages_gKt = this.ColorUtilsCompanion.Messages_gKt();
        int i3 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 12 / 0;
        }
        return singleMessages_gKt;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Completable completableToggleMessage;
        StockTradingOrderDetailInteractorImpl stockTradingOrderDetailInteractorImpl = (StockTradingOrderDetailInteractorImpl) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            completableToggleMessage = stockTradingOrderDetailInteractorImpl.ColorUtilsCompanion.ToggleMessage();
            int i3 = 9 / 0;
        } else {
            completableToggleMessage = stockTradingOrderDetailInteractorImpl.ColorUtilsCompanion.ToggleMessage();
        }
        int i4 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableToggleMessage;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 17;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return zIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final Maybe<Quote> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Maybe<Quote> maybeColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(this.ColorUtils);
        int i4 = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return maybeColorUtilsCompanion;
    }

    private static final boolean ColorUtils(StockTradingOrderDetailInteractorImpl stockTradingOrderDetailInteractorImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderDetailInteractorImpl, "");
            Intrinsics.checkNotNullParameter(quote, "");
            Intrinsics.areEqual(quote.getName(), stockTradingOrderDetailInteractorImpl.ColorUtils);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailInteractorImpl, "");
        Intrinsics.checkNotNullParameter(quote, "");
        boolean zAreEqual = Intrinsics.areEqual(quote.getName(), stockTradingOrderDetailInteractorImpl.ColorUtils);
        int i3 = WakelockPlusApiCompanion + 11;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return zAreEqual;
    }

    private static final boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = ToggleMessageCompanion + 53;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return zBooleanValue;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final Flowable<Quote> ToggleMessageCompanion() {
        int i = 2 % 2;
        Flowable<Quote> flowableColorUtils = this.ColorUtilsCompanion.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 119;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtils, (Quote) obj};
                Boolean boolValueOf = Boolean.valueOf(((Boolean) StockTradingOrderDetailInteractorImpl.FlutterError(1875084815, -1875084814, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), objArr)).booleanValue());
                int i5 = FlutterError + 57;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        Flowable<Quote> flowableFilter = flowableColorUtils.filter(new Predicate() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 47;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingOrderDetailInteractorImpl.IsEnabledMessage(function1, obj);
                    throw null;
                }
                boolean zIsEnabledMessage = StockTradingOrderDetailInteractorImpl.IsEnabledMessage(function1, obj);
                int i4 = ColorUtilsCompanion + 77;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return zIsEnabledMessage;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFilter, "");
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return flowableFilter;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
            throw null;
        }
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int i3 = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            int i3 = 1 / 0;
        }
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final StockTradingOrderDetailCancelDialog ColorUtils(String p0, String p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        String string = this.IsEnabledMessageCompanion.getString(br.com.xpinc.trading.orderdetail.R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = this.IsEnabledMessageCompanion.getString(br.com.xpinc.trading.orderdetail.R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String lowerCase = p0.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        String str = String.format(string2, Arrays.copyOf(new Object[]{p2, lowerCase, p1}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "");
        String string3 = this.IsEnabledMessageCompanion.getString(br.com.xpinc.trading.orderdetail.R.string.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.IsEnabledMessageCompanion.getString(br.com.xpinc.trading.orderdetail.R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        StockTradingOrderDetailCancelDialog stockTradingOrderDetailCancelDialog = new StockTradingOrderDetailCancelDialog(string, str, string3, string4);
        int i2 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDetailCancelDialog;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final Single<Boolean> ColorUtils(String p0, String p1, int p2, int p3, String p4, String p5) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p4, "");
            return this.IsEnabledMessage.IsEnabledMessage(p0, p1, p2, p3, p4, p5);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Single<Boolean> singleIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(p0, p1, p2, p3, p4, p5);
        int i3 = 6 / 0;
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final Single<Boolean> ColorUtilsCompanion(int p0, String p1, int p2, int p3, String p4, double p5, String p6, String p7) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p6, "");
        Single<Boolean> singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p0, p1, p2, p3, p4, p5, p6, p7);
        int i4 = WakelockPlusApiCompanion + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final Single<Boolean> ColorUtilsCompanion(String p0, String p1, int p2, int p3, String p4, double p5, int p6, String p7, String p8) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p7, "");
        Single<Boolean> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        int i4 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str = (String) objArr[0];
        QuoteDetailResponse quoteDetailResponse = (QuoteDetailResponse) objArr[1];
        QuoteInfoResponse quoteInfoResponse = (QuoteInfoResponse) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(str, quoteDetailResponse, quoteInfoResponse);
            throw null;
        }
        Quote quoteIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, quoteDetailResponse, quoteInfoResponse);
        int i3 = ToggleMessageCompanion + 1;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 75 / 0;
        }
        return quoteIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor
    public final Completable IsEnabledMessageCompanion() {
        Object[] objArr = {this};
        return (Completable) FlutterError(-453057770, 453057772, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), objArr);
    }

    public static /* synthetic */ boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(function1, obj);
        }
        FlutterError(function1, obj);
        throw null;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(StockTradingOrderDetailInteractorImpl stockTradingOrderDetailInteractorImpl, Quote quote) {
        Object[] objArr = {stockTradingOrderDetailInteractorImpl, quote};
        return ((Boolean) FlutterError(1875084815, -1875084814, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), objArr)).booleanValue();
    }

    public static /* synthetic */ Quote FlutterError(String str, QuoteDetailResponse quoteDetailResponse, QuoteInfoResponse quoteInfoResponse) {
        Object[] objArr = {str, quoteDetailResponse, quoteInfoResponse};
        return (Quote) FlutterError(1349185531, -1349185531, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), objArr);
    }
}
