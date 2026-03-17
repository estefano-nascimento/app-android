package br.com.xpinc.stock.services.list.data;

import br.com.xpinc.stock.services.list.data.model.NewServicesTabResponse;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/NewServiceTabRepositoryImpl;", "Lbr/com/xpinc/stock/services/list/data/NewServiceTabRepository;", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;", "serviceNew", "<init>", "(Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabResponse;", "getServices", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServiceTabRepositoryImpl implements NewServiceTabRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final NewServicesTabService serviceNew;

    @Inject
    public NewServiceTabRepositoryImpl(NewServicesTabService newServicesTabService) {
        Intrinsics.checkNotNullParameter(newServicesTabService, "");
        this.serviceNew = newServicesTabService;
    }

    private static final SingleSource getServices$lambda$1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtils + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.services.list.data.NewServiceTabRepository
    public final Single<NewServicesTabResponse> getServices() {
        int i = 2 % 2;
        Single<Response<NewServicesTabResponse>> services = this.serviceNew.getServices();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.list.data.NewServiceTabRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws IOException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource$r8$lambda$_AUL5iG3qr5kgPkfUGzqf_L55Fs = NewServiceTabRepositoryImpl.$r8$lambda$_AUL5iG3qr5kgPkfUGzqf_L55Fs((Response) obj);
                int i5 = ColorUtils + 75;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSource$r8$lambda$_AUL5iG3qr5kgPkfUGzqf_L55Fs;
            }
        };
        Single singleFlatMap = services.flatMap(new Function() { // from class: br.com.xpinc.stock.services.list.data.NewServiceTabRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource$r8$lambda$vgoiiPmvPwXATx_oumBZXDz_Tgo = NewServiceTabRepositoryImpl.$r8$lambda$vgoiiPmvPwXATx_oumBZXDz_Tgo(function1, obj);
                if (i4 == 0) {
                    int i5 = 8 / 0;
                }
                return singleSource$r8$lambda$vgoiiPmvPwXATx_oumBZXDz_Tgo;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource getServices$lambda$0(retrofit2.Response r8) throws java.io.IOException {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.list.data.NewServiceTabRepositoryImpl.ColorUtils
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServiceTabRepositoryImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            okhttp3.Response r1 = r8.rawResponse
            int r1 = r1.code()
            r2 = 17089(0x42c1, float:2.3947E-41)
            if (r1 != r2) goto L32
            goto L2b
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            okhttp3.Response r1 = r8.rawResponse
            int r1 = r1.code()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L32
        L2b:
            T r8 = r8.body
            io.reactivex.Single r8 = io.reactivex.Single.just(r8)
            goto L67
        L32:
            okhttp3.ResponseBody r8 = r8.errorBody
            if (r8 == 0) goto L45
            int r1 = br.com.xpinc.stock.services.list.data.NewServiceTabRepositoryImpl.ColorUtils
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServiceTabRepositoryImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            br.com.xpinc.stock.commons.data.model.ErrorResponse r8 = br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt.IsEnabledMessageCompanion(r8)
            if (r8 != 0) goto L5b
        L45:
            br.com.xpinc.stock.commons.data.model.ErrorResponse r8 = new br.com.xpinc.stock.commons.data.model.ErrorResponse
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 15
            r7 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            int r1 = br.com.xpinc.stock.services.list.data.NewServiceTabRepositoryImpl.ColorUtils
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServiceTabRepositoryImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
        L5b:
            br.com.xpinc.stock.commons.exceptions.ServicesException r1 = new br.com.xpinc.stock.commons.exceptions.ServicesException
            r2 = 0
            r1.<init>(r8, r2, r0, r2)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            io.reactivex.Single r8 = io.reactivex.Single.error(r1)
        L67:
            io.reactivex.SingleSource r8 = (io.reactivex.SingleSource) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.data.NewServiceTabRepositoryImpl.getServices$lambda$0(retrofit2.Response):io.reactivex.SingleSource");
    }

    public static /* synthetic */ SingleSource $r8$lambda$vgoiiPmvPwXATx_oumBZXDz_Tgo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource services$lambda$1 = getServices$lambda$1(function1, obj);
        int i4 = ColorUtils + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return services$lambda$1;
    }

    public static /* synthetic */ SingleSource $r8$lambda$_AUL5iG3qr5kgPkfUGzqf_L55Fs(Response response) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource services$lambda$0 = getServices$lambda$0(response);
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return services$lambda$0;
    }
}
