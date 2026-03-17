package br.com.xp.productoperations.redemption.data;

import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.redemption.data.service.RedemptionFlowService;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u001aJ\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u001cR\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001d"}, d2 = {"Lbr/com/xp/productoperations/redemption/data/RedemptionFlowRepository;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IRepository;", "Lbr/com/xp/productoperations/redemption/data/service/RedemptionFlowService;", "p0", "<init>", "(Lbr/com/xp/productoperations/redemption/data/service/RedemptionFlowService;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "", "p1", "", "p2", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "FlutterError", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "p3", "ColorUtils", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "(Ljava/lang/String;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/redemption/data/service/RedemptionFlowService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RedemptionFlowRepository implements RedemptionFlowContract.IRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final RedemptionFlowService ColorUtils;

    @Inject
    public RedemptionFlowRepository(RedemptionFlowService redemptionFlowService) {
        Intrinsics.checkNotNullParameter(redemptionFlowService, "");
        this.ColorUtils = redemptionFlowService;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IRepository
    public final Single<Response<BaseOrderResponse>> IsEnabledMessage(FundsOrderRequest p0, String p1, int p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.ColorUtils.ColorUtilsCompanion(p2, p1, p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<Response<BaseOrderResponse>> singleColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(p2, p1, p0);
        int i3 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return singleColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IRepository
    public final Single<Response<CreateOrderGenericResponse>> FlutterError(TreasuryOrderRequest p0, String p1, int p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            return this.ColorUtils.IsEnabledMessageCompanion(p2, p1, p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<Response<CreateOrderGenericResponse>> singleIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(p2, p1, p0);
        int i3 = 18 / 0;
        return singleIsEnabledMessageCompanion;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IRepository
    public final Single<Response<BaseOrderResponse>> ColorUtils(FixedIncomeOrderRequest p0, Customer p1, String p2, int p3) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            return this.ColorUtils.ColorUtilsCompanion(p3, p2, p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int i3 = 16 / 0;
        return this.ColorUtils.ColorUtilsCompanion(p3, p2, p0);
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IRepository
    public final Single<Response<OrderProductValidation>> FlutterError(String p0, int p1, String p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<OrderProductValidation>> singleColorUtils = this.ColorUtils.ColorUtils(p1, p0, p2);
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IRepository
    public final Single<DateValid> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<DateValid> singleFlutterError = this.ColorUtils.FlutterError(p0);
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleFlutterError;
        }
        throw null;
    }
}
