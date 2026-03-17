package br.com.xp.productoperations.redemption.data;

import android.content.Context;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import io.reactivex.Single;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0018\u0010\u001bJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0011\u0010 \u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0018\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010#"}, d2 = {"Lbr/com/xp/productoperations/redemption/data/RedemptionFlowRepositoryMock;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IRepository;", "Lcom/squareup/moshi/Moshi;", "p0", "Landroid/content/Context;", "p1", "<init>", "(Lcom/squareup/moshi/Moshi;Landroid/content/Context;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "", "p2", "", "p3", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "ColorUtils", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "FlutterError", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "(Ljava/lang/String;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lcom/squareup/moshi/Moshi;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroid/content/Context;", "", "J"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RedemptionFlowRepositoryMock implements RedemptionFlowContract.IRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Moshi ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long FlutterError;
    private final Context IsEnabledMessageCompanion;

    @Inject
    public RedemptionFlowRepositoryMock(Moshi moshi, Context context) {
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = moshi;
        this.IsEnabledMessageCompanion = context;
        this.FlutterError = 1L;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IRepository
    public final Single<Response<BaseOrderResponse>> ColorUtils(FixedIncomeOrderRequest p0, Customer p1, String p2, int p3) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        JsonAdapter jsonAdapterAdapter = this.ColorUtilsCompanion.adapter(BaseOrderResponse.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Single<Response<BaseOrderResponse>> singleDelay = Single.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.IsEnabledMessageCompanion, "create_funds_order_response.json")))).delay(this.FlutterError, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        int i4 = ColorUtilsCompanion + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return singleDelay;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IRepository
    public final Single<Response<BaseOrderResponse>> IsEnabledMessage(FundsOrderRequest p0, String p1, int p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        JsonAdapter jsonAdapterAdapter = this.ColorUtilsCompanion.adapter(BaseOrderResponse.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Single<Response<BaseOrderResponse>> singleDelay = Single.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.IsEnabledMessageCompanion, "create_funds_order_response.json")))).delay(this.FlutterError, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        int i4 = ColorUtilsCompanion + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return singleDelay;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IRepository
    public final Single<Response<CreateOrderGenericResponse>> FlutterError(TreasuryOrderRequest p0, String p1, int p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        JsonAdapter jsonAdapterAdapter = this.ColorUtilsCompanion.adapter(CreateOrderGenericResponse.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Single<Response<CreateOrderGenericResponse>> singleDelay = Single.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.IsEnabledMessageCompanion, "create_funds_order_response.json")))).delay(this.FlutterError, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        int i4 = ColorUtils + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleDelay;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[PHI: r4
      0x0032: PHI (r4v3 com.squareup.moshi.JsonAdapter) = (r4v2 com.squareup.moshi.JsonAdapter), (r4v19 com.squareup.moshi.JsonAdapter) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<retrofit2.Response<br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation>> FlutterError(java.lang.String r4, int r5, java.lang.String r6) {
        /*
            r3 = this;
            r6 = 2
            int r0 = r6 % r6
            int r0 = br.com.xp.productoperations.redemption.data.RedemptionFlowRepositoryMock.ColorUtilsCompanion
            int r0 = r0 + 45
            int r1 = r0 % 128
            br.com.xp.productoperations.redemption.data.RedemptionFlowRepositoryMock.ColorUtils = r1
            int r0 = r0 % r6
            java.lang.String r1 = ""
            if (r0 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            com.squareup.moshi.Moshi r4 = r3.ColorUtilsCompanion
            java.lang.Class<br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation> r0 = br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation.class
            com.squareup.moshi.JsonAdapter r4 = r4.adapter(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            if (r5 == 0) goto L86
            goto L32
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            com.squareup.moshi.Moshi r4 = r3.ColorUtilsCompanion
            java.lang.Class<br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation> r0 = br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation.class
            com.squareup.moshi.JsonAdapter r4 = r4.adapter(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            r0 = 1
            if (r5 == r0) goto L86
        L32:
            int r0 = br.com.xp.productoperations.redemption.data.RedemptionFlowRepositoryMock.ColorUtilsCompanion
            int r0 = r0 + 103
            int r2 = r0 % 128
            br.com.xp.productoperations.redemption.data.RedemptionFlowRepositoryMock.ColorUtils = r2
            int r0 = r0 % r6
            r0 = 6
            if (r5 != r0) goto L86
            int r2 = r2 + 75
            int r5 = r2 % 128
            br.com.xp.productoperations.redemption.data.RedemptionFlowRepositoryMock.ColorUtilsCompanion = r5
            int r2 = r2 % r6
            java.lang.String r5 = "treasury_order_redemption_validation.json"
            if (r2 != 0) goto L67
            android.content.Context r6 = r3.IsEnabledMessageCompanion
            java.lang.String r5 = br.com.xp.shared.extensions.ContextExtensionKt.ColorUtils(r6, r5)
            java.lang.Object r4 = r4.fromJson(r5)
            retrofit2.Response r4 = retrofit2.Response.ColorUtilsCompanion(r4)
            io.reactivex.Single r4 = io.reactivex.Single.just(r4)
            long r5 = r3.FlutterError
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Single r4 = r4.delay(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            goto La5
        L67:
            android.content.Context r6 = r3.IsEnabledMessageCompanion
            java.lang.String r5 = br.com.xp.shared.extensions.ContextExtensionKt.ColorUtils(r6, r5)
            java.lang.Object r4 = r4.fromJson(r5)
            retrofit2.Response r4 = retrofit2.Response.ColorUtilsCompanion(r4)
            io.reactivex.Single r4 = io.reactivex.Single.just(r4)
            long r5 = r3.FlutterError
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Single r4 = r4.delay(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            r4 = 0
            throw r4
        L86:
            android.content.Context r5 = r3.IsEnabledMessageCompanion
            java.lang.String r6 = "funds_redemption_order_validation.json"
            java.lang.String r5 = br.com.xp.shared.extensions.ContextExtensionKt.ColorUtils(r5, r6)
            java.lang.Object r4 = r4.fromJson(r5)
            retrofit2.Response r4 = retrofit2.Response.ColorUtilsCompanion(r4)
            io.reactivex.Single r4 = io.reactivex.Single.just(r4)
            long r5 = r3.FlutterError
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Single r4 = r4.delay(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
        La5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.data.RedemptionFlowRepositoryMock.FlutterError(java.lang.String, int, java.lang.String):io.reactivex.Single");
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IRepository
    public final Single<DateValid> ColorUtils(String p0) throws IOException {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        JsonAdapter jsonAdapterAdapter = this.ColorUtilsCompanion.adapter(DateValid.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Object objFromJson = jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.IsEnabledMessageCompanion, "treasury_date_valitation.json"));
        Intrinsics.checkNotNull(objFromJson);
        Single<DateValid> singleDelay = Single.just(objFromJson).delay(this.FlutterError, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        int i4 = ColorUtilsCompanion + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleDelay;
    }
}
