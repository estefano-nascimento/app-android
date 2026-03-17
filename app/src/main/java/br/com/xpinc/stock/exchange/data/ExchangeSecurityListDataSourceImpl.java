package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import br.com.xpinc.stock.exchange.domain.model.SecurityList;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\t0\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u000eR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSource;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "p0", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;)V", "", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "ColorUtilsCompanion", "(Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;", "(Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeSecurityListDataSourceImpl implements ExchangeSecurityListDataSource {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ExchangeSecurityListService ColorUtilsCompanion;

    @Inject
    public ExchangeSecurityListDataSourceImpl(ExchangeSecurityListService exchangeSecurityListService) {
        Intrinsics.checkNotNullParameter(exchangeSecurityListService, "");
        this.ColorUtilsCompanion = exchangeSecurityListService;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSource
    public final Single<Response<List<SecurityListResponse>>> ColorUtilsCompanion(List<String> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<List<SecurityListResponse>>> singleColorUtils = this.ColorUtilsCompanion.ColorUtils(p0);
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
        return singleColorUtils;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSource
    public final Single<SecurityList> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<List<SecurityListResponse>>> singleColorUtils = this.ColorUtilsCompanion.ColorUtils(CollectionsKt.listOf(p0));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSourceImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                ColorUtils = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 != 0) {
                    return ExchangeSecurityListDataSourceImpl.FlutterError(response);
                }
                ExchangeSecurityListDataSourceImpl.FlutterError(response);
                throw null;
            }
        };
        Single singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSourceImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    ExchangeSecurityListDataSourceImpl.IsEnabledMessage(function1, obj);
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = ExchangeSecurityListDataSourceImpl.IsEnabledMessage(function1, obj);
                int i4 = FlutterError + 53;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 19 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource ColorUtilsCompanion(retrofit2.Response r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSourceImpl.ColorUtilsCompanion
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSourceImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            okhttp3.Response r1 = r4.rawResponse
            int r1 = r1.code()
            r2 = 12501(0x30d5, float:1.7518E-41)
            if (r1 != r2) goto L50
            goto L2c
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            okhttp3.Response r1 = r4.rawResponse
            int r1 = r1.code()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L50
        L2c:
            T r4 = r4.body
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L48
            int r1 = br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSourceImpl.IsEnabledMessageCompanion
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSourceImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r0 = 0
            java.lang.Object r4 = r4.get(r0)
            br.com.xpinc.stock.exchange.data.model.SecurityListResponse r4 = (br.com.xpinc.stock.exchange.data.model.SecurityListResponse) r4
            if (r4 == 0) goto L48
            br.com.xpinc.stock.exchange.domain.model.SecurityList r3 = r4.toDomain()
        L48:
            io.reactivex.Single r4 = io.reactivex.Single.just(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            goto L78
        L50:
            okhttp3.Response r4 = r4.rawResponse
            int r4 = r4.code()
            r0 = 400(0x190, float:5.6E-43)
            if (r4 != r0) goto L6a
            br.com.xpinc.stock.commons.exceptions.BadRequestException r4 = new br.com.xpinc.stock.commons.exceptions.BadRequestException
            r0 = 3
            r4.<init>(r3, r3, r0, r3)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            io.reactivex.Single r4 = io.reactivex.Single.error(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            goto L78
        L6a:
            java.util.concurrent.TimeoutException r4 = new java.util.concurrent.TimeoutException
            r4.<init>()
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            io.reactivex.Single r4 = io.reactivex.Single.error(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
        L78:
            io.reactivex.SingleSource r4 = (io.reactivex.SingleSource) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSourceImpl.ColorUtilsCompanion(retrofit2.Response):io.reactivex.SingleSource");
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ SingleSource FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(response);
            throw null;
        }
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(response);
        int i3 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtilsCompanion;
    }
}
