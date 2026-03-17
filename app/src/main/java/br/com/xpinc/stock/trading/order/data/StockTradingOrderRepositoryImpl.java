package br.com.xpinc.stock.trading.order.data;

import br.com.xpinc.stock.commons.exceptions.BadRequestException;
import br.com.xpinc.stock.commons.exceptions.UnauthorizedException;
import br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt;
import br.com.xpinc.stock.trading.order.data.StockTradingOrderService;
import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderResponse;
import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderResponseMapperKt;
import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse;
import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderTermCountResponse;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrder;
import io.flutter.plugins.webviewflutter.ResultCompat;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\f\u0012\b\u0012\u0006*\u00020\n0\n0\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0016¢\u0006\u0004\b\r\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderRepositoryImpl;", "Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderRepository;", "Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderService;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderService;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrder;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "", "ColorUtils", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderSseAuthResponse;", "IsEnabledMessage", "Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderRepositoryImpl implements StockTradingOrderRepository {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockTradingOrderService ColorUtils;

    @Inject
    public StockTradingOrderRepositoryImpl(StockTradingOrderService stockTradingOrderService) {
        Intrinsics.checkNotNullParameter(stockTradingOrderService, "");
        this.ColorUtils = stockTradingOrderService;
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = FlutterError + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.data.StockTradingOrderRepository
    public final Single<StockTradingOrder> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single singleIsEnabledMessageCompanion$default = StockTradingOrderService.DefaultImpls.IsEnabledMessageCompanion$default(this.ColorUtils, null, 1, null);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.data.StockTradingOrderRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                StockTradingOrderResponse stockTradingOrderResponse = (StockTradingOrderResponse) obj;
                Object[] objArr = new Object[1];
                if (i3 % 2 == 0) {
                    objArr[0] = stockTradingOrderResponse;
                    int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
                    int iIsEnabledMessage2 = ResultCompat.Companion.IsEnabledMessage();
                    obj2.hashCode();
                    throw null;
                }
                objArr[0] = stockTradingOrderResponse;
                int iIsEnabledMessage3 = ResultCompat.Companion.IsEnabledMessage();
                int iIsEnabledMessage4 = ResultCompat.Companion.IsEnabledMessage();
                SingleSource singleSource = (SingleSource) StockTradingOrderRepositoryImpl.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), iIsEnabledMessage4, objArr, iIsEnabledMessage3, 1354812955, -1354812954);
                int i4 = ColorUtils + 87;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleSource;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Single<StockTradingOrder> singleFlatMap = singleIsEnabledMessageCompanion$default.flatMap(new Function() { // from class: br.com.xpinc.stock.trading.order.data.StockTradingOrderRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StockTradingOrderRepositoryImpl.ColorUtilsCompanion(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceColorUtilsCompanion = StockTradingOrderRepositoryImpl.ColorUtilsCompanion(function1, obj);
                int i4 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleSourceColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFlatMap;
        }
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(StockTradingOrderResponse stockTradingOrderResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderResponse, "");
        Single singleJust = Single.just(StockTradingOrderResponseMapperKt.FlutterError(stockTradingOrderResponse));
        int i4 = FlutterError + 47;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return singleJust;
        }
        throw null;
    }

    private static final Integer IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Integer num = (Integer) function1.invoke(obj);
        int i3 = FlutterError + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return num;
    }

    @Override // br.com.xpinc.stock.trading.order.data.StockTradingOrderRepository
    public final Single<Integer> ColorUtils() {
        int i = 2 % 2;
        Single<StockTradingOrderTermCountResponse> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.data.StockTradingOrderRepositoryImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Integer numIsEnabledMessage = StockTradingOrderRepositoryImpl.IsEnabledMessage((StockTradingOrderTermCountResponse) obj);
                int i5 = FlutterError + 5;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return numIsEnabledMessage;
                }
                throw null;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.trading.order.data.StockTradingOrderRepositoryImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {function1, obj};
                    int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
                    throw null;
                }
                Object[] objArr2 = {function1, obj};
                int iIsEnabledMessage2 = ResultCompat.Companion.IsEnabledMessage();
                Integer num = (Integer) StockTradingOrderRepositoryImpl.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), objArr2, iIsEnabledMessage2, -1825735503, 1825735503);
                int i4 = IsEnabledMessageCompanion + 7;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 0 / 0;
                }
                return num;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingOrderTermCountResponse stockTradingOrderTermCountResponse = (StockTradingOrderTermCountResponse) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderTermCountResponse, "");
            Integer.valueOf(stockTradingOrderTermCountResponse.getCount());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderTermCountResponse, "");
        Integer numValueOf = Integer.valueOf(stockTradingOrderTermCountResponse.getCount());
        int i3 = FlutterError + 27;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 25 / 0;
        }
        return numValueOf;
    }

    private static final StockTradingOrderSseAuthResponse WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockTradingOrderSseAuthResponse stockTradingOrderSseAuthResponse = (StockTradingOrderSseAuthResponse) function1.invoke(obj);
        int i4 = ColorUtils + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingOrderSseAuthResponse;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.data.StockTradingOrderRepository
    public final Single<StockTradingOrderSseAuthResponse> IsEnabledMessage() {
        int i = 2 % 2;
        Object obj = null;
        Single singleFlutterError$default = StockTradingOrderService.DefaultImpls.FlutterError$default(this.ColorUtils, null, 1, null);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.data.StockTradingOrderRepositoryImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) throws TimeoutException, UnauthorizedException, BadRequestException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderSseAuthResponse stockTradingOrderSseAuthResponseFlutterError = StockTradingOrderRepositoryImpl.FlutterError((Response) obj2);
                int i5 = ColorUtils + 115;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return stockTradingOrderSseAuthResponseFlutterError;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Single<StockTradingOrderSseAuthResponse> map = singleFlutterError$default.map(new Function() { // from class: br.com.xpinc.stock.trading.order.data.StockTradingOrderRepositoryImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return StockTradingOrderRepositoryImpl.FlutterError(function12, obj2);
                }
                StockTradingOrderRepositoryImpl.FlutterError(function12, obj2);
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final StockTradingOrderSseAuthResponse ColorUtilsCompanion(Response response) throws TimeoutException, UnauthorizedException, BadRequestException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        if (iCode == 200) {
            return (StockTradingOrderSseAuthResponse) response.body;
        }
        int i2 = FlutterError + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (iCode == 400) {
            throw new BadRequestException(null, null, 3, null);
        }
        int i5 = i3 + 75;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0 ? iCode == 401 : iCode == 21974) {
            throw new UnauthorizedException(ResponseBodyExtensionsKt.FlutterError(response.errorBody), null, 2, null);
        }
        throw new TimeoutException();
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = (~(i7 | i8 | (~i4))) | (~(i6 | i5 | i4));
        int i10 = (~(i8 | i4)) | (~(i8 | i6));
        int i11 = (~(i4 | i5)) | i6;
        int i12 = i6 + i5 + i3 + (1661237432 * i2) + (961048624 * i);
        int i13 = i12 * i12;
        int i14 = ((119520104 * i6) - 281083904) + ((-1329838950) * i5) + (i9 * 724679527) + (724679527 * i10) + ((-724679527) * i11) + ((-605159424) * i3) + ((-1559232512) * i2) + (1553989632 * i) + (2020540416 * i13);
        int i15 = (i6 * (-2040814728)) + 92927091 + (i5 * (-2040813538)) + (i9 * (-595)) + (i10 * (-595)) + (i11 * 595) + (i3 * (-2040814133)) + (i2 * (-1614655000)) + (i * 500164112) + (i13 * 184877056);
        int i16 = i14 + (i15 * i15 * 1800994816);
        if (i16 == 1) {
            return ColorUtils(objArr);
        }
        if (i16 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i17 = 2 % 2;
        int i18 = FlutterError + 75;
        ColorUtils = i18 % 128;
        int i19 = i18 % 2;
        Integer numIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i20 = ColorUtils + 49;
        FlutterError = i20 % 128;
        int i21 = i20 % 2;
        return numIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingOrderResponse stockTradingOrderResponse = (StockTradingOrderResponse) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(stockTradingOrderResponse);
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        int i5 = ColorUtils + 55;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 29 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    private static final Integer ColorUtilsCompanion(StockTradingOrderTermCountResponse stockTradingOrderTermCountResponse) {
        Object[] objArr = {stockTradingOrderTermCountResponse};
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        return (Integer) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), objArr, iIsEnabledMessage, -627911542, 627911544);
    }

    public static /* synthetic */ StockTradingOrderSseAuthResponse FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApi(function1, obj);
        }
        WakelockPlusApi(function1, obj);
        throw null;
    }

    public static /* synthetic */ Integer IsEnabledMessageCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        return (Integer) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), objArr, iIsEnabledMessage, -1825735503, 1825735503);
    }

    public static /* synthetic */ StockTradingOrderSseAuthResponse FlutterError(Response response) throws TimeoutException, UnauthorizedException, BadRequestException {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderSseAuthResponse stockTradingOrderSseAuthResponseColorUtilsCompanion = ColorUtilsCompanion(response);
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingOrderSseAuthResponseColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Integer IsEnabledMessage(StockTradingOrderTermCountResponse stockTradingOrderTermCountResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = stockTradingOrderTermCountResponse;
            int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
            int iIsEnabledMessage2 = ResultCompat.Companion.IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        objArr[0] = stockTradingOrderTermCountResponse;
        int iIsEnabledMessage3 = ResultCompat.Companion.IsEnabledMessage();
        int iIsEnabledMessage4 = ResultCompat.Companion.IsEnabledMessage();
        Integer num = (Integer) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), iIsEnabledMessage4, objArr, iIsEnabledMessage3, -627911542, 627911544);
        int i3 = FlutterError + 27;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return num;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(function1, obj);
        int i4 = ColorUtils + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceColorUtils;
    }

    public static /* synthetic */ SingleSource ColorUtils(StockTradingOrderResponse stockTradingOrderResponse) {
        Object[] objArr = {stockTradingOrderResponse};
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        return (SingleSource) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), objArr, iIsEnabledMessage, 1354812955, -1354812954);
    }
}
