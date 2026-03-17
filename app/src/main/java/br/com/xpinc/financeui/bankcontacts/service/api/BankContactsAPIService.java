package br.com.xpinc.financeui.bankcontacts.service.api;

import br.com.xpinc.financeui.bankcontacts.service.model.ActionBoolResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.BankContactResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.BeneficiaryLimitResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J1\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u000bH'¢\u0006\u0004\b\u0010\u0010\u000eJ/\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u000bH'¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/api/BankContactsAPIService;", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactsBaseResponse;", "", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactResponse;", "IsEnabledMessage", "(I)Lio/reactivex/Single;", "", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryLimitResponse;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/ActionBoolResponse;", "ColorUtilsCompanion", "p1", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BankContactsAPIService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessageCompanion;

    @DELETE(ColorUtilsCompanion = "corporate-digitalaccount-transfer-contact/v1/contacts/{CONTACT_ID}/account/{ACCOUNT_ID}")
    Single<Response<ActionBoolResponse>> ColorUtils(@Path(IsEnabledMessageCompanion = "CONTACT_ID") String p0, @Path(IsEnabledMessageCompanion = "ACCOUNT_ID") String p1);

    @DELETE(ColorUtilsCompanion = "corporate-digitalaccount-transfer-contact/v1/contacts/{CONTACT_ID}")
    Single<Response<ActionBoolResponse>> ColorUtilsCompanion(@Path(IsEnabledMessageCompanion = "CONTACT_ID") String p0);

    @GET(ColorUtilsCompanion = "bff-mobile-pix-dict/v1/beneficiary/limit")
    Single<Response<BankContactsBaseResponse<BeneficiaryLimitResponse>>> FlutterError(@Header(IsEnabledMessageCompanion = "taxIdNumber") String p0);

    @GET(ColorUtilsCompanion = "corporate-digitalaccount-transfer-contact/v1/contacts")
    Single<Response<BankContactsBaseResponse<List<BankContactResponse>>>> IsEnabledMessage(@Query(ColorUtils = "productFilter") int p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/api/BankContactsAPIService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        static final /* synthetic */ Companion IsEnabledMessageCompanion = new Companion();

        private Companion() {
        }

        static {
            int i = ColorUtils + 3;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
