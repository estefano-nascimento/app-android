package br.com.xpinc.stock.trading.simpletrading.data;

import br.com.xpinc.stock.commons.exceptions.BadRequestException;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderRequest;
import br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderResponse;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JW\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeRepositoryImpl;", "Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeRepository;", "Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeService;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeService;)V", "", "", "p1", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "p2", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "p3", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "p4", "Ljava/util/Date;", "p5", "p6", "p7", "Lio/reactivex/Single;", "ColorUtilsCompanion", "(Ljava/lang/String;DLbr/com/xpinc/stock/exchange/domain/model/TradeModule;Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Lbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/util/Date;DLjava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingSimpleTradeRepositoryImpl implements StockTradingSimpleTradeRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockTradingSimpleTradeService ColorUtilsCompanion;

    @Inject
    public StockTradingSimpleTradeRepositoryImpl(StockTradingSimpleTradeService stockTradingSimpleTradeService) {
        Intrinsics.checkNotNullParameter(stockTradingSimpleTradeService, "");
        this.ColorUtilsCompanion = stockTradingSimpleTradeService;
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = FlutterError + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.simpletrading.data.StockTradingSimpleTradeRepository
    public final Single<String> ColorUtilsCompanion(String p0, double p1, TradeModule p2, OrderTimeInForce p3, Side p4, Date p5, double p6, String p7) {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p7, "");
        StockTradingSimpleTradeService stockTradingSimpleTradeService = this.ColorUtilsCompanion;
        SendOrderRequest.Companion companion = SendOrderRequest.INSTANCE;
        int iColorUtilsCompanion = SendOrderRequest.Companion.ColorUtilsCompanion(p2);
        SendOrderRequest.Companion companion2 = SendOrderRequest.INSTANCE;
        int iIsEnabledMessageCompanion = SendOrderRequest.Companion.IsEnabledMessageCompanion(p3);
        SendOrderRequest.Companion companion3 = SendOrderRequest.INSTANCE;
        int iIsEnabledMessageCompanion2 = SendOrderRequest.Companion.IsEnabledMessageCompanion(p4);
        if (p5 != null) {
            int i4 = IsEnabledMessage + 91;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                strColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(p5);
                int i5 = 74 / 0;
            } else {
                strColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(p5);
            }
        } else {
            strColorUtilsCompanion = null;
        }
        Single<Response<SendOrderResponse>> singleFlutterError = stockTradingSimpleTradeService.FlutterError(new SendOrderRequest(p0, p1, iColorUtilsCompanion, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2, strColorUtilsCompanion, p6, p7, null, 256, null));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.simpletrading.data.StockTradingSimpleTradeRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 73;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = StockTradingSimpleTradeRepositoryImpl.IsEnabledMessageCompanion((Response) obj);
                int i9 = ColorUtils + 13;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 42 / 0;
                }
                return singleSourceIsEnabledMessageCompanion;
            }
        };
        Single singleFlatMap = singleFlutterError.flatMap(new Function() { // from class: br.com.xpinc.stock.trading.simpletrading.data.StockTradingSimpleTradeRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 47;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    StockTradingSimpleTradeRepositoryImpl.ColorUtils(function1, obj);
                    throw null;
                }
                SingleSource singleSourceColorUtils = StockTradingSimpleTradeRepositoryImpl.ColorUtils(function1, obj);
                int i8 = ColorUtils + 7;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return singleSourceColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i6 = IsEnabledMessage + 123;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 95 / 0;
        }
        return singleFlatMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final SingleSource ColorUtilsCompanion(Response response) {
        Single singleJust;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        String orderId = null;
        if (iCode == 200) {
            SendOrderResponse sendOrderResponse = (SendOrderResponse) response.body;
            if (sendOrderResponse != null) {
                int i2 = FlutterError + 47;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    sendOrderResponse.getOrderId();
                    orderId.hashCode();
                    throw null;
                }
                orderId = sendOrderResponse.getOrderId();
                int i3 = FlutterError + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
            singleJust = Single.just(orderId);
            Intrinsics.checkNotNull(singleJust);
        } else if (iCode != 400) {
            singleJust = Single.error(new TimeoutException());
            Intrinsics.checkNotNull(singleJust);
        } else {
            singleJust = Single.error(new BadRequestException(null, null, 3, null));
            Intrinsics.checkNotNull(singleJust);
        }
        return singleJust;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(response);
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        int i5 = IsEnabledMessage + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return singleSourceColorUtilsCompanion;
        }
        throw null;
    }
}
