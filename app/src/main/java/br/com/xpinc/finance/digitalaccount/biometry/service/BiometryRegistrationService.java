package br.com.xpinc.finance.digitalaccount.biometry.service;

import br.com.xpinc.finance.digitalaccount.biometry.service.model.ActivationRequestWithAntiFraud;
import br.com.xpinc.finance.digitalaccount.biometry.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\t\u001a\u00020\u000bH§@¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\fH§@¢\u0006\u0004\b\t\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/service/BiometryRegistrationService;", "", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/BankActivationTermResponse;", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/ActivationRequestWithAntiFraud;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/ActivationRequestWithAntiFraud;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BiometryRegistrationService {
    public static final String ACTIVATE_FINANCE_SERVICES_WITH_ANTI_FRAUD = "corporate-digitalaccounts-activation-bff/v1/digital-account/activation";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtils;
    public static final String GET_BANK_ACTIVATION_TERM = "bff-mobile-digitalaccount/v1/accountactivations/terms";
    public static final String GET_FINANCE_NAVIGATION = "corporate-digitalaccounts-activation-bff/v1/digital-account/status-navigation";
    public static final String POST_ACCEPT_TERM = "xpinc-cards-bff/api/v1/term/{termId}/acceptance";

    @GET(ColorUtilsCompanion = "bff-mobile-digitalaccount/v1/accountactivations/terms")
    Object ColorUtils(Continuation<? super XPDigitalAccountResponse<BankActivationTermResponse>> continuation);

    @POST(ColorUtilsCompanion = "corporate-digitalaccounts-activation-bff/v1/digital-account/activation")
    Object IsEnabledMessageCompanion(@Body ActivationRequestWithAntiFraud activationRequestWithAntiFraud, Continuation<? super Unit> continuation);

    @POST(ColorUtilsCompanion = "xpinc-cards-bff/api/v1/term/{termId}/acceptance")
    Object IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "termId") String str, Continuation<? super Unit> continuation);

    @GET(ColorUtilsCompanion = "corporate-digitalaccounts-activation-bff/v1/digital-account/status-navigation")
    Object IsEnabledMessageCompanion(Continuation<? super FinanceNavigationResponse> continuation);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/service/BiometryRegistrationService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtils = new Companion();
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        static {
            int i = ColorUtilsCompanion + 93;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
