package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.model.Endpoints;
import br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest;
import br.com.xpinc.pix.pix_service.model.ActionResponse;
import br.com.xpinc.pix.pix_service.model.BankDataRequest;
import br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest;
import br.com.xpinc.pix.pix_service.model.ChangePixLimitsRequest;
import br.com.xpinc.pix.pix_service.model.ClaimPixKeyRequest;
import br.com.xpinc.pix.pix_service.model.CompleteKeyClaimRequest;
import br.com.xpinc.pix.pix_service.model.ConfirmationResponse;
import br.com.xpinc.pix.pix_service.model.CreateByBankAccountResponseV2;
import br.com.xpinc.pix.pix_service.model.DeleteKeyRequest;
import br.com.xpinc.pix.pix_service.model.HomePixResponse;
import br.com.xpinc.pix.pix_service.model.KeyOption;
import br.com.xpinc.pix.pix_service.model.KeyUserDataInfoResponse;
import br.com.xpinc.pix.pix_service.model.LimitValidationResponse;
import br.com.xpinc.pix.pix_service.model.PixDevolutionDataResponse;
import br.com.xpinc.pix.pix_service.model.PixDevolutionTransactionRequest;
import br.com.xpinc.pix.pix_service.model.PixKeyResponse;
import br.com.xpinc.pix.pix_service.model.PixPaymentOrderRequestV2;
import br.com.xpinc.pix.pix_service.model.PixStatusResponse;
import br.com.xpinc.pix.pix_service.model.PixTransactionValidationRequestV2;
import br.com.xpinc.pix.pix_service.model.QrCodeDecodedDataResponse;
import br.com.xpinc.pix.pix_service.model.RegisterPixKeyRequest;
import br.com.xpinc.pix.pix_service.model.RegisterPixKeyResponse;
import br.com.xpinc.pix.pix_service.model.TransferPixKeyRequest;
import br.com.xpinc.pix.pix_service.model.TransferPixKeyResponse;
import br.com.xpinc.pix.pix_service.model.TwoFactorCodeValidationResponse;
import br.com.xpinc.pix.pix_service.model.TwoFactorRequest;
import br.com.xpinc.pix.pix_service.model.ValidateCodeRequest;
import br.com.xpinc.pix.pix_service.model.ValidationResponseV2;
import br.com.xpinc.pix.pix_service.model.base.PixErrorResponse;
import br.com.xpinc.pix.pix_service.model.base.PixResponse;
import br.com.xpinc.pix.pix_service.model.limits.ChangePixLimitOperationWindowRequest;
import br.com.xpinc.pix.pix_service.model.limits.ChangePixLimitOperationWindowResponse;
import br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse;
import br.com.xpinc.pix.pix_service.model.limits.PixLimitTabsResponse;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0001\u0010\b\u001a\u00020\fH§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u0002H§@¢\u0006\u0004\b\u000e\u0010\u0006J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002H§@¢\u0006\u0004\b\u0012\u0010\u0006J \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0001\u0010\b\u001a\u00020\u0013H§@¢\u0006\u0004\b\u000e\u0010\u0014J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00160\u00022\b\b\u0001\u0010\b\u001a\u00020\u0015H§@¢\u0006\u0004\b\u0012\u0010\u0017J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0001\u0010\b\u001a\u00020\u0018H§@¢\u0006\u0004\b\u0012\u0010\u0019J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0001\u0010\b\u001a\u00020\u001aH§@¢\u0006\u0004\b\u0012\u0010\u001bJ \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0001\u0010\b\u001a\u00020\u001cH§@¢\u0006\u0004\b\u000e\u0010\u001dJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0001\u0010\b\u001a\u00020\u001eH§@¢\u0006\u0004\b\u0012\u0010\u001fJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0002H§@¢\u0006\u0004\b!\u0010\u0006J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u0002H§@¢\u0006\u0004\b\"\u0010\u0006J \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020$0\u00022\b\b\u0001\u0010\b\u001a\u00020#H§@¢\u0006\u0004\b\u000e\u0010%J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020&0\u0002H§@¢\u0006\u0004\b\n\u0010\u0006J \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020(0\u00022\b\b\u0001\u0010\b\u001a\u00020'H§@¢\u0006\u0004\b\u000e\u0010)J \u0010\"\u001a\b\u0012\u0004\u0012\u00020,0+2\b\b\u0001\u0010\b\u001a\u00020*H§@¢\u0006\u0004\b\"\u0010-J \u0010\n\u001a\b\u0012\u0004\u0012\u00020/0\u00022\b\b\u0001\u0010\b\u001a\u00020.H§@¢\u0006\u0004\b\n\u00100J \u0010!\u001a\b\u0012\u0004\u0012\u0002020+2\b\b\u0001\u0010\b\u001a\u000201H§@¢\u0006\u0004\b!\u00103J \u0010\u000e\u001a\b\u0012\u0004\u0012\u0002020+2\b\b\u0001\u0010\b\u001a\u000201H§@¢\u0006\u0004\b\u000e\u00103J \u0010\n\u001a\b\u0012\u0004\u0012\u0002050\u00022\b\b\u0001\u0010\b\u001a\u000204H§@¢\u0006\u0004\b\n\u00106J \u0010!\u001a\b\u0012\u0004\u0012\u0002070\u00022\b\b\u0001\u0010\b\u001a\u00020.H§@¢\u0006\u0004\b!\u00100J \u0010\u000e\u001a\b\u0012\u0004\u0012\u0002090\u00022\b\b\u0001\u0010\b\u001a\u000208H§@¢\u0006\u0004\b\u000e\u0010:J \u0010\"\u001a\b\u0012\u0004\u0012\u00020;0\u00022\b\b\u0001\u0010\b\u001a\u00020.H§@¢\u0006\u0004\b\"\u00100J \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020<0\u00022\b\b\u0001\u0010\b\u001a\u00020.H§@¢\u0006\u0004\b\u000e\u00100J \u0010\u000e\u001a\b\u0012\u0004\u0012\u0002050\u00022\b\b\u0001\u0010\b\u001a\u00020=H§@¢\u0006\u0004\b\u000e\u0010>"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/IPixApiGeeService;", "", "Lbr/com/xpinc/pix/pix_service/model/base/PixResponse;", "", "Lbr/com/xpinc/pix/pix_service/model/KeyOption;", "ToggleMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyRequest;", "p0", "Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyResponse;", "ColorUtilsCompanion", "(Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/DeleteKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/ActionResponse;", "FlutterError", "(Lbr/com/xpinc/pix/pix_service/model/DeleteKeyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", "Lbr/com/xpinc/pix/pix_service/model/HomePixResponse;", "ColorUtils", "Lbr/com/xpinc/pix/pix_service/model/TwoFactorRequest;", "(Lbr/com/xpinc/pix/pix_service/model/TwoFactorRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/ValidateCodeRequest;", "Lbr/com/xpinc/pix/pix_service/model/TwoFactorCodeValidationResponse;", "(Lbr/com/xpinc/pix/pix_service/model/ValidateCodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/ClaimPixKeyRequest;", "(Lbr/com/xpinc/pix/pix_service/model/ClaimPixKeyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/AcceptKeyClaimRequest;", "(Lbr/com/xpinc/pix/pix_service/model/AcceptKeyClaimRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/CancelKeyClaimRequest;", "(Lbr/com/xpinc/pix/pix_service/model/CancelKeyClaimRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/CompleteKeyClaimRequest;", "(Lbr/com/xpinc/pix/pix_service/model/CompleteKeyClaimRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTabsResponse;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lbr/com/xpinc/pix/pix_service/model/ChangePixLimitsRequest;", "Lbr/com/xpinc/pix/pix_service/model/LimitValidationResponse;", "(Lbr/com/xpinc/pix/pix_service/model/ChangePixLimitsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitCurrentOperationWindowsResponse;", "Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowRequest;", "Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowResponse;", "(Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/base/PixErrorResponse;", "Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyResponse;", "(Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lbr/com/xpinc/pix/pix_service/model/KeyUserDataInfoResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionValidationRequestV2;", "Lbr/com/xpinc/pix/pix_service/model/ValidationResponseV2;", "(Lbr/com/xpinc/pix/pix_service/model/PixTransactionValidationRequestV2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderRequestV2;", "Lbr/com/xpinc/pix/pix_service/model/ConfirmationResponse;", "(Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderRequestV2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixStatusResponse;", "Lbr/com/xpinc/pix/pix_service/model/BankDataRequest;", "Lbr/com/xpinc/pix/pix_service/model/CreateByBankAccountResponseV2;", "(Lbr/com/xpinc/pix/pix_service/model/BankDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/QrCodeDecodedDataResponse;", "Lbr/com/xpinc/pix/pix_service/model/PixDevolutionDataResponse;", "Lbr/com/xpinc/pix/pix_service/model/PixDevolutionTransactionRequest;", "(Lbr/com/xpinc/pix/pix_service/model/PixDevolutionTransactionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IPixApiGeeService {
    @POST(ColorUtilsCompanion = Endpoints.ApiGeeDict.REQUEST_CLAIM_CONFIRMATION)
    Object ColorUtils(@Body AcceptKeyClaimRequest acceptKeyClaimRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeDict.REQUEST_CLAIM_PIX_KEY_ENDPOINT)
    Object ColorUtils(@Body ClaimPixKeyRequest claimPixKeyRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeDict.REQUEST_COMPLETE_CLAIM)
    Object ColorUtils(@Body CompleteKeyClaimRequest completeKeyClaimRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeDict.CHECK_TWO_FACTOR_CODE_ENDPOINT)
    Object ColorUtils(@Body ValidateCodeRequest validateCodeRequest, Continuation<? super PixResponse<TwoFactorCodeValidationResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApiGeeDict.GET_PIX_HOME)
    Object ColorUtils(Continuation<? super PixResponse<HomePixResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeTransactional.REQUEST_PIX_PAYMENT_ORDER_ENDPOINT)
    Object ColorUtilsCompanion(@Body PixPaymentOrderRequestV2 pixPaymentOrderRequestV2, Continuation<? super PixResponse<ConfirmationResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeDict.REGISTER_KEY_ENDPOINT)
    Object ColorUtilsCompanion(@Body RegisterPixKeyRequest registerPixKeyRequest, Continuation<? super PixResponse<RegisterPixKeyResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApiGeeTransactional.GET_KEY_USER_INFO_ENDPOINT)
    Object ColorUtilsCompanion(@Path(IsEnabledMessageCompanion = Constants.KEY) String str, Continuation<? super PixResponse<KeyUserDataInfoResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = "xpinc-pix-dict-mobile-bff/v1/Customer/limit-times")
    Object ColorUtilsCompanion(Continuation<? super PixResponse<PixLimitCurrentOperationWindowsResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeTransactional.REQUEST_CREATE_BY_BANK_ACCOUNT)
    Object FlutterError(@Body BankDataRequest bankDataRequest, Continuation<? super PixResponse<CreateByBankAccountResponseV2>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeDict.REQUEST_CLAIM_CANCEL)
    Object FlutterError(@Body CancelKeyClaimRequest cancelKeyClaimRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeDict.REQUEST_PIX_CHANGE_LIMITS_ENDPOINT)
    Object FlutterError(@Body ChangePixLimitsRequest changePixLimitsRequest, Continuation<? super PixResponse<LimitValidationResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeDict.DELETE_KEY_ENDPOINT)
    Object FlutterError(@Body DeleteKeyRequest deleteKeyRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeTransactional.REQUEST_DEVOLUTION_ENDPOINT)
    Object FlutterError(@Body PixDevolutionTransactionRequest pixDevolutionTransactionRequest, Continuation<? super PixResponse<ConfirmationResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeTransactional.REQUEST_PIX_TRANSACTION_VALIDATION_V2)
    Object FlutterError(@Body PixTransactionValidationRequestV2 pixTransactionValidationRequestV2, Continuation<? super PixErrorResponse<ValidationResponseV2>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeDict.REQUEST_TWO_FACTOR_AUTH_V2_ENDPOINT)
    Object FlutterError(@Body TwoFactorRequest twoFactorRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = "xpinc-pix-dict-mobile-bff/v1/Customer/limit-times")
    Object FlutterError(@Body ChangePixLimitOperationWindowRequest changePixLimitOperationWindowRequest, Continuation<? super PixResponse<ChangePixLimitOperationWindowResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApiGeeTransactional.REQUEST_CREATE_PIX_DEVOLUTION_ENDPOINT)
    Object FlutterError(@Path(IsEnabledMessageCompanion = "parentCorrelationId") String str, Continuation<? super PixResponse<PixDevolutionDataResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApiGeeDict.GET_MY_KEYS_ENDPOINT)
    Object FlutterError(Continuation<? super PixResponse<List<PixKeyResponse>>> continuation) throws Exception;

    @PUT(FlutterError = Endpoints.ApiGeeDict.POST_PIX_TRANSFER_KEY_SAME_ACCOUNT)
    Object IsEnabledMessage(@Body TransferPixKeyRequest transferPixKeyRequest, Continuation<? super PixErrorResponse<TransferPixKeyResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApiGeeTransactional.REQUEST_DECODE_QR_CODE_ENDPOINT)
    Object IsEnabledMessage(@Path(IsEnabledMessageCompanion = "qrcode") String str, Continuation<? super PixResponse<QrCodeDecodedDataResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApiGeeDict.GET_V4_PIX_LIMITS_ENDPOINT)
    Object IsEnabledMessage(Continuation<? super PixResponse<PixLimitTabsResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApiGeeTransactional.REQUEST_PIX_TRANSACTION_VALIDATION)
    Object IsEnabledMessageCompanion(@Body PixTransactionValidationRequestV2 pixTransactionValidationRequestV2, Continuation<? super PixErrorResponse<ValidationResponseV2>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApiGeeTransactional.GET_PIX_STATUS_ENDPOINT)
    Object IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "correlationId") String str, Continuation<? super PixResponse<PixStatusResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApiGeeDict.GET_V3_PIX_LIMITS_ENDPOINT)
    Object IsEnabledMessageCompanion(Continuation<? super PixResponse<PixLimitTabsResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApiGeeDict.KEY_OPTIONS_ENDPOINT)
    Object ToggleMessageCompanion(Continuation<? super PixResponse<List<KeyOption>>> continuation) throws Exception;
}
