package br.com.xp.productoperations.redemption.domain;

import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.base.BaseMvpView;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.redemption.data.model.BankAccount;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xp.productoperations.success.presentation.ProductOperationEnum;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006"}, d2 = {"Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract;", "", "IView", "IPresenter", "IProductPresenter", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RedemptionFlowContract {

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007JA\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f0\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f0\u00030\u00022\u0006\u0010\t\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0013J9\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00150\u00030\u00022\u0006\u0010\t\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&¢\u0006\u0004\b\u0006\u0010\u0016J;\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00170\u00030\u00022\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0010\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\u0006\u0010\t\u001a\u00020\u000bH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u000bH&¢\u0006\u0004\b\u001c\u0010\u001eJ\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u001a\u0010\u001fJ+\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH&¢\u0006\u0004\b\u0006\u0010 "}, d2 = {"Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "p0", "p1", "", "p2", "", "p3", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "(Ljava/lang/String;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "()Z", "(Ljava/lang/String;)Z", "()Ljava/lang/String;", "(ILjava/lang/String;)Lkotlin/Pair;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        Single<DateValid> ColorUtils(String p0);

        String ColorUtils();

        boolean ColorUtilsCompanion();

        boolean ColorUtilsCompanion(String p0);

        Single<Pair<Integer, BaseOrderResponse>> IsEnabledMessage(FixedIncomeOrderRequest p0, Customer p1, String p2, int p3);

        Single<Pair<Integer, BaseOrderResponse>> IsEnabledMessage(FundsOrderRequest p0, Customer p1, String p2, int p3);

        Single<Pair<Integer, OrderProductValidation>> IsEnabledMessage(String p0, int p1, String p2);

        Single<Pair<Boolean, Customer>> IsEnabledMessageCompanion();

        Single<Pair<Integer, CreateOrderGenericResponse>> IsEnabledMessageCompanion(TreasuryOrderRequest p0, String p1, int p2);

        Pair<Boolean, String> IsEnabledMessageCompanion(int p0, String p1);
    }

    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\fH&¢\u0006\u0004\b\u0005\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\t\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&¢\u0006\u0004\b\t\u0010\u0015J/\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u001dJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u001eH&¢\u0006\u0004\b\u0011\u0010\u001fJ/\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020 2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u000e\u0010!J/\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u0011\u0010#"}, d2 = {"Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IProductPresenter;", "", "", "p0", "", "IsEnabledMessage", "(D)V", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "p1", "FlutterError", "(DLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "", "", "(Ljava/lang/String;Z)V", "ColorUtils", "()V", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "ColorUtilsCompanion", "(Lbr/com/xp/productoperations/redemption/data/model/BankAccount;)V", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "(Ljava/util/ArrayList;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "p2", "", "p3", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;ZLjava/lang/String;I)V", "", "(Ljava/lang/Number;D)V", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;", "(Ljava/lang/String;Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;ZLjava/lang/String;I)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;ZLjava/lang/String;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IProductPresenter {
        void ColorUtils();

        void ColorUtils(TreasuryOrderRequest p0, boolean p1, String p2, int p3);

        void ColorUtilsCompanion();

        void ColorUtilsCompanion(FixedIncomeOrderRequest p0, boolean p1, String p2, int p3);

        void ColorUtilsCompanion(BankAccount p0);

        void ColorUtilsCompanion(Number p0, double p1);

        void ColorUtilsCompanion(String p0, DateValidatorCallback p1);

        void FlutterError();

        void FlutterError(double p0, ValuePickerListener p1);

        void FlutterError(ArrayList<Key> p0);

        void IsEnabledMessage(double p0);

        void IsEnabledMessage(String p0, boolean p1);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(FundsOrderRequest p0, boolean p1, String p2, int p3);
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J5\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u0013J3\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u0016J3\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IRepository;", "", "", "p0", "", "p1", "p2", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "FlutterError", "(Ljava/lang/String;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "p3", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Ljava/lang/String;I)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Single<Response<BaseOrderResponse>> ColorUtils(FixedIncomeOrderRequest p0, Customer p1, String p2, int p3);

        Single<DateValid> ColorUtils(String p0);

        Single<Response<CreateOrderGenericResponse>> FlutterError(TreasuryOrderRequest p0, String p1, int p2);

        Single<Response<OrderProductValidation>> FlutterError(String p0, int p1, String p2);

        Single<Response<BaseOrderResponse>> IsEnabledMessage(FundsOrderRequest p0, String p1, int p2);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0003\u0010\fJ%\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u000fH&¢\u0006\u0004\b\u0003\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000fH&¢\u0006\u0004\b\u0013\u0010\u0010J9\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0015H&¢\u0006\u0004\b\u0003\u0010\u0018J\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0019H&¢\u0006\u0004\b\u0003\u0010\u001aJ1\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\u001c2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH&¢\u0006\u0004\b\u0003\u0010\u001dJ7\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\u000f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u001fH&¢\u0006\u0004\b\u0012\u0010 J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000fH&¢\u0006\u0004\b\u0003\u0010!J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\"2\u0006\u0010\t\u001a\u00020#H&¢\u0006\u0004\b\u0011\u0010$J\u001f\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020%2\u0006\u0010\t\u001a\u00020#H&¢\u0006\u0004\b\u0003\u0010&J\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020'2\u0006\u0010\t\u001a\u00020#H&¢\u0006\u0004\b\u0011\u0010(J#\u0010\u0011\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00070\u0007H&¢\u0006\u0004\b\u0011\u0010)J;\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u0011\u0010*J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u001cH&¢\u0006\u0004\b\u0012\u0010+J\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000fH&¢\u0006\u0004\b\r\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0004"}, d2 = {"Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "", "ColorUtils", "()V", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "p0", "", "Lbr/com/xp/components/keyboard/model/Key;", "p1", "Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;", "p2", "(Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;Ljava/util/List;Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;)V", "FlutterError", "(Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;Ljava/util/List;)V", "", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "", "p3", "p4", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;DLjava/lang/String;Ljava/lang/String;D)V", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IProductPresenter;", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IProductPresenter;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;", "", "(Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;ILjava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "(Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Z)V", "(Ljava/util/List;)V", "(DDLbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Ljava/lang/Double;)V", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void ColorUtils();

        void ColorUtils(FixedIncomeOrderRequest p0, boolean p1);

        void ColorUtils(FooterInfo p0, int p1, String p2, String p3);

        void ColorUtils(OrderProductValidation p0, double p1, String p2, String p3, double p4);

        void ColorUtils(IProductPresenter p0);

        void ColorUtils(SuccessViewInfo p0, List<Key> p1, ProductOperationEnum p2);

        void ColorUtils(String p0);

        void ColorUtils(String p0, String p1, String p2);

        void ColorUtilsCompanion();

        void ColorUtilsCompanion(double p0, double p1, OrderProductValidation p2, String p3, Double p4);

        void ColorUtilsCompanion(FundsOrderRequest p0, boolean p1);

        void ColorUtilsCompanion(TreasuryOrderRequest p0, boolean p1);

        void ColorUtilsCompanion(String p0);

        void ColorUtilsCompanion(List<? extends List<String>> p0);

        void FlutterError(SuccessViewInfo p0, List<Key> p1);

        void FlutterError(String p0);

        void IsEnabledMessage();

        void IsEnabledMessage(String p0);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(int p0);

        void IsEnabledMessageCompanion(InvestmentSummary p0, String p1, String p2, RedemptionInformative p3);

        void IsEnabledMessageCompanion(String p0);

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
            private static int ColorUtils = 1;
            private static int FlutterError;

            public static /* synthetic */ void ColorUtils$default(IView iView, SuccessViewInfo successViewInfo, List list, ProductOperationEnum productOperationEnum, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                int i4 = i3 % 128;
                FlutterError = i4;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    obj2.hashCode();
                    throw null;
                }
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCreateOrderSuccess");
                }
                if ((i & 4) != 0) {
                    int i5 = i4 + 43;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    productOperationEnum = null;
                }
                iView.ColorUtils(successViewInfo, (List<Key>) list, productOperationEnum);
            }

            public static /* synthetic */ void ColorUtils$default(IView iView, String str, int i, Object obj) {
                int i2 = 2 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCreateOrderError");
                }
                int i3 = ColorUtils + 19;
                int i4 = i3 % 128;
                FlutterError = i4;
                int i5 = i3 % 2;
                if ((i & 1) != 0) {
                    int i6 = i4 + 103;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 4 / 5;
                    }
                    str = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde";
                }
                iView.ColorUtils(str);
            }

            public static /* synthetic */ void IsEnabledMessageCompanion$default(IView iView, InvestmentSummary investmentSummary, String str, String str2, RedemptionInformative redemptionInformative, int i, Object obj) {
                int i2 = 2 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateApplicationSummaryFragment");
                }
                int i3 = ColorUtils + 1;
                int i4 = i3 % 128;
                FlutterError = i4;
                if (i3 % 2 == 0 ? (i & 4) != 0 : (i & 2) != 0) {
                    str2 = null;
                }
                if ((i & 8) != 0) {
                    int i5 = i4 + 67;
                    int i6 = i5 % 128;
                    ColorUtils = i6;
                    int i7 = i5 % 2;
                    int i8 = i6 + 47;
                    FlutterError = i8 % 128;
                    int i9 = i8 % 2;
                    redemptionInformative = null;
                }
                iView.IsEnabledMessageCompanion(investmentSummary, str, str2, redemptionInformative);
            }

            public static /* synthetic */ void ColorUtilsCompanion$default(IView iView, double d, double d2, OrderProductValidation orderProductValidation, String str, Double d3, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError;
                int i4 = i3 + 101;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateEditQuantityFragment");
                }
                int i6 = i3 + 23;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                iView.ColorUtilsCompanion(d, d2, orderProductValidation, str, (i & 16) != 0 ? null : d3);
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J?\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;", "", "p0", "", "p1", "p2", "p3", "p4", "", "FlutterError", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Pair;", "", "ColorUtils", "(ILjava/lang/String;)Lkotlin/Pair;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
        Pair<Boolean, String> ColorUtils(int p0, String p1);

        void FlutterError(int p0, String p1, String p2, String p3, String p4);

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            public static /* synthetic */ void FlutterError$default(IPresenter iPresenter, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils;
                int i5 = i4 + 43;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachView");
                }
                if ((i2 & 8) != 0) {
                    int i7 = i4 + 115;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    str3 = null;
                }
                iPresenter.FlutterError(i, str, str2, str3, str4);
            }
        }
    }
}
