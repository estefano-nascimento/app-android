package br.com.xpinc.stock.commons.data.services;

import br.com.xpinc.stock.commons.data.model.ServicesResponse;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/commons/data/services/MarginLoanDeeplinkRepositoryImpl;", "Lbr/com/xpinc/stock/commons/data/services/MarginLoanDeeplinkRepository;", "Lbr/com/xpinc/stock/commons/data/services/ServicesService;", "service", "<init>", "(Lbr/com/xpinc/stock/commons/data/services/ServicesService;)V", "", "isMarginLoanActive", "()Z", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/commons/data/model/ServicesResponse;", "getServices", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/commons/data/services/ServicesService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MarginLoanDeeplinkRepositoryImpl implements MarginLoanDeeplinkRepository {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final ServicesService service;

    @Inject
    public MarginLoanDeeplinkRepositoryImpl(ServicesService servicesService) {
        Intrinsics.checkNotNullParameter(servicesService, "");
        this.service = servicesService;
    }

    private static final SingleSource getServices$lambda$1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepository
    public final Single<ServicesResponse> getServices() {
        int i = 2 % 2;
        Single<Response<ServicesResponse>> services = this.service.getServices();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource$r8$lambda$0wSY9GH1GATbLfSZglfu3SxyidY = MarginLoanDeeplinkRepositoryImpl.$r8$lambda$0wSY9GH1GATbLfSZglfu3SxyidY((Response) obj);
                if (i4 == 0) {
                    int i5 = 77 / 0;
                }
                return singleSource$r8$lambda$0wSY9GH1GATbLfSZglfu3SxyidY;
            }
        };
        Single singleFlatMap = services.flatMap(new Function() { // from class: br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepositoryImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return MarginLoanDeeplinkRepositoryImpl.m471$r8$lambda$Of3e4qXRG6cszkAYv540xX5GuA(function12, obj);
                }
                MarginLoanDeeplinkRepositoryImpl.m471$r8$lambda$Of3e4qXRG6cszkAYv540xX5GuA(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource getServices$lambda$0(retrofit2.Response r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepositoryImpl.ColorUtils
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepositoryImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r2)
            okhttp3.Response r1 = r11.rawResponse
            int r1 = r1.code()
            r2 = 22893(0x596d, float:3.208E-41)
            if (r1 != r2) goto L3c
            goto L2c
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r2)
            okhttp3.Response r1 = r11.rawResponse
            int r1 = r1.code()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L3c
        L2c:
            int r1 = br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepositoryImpl.ColorUtilsCompanion
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            T r11 = r11.body
            io.reactivex.Single r11 = io.reactivex.Single.just(r11)
            goto L5e
        L3c:
            okhttp3.ResponseBody r11 = r11.errorBody
            if (r11 == 0) goto L46
            br.com.xpinc.stock.commons.data.model.ErrorResponse r11 = br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt.IsEnabledMessageCompanion(r11)
            if (r11 != 0) goto L53
        L46:
            br.com.xpinc.stock.commons.data.model.ErrorResponse r11 = new br.com.xpinc.stock.commons.data.model.ErrorResponse
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 15
            r10 = 0
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9, r10)
        L53:
            br.com.xpinc.stock.commons.exceptions.ServicesException r1 = new br.com.xpinc.stock.commons.exceptions.ServicesException
            r1.<init>(r11, r3, r0, r3)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            io.reactivex.Single r11 = io.reactivex.Single.error(r1)
        L5e:
            io.reactivex.SingleSource r11 = (io.reactivex.SingleSource) r11
            int r1 = br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepositoryImpl.ColorUtilsCompanion
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L6c
            return r11
        L6c:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepositoryImpl.getServices$lambda$0(retrofit2.Response):io.reactivex.SingleSource");
    }

    @Override // br.com.xpinc.stock.commons.data.services.MarginLoanDeeplinkRepository
    public final boolean isMarginLoanActive() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        boolean z = i2 % 2 == 0;
        int i4 = i3 + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return z;
    }

    /* JADX INFO: renamed from: $r8$lambda$Of3e4qXRG6csz-kAYv540xX5GuA, reason: not valid java name */
    public static /* synthetic */ SingleSource m471$r8$lambda$Of3e4qXRG6cszkAYv540xX5GuA(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return getServices$lambda$1(function1, obj);
        }
        getServices$lambda$1(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource $r8$lambda$0wSY9GH1GATbLfSZglfu3SxyidY(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return getServices$lambda$0(response);
        }
        getServices$lambda$0(response);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
