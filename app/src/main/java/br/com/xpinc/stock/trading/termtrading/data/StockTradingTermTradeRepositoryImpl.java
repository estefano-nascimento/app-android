package br.com.xpinc.stock.trading.termtrading.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.exceptions.BadRequestException;
import br.com.xpinc.stock.commons.exceptions.ClosedMarketStockException;
import br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt;
import br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService;
import br.com.xpinc.stock.trading.termtrading.data.model.SendTermOrderRequest;
import br.com.xpinc.stock.trading.termtrading.data.model.SendTermOrderResponse;
import br.com.xpinc.stock.trading.termtrading.data.model.StockTradingTermTradeListResponse;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepositoryImpl;", "Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepository;", "Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeService;", "p0", "Landroid/content/SharedPreferences;", "p1", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p2", "<init>", "(Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeService;Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/trading/termtrading/data/model/StockTradingTermTradeListResponse;", "IsEnabledMessage", "(Ljava/lang/String;DD)Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/trading/termtrading/data/model/SendTermOrderResponse;", "IsEnabledMessageCompanion", "(JDD)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeService;", "Landroid/content/SharedPreferences;", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTermTradeRepositoryImpl implements StockTradingTermTradeRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTradingTermTradeService IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SharedPreferences ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = i4 | i3;
        int i8 = ~i2;
        int i9 = ~i3;
        int i10 = ~(i8 | i9);
        int i11 = (~(i3 | i8)) | (~(i9 | i4));
        int i12 = i4 + i2 + i5 + (1389894630 * i6) + ((-1243605516) * i);
        int i13 = i12 * i12;
        int i14 = ((-345998475) * i4) + 1335230464 + (862422157 * i2) + ((-1543273332) * i7) + (i10 * 1543273332) + (1543273332 * i11) + ((-1889271808) * i5) + (1607991296 * i6) + ((-548405248) * i) + ((-1553596416) * i13);
        int i15 = ((i4 * (-88671125)) - 261777699) + (i2 * (-88671149)) + (i7 * (-12)) + (i10 * 12) + (i11 * 12) + (i5 * (-88671137)) + (i6 * (-349388198)) + (i * (-147040884)) + (i13 * 182059008);
        return i14 + ((i15 * i15) * (-132513792)) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public StockTradingTermTradeRepositoryImpl(StockTradingTermTradeService stockTradingTermTradeService, SharedPreferences sharedPreferences, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(stockTradingTermTradeService, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.IsEnabledMessage = stockTradingTermTradeService;
        this.ColorUtilsCompanion = sharedPreferences;
        this.IsEnabledMessageCompanion = customerCache;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeRepository
    public final Single<List<StockTradingTermTradeListResponse>> IsEnabledMessage(String p0, double p1, double p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single singleFlutterError$default = StockTradingTermTradeService.DefaultImpls.FlutterError$default(this.IsEnabledMessage, p0, p2, p1, null, 8, null);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeRepositoryImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                FlutterError = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 != 0) {
                    StockTradingTermTradeRepositoryImpl.IsEnabledMessage(response);
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = StockTradingTermTradeRepositoryImpl.IsEnabledMessage(response);
                int i4 = FlutterError + 89;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceIsEnabledMessage;
            }
        };
        Single<List<StockTradingTermTradeListResponse>> singleFlatMap = singleFlutterError$default.flatMap(new Function() { // from class: br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return StockTradingTermTradeRepositoryImpl.ColorUtilsCompanion(function12, obj);
                }
                StockTradingTermTradeRepositoryImpl.ColorUtilsCompanion(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Single singleError;
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (response.rawResponse.code() == 200) {
            singleError = Single.just((List) response.body);
            Intrinsics.checkNotNull(singleError);
        } else if (response.rawResponse.code() == 400) {
            singleError = Single.error(new BadRequestException(null, null, 3, null));
            Intrinsics.checkNotNull(singleError);
            int i4 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else if (response.rawResponse.code() == 422) {
            singleError = Single.error(new ClosedMarketStockException(ResponseBodyExtensionsKt.FlutterError(response.errorBody), null, 2, null));
            Intrinsics.checkNotNull(singleError);
        } else {
            singleError = Single.error(new TimeoutException());
            Intrinsics.checkNotNull(singleError);
        }
        return singleError;
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeRepository
    public final Single<SendTermOrderResponse> IsEnabledMessageCompanion(long p0, double p1, double p2) {
        int i = 2 % 2;
        Single<Response<SendTermOrderResponse>> singleIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(new SendTermOrderRequest(p0, p2, p1, null, 8, null));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeRepositoryImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = StockTradingTermTradeRepositoryImpl.IsEnabledMessageCompanion((Response) obj);
                int i5 = ColorUtilsCompanion + 59;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        };
        Single singleFlatMap = singleIsEnabledMessage.flatMap(new Function() { // from class: br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeRepositoryImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                SingleSource singleSourceFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    singleSourceFlutterError = StockTradingTermTradeRepositoryImpl.FlutterError(function1, obj);
                    int i4 = 1 / 0;
                } else {
                    singleSourceFlutterError = StockTradingTermTradeRepositoryImpl.FlutterError(function1, obj);
                }
                int i5 = ColorUtilsCompanion + 41;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final SingleSource ColorUtils(Response response) {
        Single singleError;
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (response.rawResponse.code() == 200) {
            singleError = Single.just((SendTermOrderResponse) response.body);
            Intrinsics.checkNotNull(singleError);
            i = IsEnabledMessage + 115;
        } else {
            if (response.rawResponse.code() == 400) {
                singleError = Single.error(new BadRequestException(null, null, 3, null));
                Intrinsics.checkNotNull(singleError);
                return singleError;
            }
            if (response.rawResponse.code() == 422) {
                singleError = Single.error(new ClosedMarketStockException(ResponseBodyExtensionsKt.FlutterError(response.errorBody), null, 2, null));
                Intrinsics.checkNotNull(singleError);
                i = ColorUtilsCompanion + 33;
                IsEnabledMessage = i % 128;
                int i3 = i % 2;
                return singleError;
            }
            singleError = Single.error(new TimeoutException());
            Intrinsics.checkNotNull(singleError);
            i = IsEnabledMessage + 125;
        }
        ColorUtilsCompanion = i % 128;
        int i32 = i % 2;
        return singleError;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (SingleSource) IsEnabledMessage(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -529514062, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 529514063, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{function1, obj});
    }

    private static final SingleSource ColorUtilsCompanion(Response response) {
        return (SingleSource) IsEnabledMessage(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -591872623, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 591872623, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{response});
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(response);
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtils = ColorUtils(response);
        int i3 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSourceColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) IsEnabledMessage(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -591872623, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 591872623, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{response});
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return singleSource;
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            ColorUtils(function1, obj);
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtils = ColorUtils(function1, obj);
        int i3 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSourceColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) IsEnabledMessage(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -529514062, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 529514063, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{function1, obj});
        int i4 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
