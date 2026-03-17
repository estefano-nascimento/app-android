package br.com.xpinc.finance.transference.service;

import br.com.xpinc.finance.service.core.model.SignatureKeys;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse;
import br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountLimitResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import br.com.xpinc.finance.transference.service.model.TEDBanksResponse;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountResponse;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response;
import br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 (2\u00020\u0001:\u0001(J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0005\u0010\u000bJ%\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u0002H'¢\u0006\u0004\b\u0010\u0010\u0006J1\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u00122\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0013H'¢\u0006\u0004\b\u0010\u0010\u0016J1\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u00122\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0013H'¢\u0006\u0004\b\u0017\u0010\u0016J;\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u00122\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0001\u0010\u0019\u001a\u00020\u0018H'¢\u0006\u0004\b\u0005\u0010\u001bJ/\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\u0018H'¢\u0006\u0004\b\u0010\u0010\u001cJ%\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\t0\u00022\b\b\u0001\u0010\b\u001a\u00020\u0013H'¢\u0006\u0004\b\u000e\u0010\u001eJ\u001b\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\t0\u0002H'¢\u0006\u0004\b\u000e\u0010\u0006J5\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u00182\b\b\u0001\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u000e\u0010 J%\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\t0\u00022\b\b\u0001\u0010\b\u001a\u00020\u0013H'¢\u0006\u0004\b\u0010\u0010\u001eJ!\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\t0\u00030\u0002H'¢\u0006\u0004\b#\u0010\u0006J/\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\t0\u00022\b\b\u0001\u0010\b\u001a\u00020$2\b\b\u0001\u0010\u0014\u001a\u00020%H'¢\u0006\u0004\b\u0017\u0010'"}, d2 = {"Lbr/com/xpinc/finance/transference/service/TransferenceService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/finance/transference/service/model/TEDBanksResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;", "p0", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountResponse;", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "", "", "p1", "Ljava/lang/Void;", "(DLjava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "", "p2", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "(DLjava/lang/String;I)Lio/reactivex/Single;", "(DI)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/BusinessDayValidationResponse;", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/WithdrawalContextResponse;", "(ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "ColorUtils", "", "Lbr/com/xpinc/finance/service/core/model/SignatureKeys;", "Lbr/com/xpinc/finance/transference/service/model/CancelWithdrawalResponse;", "(JLbr/com/xpinc/finance/service/core/model/SignatureKeys;)Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TransferenceService {
    public static final String CANCEL_WITHDRAWAL = "bff-mobile-digitalaccount/v1/withdrawal/schedule/{withdrawalCode}";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;
    public static final String GET_ACCOUNT_DETAILS = "corporate-digitalaccount-transfer-bff/v1/customer/customer-personal-information/brand/{brandCode}/account/{accountCode}";
    public static final String GET_ALLOW_LIST_SELF_TED = "corporate-digitalaccount-transfer-bff/v1/flags/allow-self-ted";
    public static final String GET_ALLOW_LIST_TED_THIRD_PARTY = "corporate-digitalaccount-transfer-bff/v1/flags/allow-third-party-ted";
    public static final String GET_BUSINESS_DAY = "bff-mobile-digitalaccount/v1/calendars/GetValidBusinessDays/{selectedDate}";
    public static final String GET_DIGITAL_ACCOUNT_SCHEDULE_TRANSFERENCE_LIMIT = "corporate-digitalaccount-transfer-bff/v1/transfer/schedule-limit";
    public static final String GET_DIGITAL_ACCOUNT_TRANSFERENCE_CONTEXT = "corporate-digitalaccount-transfer-bff/v1/digital-account/balance";
    public static final String GET_DIGITAL_ACCOUNT_TRANSFERENCE_LIMIT = "corporate-digitalaccount-limits/v1/limits/verify/product/{productId}/amount/{amount}";
    public static final String GET_HAS_TRANSFER_DUPLICITY_DIGITAL_ACCOUNT = "corporate-digitalaccount-transfer-bff/v1/transfer/has-duplicity";
    public static final String GET_HAS_TRANSFER_DUPLICITY_INVESTMENT_ACCOUNT = "bff-mobile-digitalaccount/v1/withdrawal/has-duplicity";
    public static final String GET_SELF_PERSONAL_INFORMATION = "corporate-digitalaccount-transfer-bff/v1/customer/self-personal-information";
    public static final String GET_TED_BANKS = "corporate-digitalaccount-transfer-bff/v1/banks";
    public static final String GET_USER_BANK_ACCOUNTS = "bff-mobile-digitalaccount/v1/withdrawal/bank-accounts";
    public static final String GET_VALID_DATE = "corporate-digitalaccount-transfer-bff/v1/calendar/business-day/{selectedDate}";
    public static final String GET_WITHDRAWAL_BALANCE = "bff-mobile-digitalaccount/v1/withdrawal/balance";
    public static final String POST_TED_SELF_TRANSFER = "corporate-digitalaccount-transfer-bff/v2/ted/self-transfer";
    public static final String POST_TED_THIRD_PARTY = "corporate-digitalaccount-transfer-bff/v2/ted/third-party-transfer";
    public static final String POST_TED_TO_DIGITAL_ACCOUNT = "bff-mobile-digitalaccount/v1/withdrawal/digital-account";
    public static final String POST_TED_TO_INVESTMENT_ACCOUNT = "corporate-digitalaccount-transfer-bff/v1/wallet";
    public static final String POST_TEF = "corporate-digitalaccount-transfer-bff/v1/tef/transfer";
    public static final String POST_WITHDRAWAL = "bff-mobile-digitalaccount/v2/withdrawal";

    @GET(ColorUtilsCompanion = GET_DIGITAL_ACCOUNT_TRANSFERENCE_CONTEXT)
    Single<Response<XPDigitalAccountResponse<DigitalAccountTransferenceContextResponse>>> ColorUtils();

    @GET(ColorUtilsCompanion = GET_HAS_TRANSFER_DUPLICITY_DIGITAL_ACCOUNT)
    Single<Response<Void>> ColorUtilsCompanion(@Query(ColorUtils = "amount") double p0, @Query(ColorUtils = "scheduledDate") String p1);

    @HTTP(ColorUtilsCompanion = true, IsEnabledMessage = CANCEL_WITHDRAWAL, IsEnabledMessageCompanion = "DELETE")
    Single<XPDigitalAccountResponse<CancelWithdrawalResponse>> ColorUtilsCompanion(@Path(IsEnabledMessageCompanion = "withdrawalCode") long p0, @Body SignatureKeys p1);

    @GET(ColorUtilsCompanion = GET_SELF_PERSONAL_INFORMATION)
    Single<Response<AccountDetailsResponse>> FlutterError();

    @GET(ColorUtilsCompanion = GET_DIGITAL_ACCOUNT_TRANSFERENCE_LIMIT)
    Single<Response<DigitalAccountLimitResponse>> FlutterError(@Path(IsEnabledMessageCompanion = "amount") double p0, @Path(IsEnabledMessageCompanion = "productId") int p1);

    @GET(ColorUtilsCompanion = GET_HAS_TRANSFER_DUPLICITY_INVESTMENT_ACCOUNT)
    Single<Response<Void>> FlutterError(@Query(ColorUtils = "amount") double p0, @Query(ColorUtils = "schedulingDate") String p1);

    @POST(ColorUtilsCompanion = POST_TED_THIRD_PARTY)
    Single<Response<TransferenceUsingAgencyAndAccountV2Response>> FlutterError(@Body TransferenceUsingAgencyAndAccountV2Request p0);

    @GET(ColorUtilsCompanion = GET_VALID_DATE)
    Single<XPDigitalAccountResponse<DigitalAccountValidationDateResponse>> FlutterError(@Path(IsEnabledMessageCompanion = "selectedDate") String p0);

    @GET(ColorUtilsCompanion = GET_TED_BANKS)
    Single<Response<TEDBanksResponse>> IsEnabledMessage();

    @GET(ColorUtilsCompanion = GET_DIGITAL_ACCOUNT_SCHEDULE_TRANSFERENCE_LIMIT)
    Single<Response<DigitalAccountLimitResponse>> IsEnabledMessage(@Query(ColorUtils = "amount") double p0, @Query(ColorUtils = "scheduledDate") String p1, @Query(ColorUtils = "productCode") int p2);

    @POST(ColorUtilsCompanion = POST_TEF)
    Single<Response<XPDigitalAccountResponse<TransferenceToOtherXPAccountResponse>>> IsEnabledMessage(@Body TransferenceToOtherXPAccountRequest p0);

    @GET(ColorUtilsCompanion = GET_WITHDRAWAL_BALANCE)
    Single<XPDigitalAccountResponse<WithdrawalContextResponse>> IsEnabledMessageCompanion();

    @GET(ColorUtilsCompanion = GET_ACCOUNT_DETAILS)
    Single<Response<XPDigitalAccountResponse<AccountDetailsResponse>>> IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "brandCode") int p0, @Path(IsEnabledMessageCompanion = "accountCode") String p1);

    @POST(ColorUtilsCompanion = POST_TED_SELF_TRANSFER)
    Single<Response<TransferenceUsingAgencyAndAccountV2Response>> IsEnabledMessageCompanion(@Body TransferenceUsingAgencyAndAccountV2Request p0);

    @GET(ColorUtilsCompanion = GET_BUSINESS_DAY)
    Single<XPDigitalAccountResponse<BusinessDayValidationResponse>> IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "selectedDate") String p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/service/TransferenceService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        static {
            int i = IsEnabledMessageCompanion + 109;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
