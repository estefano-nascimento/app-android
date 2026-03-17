package br.com.xp.productoperations.terms.data;

import br.com.xp.productoperations.terms.data.service.TermsWebViewService;
import br.com.xp.productoperations.terms.data.service.model.InvestmentTermResponse;
import br.com.xp.productoperations.terms.domain.TermsWebViewContract;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\f\u0012\b\u0012\u0006*\u00020\u00060\u00060\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/productoperations/terms/data/TermsWebViewRepository;", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IRepository;", "Lbr/com/xp/productoperations/terms/data/service/TermsWebViewService;", "p0", "<init>", "(Lbr/com/xp/productoperations/terms/data/service/TermsWebViewService;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/terms/data/service/model/InvestmentTermResponse;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xp/productoperations/terms/data/service/TermsWebViewService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsWebViewRepository implements TermsWebViewContract.IRepository {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TermsWebViewService IsEnabledMessage;

    @Inject
    public TermsWebViewRepository(TermsWebViewService termsWebViewService) {
        Intrinsics.checkNotNullParameter(termsWebViewService, "");
        this.IsEnabledMessage = termsWebViewService;
    }

    @Override // br.com.xp.productoperations.terms.domain.TermsWebViewContract.IRepository
    public final Single<Response<InvestmentTermResponse>> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.IsEnabledMessage(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<InvestmentTermResponse>> singleIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(p0);
        int i3 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleIsEnabledMessage;
    }

    private static final String IsEnabledMessage(Function1 function1, Object obj) {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            str = (String) function1.invoke(obj);
            int i3 = 44 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            str = (String) function1.invoke(obj);
        }
        int i4 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return str;
    }

    @Override // br.com.xp.productoperations.terms.domain.TermsWebViewContract.IRepository
    public final Single<String> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<ResponseBody> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.terms.data.TermsWebViewRepository$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str$r8$lambda$fckzJmgmRlin7nL5gk4GcmMDVyE = TermsWebViewRepository.$r8$lambda$fckzJmgmRlin7nL5gk4GcmMDVyE((ResponseBody) obj);
                if (i4 == 0) {
                    int i5 = 37 / 0;
                }
                return str$r8$lambda$fckzJmgmRlin7nL5gk4GcmMDVyE;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xp.productoperations.terms.data.TermsWebViewRepository$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str$r8$lambda$cupp7i8HBRlLg5ughS7GUd9wPSM = TermsWebViewRepository.$r8$lambda$cupp7i8HBRlLg5ughS7GUd9wPSM(function1, obj);
                int i5 = IsEnabledMessage + 69;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str$r8$lambda$cupp7i8HBRlLg5ughS7GUd9wPSM;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String FlutterError(ResponseBody responseBody) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(responseBody, "");
        String strString = responseBody.string();
        int i4 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strString;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ String $r8$lambda$fckzJmgmRlin7nL5gk4GcmMDVyE(ResponseBody responseBody) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(responseBody);
        int i4 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ String $r8$lambda$cupp7i8HBRlLg5ughS7GUd9wPSM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return strIsEnabledMessage;
    }
}
