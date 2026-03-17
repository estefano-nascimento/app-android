package br.com.xpinc.finance.digitalaccount.service.api;

import br.com.xpinc.finance.digitalaccount.service.api.model.Endpoints;
import br.com.xpinc.finance.digitalaccount.service.model.BannerResponse;
import br.com.xpinc.finance.digitalaccount.service.model.CanReactivateResponse;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.finance.digitalaccount.service.model.PortabilityWidgetDataResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0002H'¢\u0006\u0004\b\b\u0010\u0006J!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00030\u0002H'¢\u0006\u0004\b\u000b\u0010\u0006J\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0002H'¢\u0006\u0004\b\r\u0010\u0006J\u001b\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00030\u0002H'¢\u0006\u0004\b\u000f\u0010\u0006J\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u0002H'¢\u0006\u0004\b\u0011\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/api/DigitalAccountService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/digitalaccount/service/model/BannerResponse;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "ColorUtils", "Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/CanReactivateResponse;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DigitalAccountService {
    @GET(ColorUtilsCompanion = "bff-mobile-digitalaccount/v4/home/financeposition")
    Single<Response<XPDigitalAccountResponse<DigitalAccountDataResponse>>> ColorUtils();

    @GET(ColorUtilsCompanion = "corporate-digitalaccounts-activation-bff/v1/digital-account/status-navigation")
    Single<Response<FinanceNavigationResponse>> ColorUtilsCompanion();

    @GET(ColorUtilsCompanion = Endpoints.GET_LAST_TRANSACTIONS)
    Single<Response<LastTransactionsResponse>> FlutterError();

    @GET(ColorUtilsCompanion = Endpoints.GET_CAN_REACTIVE_DIGITAL_ACCOUNT)
    Single<Response<CanReactivateResponse>> IsEnabledMessage();

    @GET(ColorUtilsCompanion = "corporate-digitalaccounts-home-bff/v3/banners/activation")
    Single<Response<BannerResponse>> IsEnabledMessageCompanion();

    @GET(ColorUtilsCompanion = Endpoints.GET_PORTABILITY_WIDGET_INFO)
    Single<Response<PortabilityWidgetDataResponse>> ToggleMessageCompanion();
}
