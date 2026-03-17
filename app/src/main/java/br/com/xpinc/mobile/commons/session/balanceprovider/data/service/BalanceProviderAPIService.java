package br.com.xpinc.mobile.commons.session.balanceprovider.data.service;

import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.model.DigitalAccountBalanceResponse;
import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.model.FutureEntriesBalanceResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0002H'¢\u0006\u0004\b\b\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/BalanceProviderAPIService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/model/DigitalAccountBalanceResponse;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/service/model/FutureEntriesBalanceResponse;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BalanceProviderAPIService {
    @GET(ColorUtilsCompanion = "bff-mobile-digitalaccount/v1/future-entries/balance")
    Single<Response<FutureEntriesBalanceResponse>> FlutterError();

    @GET(ColorUtilsCompanion = "bff-mobile-digitalaccount/v1/digital-account/balance")
    Single<Response<DigitalAccountBalanceResponse>> IsEnabledMessageCompanion();
}
