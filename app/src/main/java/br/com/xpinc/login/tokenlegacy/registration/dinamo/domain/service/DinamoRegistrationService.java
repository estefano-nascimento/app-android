package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.service;

import br.com.xpinc.login.tokenlegacy.core.data.model.TokenActivationRequest;
import br.com.xpinc.login.tokenlegacy.core.data.model.TokenStamp;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.SeedDinamoResponse;
import com.appsflyer.AppsFlyerProperties;
import io.reactivex.Single;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Header;
import retrofit2.http.PATCH;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\tH'¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\r\u0010\u0006J%\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u0002H'¢\u0006\u0004\b\u0013\u0010\u0006"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/service/DinamoRegistrationService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenStamp;", "p0", "", "p1", "p2", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/EnrollResponse;", "ColorUtils", "(Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenStamp;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenActivationRequest;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/SeedDinamoResponse;", "ColorUtilsCompanion", "(Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenActivationRequest;)Lio/reactivex/Single;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DinamoRegistrationService {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @DELETE(ColorUtilsCompanion = "customer-mfa/v4/reset")
    Single<Response<ResponseBody>> ColorUtils();

    @POST(ColorUtilsCompanion = "customer-mfa/v4/enroll")
    Single<Response<EnrollResponse>> ColorUtils(@Body TokenStamp p0, @Header(IsEnabledMessageCompanion = AppsFlyerProperties.CHANNEL) String p1, @Header(IsEnabledMessageCompanion = "serviceId") String p2);

    @POST(ColorUtilsCompanion = "customer-mfa/v4/migration")
    Single<Response<SeedDinamoResponse>> ColorUtilsCompanion(@Body TokenActivationRequest p0);

    @PATCH(IsEnabledMessage = "customer-mfa/v4/register")
    Single<Response<ResponseBody>> FlutterError();

    @POST(ColorUtilsCompanion = "customer-mfa/v4/auto-activate")
    Single<Response<SeedDinamoResponse>> IsEnabledMessage();
}
