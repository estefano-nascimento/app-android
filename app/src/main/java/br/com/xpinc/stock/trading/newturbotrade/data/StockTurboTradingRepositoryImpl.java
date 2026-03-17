package br.com.xpinc.stock.trading.newturbotrade.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.stock.commons.exceptions.BadRequestException;
import br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeMarketTicketRequest;
import br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderRequest;
import br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse;
import br.com.xpinc.stock.trading.newturbotrade.data.service.StockTurboTradingService;
import io.reactivex.Completable;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u000b\u0010\u0016R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/data/StockTurboTradingRepositoryImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/data/StockTurboTradingRepository;", "Landroid/content/SharedPreferences;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Lbr/com/xpinc/stock/trading/newturbotrade/data/service/StockTurboTradingService;", "p2", "<init>", "(Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/stock/trading/newturbotrade/data/service/StockTurboTradingService;)V", "", "FlutterError", "()V", "Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeOrderRequest;", "Lio/reactivex/Single;", "", "(Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeOrderRequest;)Lio/reactivex/Single;", "", "ColorUtils", "()Z", "Lio/reactivex/Completable;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "Landroid/content/SharedPreferences;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/stock/trading/newturbotrade/data/service/StockTurboTradingService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTurboTradingRepositoryImpl implements StockTurboTradingRepository {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockTurboTradingService ColorUtilsCompanion;
    private final CustomerCache IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SharedPreferences ColorUtils;

    @Inject
    public StockTurboTradingRepositoryImpl(SharedPreferences sharedPreferences, CustomerCache customerCache, StockTurboTradingService stockTurboTradingService) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(stockTurboTradingService, "");
        this.ColorUtils = sharedPreferences;
        this.IsEnabledMessage = customerCache;
        this.ColorUtilsCompanion = stockTurboTradingService;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepository
    public final void FlutterError() {
        Object account;
        int i = 2 % 2;
        SharedPreferences.Editor editorEdit = this.ColorUtils.edit();
        Customer customerColorUtils = this.IsEnabledMessage.ColorUtils();
        if (customerColorUtils == null || (account = customerColorUtils.getAccount()) == null) {
            account = 0;
            int i2 = FlutterError + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        StringBuilder sb = new StringBuilder("turbo_trading_onboarding_visible_");
        sb.append(account);
        editorEdit.putBoolean(sb.toString(), false).apply();
        int i4 = FlutterError + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        SingleSource singleSource;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 59 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = ColorUtilsCompanion + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepository
    public final Single<String> FlutterError(TurboTradeOrderRequest p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<TurboTradeOrderResponse>> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepositoryImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = StockTurboTradingRepositoryImpl.IsEnabledMessageCompanion((Response) obj);
                int i5 = IsEnabledMessageCompanion + 31;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Single singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return StockTurboTradingRepositoryImpl.IsEnabledMessage(function12, obj);
                }
                StockTurboTradingRepositoryImpl.IsEnabledMessage(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final SingleSource FlutterError(Response response) {
        Single singleJust;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        String clOrderId = null;
        if (iCode != 200) {
            int i2 = FlutterError + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (iCode != 400) {
                singleJust = Single.error(new TimeoutException());
                Intrinsics.checkNotNull(singleJust);
            } else {
                singleJust = Single.error(new BadRequestException(null, null, 3, null));
                Intrinsics.checkNotNull(singleJust);
            }
        } else {
            TurboTradeOrderResponse turboTradeOrderResponse = (TurboTradeOrderResponse) response.body;
            if (turboTradeOrderResponse != null) {
                int i4 = FlutterError + 29;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                clOrderId = turboTradeOrderResponse.getClOrderId();
            }
            singleJust = Single.just(clOrderId);
            Intrinsics.checkNotNull(singleJust);
        }
        return singleJust;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    @Override // br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtils() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            android.content.SharedPreferences r1 = r5.ColorUtils
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r5.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            if (r2 == 0) goto L1c
            int r3 = br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepositoryImpl.FlutterError
            int r3 = r3 + 87
            int r4 = r3 % 128
            br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepositoryImpl.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            java.lang.String r2 = r2.getAccount()
            if (r2 != 0) goto L21
        L1c:
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L21:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "turbo_trading_onboarding_visible_"
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 1
            boolean r1 = r1.getBoolean(r2, r3)
            int r2 = br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepositoryImpl.ColorUtilsCompanion
            int r2 = r2 + 111
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepositoryImpl.FlutterError = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepositoryImpl.ColorUtils():boolean");
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepository
    public final Completable IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(new TurboTradeMarketTicketRequest(p0, "ANDROID"));
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return completableIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepository
    public final Completable FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(new TurboTradeMarketTicketRequest(p0, "ANDROID"));
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return completableColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(response);
        int i4 = ColorUtilsCompanion + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        int i5 = FlutterError + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceColorUtilsCompanion;
    }
}
