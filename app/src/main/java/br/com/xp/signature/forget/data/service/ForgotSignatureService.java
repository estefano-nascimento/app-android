package br.com.xp.signature.forget.data.service;

import br.com.xp.signature.forget.data.request.ResetSignatureRequest;
import io.reactivex.Single;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.PATCH;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/signature/forget/data/service/ForgotSignatureService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xp/signature/forget/data/request/ResetSignatureRequest;", "p0", "ColorUtilsCompanion", "(Lbr/com/xp/signature/forget/data/request/ResetSignatureRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ForgotSignatureService {
    @POST(ColorUtilsCompanion = "electronicsignature/api/v1/reset")
    Single<Response<ResponseBody>> ColorUtilsCompanion(@Body ResetSignatureRequest p0);

    @PATCH(IsEnabledMessage = "client/security/signature")
    Single<Response<ResponseBody>> IsEnabledMessage();
}
