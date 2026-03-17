package br.com.xpinc.finance.activation.service.api;

import br.com.xpinc.finance.activation.service.model.ActivationRequestWithAntiFraud;
import br.com.xpinc.finance.activation.service.model.ActivationRequestWithBiometry;
import br.com.xpinc.finance.activation.service.model.ActivationRequestWithOtp;
import br.com.xpinc.finance.activation.service.model.ActivationResponse;
import br.com.xpinc.finance.activation.service.model.BankAccountStatusResponse;
import br.com.xpinc.finance.activation.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.activation.service.model.BannerResponse;
import br.com.xpinc.finance.activation.service.model.cards.TermAndConditionContentResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aJ\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\f\u0010\u000bJ\u001b\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00030\u0002H'¢\u0006\u0004\b\u000e\u0010\u0006J+\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u000fH'¢\u0006\u0004\b\u0005\u0010\u0012J!\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00100\u00030\u0002H'¢\u0006\u0004\b\f\u0010\u0006J!\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00100\u00030\u0002H'¢\u0006\u0004\b\u0015\u0010\u0006J+\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0016H'¢\u0006\u0004\b\u0005\u0010\u0017J%\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0018H'¢\u0006\u0004\b\u0015\u0010\u0019J\u001b\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\n\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/activation/service/api/IActivationAccountService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Ljava/lang/Void;", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "p0", "Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/activation/service/model/BannerResponse;", "FlutterError", "Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithOtp;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "Lbr/com/xpinc/finance/activation/service/model/ActivationResponse;", "(Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithOtp;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/BankAccountStatusResponse;", "Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;", "ColorUtils", "Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithBiometry;", "(Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithBiometry;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithAntiFraud;", "(Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithAntiFraud;)Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IActivationAccountService {
    public static final String ACTIVATE_FINANCE_SERVICES_WITH_ANTI_FRAUD = "corporate-digitalaccounts-activation-bff/v1/digital-account/activation";
    public static final String ACTIVATE_FINANCE_V1_SERVICES = "bff-mobile-digitalaccount/v1/accountactivations";
    public static final String ACTIVATE_FINANCE_V3_SERVICES = "bff-mobile-digitalaccount/v3/accountactivations";
    public static final String BANK_ACCOUNT_STATUS = "bff-mobile-digitalaccount/v1/accountactivations/customer/bankstatus";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessageCompanion;
    public static final String GET_BANK_ACTIVATION_TERM = "bff-mobile-digitalaccount/v1/accountactivations/terms";
    public static final String GET_BANNERS_ACCOUNT_IN_WAIT_LIST = "corporate-digitalaccounts-home-bff/v3/banners/activation";
    public static final String GET_CUSTOMER_INFORMATION = "bff-mobile-digitalaccount/v1/accountactivations/customer";
    public static final String GET_TERM = "xpinc-cards-bff/api/v1/term/{termId}";
    public static final String GET_USE_ANTIFRAUD_SDK = "corporate-digitalaccounts-activation-bff/v1/digital-account/activation/use-sdk-antifraud";
    public static final String POST_ACCEPT_TERM = "xpinc-cards-bff/api/v1/term/{termId}/acceptance";
    public static final String POST_INSERT_ACCOUNT_IN_WAIT_LIST = "corporate-digitalaccounts-activation-bff/v1/waiting-list/insert-account";

    @GET(ColorUtilsCompanion = "bff-mobile-digitalaccount/v1/accountactivations/terms")
    Single<Response<XPDigitalAccountResponse<BankActivationTermResponse>>> ColorUtils();

    @POST(ColorUtilsCompanion = "corporate-digitalaccounts-activation-bff/v1/digital-account/activation")
    Single<Response<Void>> ColorUtils(@Body ActivationRequestWithAntiFraud p0);

    @GET(ColorUtilsCompanion = BANK_ACCOUNT_STATUS)
    Single<Response<XPDigitalAccountResponse<BankAccountStatusResponse>>> ColorUtilsCompanion();

    @POST(ColorUtilsCompanion = "xpinc-cards-bff/api/v1/term/{termId}/acceptance")
    Single<Response<Void>> ColorUtilsCompanion(@Path(IsEnabledMessageCompanion = "termId") String p0);

    @GET(ColorUtilsCompanion = "corporate-digitalaccounts-home-bff/v3/banners/activation")
    Single<Response<BannerResponse>> FlutterError();

    @POST(ColorUtilsCompanion = POST_INSERT_ACCOUNT_IN_WAIT_LIST)
    Single<Response<Void>> IsEnabledMessage();

    @POST(ColorUtilsCompanion = ACTIVATE_FINANCE_V3_SERVICES)
    Single<Response<XPDigitalAccountResponse<ActivationResponse>>> IsEnabledMessage(@Body ActivationRequestWithBiometry p0);

    @POST(ColorUtilsCompanion = ACTIVATE_FINANCE_V1_SERVICES)
    Single<Response<XPDigitalAccountResponse<ActivationResponse>>> IsEnabledMessage(@Body ActivationRequestWithOtp p0);

    @GET(ColorUtilsCompanion = GET_USE_ANTIFRAUD_SDK)
    Single<Response<Void>> IsEnabledMessageCompanion();

    @GET(ColorUtilsCompanion = GET_TERM)
    Single<Response<TermAndConditionContentResponse>> IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "termId") String p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/service/api/IActivationAccountService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        static final /* synthetic */ Companion IsEnabledMessageCompanion = new Companion();

        private Companion() {
        }

        static {
            int i = ColorUtilsCompanion + 49;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
