package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.model.Endpoints;
import br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest;
import br.com.xpinc.pix.pix_service.model.ActionResponse;
import br.com.xpinc.pix.pix_service.model.BankDataRequest;
import br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest;
import br.com.xpinc.pix.pix_service.model.ChangePixLimitsRequest;
import br.com.xpinc.pix.pix_service.model.ClaimPixKeyRequest;
import br.com.xpinc.pix.pix_service.model.CompleteKeyClaimRequest;
import br.com.xpinc.pix.pix_service.model.CreateByBankAccountResponse;
import br.com.xpinc.pix.pix_service.model.CreatePixDevolutionRequest;
import br.com.xpinc.pix.pix_service.model.DeleteKeyRequest;
import br.com.xpinc.pix.pix_service.model.GenerateStaticQrCodeRequest;
import br.com.xpinc.pix.pix_service.model.HomePixResponse;
import br.com.xpinc.pix.pix_service.model.KeyOption;
import br.com.xpinc.pix.pix_service.model.KeyUserDataInfoResponse;
import br.com.xpinc.pix.pix_service.model.LimitValidationResponse;
import br.com.xpinc.pix.pix_service.model.PixBankOptionResponse;
import br.com.xpinc.pix.pix_service.model.PixDevolutionDataResponse;
import br.com.xpinc.pix.pix_service.model.PixKeyResponse;
import br.com.xpinc.pix.pix_service.model.PixPaymentOrderRequest;
import br.com.xpinc.pix.pix_service.model.PixReceiptResponse;
import br.com.xpinc.pix.pix_service.model.PixTransactionDetailResponse;
import br.com.xpinc.pix.pix_service.model.PixTransactionErrorResponse;
import br.com.xpinc.pix.pix_service.model.PixTransactionSecondValidationRequest;
import br.com.xpinc.pix.pix_service.model.PixTransactionValidationRequest;
import br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse;
import br.com.xpinc.pix.pix_service.model.QrCodeDataResponse;
import br.com.xpinc.pix.pix_service.model.QrCodeDecodeRequest;
import br.com.xpinc.pix.pix_service.model.QrCodeDecodedDataResponse;
import br.com.xpinc.pix.pix_service.model.ReasonsCancelRequest;
import br.com.xpinc.pix.pix_service.model.RegisterPixKeyRequest;
import br.com.xpinc.pix.pix_service.model.RegisterPixKeyResponse;
import br.com.xpinc.pix.pix_service.model.TransferPixKeyRequest;
import br.com.xpinc.pix.pix_service.model.TransferPixKeyResponse;
import br.com.xpinc.pix.pix_service.model.TwoFactorCodeValidationResponse;
import br.com.xpinc.pix.pix_service.model.TwoFactorRequest;
import br.com.xpinc.pix.pix_service.model.UserBalanceResponse;
import br.com.xpinc.pix.pix_service.model.ValidateCodeRequest;
import br.com.xpinc.pix.pix_service.model.ValidationResponse;
import br.com.xpinc.pix.pix_service.model.base.EmptyResponse;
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
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H§@¢\u0006\u0004\b\t\u0010\nJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u000bH§@¢\u0006\u0004\b\u0006\u0010\rJ\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0004H§@¢\u0006\u0004\b\u0010\u0010\nJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0012\u0010\u0007J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0014J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0015H§@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0019H§@¢\u0006\u0004\b\u0006\u0010\u001bJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u001cH§@¢\u0006\u0004\b\u0010\u0010\u001eJ \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b \u0010\u0007J \u0010 \u001a\b\u0012\u0004\u0012\u00020\"0\u00042\b\b\u0001\u0010\u0003\u001a\u00020!H§@¢\u0006\u0004\b \u0010#J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020%0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020$H§@¢\u0006\u0004\b\u0006\u0010&J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0(2\b\b\u0001\u0010\u0003\u001a\u00020'H§@¢\u0006\u0004\b\u0017\u0010)J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0(2\b\b\u0001\u0010\u0003\u001a\u00020'H§@¢\u0006\u0004\b\u0006\u0010)J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0001\u0010\u0003\u001a\u00020*H§@¢\u0006\u0004\b\u0012\u0010+J \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020,0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0010\u0010\u0007JN\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u000e0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020-2\b\b\u0001\u0010.\u001a\u00020-2\b\b\u0001\u0010/\u001a\u00020\u00022\b\b\u0001\u00100\u001a\u00020\u0002H§@¢\u0006\u0004\b \u00102J\u001c\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u000e0\u0004H§@¢\u0006\u0004\b4\u0010\nJ&\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u000e0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0017\u0010\u0007J\u001c\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u000e0\u0004H§@¢\u0006\u0004\b7\u0010\nJ \u0010 \u001a\b\u0012\u0004\u0012\u0002090\u00042\b\b\u0001\u0010\u0003\u001a\u000208H§@¢\u0006\u0004\b \u0010:J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020<0\u00042\b\b\u0001\u0010\u0003\u001a\u00020;H§@¢\u0006\u0004\b\u0012\u0010=J\u001c\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0\u000e0\u0004H§@¢\u0006\u0004\b\u0017\u0010\nJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020?0\u0004H§@¢\u0006\u0004\b \u0010\nJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020<0\u00042\b\b\u0001\u0010\u0003\u001a\u00020@H§@¢\u0006\u0004\b\u0006\u0010AJ \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020C0\u00042\b\b\u0001\u0010\u0003\u001a\u00020BH§@¢\u0006\u0004\b\u0017\u0010DJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020<0\u00042\b\b\u0001\u0010\u0003\u001a\u00020EH§@¢\u0006\u0004\b\u0012\u0010FJ \u0010 \u001a\b\u0012\u0004\u0012\u00020<0\u00042\b\b\u0001\u0010\u0003\u001a\u00020GH§@¢\u0006\u0004\b \u0010HJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020<0\u00042\b\b\u0001\u0010\u0003\u001a\u00020IH§@¢\u0006\u0004\b\u0012\u0010JJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020<0\u00042\b\b\u0001\u0010\u0003\u001a\u00020KH§@¢\u0006\u0004\b\u0012\u0010LJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020M0\u0004H§@¢\u0006\u0004\b\u0006\u0010\nJ\u0016\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u0004H§@¢\u0006\u0004\bN\u0010\nJ \u0010 \u001a\b\u0012\u0004\u0012\u00020P0\u00042\b\b\u0001\u0010\u0003\u001a\u00020OH§@¢\u0006\u0004\b \u0010QJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020R0\u0004H§@¢\u0006\u0004\b\u0012\u0010\nJ \u0010 \u001a\b\u0012\u0004\u0012\u00020T0\u00042\b\b\u0001\u0010\u0003\u001a\u00020SH§@¢\u0006\u0004\b \u0010UJ \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020W0(2\b\b\u0001\u0010\u0003\u001a\u00020VH§@¢\u0006\u0004\b\u0017\u0010X"}, d2 = {"Lbr/com/xpinc/pix/pix_service/api/PixService;", "", "", "p0", "Lbr/com/xpinc/pix/pix_service/model/base/PixResponse;", "Lbr/com/xpinc/pix/pix_service/model/KeyUserDataInfoResponse;", "IsEnabledMessage", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/UserBalanceResponse;", "ToggleMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderRequest;", "Lbr/com/xpinc/pix/pix_service/model/ValidationResponse;", "(Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lbr/com/xpinc/pix/pix_service/model/PixBankOptionResponse;", "ColorUtilsCompanion", "Lbr/com/xpinc/pix/pix_service/model/PixReceiptResponse;", "FlutterError", "p1", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/BankDataRequest;", "Lbr/com/xpinc/pix/pix_service/model/CreateByBankAccountResponse;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/pix_service/model/BankDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/QrCodeDecodeRequest;", "Lbr/com/xpinc/pix/pix_service/model/QrCodeDecodedDataResponse;", "(Lbr/com/xpinc/pix/pix_service/model/QrCodeDecodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/GenerateStaticQrCodeRequest;", "Lbr/com/xpinc/pix/pix_service/model/QrCodeDataResponse;", "(Lbr/com/xpinc/pix/pix_service/model/GenerateStaticQrCodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionDetailResponse;", "ColorUtils", "Lbr/com/xpinc/pix/pix_service/model/CreatePixDevolutionRequest;", "Lbr/com/xpinc/pix/pix_service/model/PixDevolutionDataResponse;", "(Lbr/com/xpinc/pix/pix_service/model/CreatePixDevolutionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelRequest;", "Lbr/com/xpinc/pix/pix_service/model/base/EmptyResponse;", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionValidationRequest;", "Lbr/com/xpinc/pix/pix_service/model/base/PixErrorResponse;", "(Lbr/com/xpinc/pix/pix_service/model/PixTransactionValidationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionSecondValidationRequest;", "(Lbr/com/xpinc/pix/pix_service/model/PixTransactionSecondValidationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixTransactionErrorResponse;", "", "p2", "p3", "p4", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawPlacesResponse;", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawStateResponse;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawCityResponse;", "Lbr/com/xpinc/pix/pix_service/model/KeyOption;", "Messages_gKt", "Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyResponse;", "(Lbr/com/xpinc/pix/pix_service/model/RegisterPixKeyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/DeleteKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/ActionResponse;", "(Lbr/com/xpinc/pix/pix_service/model/DeleteKeyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", "Lbr/com/xpinc/pix/pix_service/model/HomePixResponse;", "Lbr/com/xpinc/pix/pix_service/model/TwoFactorRequest;", "(Lbr/com/xpinc/pix/pix_service/model/TwoFactorRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/ValidateCodeRequest;", "Lbr/com/xpinc/pix/pix_service/model/TwoFactorCodeValidationResponse;", "(Lbr/com/xpinc/pix/pix_service/model/ValidateCodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/ClaimPixKeyRequest;", "(Lbr/com/xpinc/pix/pix_service/model/ClaimPixKeyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/AcceptKeyClaimRequest;", "(Lbr/com/xpinc/pix/pix_service/model/AcceptKeyClaimRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/CancelKeyClaimRequest;", "(Lbr/com/xpinc/pix/pix_service/model/CancelKeyClaimRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/CompleteKeyClaimRequest;", "(Lbr/com/xpinc/pix/pix_service/model/CompleteKeyClaimRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTabsResponse;", "WakelockPlusApi", "Lbr/com/xpinc/pix/pix_service/model/ChangePixLimitsRequest;", "Lbr/com/xpinc/pix/pix_service/model/LimitValidationResponse;", "(Lbr/com/xpinc/pix/pix_service/model/ChangePixLimitsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitCurrentOperationWindowsResponse;", "Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowRequest;", "Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowResponse;", "(Lbr/com/xpinc/pix/pix_service/model/limits/ChangePixLimitOperationWindowRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyRequest;", "Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyResponse;", "(Lbr/com/xpinc/pix/pix_service/model/TransferPixKeyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PixService {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @POST(ColorUtilsCompanion = Endpoints.ApimDict.REQUEST_CLAIM_CONFIRMATION)
    Object ColorUtils(@Body AcceptKeyClaimRequest acceptKeyClaimRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimDict.REQUEST_PIX_CHANGE_LIMITS_ENDPOINT)
    Object ColorUtils(@Body ChangePixLimitsRequest changePixLimitsRequest, Continuation<? super PixResponse<LimitValidationResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimTransactional.REQUEST_CREATE_PIX_DEVOLUTION_ENDPOINT)
    Object ColorUtils(@Body CreatePixDevolutionRequest createPixDevolutionRequest, Continuation<? super PixResponse<PixDevolutionDataResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimDict.REGISTER_KEY_ENDPOINT)
    Object ColorUtils(@Body RegisterPixKeyRequest registerPixKeyRequest, Continuation<? super PixResponse<RegisterPixKeyResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = "bff-mobile-pix-dict/v1/Customer/limit-times")
    Object ColorUtils(@Body ChangePixLimitOperationWindowRequest changePixLimitOperationWindowRequest, Continuation<? super PixResponse<ChangePixLimitOperationWindowResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimTransactional.GET_PIX_TRANSACTION_DETAIL_ENDPOINT)
    Object ColorUtils(@Path(IsEnabledMessageCompanion = "correlationId") String str, Continuation<? super PixResponse<PixTransactionDetailResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimTransactional.GET_PIX_WITHDRAW_PLACES)
    Object ColorUtils(@Query(ColorUtils = "q") String str, @Query(ColorUtils = "withdraw") boolean z, @Query(ColorUtils = "change") boolean z2, @Query(ColorUtils = "state") String str2, @Query(ColorUtils = "city") String str3, Continuation<? super PixResponse<List<PixWithdrawPlacesResponse>>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimDict.GET_PIX_HOME)
    Object ColorUtils(Continuation<? super PixResponse<HomePixResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimTransactional.REQUEST_GENERATE_QR_CODE_ENDPOINT)
    Object ColorUtilsCompanion(@Body GenerateStaticQrCodeRequest generateStaticQrCodeRequest, Continuation<? super PixResponse<QrCodeDataResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimTransactional.GET_PIX_TRANSACTION_ERROR)
    Object ColorUtilsCompanion(@Path(IsEnabledMessageCompanion = "correlationId") String str, Continuation<? super PixResponse<PixTransactionErrorResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimTransactional.GET_PIX_BANKS_ENDPOINT)
    Object ColorUtilsCompanion(Continuation<? super PixResponse<List<PixBankOptionResponse>>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimDict.REQUEST_CLAIM_CANCEL)
    Object FlutterError(@Body CancelKeyClaimRequest cancelKeyClaimRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimDict.REQUEST_CLAIM_PIX_KEY_ENDPOINT)
    Object FlutterError(@Body ClaimPixKeyRequest claimPixKeyRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimDict.REQUEST_COMPLETE_CLAIM)
    Object FlutterError(@Body CompleteKeyClaimRequest completeKeyClaimRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimDict.DELETE_KEY_ENDPOINT)
    Object FlutterError(@Body DeleteKeyRequest deleteKeyRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimTransactional.REQUEST_PIX_SECOND_TRANSACTION_VALIDATION_ENDPOINT)
    Object FlutterError(@Body PixTransactionSecondValidationRequest pixTransactionSecondValidationRequest, Continuation<? super PixResponse<ValidationResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimTransactional.GET_PIX_RECEIPT_ENDPOINT)
    Object FlutterError(@Path(IsEnabledMessageCompanion = "correlationId") String str, Continuation<? super PixResponse<PixReceiptResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = "bff-mobile-pix-dict/v1/Customer/limit-times")
    Object FlutterError(Continuation<? super PixResponse<PixLimitCurrentOperationWindowsResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimTransactional.REQUEST_PIX_PAYMENT_ORDER_ENDPOINT)
    Object IsEnabledMessage(@Body PixPaymentOrderRequest pixPaymentOrderRequest, Continuation<? super PixResponse<ValidationResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimTransactional.REQUEST_PIX_TRANSACTION_VALIDATION_V5_ENDPOINT)
    Object IsEnabledMessage(@Body PixTransactionValidationRequest pixTransactionValidationRequest, Continuation<? super PixErrorResponse<ValidationResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimTransactional.REQUEST_DECODE_QR_CODE_ENDPOINT)
    Object IsEnabledMessage(@Body QrCodeDecodeRequest qrCodeDecodeRequest, Continuation<? super PixResponse<QrCodeDecodedDataResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimDict.REQUEST_TWO_FACTOR_AUTH_V2_ENDPOINT)
    Object IsEnabledMessage(@Body TwoFactorRequest twoFactorRequest, Continuation<? super PixResponse<ActionResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimTransactional.CANCEL_PIX_TRANSACTION_V2_ENDPOINT)
    Object IsEnabledMessage(@Path(IsEnabledMessageCompanion = "correlationId") String str, @Body ReasonsCancelRequest reasonsCancelRequest, Continuation<? super PixResponse<EmptyResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimTransactional.GET_ACCOUNT_USER_INFO_ENDPOINT)
    Object IsEnabledMessage(@Path(IsEnabledMessageCompanion = "account") String str, @Path(IsEnabledMessageCompanion = "branch") String str2, Continuation<? super PixResponse<KeyUserDataInfoResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimTransactional.GET_KEY_USER_INFO_ENDPOINT)
    Object IsEnabledMessage(@Path(IsEnabledMessageCompanion = Constants.KEY) String str, Continuation<? super PixResponse<KeyUserDataInfoResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimDict.GET_V3_PIX_LIMITS_ENDPOINT)
    Object IsEnabledMessage(Continuation<? super PixResponse<PixLimitTabsResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimTransactional.REQUEST_CREATE_BY_BANK_ACCOUNT_ENDPOINT)
    Object IsEnabledMessageCompanion(@Body BankDataRequest bankDataRequest, Continuation<? super PixResponse<CreateByBankAccountResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimTransactional.REQUEST_PIX_TRANSACTION_VALIDATION_V4_ENDPOINT)
    Object IsEnabledMessageCompanion(@Body PixTransactionValidationRequest pixTransactionValidationRequest, Continuation<? super PixErrorResponse<ValidationResponse>> continuation) throws Exception;

    @PUT(FlutterError = Endpoints.ApimDict.POST_PIX_TRANSFER_KEY_SAME_ACCOUNT)
    Object IsEnabledMessageCompanion(@Body TransferPixKeyRequest transferPixKeyRequest, Continuation<? super PixErrorResponse<TransferPixKeyResponse>> continuation) throws Exception;

    @POST(ColorUtilsCompanion = Endpoints.ApimDict.CHECK_TWO_FACTOR_CODE_ENDPOINT)
    Object IsEnabledMessageCompanion(@Body ValidateCodeRequest validateCodeRequest, Continuation<? super PixResponse<TwoFactorCodeValidationResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimTransactional.GET_PIX_WITHDRAW_CITIES)
    Object IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "state") String str, Continuation<? super PixResponse<List<PixWithdrawCityResponse>>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimDict.GET_MY_KEYS_ENDPOINT)
    Object IsEnabledMessageCompanion(Continuation<? super PixResponse<List<PixKeyResponse>>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimDict.KEY_OPTIONS_ENDPOINT)
    Object Messages_gKt(Continuation<? super PixResponse<List<KeyOption>>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimTransactional.GET_USER_BALANCE_ENDPOINT)
    Object ToggleMessageCompanion(Continuation<? super PixResponse<UserBalanceResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimDict.GET_V4_PIX_LIMITS_ENDPOINT)
    Object WakelockPlusApi(Continuation<? super PixResponse<PixLimitTabsResponse>> continuation) throws Exception;

    @GET(ColorUtilsCompanion = Endpoints.ApimTransactional.GET_PIX_WITHDRAW_STATES)
    Object WakelockPlusApiCompanion(Continuation<? super PixResponse<List<PixWithdrawStateResponse>>> continuation) throws Exception;
}
