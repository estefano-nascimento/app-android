package br.com.xp.productoperations.terms.data.service;

import br.com.xp.productoperations.terms.data.service.model.InvestmentTermResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/terms/data/service/TermsWebViewService;", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/terms/data/service/model/InvestmentTermResponse;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lokhttp3/ResponseBody;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TermsWebViewService {
    @GET
    Single<ResponseBody> ColorUtilsCompanion(@Url String p0);

    @GET(ColorUtilsCompanion = "investment-funds-yield-mobile/api/v2/investment-funds/{id}/contract/")
    Single<Response<InvestmentTermResponse>> IsEnabledMessage(@Path(IsEnabledMessageCompanion = "id") String p0);
}
