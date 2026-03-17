package br.com.xpinc.stock.trading.stoptrading.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.exceptions.BadRequestException;
import br.com.xpinc.stock.commons.exceptions.OutdatedProfileException;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingSendStopOrderRequest;
import br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingSendStopOrderResponse;
import br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingStopTradeMapperKt;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopType;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.Date;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0083\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001c2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeRepositoryImpl;", "Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeRepository;", "Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeService;", "p0", "Landroid/content/SharedPreferences;", "p1", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p2", "<init>", "(Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeService;Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "p3", "", "p4", "Ljava/util/Date;", "p5", "p6", "p7", "p8", "p9", "p10", "Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;", "p11", "", "p12", "Lio/reactivex/Single;", "FlutterError", "(DLbr/com/xpinc/stock/exchange/domain/model/TradeModule;Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Lbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;DDLbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;Z)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeService;", "Landroid/content/SharedPreferences;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingStopTradeRepositoryImpl implements StockTradingStopTradeRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockTradingStopTradeService FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SharedPreferences ColorUtils;
    private final CustomerCache IsEnabledMessageCompanion;

    @Inject
    public StockTradingStopTradeRepositoryImpl(StockTradingStopTradeService stockTradingStopTradeService, SharedPreferences sharedPreferences, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(stockTradingStopTradeService, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.FlutterError = stockTradingStopTradeService;
        this.ColorUtils = sharedPreferences;
        this.IsEnabledMessageCompanion = customerCache;
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.data.StockTradingStopTradeRepository
    public final Single<String> FlutterError(double p0, TradeModule p1, OrderTimeInForce p2, Side p3, String p4, Date p5, String p6, Double p7, Double p8, double p9, double p10, StockTradingStopType p11, boolean p12) {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p6, "");
        Intrinsics.checkNotNullParameter(p11, "");
        StockTradingStopTradeService stockTradingStopTradeService = this.FlutterError;
        int i2 = (int) p0;
        int iColorUtilsCompanion = StockTradingStopTradeMapperKt.ColorUtilsCompanion(p1);
        int iIsEnabledMessageCompanion = StockTradingStopTradeMapperKt.IsEnabledMessageCompanion(p2);
        int iIsEnabledMessageCompanion2 = StockTradingStopTradeMapperKt.IsEnabledMessageCompanion(p3);
        if (p5 != null) {
            int i3 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                KotlinExtensionsKt.ColorUtilsCompanion(p5);
                throw null;
            }
            strColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(p5);
        } else {
            int i4 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            strColorUtilsCompanion = null;
        }
        Single<Response<StockTradingSendStopOrderResponse>> singleFlutterError = stockTradingStopTradeService.FlutterError(new StockTradingSendStopOrderRequest(i2, iColorUtilsCompanion, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2, p4, strColorUtilsCompanion, p10, null, p6, p7, p8, p9, p10, p9, StockTradingStopTradeMapperKt.ColorUtils(p11), p12, 128, null));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.stoptrading.data.StockTradingStopTradeRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 83;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                SingleSource singleSourceColorUtilsCompanion = StockTradingStopTradeRepositoryImpl.ColorUtilsCompanion((Response) obj);
                if (i8 != 0) {
                    int i9 = 1 / 0;
                }
                int i10 = ColorUtils + 45;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    return singleSourceColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFlatMap = singleFlutterError.flatMap(new Function() { // from class: br.com.xpinc.stock.trading.stoptrading.data.StockTradingStopTradeRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                SingleSource singleSourceIsEnabledMessageCompanion;
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 75;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    singleSourceIsEnabledMessageCompanion = StockTradingStopTradeRepositoryImpl.IsEnabledMessageCompanion(function1, obj);
                    int i8 = 87 / 0;
                } else {
                    singleSourceIsEnabledMessageCompanion = StockTradingStopTradeRepositoryImpl.IsEnabledMessageCompanion(function1, obj);
                }
                int i9 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        return singleFlatMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final SingleSource FlutterError(Response response) {
        Single singleJust;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        if (iCode == 200) {
            StockTradingSendStopOrderResponse stockTradingSendStopOrderResponse = (StockTradingSendStopOrderResponse) response.body;
            singleJust = Single.just(stockTradingSendStopOrderResponse != null ? stockTradingSendStopOrderResponse.getOrderId() : null);
            Intrinsics.checkNotNull(singleJust);
            int i2 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        } else if (iCode != 400) {
            int i4 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0 ? iCode == 412 : iCode == 3556) {
                singleJust = Single.error(new OutdatedProfileException(null, null, 3, null));
                Intrinsics.checkNotNull(singleJust);
            } else {
                singleJust = Single.error(new TimeoutException());
                Intrinsics.checkNotNull(singleJust);
            }
        } else {
            singleJust = Single.error(new BadRequestException(null, null, 3, null));
            Intrinsics.checkNotNull(singleJust);
        }
        return singleJust;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(response);
        }
        FlutterError(response);
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(function1, obj);
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        return singleSourceColorUtils;
    }
}
