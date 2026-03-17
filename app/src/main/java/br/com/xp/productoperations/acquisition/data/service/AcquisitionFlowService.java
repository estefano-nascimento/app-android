package br.com.xp.productoperations.acquisition.data.service;

import br.com.xp.base.SignatureKeys;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.PrivateCreditValidation;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.productoperations.terms.data.service.model.AcceptTermResponse;
import io.reactivex.Flowable;
import io.reactivex.Single;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JC\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H'¢\u0006\u0004\b\u000b\u0010\fJC\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H'¢\u0006\u0004\b\r\u0010\fJ/\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t0\u000f2\b\b\u0001\u0010\u0002\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u000eH'¢\u0006\u0004\b\u000b\u0010\u0011J/\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\t0\u000f2\b\b\u0001\u0010\u0002\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0012H'¢\u0006\u0004\b\u0014\u0010\u0015J;\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\t0\u000f2\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'¢\u0006\u0004\b\u000b\u0010\u0017J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\b\b\u0001\u0010\u0002\u001a\u00020\u0005H'¢\u0006\u0004\b\u000b\u0010\u0019JC\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\t0\b2\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H'¢\u0006\u0004\b\u001b\u0010\fJ\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001d0\b2\b\b\u0001\u0010\u0002\u001a\u00020\u001cH'¢\u0006\u0004\b\u0014\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\bH'¢\u0006\u0004\b \u0010!"}, d2 = {"Lbr/com/xp/productoperations/acquisition/data/service/AcquisitionFlowService;", "", "p0", "", "p1", "", "p2", "p3", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "IsEnabledMessage", "(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xp/base/SignatureKeys;", "Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/terms/data/service/model/AcceptTermResponse;", "(Ljava/lang/String;Lbr/com/xp/base/SignatureKeys;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "Lokhttp3/ResponseBody;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "(ILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "ColorUtils", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditValidation;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;)Lio/reactivex/Single;", "", "FlutterError", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AcquisitionFlowService {
    @POST(ColorUtilsCompanion = "mobile-center/v1/products/{productId}/assets/{assetId}/order")
    Single<Response<BaseOrderResponse>> ColorUtils(@Body Object p0, @Path(IsEnabledMessageCompanion = "productId") int p1, @Path(IsEnabledMessageCompanion = "assetId") String p2, @Query(ColorUtils = "notificationId") String p3);

    @PATCH(IsEnabledMessage = "mobile-center/v1/products/{productId}/assets/orders/{orderId}")
    Single<Response<CreateOrderGenericResponse>> ColorUtilsCompanion(@Body Object p0, @Path(IsEnabledMessageCompanion = "productId") int p1, @Path(IsEnabledMessageCompanion = "orderId") String p2, @Query(ColorUtils = "notificationId") String p3);

    @GET(ColorUtilsCompanion = "portfolio/suitability/v1/sak-rollout")
    Single<Boolean> FlutterError();

    @GET(ColorUtilsCompanion = "mobile-center/v1/products/{productId}/assets/{assetId}/order-validation")
    Flowable<Response<OrderProductValidation>> IsEnabledMessage(@Path(IsEnabledMessageCompanion = "productId") int p0, @Path(IsEnabledMessageCompanion = "assetId") String p1, @Query(ColorUtils = "notificationId") String p2);

    @GET(ColorUtilsCompanion = "treasury-yield-mobile/v1/calendars/scheduled")
    Flowable<DateValid> IsEnabledMessage(@Query(ColorUtils = "scheduleDate", IsEnabledMessage = true) String p0);

    @PUT(FlutterError = "investment-funds-yield-mobile/api/v2/investment-funds/{id}/term/sign")
    Flowable<Response<AcceptTermResponse>> IsEnabledMessage(@Path(IsEnabledMessageCompanion = "id") String p0, @Body SignatureKeys p1);

    @POST(ColorUtilsCompanion = "mobile-center/v1/products/{productId}/assets/{assetId}/order")
    Single<Response<CreateOrderGenericResponse>> IsEnabledMessage(@Body Object p0, @Path(IsEnabledMessageCompanion = "productId") int p1, @Path(IsEnabledMessageCompanion = "assetId") String p2, @Query(ColorUtils = "notificationId") String p3);

    @POST
    Flowable<Response<ResponseBody>> IsEnabledMessageCompanion(@Url String p0, @Body SuitabilityAcceptRequest p1);

    @POST(ColorUtilsCompanion = "fixedincome-yield-mobile/v1/customers/private-credit-validation")
    Single<PrivateCreditValidation> IsEnabledMessageCompanion(@Body FixedIncomeOrderRequest p0);
}
