package br.com.xpinc.credit.rotativeloan.data.api;

import br.com.xpinc.credit.rotativeloan.data.request.RotativeLoanAutomaticPaymentEnablementRequest;
import br.com.xpinc.credit.rotativeloan.data.request.RotativeLoanDeactivationReasonRequest;
import br.com.xpinc.credit.rotativeloan.data.request.RotativeLoanPaymentResumeRequest;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanActivationFeedbackResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanActivationLandingPageResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanActivationTermsResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanAutomaticPaymentEnablementResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanAutomaticPaymentResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsDetailsResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanDeactivationFeedbackResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanDeactivationReasonResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanFeedbackResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentOptionsResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentPartialResponse;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0007J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u000eH'¢\u0006\u0004\b\t\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004H'¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\u0007J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004H'¢\u0006\u0004\b\u0016\u0010\u0013J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004H'¢\u0006\u0004\b\u0018\u0010\u0013J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0004H'¢\u0006\u0004\b\u001a\u0010\u0013J\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004H'¢\u0006\u0004\b\f\u0010\u0013J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004H'¢\u0006\u0004\b\u0006\u0010\u0013J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u001dH'¢\u0006\u0004\b\f\u0010\u001fJ\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020 0\u0004H'¢\u0006\u0004\b\t\u0010\u0013J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\"0\u00042\b\b\u0001\u0010\u0003\u001a\u00020!H'¢\u0006\u0004\b\u0012\u0010#"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse;", "IsEnabledMessageCompanion", "p1", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanPaymentResumeRequest;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanFeedbackResponse;", "(Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanPaymentResumeRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse;", "Messages_gKt", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationFeedbackResponse;", "ToggleMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse;", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse;", "Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanDeactivationReasonRequest;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationFeedbackResponse;", "(Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanDeactivationReasonRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse;", "Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanAutomaticPaymentEnablementRequest;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentEnablementResponse;", "(Lbr/com/xpinc/credit/rotativeloan/data/request/RotativeLoanAutomaticPaymentEnablementRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RotativeLoanApi {
    @GET(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/deactivation/reasons")
    Single<RotativeLoanDeactivationReasonResponse> ColorUtils();

    @GET(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/settlement/options/{proposalCode}")
    Single<RotativeLoanPaymentOptionsResponse> ColorUtils(@Path(IsEnabledMessageCompanion = "proposalCode") String p0);

    @GET(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/activation/landingPage")
    Single<RotativeLoanActivationLandingPageResponse> ColorUtilsCompanion();

    @GET(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/contracts")
    Single<RotativeLoanContractsHomeResponse> FlutterError();

    @POST(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/settlement/auto-settlement/enablement")
    Single<RotativeLoanAutomaticPaymentEnablementResponse> FlutterError(@Body RotativeLoanAutomaticPaymentEnablementRequest p0);

    @GET(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/home")
    Single<RotativeLoanHomeResponse> IsEnabledMessage();

    @POST(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/deactivation")
    Single<RotativeLoanDeactivationFeedbackResponse> IsEnabledMessage(@Body RotativeLoanDeactivationReasonRequest p0);

    @GET(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/contracts/{proposalCode}/details")
    Single<RotativeLoanContractsDetailsResponse> IsEnabledMessage(@Path(IsEnabledMessageCompanion = "proposalCode") String p0);

    @GET(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/settlement/summary/{proposalCode}")
    Single<RotativeLoanPaymentResumeResponse> IsEnabledMessage(@Path(IsEnabledMessageCompanion = "proposalCode") String p0, @Query(ColorUtils = "paymentValue") String p1);

    @GET(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/settlement/auto-settlement")
    Single<RotativeLoanAutomaticPaymentResponse> IsEnabledMessageCompanion();

    @POST(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/settlement")
    Single<RotativeLoanFeedbackResponse> IsEnabledMessageCompanion(@Body RotativeLoanPaymentResumeRequest p0);

    @GET(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/settlement/partial/{proposalCode}")
    Single<RotativeLoanPaymentPartialResponse> IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "proposalCode") String p0);

    @GET(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/activation/termAcceptance")
    Single<RotativeLoanActivationTermsResponse> Messages_gKt();

    @POST(ColorUtilsCompanion = "xpinc-rotativeloan-mobile/api/v1/activation")
    Single<RotativeLoanActivationFeedbackResponse> ToggleMessageCompanion();
}
