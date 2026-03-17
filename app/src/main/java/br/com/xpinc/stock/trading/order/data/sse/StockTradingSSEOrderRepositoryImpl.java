package br.com.xpinc.stock.trading.order.data.sse;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.trading.order.data.sse.model.StockTradingOrdersSse;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderStateConnection;
import com.qualtrics.digital.SamplingUtil;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u0013\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderRepositoryImpl;", "Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderRepository;", "Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderService;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "<init>", "(Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderService;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/trading/order/data/sse/model/StockTradingOrdersSse;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrderStateConnection;", "ColorUtilsCompanion", "Lio/reactivex/Completable;", "ColorUtils", "()Lio/reactivex/Completable;", "FlutterError", "Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderService;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingSSEOrderRepositoryImpl implements StockTradingSSEOrderRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Flowable<StockTradingOrdersSse<Object>> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTradingSSEOrderService IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i2);
        int i9 = ~(i | i2);
        int i10 = i7 | (~i2);
        int i11 = i9 | (~(i10 | i3));
        int i12 = (~i3) | i10;
        int i13 = i + i2 + i6 + (770105990 * i4) + ((-157043368) * i5);
        int i14 = i13 * i13;
        int i15 = ((315592168 * i) - 1432092672) + ((-1000312294) * i2) + ((-1315904462) * i8) + ((-657952231) * i11) + (657952231 * i12) + ((-342360064) * i6) + ((-2121269248) * i4) + (1950351360 * i5) + ((-66846720) * i14);
        int i16 = (i * 105828664) + 1394048361 + (i2 * 105827886) + (i8 * (-778)) + (i11 * (-389)) + (i12 * 389) + (i6 * 105828275) + (i4 * (-227623502)) + (i5 * 619312264) + (i14 * 1925971968);
        return i15 + ((i16 * i16) * 261881856) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public StockTradingSSEOrderRepositoryImpl(StockTradingSSEOrderService stockTradingSSEOrderService, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(stockTradingSSEOrderService, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.IsEnabledMessage = stockTradingSSEOrderService;
        this.IsEnabledMessageCompanion = customerCache;
    }

    private final Flowable<StockTradingOrdersSse<Object>> IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Flowable<StockTradingOrdersSse<Object>> flowable = this.FlutterError;
        if (flowable != null) {
            int i5 = i3 + 77;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return flowable;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(p0);
        sb.append("?authorization=");
        sb.append(p1);
        Flowable<StockTradingOrdersSse<Object>> flowableIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(sb.toString());
        this.FlutterError = flowableIsEnabledMessageCompanion;
        return flowableIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockTradingOrderStateConnection stockTradingOrderStateConnection = (StockTradingOrderStateConnection) function1.invoke(obj);
        int i4 = ColorUtils + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingOrderStateConnection;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2 A[PHI: r3
      0x00b2: PHI (r3v6 java.lang.String) = (r3v4 java.lang.String), (r3v7 java.lang.String) binds: [B:8:0x003f, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041 A[PHI: r3 r6
      0x0041: PHI (r3v5 java.lang.String) = (r3v4 java.lang.String), (r3v7 java.lang.String) binds: [B:8:0x003f, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r6v1 int) = (r6v0 int), (r6v2 int) binds: [B:8:0x003f, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r8) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepositoryImpl.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final StockTradingOrderStateConnection FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (StockTradingOrderStateConnection) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final StockTradingOrderStateConnection IsEnabledMessageCompanion(Throwable th) throws Throwable {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            boolean z = th instanceof TimeoutException;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        if ((th instanceof TimeoutException) || (th instanceof SocketException) || (th instanceof StreamResetException)) {
            return StockTradingOrderStateConnection.Reset.INSTANCE;
        }
        int i3 = ColorUtils + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            boolean z2 = th instanceof UnknownHostException;
            throw null;
        }
        if (th instanceof UnknownHostException) {
            return StockTradingOrderStateConnection.NoConnection.INSTANCE;
        }
        throw th;
    }

    @Override // br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepository
    public final Flowable<StockTradingOrderStateConnection> ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<StockTradingOrdersSse<Object>> flowableIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0, p1);
        if (flowableIsEnabledMessageCompanion != null) {
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepositoryImpl$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 13;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    StockTradingOrderStateConnection stockTradingOrderStateConnectionIsEnabledMessage = StockTradingSSEOrderRepositoryImpl.IsEnabledMessage(this.IsEnabledMessage, (StockTradingOrdersSse) obj);
                    int i5 = FlutterError + 25;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 4 / 0;
                    }
                    return stockTradingOrderStateConnectionIsEnabledMessage;
                }
            };
            Flowable<R> map = flowableIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepositoryImpl$$ExternalSyntheticLambda1
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 123;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    StockTradingOrderStateConnection stockTradingOrderStateConnectionIsEnabledMessageCompanion = StockTradingSSEOrderRepositoryImpl.IsEnabledMessageCompanion(function1, obj);
                    int i5 = IsEnabledMessageCompanion + 3;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return stockTradingOrderStateConnectionIsEnabledMessageCompanion;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepositoryImpl$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws Throwable {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 101;
                    FlutterError = i3 % 128;
                    Throwable th = (Throwable) obj;
                    if (i3 % 2 == 0) {
                        return StockTradingSSEOrderRepositoryImpl.FlutterError(th);
                    }
                    StockTradingSSEOrderRepositoryImpl.FlutterError(th);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            Flowable<StockTradingOrderStateConnection> flowableOnErrorReturn = map.onErrorReturn(new Function() { // from class: br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepositoryImpl$$ExternalSyntheticLambda3
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    StockTradingOrderStateConnection stockTradingOrderStateConnectionColorUtilsCompanion;
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 75;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 != 0) {
                        stockTradingOrderStateConnectionColorUtilsCompanion = StockTradingSSEOrderRepositoryImpl.ColorUtilsCompanion(function12, obj);
                        int i4 = 25 / 0;
                    } else {
                        stockTradingOrderStateConnectionColorUtilsCompanion = StockTradingSSEOrderRepositoryImpl.ColorUtilsCompanion(function12, obj);
                    }
                    int i5 = FlutterError + 93;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    return stockTradingOrderStateConnectionColorUtilsCompanion;
                }
            });
            if (flowableOnErrorReturn != null) {
                int i2 = IsEnabledMessageCompanion + 19;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return flowableOnErrorReturn;
            }
        }
        Flowable<StockTradingOrderStateConnection> flowableJust = Flowable.just(StockTradingOrderStateConnection.Reset.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return flowableJust;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepository
    public final Completable ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        this.FlutterError = null;
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNullExpressionValue(completableComplete, "");
        int i4 = ColorUtils + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableComplete;
        }
        obj.hashCode();
        throw null;
    }

    private static final StockTradingOrderStateConnection IsEnabledMessage(Function1 function1, Object obj) {
        return (StockTradingOrderStateConnection) ColorUtilsCompanion(new Object[]{function1, obj}, -253956949, 253956949, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    private static final StockTradingOrderStateConnection ColorUtilsCompanion(StockTradingSSEOrderRepositoryImpl stockTradingSSEOrderRepositoryImpl, StockTradingOrdersSse stockTradingOrdersSse) {
        return (StockTradingOrderStateConnection) ColorUtilsCompanion(new Object[]{stockTradingSSEOrderRepositoryImpl, stockTradingOrdersSse}, 468797331, -468797330, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ StockTradingOrderStateConnection IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderStateConnection stockTradingOrderStateConnection = (StockTradingOrderStateConnection) ColorUtilsCompanion(new Object[]{function1, obj}, -253956949, 253956949, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        int i4 = ColorUtils + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingOrderStateConnection;
        }
        throw null;
    }

    public static /* synthetic */ StockTradingOrderStateConnection IsEnabledMessage(StockTradingSSEOrderRepositoryImpl stockTradingSSEOrderRepositoryImpl, StockTradingOrdersSse stockTradingOrdersSse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (StockTradingOrderStateConnection) ColorUtilsCompanion(new Object[]{stockTradingSSEOrderRepositoryImpl, stockTradingOrdersSse}, 468797331, -468797330, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        }
        throw null;
    }

    public static /* synthetic */ StockTradingOrderStateConnection FlutterError(Throwable th) throws Throwable {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(th);
        }
        IsEnabledMessageCompanion(th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingOrderStateConnection ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(function1, obj);
            throw null;
        }
        StockTradingOrderStateConnection stockTradingOrderStateConnectionFlutterError = FlutterError(function1, obj);
        int i3 = IsEnabledMessageCompanion + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingOrderStateConnectionFlutterError;
    }
}
