package br.com.xpinc.finance.digitalaccount.service.api;

import br.com.xpinc.finance.digitalaccount.service.api.model.Endpoints;
import br.com.xpinc.finance.digitalaccount.service.model.IsFlutterHomeAvailableResponse;
import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0002H'¢\u0006\u0004\b\b\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/api/DigitalAccountApiGeeService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/finance/digitalaccount/service/model/IsFlutterHomeAvailableResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DigitalAccountApiGeeService {
    @GET(ColorUtilsCompanion = Endpoints.GET_IS_FLUTTER_HOME_AVAILABLE)
    Single<Response<IsFlutterHomeAvailableResponse>> ColorUtilsCompanion();

    @GET(ColorUtilsCompanion = Endpoints.GET_OVERDRAFT)
    Single<Response<OverdraftResponse>> IsEnabledMessage();
}
