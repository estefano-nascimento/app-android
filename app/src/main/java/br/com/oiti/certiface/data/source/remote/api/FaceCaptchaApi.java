package br.com.oiti.certiface.data.source.remote.api;

import br.com.oiti.certiface.data.model.challenge.CaptchaResponse;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JG\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\u000fJ)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u000fJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\u0010J\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bH'¢\u0006\u0004\b\r\u0010\u0011"}, d2 = {"Lbr/com/oiti/certiface/data/source/remote/api/FaceCaptchaApi;", "", "", "p0", "p1", "p2", "p3", "p4", "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "Lbr/com/oiti/certiface/data/model/challenge/CaptchaResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "(Ljava/lang/String;)Lretrofit2/Call;", "()Lretrofit2/Call;"}, k = 1, mv = {1, 4, 2})
public interface FaceCaptchaApi {
    @GET(ColorUtilsCompanion = "/facecaptcha/service/captcha/checkauth")
    Call<ResponseBody> ColorUtils(@Query(ColorUtils = "appkey") String p0);

    @FormUrlEncoded
    @POST(ColorUtilsCompanion = "/facecaptcha/service/captcha/challenge")
    Call<String> ColorUtils(@Field(IsEnabledMessageCompanion = "appkey") String p0, @Field(IsEnabledMessageCompanion = TtmlNode.TAG_P) String p1);

    @FormUrlEncoded
    @POST(ColorUtilsCompanion = "/facecaptcha/service/captcha/appkey")
    Call<ResponseBody> ColorUtils(@Field(IsEnabledMessageCompanion = "user") String p0, @Field(IsEnabledMessageCompanion = "token") String p1, @Field(IsEnabledMessageCompanion = "nome") String p2, @Field(IsEnabledMessageCompanion = "cpf") String p3, @Field(IsEnabledMessageCompanion = "nascimento") String p4);

    @GET(ColorUtilsCompanion = "/facecaptcha/service/captcha/health")
    Call<ResponseBody> IsEnabledMessageCompanion();

    @FormUrlEncoded
    @POST(ColorUtilsCompanion = "/facecaptcha/service/captcha/credencial")
    Call<ResponseBody> IsEnabledMessageCompanion(@Field(IsEnabledMessageCompanion = "user") String p0, @Field(IsEnabledMessageCompanion = StateEvent.ActionValue.STAGE_PASS) String p1);

    @FormUrlEncoded
    @POST(ColorUtilsCompanion = "/facecaptcha/service/captcha")
    Call<CaptchaResponse> IsEnabledMessageCompanion(@Field(IsEnabledMessageCompanion = "appkey") String p0, @Field(IsEnabledMessageCompanion = "chkey") String p1, @Field(IsEnabledMessageCompanion = "images") String p2);
}
