package br.com.xp.signature.screen.data.service;

import br.com.xp.components.keyboard.model.KeyResponse;
import br.com.xp.signature.forget.data.request.ResetSignatureRequest;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u0002H'¢\u0006\u0004\b\t\u0010\u0007J%\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/signature/screen/data/service/ElectronicSignatureService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xp/components/keyboard/model/KeyResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lokhttp3/ResponseBody;", "ColorUtils", "Lbr/com/xp/signature/forget/data/request/ResetSignatureRequest;", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xp/signature/forget/data/request/ResetSignatureRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ElectronicSignatureService {
    @PATCH(IsEnabledMessage = "client/security/signature")
    Single<Response<ResponseBody>> ColorUtils();

    @GET(ColorUtilsCompanion = "client/security/accesstokens/keyboard")
    Single<Response<List<KeyResponse>>> IsEnabledMessage();

    @POST(ColorUtilsCompanion = "electronicsignature/api/v1/reset")
    Single<Response<ResponseBody>> IsEnabledMessageCompanion(@Body ResetSignatureRequest p0);
}
