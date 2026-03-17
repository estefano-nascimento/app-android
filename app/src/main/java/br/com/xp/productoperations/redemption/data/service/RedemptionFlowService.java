package br.com.xp.productoperations.redemption.data.service;

import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J9\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0001H'¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0001H'¢\u0006\u0004\b\r\u0010\u000bJ;\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0004H'¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/productoperations/redemption/data/service/RedemptionFlowService;", "", "", "p0", "", "p1", "p2", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "ColorUtilsCompanion", "(ILjava/lang/String;Ljava/lang/Object;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "IsEnabledMessageCompanion", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "ColorUtils", "(ILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RedemptionFlowService {
    @GET(ColorUtilsCompanion = "mobile-center/v1/products/{productId}/assets/{assetId}/redemption-validation")
    Single<Response<OrderProductValidation>> ColorUtils(@Path(IsEnabledMessageCompanion = "productId") int p0, @Path(IsEnabledMessageCompanion = "assetId") String p1, @Query(ColorUtils = "notificationId") String p2);

    @POST(ColorUtilsCompanion = "mobile-center/v1/products/{productId}/assets/{assetId}/redemption")
    Single<Response<BaseOrderResponse>> ColorUtilsCompanion(@Path(IsEnabledMessageCompanion = "productId") int p0, @Path(IsEnabledMessageCompanion = "assetId") String p1, @Body Object p2);

    @GET(ColorUtilsCompanion = "treasury-yield-mobile/v1/calendars/scheduled")
    Single<DateValid> FlutterError(@Query(ColorUtils = "scheduleDate", IsEnabledMessage = true) String p0);

    @POST(ColorUtilsCompanion = "mobile-center/v1/products/{productId}/assets/{assetId}/redemption")
    Single<Response<CreateOrderGenericResponse>> IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "productId") int p0, @Path(IsEnabledMessageCompanion = "assetId") String p1, @Body Object p2);
}
