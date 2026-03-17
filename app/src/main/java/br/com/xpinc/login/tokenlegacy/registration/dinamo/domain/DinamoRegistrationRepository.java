package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.core.data.model.ApiRequest;
import br.com.xpinc.login.tokenlegacy.core.data.model.TokenActivationRequest;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.SeedDinamoResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\tJ;\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00060\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0010\u0010\tJ)\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002H&¢\u0006\u0004\b\u0013\u0010\tJ)\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u000e\u0010\t"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationRepository;", "", "Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "IsEnabledMessage", "(Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;)Lio/reactivex/Single;", "", "p1", "p2", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/EnrollResponse;", "ColorUtils", "(Ljava/lang/String;Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenActivationRequest;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/SeedDinamoResponse;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DinamoRegistrationRepository {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Single<Response<SeedDinamoResponse>> ColorUtils(ApiRequest p0);

    Single<Response<EnrollResponse>> ColorUtils(String p0, ApiRequest p1, String p2);

    Single<Response<ResponseBody>> ColorUtilsCompanion(ApiRequest p0);

    Single<Response<ResponseBody>> IsEnabledMessage(ApiRequest p0);

    Single<Response<SeedDinamoResponse>> IsEnabledMessageCompanion(ApiRequest<TokenActivationRequest> p0);
}
