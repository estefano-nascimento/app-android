package br.com.xpinc.stock.trading.warranty.data;

import br.com.xpinc.stock.trading.warranty.data.model.StockTradingWarrantyInfosResponse;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\f\u0012\b\u0012\u0006*\u00020\b0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyRepositoryImpl;", "Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyRepository;", "Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyService;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/warranty/data/model/StockTradingWarrantyInfosResponse;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingWarrantyRepositoryImpl implements StockTradingWarrantyRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTradingWarrantyService IsEnabledMessage;

    @Inject
    public StockTradingWarrantyRepositoryImpl(StockTradingWarrantyService stockTradingWarrantyService) {
        Intrinsics.checkNotNullParameter(stockTradingWarrantyService, "");
        this.IsEnabledMessage = stockTradingWarrantyService;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtils + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepository
    public final Single<StockTradingWarrantyInfosResponse> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<StockTradingWarrantyInfosResponse>> singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = StockTradingWarrantyRepositoryImpl.IsEnabledMessage((Response) obj);
                int i5 = IsEnabledMessage + 117;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessage;
            }
        };
        Single singleFlatMap = singleIsEnabledMessageCompanion.flatMap(new Function() { // from class: br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepositoryImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                SingleSource singleSourceIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    singleSourceIsEnabledMessage = StockTradingWarrantyRepositoryImpl.IsEnabledMessage(function1, obj);
                    int i4 = 18 / 0;
                } else {
                    singleSourceIsEnabledMessage = StockTradingWarrantyRepositoryImpl.IsEnabledMessage(function1, obj);
                }
                int i5 = IsEnabledMessage + 53;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 75 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x002d A[PHI: r1
      0x002d: PHI (r1v6 int) = (r1v5 int), (r1v11 int) binds: [B:28:0x002b, B:25:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource ColorUtilsCompanion(retrofit2.Response r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepositoryImpl.IsEnabledMessage
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 3
            java.lang.String r3 = ""
            r4 = 0
            if (r1 != 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            okhttp3.Response r1 = r7.rawResponse
            int r1 = r1.code()
            r5 = 23149(0x5a6d, float:3.2439E-41)
            if (r1 == r5) goto L61
            goto L2d
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            okhttp3.Response r1 = r7.rawResponse
            int r1 = r1.code()
            r5 = 200(0xc8, float:2.8E-43)
            if (r1 == r5) goto L61
        L2d:
            int r7 = br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepositoryImpl.IsEnabledMessage
            int r7 = r7 + 29
            int r3 = r7 % 128
            br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepositoryImpl.ColorUtils = r3
            int r7 = r7 % r0
            r7 = 400(0x190, float:5.6E-43)
            if (r1 == r7) goto L52
            java.util.concurrent.TimeoutException r7 = new java.util.concurrent.TimeoutException
            r7.<init>()
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            io.reactivex.Single r7 = io.reactivex.Single.error(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            int r1 = br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepositoryImpl.ColorUtils
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepositoryImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            goto L88
        L52:
            br.com.xpinc.stock.commons.exceptions.BadRequestException r7 = new br.com.xpinc.stock.commons.exceptions.BadRequestException
            r7.<init>(r4, r4, r2, r4)
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            io.reactivex.Single r7 = io.reactivex.Single.error(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            goto L88
        L61:
            T r7 = r7.body
            br.com.xpinc.stock.trading.warranty.data.model.StockTradingWarrantyInfosResponse r7 = (br.com.xpinc.stock.trading.warranty.data.model.StockTradingWarrantyInfosResponse) r7
            if (r7 == 0) goto L7a
            double r0 = r7.getWarrantiesAvailable()
            double r5 = r7.getStress()
            br.com.xpinc.stock.trading.warranty.data.model.StockTradingWarrantyInfosResponse r7 = new br.com.xpinc.stock.trading.warranty.data.model.StockTradingWarrantyInfosResponse
            r7.<init>(r0, r5)
            io.reactivex.Single r7 = io.reactivex.Single.just(r7)
            if (r7 != 0) goto L88
        L7a:
            br.com.xpinc.stock.commons.exceptions.BodyNullException r7 = new br.com.xpinc.stock.commons.exceptions.BodyNullException
            r7.<init>(r4, r4, r2, r4)
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            io.reactivex.Single r7 = io.reactivex.Single.error(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)
        L88:
            io.reactivex.SingleSource r7 = (io.reactivex.SingleSource) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepositoryImpl.ColorUtilsCompanion(retrofit2.Response):io.reactivex.SingleSource");
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(function1, obj);
            throw null;
        }
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i3 = IsEnabledMessage + 95;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSourceIsEnabledMessageCompanion;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(response);
        int i4 = ColorUtils + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }
}
