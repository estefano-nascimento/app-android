package br.com.xpinc.trading.orderdetail.data;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.commons.exceptions.ServicesException;
import br.com.xpinc.trading.orderdetail.data.model.QuoteDetailResponse;
import br.com.xpinc.trading.orderdetail.data.model.QuoteInfoResponse;
import br.com.xpinc.trading.orderdetail.data.model.StockTradingOrderDetailCancelOrderRequest;
import br.com.xpinc.trading.orderdetail.data.model.StockTradingOrderDetailEditOrderRequest;
import br.com.xpinc.trading.orderdetail.data.model.StockTradingOrderDetailResendOrderRequest;
import com.google.android.gms.internal.location.zzct;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000  2\u00020\u0001:\u0001 B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JG\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011JW\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016Ja\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u001bJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001bR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001f"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepositoryImpl;", "Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepository;", "Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailService;", "p0", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p1", "<init>", "(Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailService;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;)V", "", "", "p2", "p3", "p4", "p5", "Lio/reactivex/Single;", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "", "p6", "p7", "IsEnabledMessageCompanion", "(ILjava/lang/String;IILjava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "p8", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;DILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/trading/orderdetail/data/model/QuoteDetailResponse;", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/trading/orderdetail/data/model/QuoteInfoResponse;", "FlutterError", "Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailService;", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderDetailRepositoryImpl implements StockTradingOrderDetailRepository {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final StockTradingOrderDetailService IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CrashReporter ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i2)) | i9 | (~(i8 | i2));
        int i11 = ~i2;
        int i12 = (~(i11 | i8 | i5)) | (~(i7 | i11 | i6));
        int i13 = i5 + i6 + i + ((-195996979) * i3) + ((-904719387) * i4);
        int i14 = i13 * i13;
        int i15 = (i5 * 1886715248) + 940376064 + (1886715248 * i6) + (i10 * (-42925423)) + (i9 * (-42925423)) + ((-42925423) * i12) + (1843789824 * i) + ((-1389494272) * i3) + (1623064576 * i4) + (1510801408 * i14);
        int i16 = (i5 * 1590984816) + 1398186415 + (i6 * 1590984816) + (i10 * 737) + (i9 * 737) + (i12 * 737) + (i * 1590985553) + (i3 * (-1025631779)) + (i4 * 1121679989) + (i14 * 622657536);
        int i17 = i15 + (i16 * i16 * (-1928134656));
        if (i17 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i17 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i17 == 3) {
            return ColorUtilsCompanion(objArr);
        }
        if (i17 != 4) {
            return FlutterError(objArr);
        }
        List list = (List) objArr[0];
        int i18 = 2 % 2;
        int i19 = ColorUtils + 109;
        FlutterError = i19 % 128;
        int i20 = i19 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        QuoteInfoResponse quoteInfoResponse = (QuoteInfoResponse) list.get(0);
        int i21 = ColorUtils + 73;
        FlutterError = i21 % 128;
        int i22 = i21 % 2;
        return quoteInfoResponse;
    }

    @Inject
    public StockTradingOrderDetailRepositoryImpl(StockTradingOrderDetailService stockTradingOrderDetailService, CrashReporter crashReporter) {
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailService, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        this.IsEnabledMessage = stockTradingOrderDetailService;
        this.ColorUtilsCompanion = crashReporter;
    }

    private static final Boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            bool = (Boolean) function1.invoke(obj);
            int i3 = 19 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            bool = (Boolean) function1.invoke(obj);
        }
        int i4 = FlutterError + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    @Override // br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepository
    public final Single<Boolean> IsEnabledMessage(String p0, String p1, int p2, int p3, String p4, String p5) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p4, "");
        StockTradingOrderDetailService stockTradingOrderDetailService = this.IsEnabledMessage;
        if (p5 == null) {
            int i4 = FlutterError + 17;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str = "AXA";
        } else {
            str = p5;
        }
        Single<Response<ResponseBody>> singleColorUtils = stockTradingOrderDetailService.ColorUtils(new StockTradingOrderDetailCancelOrderRequest(p0, p1, p2, p3, p4, str));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 57;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Boolean boolIsEnabledMessageCompanion = StockTradingOrderDetailRepositoryImpl.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Response) obj);
                int i9 = ColorUtils + 51;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return boolIsEnabledMessageCompanion;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 87;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                Boolean boolIsEnabledMessage = StockTradingOrderDetailRepositoryImpl.IsEnabledMessage(function1, obj);
                int i9 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    return boolIsEnabledMessage;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    private static final Boolean FlutterError(StockTradingOrderDetailRepositoryImpl stockTradingOrderDetailRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (!response.rawResponse.isSuccessful()) {
            stockTradingOrderDetailRepositoryImpl.ColorUtilsCompanion.FlutterError(new ServicesException(null, null, 3, null));
        }
        Boolean boolValueOf = Boolean.valueOf(response.rawResponse.isSuccessful());
        int i4 = FlutterError + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return boolValueOf;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    @Override // br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepository
    public final Single<Boolean> IsEnabledMessageCompanion(int p0, String p1, int p2, int p3, String p4, double p5, String p6, String p7) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p6, "");
        StockTradingOrderDetailService stockTradingOrderDetailService = this.IsEnabledMessage;
        if (p7 == null) {
            int i2 = ColorUtils;
            int i3 = i2 + 43;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 3;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 3;
            }
            str = "AXA";
        } else {
            str = p7;
        }
        Single<Response<ResponseBody>> singleIsEnabledMessageCompanion = stockTradingOrderDetailService.IsEnabledMessageCompanion(new StockTradingOrderDetailResendOrderRequest(p0, p1, p2, p3, p4, p5, p6, str));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Boolean boolIsEnabledMessage;
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    boolIsEnabledMessage = StockTradingOrderDetailRepositoryImpl.IsEnabledMessage(this.FlutterError, (Response) obj2);
                    int i8 = 67 / 0;
                } else {
                    boolIsEnabledMessage = StockTradingOrderDetailRepositoryImpl.IsEnabledMessage(this.FlutterError, (Response) obj2);
                }
                int i9 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    return boolIsEnabledMessage;
                }
                throw null;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 15;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return (Boolean) StockTradingOrderDetailRepositoryImpl.IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj2}, zzct.ColorUtils(), -856892311, 856892311);
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i6 = FlutterError + 111;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return map;
    }

    private static final Boolean Messages_gKt(StockTradingOrderDetailRepositoryImpl stockTradingOrderDetailRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (!response.rawResponse.isSuccessful()) {
            stockTradingOrderDetailRepositoryImpl.ColorUtilsCompanion.FlutterError(new ServicesException(null, null, 3, null));
            int i4 = FlutterError + 89;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        return Boolean.valueOf(response.rawResponse.isSuccessful());
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Boolean bool;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            bool = (Boolean) function1.invoke(obj);
            int i3 = 57 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            bool = (Boolean) function1.invoke(obj);
        }
        int i4 = FlutterError + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepository
    public final Single<Boolean> ColorUtilsCompanion(String p0, String p1, int p2, int p3, String p4, double p5, int p6, String p7, String p8) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p7, "");
        StockTradingOrderDetailService stockTradingOrderDetailService = this.IsEnabledMessage;
        if (p8 == null) {
            int i4 = FlutterError + 103;
            int i5 = i4 % 128;
            ColorUtils = i5;
            if (i4 % 2 == 0) {
                int i6 = 89 / 0;
            }
            int i7 = i5 + 49;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            str = "AXA";
        } else {
            str = p8;
        }
        Single<Response<ResponseBody>> singleIsEnabledMessage = stockTradingOrderDetailService.IsEnabledMessage(new StockTradingOrderDetailEditOrderRequest(p0, p1, p2, p3, p4, str, p5, p6, p7));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessageCompanion + 75;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
                StockTradingOrderDetailRepositoryImpl stockTradingOrderDetailRepositoryImpl = this.FlutterError;
                Response response = (Response) obj;
                if (i11 != 0) {
                    return StockTradingOrderDetailRepositoryImpl.ColorUtils(stockTradingOrderDetailRepositoryImpl, response);
                }
                Boolean boolColorUtils = StockTradingOrderDetailRepositoryImpl.ColorUtils(stockTradingOrderDetailRepositoryImpl, response);
                int i12 = 70 / 0;
                return boolColorUtils;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i9 = 2 % 2;
                int i10 = ColorUtilsCompanion + 73;
                FlutterError = i10 % 128;
                if (i10 % 2 == 0) {
                    StockTradingOrderDetailRepositoryImpl.ColorUtils(function1, obj);
                    throw null;
                }
                Boolean boolColorUtils = StockTradingOrderDetailRepositoryImpl.ColorUtils(function1, obj);
                int i11 = ColorUtilsCompanion + 81;
                FlutterError = i11 % 128;
                int i12 = i11 % 2;
                return boolColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    private static final Boolean ColorUtilsCompanion(StockTradingOrderDetailRepositoryImpl stockTradingOrderDetailRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (!response.rawResponse.isSuccessful()) {
            stockTradingOrderDetailRepositoryImpl.ColorUtilsCompanion.FlutterError(new ServicesException(null, null, 3, null));
        }
        Boolean boolValueOf = Boolean.valueOf(response.rawResponse.isSuccessful());
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return boolValueOf;
    }

    private static final QuoteDetailResponse IsEnabledMessageCompanion(List list) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        QuoteDetailResponse quoteDetailResponse = (QuoteDetailResponse) list.get(0);
        int i4 = FlutterError + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return quoteDetailResponse;
    }

    private static final QuoteDetailResponse WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        QuoteDetailResponse quoteDetailResponse = (QuoteDetailResponse) function1.invoke(obj);
        int i4 = ColorUtils + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return quoteDetailResponse;
    }

    @Override // br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepository
    public final Single<QuoteDetailResponse> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<List<QuoteDetailResponse>> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(new String[]{p0});
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 73;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                QuoteDetailResponse quoteDetailResponseColorUtilsCompanion = StockTradingOrderDetailRepositoryImpl.ColorUtilsCompanion((List) obj);
                int i5 = FlutterError + 101;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return quoteDetailResponseColorUtilsCompanion;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return StockTradingOrderDetailRepositoryImpl.ColorUtilsCompanion(function12, obj);
                }
                StockTradingOrderDetailRepositoryImpl.ColorUtilsCompanion(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final QuoteInfoResponse ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        QuoteInfoResponse quoteInfoResponse = (QuoteInfoResponse) function1.invoke(obj);
        int i4 = FlutterError + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return quoteInfoResponse;
    }

    @Override // br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepository
    public final Single<QuoteInfoResponse> FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<List<QuoteInfoResponse>> singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(new String[]{p0});
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                FlutterError = i3 % 128;
                List list = (List) obj;
                if (i3 % 2 != 0) {
                    StockTradingOrderDetailRepositoryImpl.IsEnabledMessage(list);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                QuoteInfoResponse quoteInfoResponseIsEnabledMessage = StockTradingOrderDetailRepositoryImpl.IsEnabledMessage(list);
                int i4 = ColorUtils + 59;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return quoteInfoResponseIsEnabledMessage;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 71;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                QuoteInfoResponse quoteInfoResponse = (QuoteInfoResponse) StockTradingOrderDetailRepositoryImpl.IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj}, zzct.ColorUtils(), -1918899786, 1918899788);
                int i5 = ColorUtils + 61;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return quoteInfoResponse;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 13 / 0;
        }
        return map;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuoteInfoResponse quoteInfoResponseToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i4 = ColorUtils + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return quoteInfoResponseToggleMessageCompanion;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj}, zzct.ColorUtils(), -1725155466, 1725155467);
        int i4 = ColorUtils + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    private static final Boolean Messages_gKt(Function1 function1, Object obj) {
        return (Boolean) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj}, zzct.ColorUtils(), -1725155466, 1725155467);
    }

    private static final QuoteInfoResponse FlutterError(List list) {
        return (QuoteInfoResponse) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{list}, zzct.ColorUtils(), -1479884014, 1479884018);
    }

    private static final Boolean ToggleMessage(Function1 function1, Object obj) {
        return (Boolean) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj}, zzct.ColorUtils(), -1184459717, 1184459720);
    }

    static {
        int i = IsEnabledMessage + 29;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(StockTradingOrderDetailRepositoryImpl stockTradingOrderDetailRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = FlutterError(stockTradingOrderDetailRepositoryImpl, response);
        int i4 = FlutterError + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolFlutterError;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = FlutterError + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolWakelockPlusApiCompanion;
    }

    public static /* synthetic */ QuoteDetailResponse ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuoteDetailResponse quoteDetailResponseWakelockPlusApi = WakelockPlusApi(function1, obj);
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return quoteDetailResponseWakelockPlusApi;
    }

    public static /* synthetic */ QuoteInfoResponse FlutterError(Function1 function1, Object obj) {
        return (QuoteInfoResponse) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj}, zzct.ColorUtils(), -1918899786, 1918899788);
    }

    public static /* synthetic */ Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj}, zzct.ColorUtils(), -1184459717, 1184459720);
        int i4 = ColorUtils + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public static /* synthetic */ Boolean ColorUtils(StockTradingOrderDetailRepositoryImpl stockTradingOrderDetailRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(stockTradingOrderDetailRepositoryImpl, response);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(stockTradingOrderDetailRepositoryImpl, response);
        int i3 = FlutterError + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return boolColorUtilsCompanion;
    }

    public static /* synthetic */ QuoteInfoResponse IsEnabledMessage(List list) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuoteInfoResponse quoteInfoResponse = (QuoteInfoResponse) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{list}, zzct.ColorUtils(), -1479884014, 1479884018);
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return quoteInfoResponse;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(StockTradingOrderDetailRepositoryImpl stockTradingOrderDetailRepositoryImpl, Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolMessages_gKt = Messages_gKt(stockTradingOrderDetailRepositoryImpl, response);
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return boolMessages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ QuoteDetailResponse ColorUtilsCompanion(List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        QuoteDetailResponse quoteDetailResponseIsEnabledMessageCompanion = IsEnabledMessageCompanion(list);
        int i4 = ColorUtils + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return quoteDetailResponseIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (Boolean) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj}, zzct.ColorUtils(), -856892311, 856892311);
    }
}
