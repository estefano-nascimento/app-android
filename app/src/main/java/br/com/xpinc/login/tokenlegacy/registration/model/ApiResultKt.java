package br.com.xpinc.login.tokenlegacy.registration.model;

import br.com.xpinc.login.tokenlegacy.core.library.retrofit.ExtractAuthorizationHeaderKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"P", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lretrofit2/Response;", "p0", "Lbr/com/xpinc/login/tokenlegacy/registration/model/ApiResult;", "ColorUtilsCompanion", "(Lretrofit2/Response;Ljava/lang/Object;)Lbr/com/xpinc/login/tokenlegacy/registration/model/ApiResult;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ApiResultKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final <P, R> ApiResult<R> ColorUtilsCompanion(Response<P> response, R r) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        ApiResult<R> apiResult = new ApiResult<>(response.rawResponse.code(), ExtractAuthorizationHeaderKt.FlutterError(response), r);
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return apiResult;
    }
}
