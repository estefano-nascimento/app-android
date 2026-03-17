package br.com.xp.productoperations.acquisition.data;

import android.content.Context;
import br.com.xp.base.SignatureKeys;
import br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.PrivateCreditTerm;
import br.com.xp.productoperations.acquisition.domain.model.PrivateCreditValidation;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.productoperations.terms.data.service.model.AcceptTermResponse;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import io.reactivex.Flowable;
import io.reactivex.Single;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonToStringWriter;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u0010J+\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00140\u00132\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\u0006\u0010\u0003\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\r\u0010\u001dJ5\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00140\u00132\u0006\u0010\u0003\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b \u0010!J3\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00140\u000b2\u0006\u0010\u0003\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\r\u0010$J3\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00140\u000b2\u0006\u0010\u0003\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010'J3\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00140\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\r\u0010(J3\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00140\u000b2\u0006\u0010\u0003\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010+J+\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00140\u000b2\u0006\u0010\u0003\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\r\u0010,R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u0011\u0010 \u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b*\u0010.R\u0011\u0010*\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010/"}, d2 = {"Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowRepositoryMock;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IRepository;", "Landroid/content/Context;", "p0", "Lcom/squareup/moshi/Moshi;", "p1", "Lbr/com/xp/productoperations/acquisition/data/service/AcquisitionFlowService;", "p2", "<init>", "(Landroid/content/Context;Lcom/squareup/moshi/Moshi;Lbr/com/xp/productoperations/acquisition/data/service/AcquisitionFlowService;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditValidation;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;)Lio/reactivex/Single;", "", "()Lio/reactivex/Single;", "", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "Lio/reactivex/Flowable;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "FlutterError", "(Ljava/lang/String;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;)Lio/reactivex/Flowable;", "Lbr/com/xp/base/SignatureKeys;", "Lbr/com/xp/productoperations/terms/data/service/model/AcceptTermResponse;", "ColorUtilsCompanion", "(Ljava/lang/String;Lbr/com/xp/base/SignatureKeys;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "IsEnabledMessageCompanion", "(ILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "ColorUtils", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;I)Lio/reactivex/Single;", "Landroid/content/Context;", "Lcom/squareup/moshi/Moshi;", "Lbr/com/xp/productoperations/acquisition/data/service/AcquisitionFlowService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFlowRepositoryMock implements AcquisitionFlowContract.IRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Moshi IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionFlowService ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = ~i;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i8 | i3 | i);
        int i12 = (~(i | i3)) | (~(i7 | i9)) | i8;
        int i13 = i4 + i3 + i5 + (62936680 * i2) + ((-2032430997) * i6);
        int i14 = i13 * i13;
        int i15 = ((-476632153) * i4) + 797966336 + (1756943451 * i3) + (i10 * (-1030695846)) + ((-1030695846) * i11) + (1030695846 * i12) + ((-1507328000) * i5) + ((-264241152) * i2) + ((-222822400) * i6) + (2040594432 * i14);
        int i16 = ((i4 * 1175661207) - 43826732) + (i3 * 1175659659) + (i10 * (-774)) + (i11 * (-774)) + (i12 * 774) + (i5 * 1175660433) + (i2 * 1188219112) + (i6 * (-816965221)) + (i14 * 1798373376);
        return i15 + ((i16 * i16) * 914292736) != 1 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public AcquisitionFlowRepositoryMock(Context context, Moshi moshi, AcquisitionFlowService acquisitionFlowService) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(acquisitionFlowService, "");
        this.FlutterError = context;
        this.IsEnabledMessageCompanion = moshi;
        this.ColorUtils = acquisitionFlowService;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter((FixedIncomeOrderRequest) objArr[1], "");
        Single singleJust = Single.just(new PrivateCreditValidation("disclaimer", new PrivateCreditTerm("title", "description")));
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
        return singleJust;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Boolean> IsEnabledMessage() {
        Single<Boolean> singleJust;
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            singleJust = Single.just(Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(singleJust, "");
            int i3 = 29 / 0;
        } else {
            singleJust = Single.just(Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(singleJust, "");
        }
        int i4 = FlutterError + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleJust;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Flowable<Response<ResponseBody>> FlutterError(String p0, SuitabilityAcceptRequest p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<Response<ResponseBody>> flowableJust = Flowable.just(Response.ColorUtilsCompanion(ResponseBody.create(MediaType.parse(""), "")));
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i4 = IsEnabledMessageCompanion + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return flowableJust;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AcquisitionFlowRepositoryMock acquisitionFlowRepositoryMock = (AcquisitionFlowRepositoryMock) objArr[0];
        String str = (String) objArr[1];
        SignatureKeys signatureKeys = (SignatureKeys) objArr[2];
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(signatureKeys, "");
        JsonAdapter jsonAdapterAdapter = acquisitionFlowRepositoryMock.IsEnabledMessageCompanion.adapter(AcceptTermResponse.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Flowable flowableJust = Flowable.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(acquisitionFlowRepositoryMock.FlutterError, "accept_contract_response.json"))));
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return flowableJust;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Flowable<DateValid> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        JsonAdapter jsonAdapterAdapter = this.IsEnabledMessageCompanion.adapter(DateValid.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Flowable<DateValid> flowableJust = Flowable.just(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "treasury_date_valitation.json")));
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return flowableJust;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Flowable<Response<OrderProductValidation>> IsEnabledMessageCompanion(int p0, String p1, String p2) {
        Flowable<Response<OrderProductValidation>> flowableDelay;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        JsonAdapter jsonAdapterAdapter = this.IsEnabledMessageCompanion.adapter(OrderProductValidation.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        if (p0 != 1) {
            int i2 = FlutterError;
            int i3 = i2 + 85;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (p0 != 2) {
                int i5 = i2 + 79;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0 ? p0 == 3 : p0 == 2) {
                    flowableDelay = Flowable.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "coe_order_validation.json")))).delay(1L, TimeUnit.SECONDS);
                    Intrinsics.checkNotNull(flowableDelay);
                } else if (p0 != 6) {
                    flowableDelay = Flowable.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "funds_order_validation.json")))).delay(1L, TimeUnit.SECONDS);
                    Intrinsics.checkNotNullExpressionValue(flowableDelay, "");
                } else {
                    flowableDelay = Flowable.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "treasury_order_validation.json")))).delay(1L, TimeUnit.SECONDS);
                    Intrinsics.checkNotNull(flowableDelay);
                }
            } else {
                flowableDelay = Flowable.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "rf_order_validation.json")))).delay(1L, TimeUnit.SECONDS);
                Intrinsics.checkNotNull(flowableDelay);
            }
        } else {
            flowableDelay = Flowable.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "funds_order_validation.json")))).delay(1L, TimeUnit.SECONDS);
            Intrinsics.checkNotNull(flowableDelay);
        }
        int i6 = FlutterError + 55;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return flowableDelay;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Response<BaseOrderResponse>> IsEnabledMessage(FundsOrderRequest p0, int p1, String p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        JsonAdapter jsonAdapterAdapter = this.IsEnabledMessageCompanion.adapter(BaseOrderResponse.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Single<Response<BaseOrderResponse>> singleDelay = Single.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "create_funds_order_response.json")))).delay(1L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        int i4 = IsEnabledMessageCompanion + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return singleDelay;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Response<CreateOrderGenericResponse>> IsEnabledMessageCompanion(TreasuryOrderRequest p0, int p1, String p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        JsonAdapter jsonAdapterAdapter = this.IsEnabledMessageCompanion.adapter(CreateOrderGenericResponse.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Single<Response<CreateOrderGenericResponse>> singleDelay = Single.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "treasury_order_buy.json")))).delay(1L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        int i4 = IsEnabledMessageCompanion + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return singleDelay;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Response<BaseOrderResponse>> IsEnabledMessage(FixedIncomeOrderRequest p0, int p1, String p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        JsonAdapter jsonAdapterAdapter = this.IsEnabledMessageCompanion.adapter(BaseOrderResponse.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Single<Response<BaseOrderResponse>> singleDelay = Single.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "create_funds_order_response.json")))).delay(1L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        int i4 = IsEnabledMessageCompanion + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return singleDelay;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Response<CreateOrderGenericResponse>> ColorUtils(CoeOrderRequest p0, int p1, String p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        JsonAdapter jsonAdapterAdapter = this.IsEnabledMessageCompanion.adapter(CreateOrderGenericResponse.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Single<Response<CreateOrderGenericResponse>> singleDelay = Single.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "coe_order_response.json")))).delay(1L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        int i4 = FlutterError + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleDelay;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Response<CreateOrderGenericResponse>> IsEnabledMessage(CoeOrderRequest p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        JsonAdapter jsonAdapterAdapter = this.IsEnabledMessageCompanion.adapter(CreateOrderGenericResponse.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        Single<Response<CreateOrderGenericResponse>> singleDelay = Single.just(Response.ColorUtilsCompanion(jsonAdapterAdapter.fromJson(ContextExtensionKt.ColorUtils(this.FlutterError, "coe_order_response.json")))).delay(1L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleDelay;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<PrivateCreditValidation> IsEnabledMessage(FixedIncomeOrderRequest p0) {
        return (Single) ColorUtils(JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), 1716481651, -1716481651, JsonToStringWriter.IsEnabledMessage(), new Object[]{this, p0}, JsonToStringWriter.IsEnabledMessage());
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Flowable<Response<AcceptTermResponse>> ColorUtilsCompanion(String p0, SignatureKeys p1) {
        return (Flowable) ColorUtils(JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), 1663214450, -1663214449, JsonToStringWriter.IsEnabledMessage(), new Object[]{this, p0, p1}, JsonToStringWriter.IsEnabledMessage());
    }
}
