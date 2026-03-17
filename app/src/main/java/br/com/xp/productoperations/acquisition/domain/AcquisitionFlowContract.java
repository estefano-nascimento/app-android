package br.com.xp.productoperations.acquisition.domain;

import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.base.BaseMvpView;
import br.com.xp.base.SignatureKeys;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.acquisition.domain.exception.RequestNotMeetBaseValidationException;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.CustomerBoundCompany;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.ModalityValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.PrivateCreditTerm;
import br.com.xp.productoperations.acquisition.domain.model.PrivateCreditValidation;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.success.domain.model.AnalyticsPurchaseItemEvent;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xp.productoperations.success.presentation.ProductOperationEnum;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.productoperations.terms.data.service.model.AcceptTermResponse;
import br.com.xp.productoperations.terms.domain.model.AcceptTerm;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.dynamiclinks.DynamicLink;
import io.reactivex.Flowable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract;", "", "IView", "IPresenter", "IProductPresenter", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AcquisitionFlowContract {

    @Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00030\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00150\u00030\f2\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u0012\u0010\u0016J\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00170\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0017H&¢\u0006\u0004\b\u000f\u0010\u0018J9\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001a0\u00030\u00022\u0006\u0010\t\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\rH&¢\u0006\u0004\b\u0006\u0010\u001bJ9\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001a0\u00030\u00022\u0006\u0010\t\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u001dJ'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0015H&¢\u0006\u0004\b\u001f\u0010 JI\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020$0\u00030\u00022\u0006\u0010\t\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010%J9\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020$0\u00030\u00022\u0006\u0010\t\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\rH&¢\u0006\u0004\b\u0012\u0010'J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020(0\f2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u0012\u0010)J\u001f\u0010\u0012\u001a\u00020*2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010+J\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020,0\u00022\u0006\u0010\t\u001a\u00020\u001cH&¢\u0006\u0004\b\u000f\u0010-J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0012\u0010\u0007J\u001f\u0010\u000f\u001a\u00020*2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0017H&¢\u0006\u0004\b\u000f\u0010.J\u000f\u0010/\u001a\u00020*H&¢\u0006\u0004\b/\u00100J\u0017\u0010/\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\rH&¢\u0006\u0004\b/\u00101J\u0019\u0010\u0006\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0006\u00102J+\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u001f\u00103"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "p0", "Lbr/com/xp/base/SignatureKeys;", "p1", "Lio/reactivex/Flowable;", "", "Lbr/com/xp/productoperations/terms/domain/model/AcceptTerm;", "ColorUtilsCompanion", "(Ljava/lang/String;Lbr/com/xp/base/SignatureKeys;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "ColorUtils", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;)Lio/reactivex/Flowable;", "p2", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "(ILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "", "(Ljava/lang/Double;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/exception/RequestNotMeetBaseValidationException;", "FlutterError", "(Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;)Lbr/com/xp/productoperations/acquisition/domain/exception/RequestNotMeetBaseValidationException;", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "p3", "p4", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;ILjava/lang/String;Z)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "", "(Ljava/lang/String;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditValidation;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;)Lio/reactivex/Single;", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;D)V", "IsEnabledMessage", "()V", "(I)Z", "(Ljava/lang/Boolean;)Z", "(ILjava/lang/String;)Lkotlin/Pair;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        Flowable<Pair<Integer, OrderProductValidation>> ColorUtils(int p0, String p1, String p2);

        Flowable<Integer> ColorUtils(SuitabilityAcceptRequest p0);

        Flowable<DateValid> ColorUtils(String p0);

        Single<Boolean> ColorUtils();

        Single<Pair<Integer, CreateOrderGenericResponse>> ColorUtils(CoeOrderRequest p0, Customer p1, int p2, String p3, boolean p4);

        Single<Pair<Integer, CreateOrderGenericResponse>> ColorUtils(TreasuryOrderRequest p0, Customer p1, int p2);

        void ColorUtils(String p0, boolean p1);

        Flowable<Pair<Integer, AcceptTerm>> ColorUtilsCompanion(String p0, SignatureKeys p1);

        Single<PrivateCreditValidation> ColorUtilsCompanion(FixedIncomeOrderRequest p0);

        Single<Pair<Integer, BaseOrderResponse>> ColorUtilsCompanion(FixedIncomeOrderRequest p0, Customer p1, int p2);

        Single<Double> ColorUtilsCompanion(Double p0);

        void ColorUtilsCompanion(OrderProductValidation p0, double p1);

        RequestNotMeetBaseValidationException FlutterError(String p0, FixedIncomeOrderRequest p1, OrderProductValidation p2);

        Pair<Boolean, String> FlutterError(int p0, String p1);

        void IsEnabledMessage();

        boolean IsEnabledMessage(int p0);

        Single<Pair<Boolean, Customer>> IsEnabledMessageCompanion();

        Single<Pair<Integer, BaseOrderResponse>> IsEnabledMessageCompanion(FundsOrderRequest p0, Customer p1, int p2);

        boolean IsEnabledMessageCompanion(Boolean p0);
    }

    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\bJ\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0011H&¢\u0006\u0004\b\u0007\u0010\u0012J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010\u0013J\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0010H&¢\u0006\u0004\b\r\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0016H&¢\u0006\u0004\b\u000f\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cH&¢\u0006\u0004\b\u0003\u0010\u001dJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0010H&¢\u0006\u0004\b\u001e\u0010\u0014J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010 J\u000f\u0010!\u001a\u00020\u0002H&¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0002H&¢\u0006\u0004\b\"\u0010\u0004J3\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020#2\b\u0010\n\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010&J)\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020'2\b\u0010\n\u001a\u0004\u0018\u00010$2\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010(J)\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020)2\b\u0010\n\u001a\u0004\u0018\u00010$2\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\u0003\u0010*J)\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020+2\b\u0010\n\u001a\u0004\u0018\u00010$2\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010,J\u000f\u0010-\u001a\u00020\u0002H&¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010.J\u000f\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001e\u0010\u0004"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IProductPresenter;", "", "", "IsEnabledMessageCompanion", "()V", "", "p0", "ColorUtilsCompanion", "(D)V", "", "p1", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "p2", "ColorUtils", "(ZDLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "FlutterError", "", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;", "(Ljava/lang/String;Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;)V", "(Ljava/lang/String;Z)V", "(Ljava/lang/String;)V", "ToggleMessageCompanion", "", "(I)V", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApi", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "IsEnabledMessage", "", "(Ljava/lang/Number;D)V", "Messages_gKt", "WakelockPlusApiCompanion", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "p3", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Ljava/lang/String;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "ToggleMessage", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IProductPresenter {
        void ColorUtils();

        void ColorUtils(String p0);

        void ColorUtils(boolean p0, double p1, ValuePickerListener p2);

        void ColorUtilsCompanion();

        void ColorUtilsCompanion(double p0);

        void ColorUtilsCompanion(FundsOrderRequest p0, String p1, SuitabilityAcceptRequest p2, boolean p3);

        void ColorUtilsCompanion(Number p0, double p1);

        void ColorUtilsCompanion(String p0, DateValidatorCallback p1);

        void ColorUtilsCompanion(String p0, boolean p1);

        void ColorUtilsCompanion(boolean p0);

        void FlutterError();

        void FlutterError(double p0);

        void FlutterError(int p0);

        void FlutterError(FixedIncomeOrderRequest p0, SuitabilityAcceptRequest p1, boolean p2);

        void IsEnabledMessage();

        void IsEnabledMessage(TreasuryOrderRequest p0, SuitabilityAcceptRequest p1, boolean p2);

        void IsEnabledMessage(String p0);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(CoeOrderRequest p0, SuitabilityAcceptRequest p1, boolean p2);

        void IsEnabledMessageCompanion(ArrayList<Key> p0);

        void Messages_gKt();

        void ToggleMessage();

        void ToggleMessageCompanion();

        void WakelockPlusApi();

        void WakelockPlusApiCompanion();

        void WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00070\u00152\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00070\u00152\u0006\u0010\u0003\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u001aJ3\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00070\u00152\u0006\u0010\u0003\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00070\u00152\u0006\u0010\u0003\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u000fH&¢\u0006\u0004\b\u0017\u0010\u001fJ3\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00070\u00152\u0006\u0010\u0003\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010!J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\"0\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010#J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020$0\u00152\u0006\u0010\u0003\u001a\u00020\u0019H&¢\u0006\u0004\b\u0017\u0010%J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020&0\u0015H&¢\u0006\u0004\b\u0017\u0010'"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IRepository;", "", "", "p0", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "p1", "Lio/reactivex/Flowable;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "FlutterError", "(Ljava/lang/String;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;)Lio/reactivex/Flowable;", "Lbr/com/xp/base/SignatureKeys;", "Lbr/com/xp/productoperations/terms/data/service/model/AcceptTermResponse;", "ColorUtilsCompanion", "(Ljava/lang/String;Lbr/com/xp/base/SignatureKeys;)Lio/reactivex/Flowable;", "", "p2", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "IsEnabledMessageCompanion", "(ILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "ColorUtils", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditValidation;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;)Lio/reactivex/Single;", "", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Single<Response<CreateOrderGenericResponse>> ColorUtils(CoeOrderRequest p0, int p1, String p2);

        Flowable<Response<AcceptTermResponse>> ColorUtilsCompanion(String p0, SignatureKeys p1);

        Flowable<Response<ResponseBody>> FlutterError(String p0, SuitabilityAcceptRequest p1);

        Flowable<DateValid> IsEnabledMessage(String p0);

        Single<Boolean> IsEnabledMessage();

        Single<Response<CreateOrderGenericResponse>> IsEnabledMessage(CoeOrderRequest p0, int p1);

        Single<PrivateCreditValidation> IsEnabledMessage(FixedIncomeOrderRequest p0);

        Single<Response<BaseOrderResponse>> IsEnabledMessage(FixedIncomeOrderRequest p0, int p1, String p2);

        Single<Response<BaseOrderResponse>> IsEnabledMessage(FundsOrderRequest p0, int p1, String p2);

        Flowable<Response<OrderProductValidation>> IsEnabledMessageCompanion(int p0, String p1, String p2);

        Single<Response<CreateOrderGenericResponse>> IsEnabledMessageCompanion(TreasuryOrderRequest p0, int p1, String p2);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J4\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007H&J4\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&J\u0012\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0007H&J*\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u0007H&J \u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"H&J8\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010!\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00072\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010'\u001a\u00020\"H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u001bH&J.\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010!\u001a\u00020\"H&J,\u0010-\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020\"H&J \u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH&J \u00101\u001a\u00020\u00032\f\u00102\u001a\b\u0012\u0004\u0012\u000204032\b\b\u0002\u0010!\u001a\u00020\"H&J\u0010\u00105\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0007H&J*\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u0002082\f\u00109\u001a\b\u0012\u0004\u0012\u00020:032\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<H&J\u0010\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u0007H&J\b\u0010?\u001a\u00020\u0003H&J\b\u0010@\u001a\u00020\u0003H&J\b\u0010A\u001a\u00020\u0003H&J\u0010\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u0007H&J\u0010\u0010D\u001a\u00020\u00032\u0006\u0010E\u001a\u00020FH&J,\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010\u00072\b\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020\"H&J\"\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020N2\b\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020\"H&J\"\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020O2\b\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020\"H&J\"\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020P2\b\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020\"H&J \u0010Q\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u0007H&J\u0010\u0010T\u001a\u00020\u00032\u0006\u0010U\u001a\u00020\u0007H&J\b\u0010V\u001a\u00020\u0003H&J\b\u0010W\u001a\u00020\u0003H&J\b\u0010X\u001a\u00020\u0003H&J\b\u0010Y\u001a\u00020\u0003H&J\b\u0010Z\u001a\u00020\u0003H&J\u0010\u0010[\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0007H&J\u0018\u0010\\\u001a\u00020\u00032\u0006\u0010]\u001a\u00020^2\u0006\u0010\u000b\u001a\u00020\u0007H&J\u0010\u0010_\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u0007H&J\b\u0010`\u001a\u00020\u0003H&J\b\u0010a\u001a\u00020\u0003H&J\b\u0010b\u001a\u00020\u0003H&J$\u0010c\u001a\u00020\u00032\u0012\u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000703032\u0006\u0010e\u001a\u00020\u0007H&J\u0010\u0010f\u001a\u00020\u00032\u0006\u0010g\u001a\u00020hH&J\u0010\u0010i\u001a\u00020\u00032\u0006\u0010j\u001a\u00020kH&J\u0010\u0010l\u001a\u00020\u00032\u0006\u0010m\u001a\u00020\u0007H&¨\u0006n"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "collapseToolbar", "", "showElectronicSignatureActivity", "inflateSuitabilityTermsFragment", "productType", "", "product", "value", "", "id", "duration", "inflateValuePickerFragment", "orderProductValidation", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "userPosition", "footerText", "valueSelectorTitle", "multiplierList", "", "showCreateOrderError", "message", "inflateDatePickerFragment", "footerInfo", "Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;", "viewType", "", "scheduledDate", "title", "inflateTermsContractFragment", "assetCode", "pageTitle", "animated", "", "inflateApplicationSummaryFragment", "investmentSummary", "Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;", "disclaimer", "showWarranty", "inflateScheduledTermFragment", "layoutId", "inflatePDFTermsFragment", DynamicLink.Builder.KEY_LINK, "categoryValue", "inflateWebViewTermsFragment", "inflateEditQuantityFragment", "headerValue", "quantitySelected", "inflateModalityFragment", "modality", "", "Lbr/com/xp/productoperations/acquisition/domain/model/ModalityValidation;", "inflateDigitalAccountFragment", "showCreateOrderSuccess", "successAcquisitionView", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "signatureKeys", "Lbr/com/xp/components/keyboard/model/Key;", "operationEnum", "Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;", "inflateLegalBlockFragment", "bacenJud", "inflateQualifiedInvestorBlockFragment", "userNotQualified", "userLegalBlocked", "removeFragment", "tag", "setProductPresenter", "productPresenter", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IProductPresenter;", "doOrderRequest", "orderRequest", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "productTermId", "suitabilityAcceptRequest", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "scheduled", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "inflateErrorFragment", "text", "fromFragmentTag", "restartAcquisitionProcess", "errorMessage", "showContainerError", "showContainerInternetError", "showAcceptTermError", "showSuitabilityError", "showDigitalSignatureError", "showErrorMessage", "trackPurchaseEvent", "analyticsPurchaseItemEvent", "Lbr/com/xp/productoperations/success/domain/model/AnalyticsPurchaseItemEvent;", "inflateDuplicateOrderFragment", "onInitialValidationDone", "sendEmitterTermScreenName", "sendAccessionTermScreenName", "setupToolbar", "plusData", "investmentName", "showPrivateCreditTerm", "privateCreditTerm", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditTerm;", "inflateBoundCompanyFragment", "customerBoundCompany", "Lbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;", "redirectToCheckout", "deeplink", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void ArtificialStackFrames();

        void ColorUtils();

        void ColorUtils(int i);

        void ColorUtils(CoeOrderRequest coeOrderRequest, SuitabilityAcceptRequest suitabilityAcceptRequest, boolean z);

        void ColorUtils(String str);

        void ColorUtils(String str, String str2);

        void ColorUtils(String str, String str2, String str3);

        void ColorUtilsCompanion();

        void ColorUtilsCompanion(double d, double d2, OrderProductValidation orderProductValidation);

        void ColorUtilsCompanion(IProductPresenter iProductPresenter);

        void ColorUtilsCompanion(FixedIncomeOrderRequest fixedIncomeOrderRequest, SuitabilityAcceptRequest suitabilityAcceptRequest, boolean z);

        void ColorUtilsCompanion(FundsOrderRequest fundsOrderRequest, String str, SuitabilityAcceptRequest suitabilityAcceptRequest, boolean z);

        void ColorUtilsCompanion(TreasuryOrderRequest treasuryOrderRequest, SuitabilityAcceptRequest suitabilityAcceptRequest, boolean z);

        void ColorUtilsCompanion(AnalyticsPurchaseItemEvent analyticsPurchaseItemEvent, String str);

        void ColorUtilsCompanion(String str);

        void ColorUtilsCompanion(String str, String str2, double d, String str3, String str4);

        void ColorUtilsCompanion(String str, String str2, String str3);

        void ColorUtilsCompanion(List<? extends List<String>> list, String str);

        void FlutterError();

        void FlutterError(PrivateCreditTerm privateCreditTerm);

        void FlutterError(String str);

        void IsEnabledMessage();

        void IsEnabledMessage(FooterInfo footerInfo, int i, String str, String str2);

        void IsEnabledMessage(OrderProductValidation orderProductValidation, double d, String str, float[] fArr);

        void IsEnabledMessage(SuccessViewInfo successViewInfo, List<Key> list, ProductOperationEnum productOperationEnum);

        void IsEnabledMessage(String str);

        void IsEnabledMessage(List<ModalityValidation> list);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(CustomerBoundCompany customerBoundCompany);

        void IsEnabledMessageCompanion(InvestmentSummary investmentSummary, String str, String str2, boolean z);

        void IsEnabledMessageCompanion(String str);

        void IsEnabledMessageCompanion(String str, String str2, String str3);

        void Messages_gKt();

        void Messages_gKt(String str);

        void ToggleMessage();

        void ToggleMessageCompanion();

        void WakelockPlusApi();

        void WakelockPlusApiCodec();

        void WakelockPlusApiCompanion();

        void WakelockPlusApiCompanion(String str);

        void WakelockPlusApiCompanioncodec2();

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
            private static int ColorUtils = 1;
            private static int FlutterError;

            public static /* synthetic */ void inflateSuitabilityTermsFragment$default(IView iView, String str, String str2, double d, String str3, String str4, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                int i4 = i3 % 128;
                FlutterError = i4;
                int i5 = i3 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateSuitabilityTermsFragment");
                }
                int i6 = i4 + 123;
                int i7 = i6 % 128;
                ColorUtils = i7;
                if (i6 % 2 != 0 ? (i & 16) != 0 : (i & 23) != 0) {
                    int i8 = i7 + 67;
                    FlutterError = i8 % 128;
                    int i9 = i8 % 2;
                    str4 = null;
                }
                iView.ColorUtilsCompanion(str, str2, d, str3, str4);
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0012, code lost:
            
                if (r7 == null) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0015, code lost:
            
                if (r7 == null) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0019, code lost:
            
                if ((r6 & 1) == 0) goto L26;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x001b, code lost:
            
                r1 = r1 + 33;
                br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView.DefaultImpls.ColorUtils = r1 % 128;
                r1 = r1 % 2;
                r5 = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde";
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x0024, code lost:
            
                r4.WakelockPlusApiCompanion(r5);
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0027, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x002f, code lost:
            
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCreateOrderError");
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static /* synthetic */ void showCreateOrderError$default(br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView r4, java.lang.String r5, int r6, java.lang.Object r7) {
                /*
                    r0 = 2
                    int r1 = r0 % r0
                    int r1 = br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView.DefaultImpls.FlutterError
                    int r2 = r1 + 109
                    int r3 = r2 % 128
                    br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView.DefaultImpls.ColorUtils = r3
                    int r2 = r2 % r0
                    if (r2 != 0) goto L15
                    r2 = 22
                    int r2 = r2 / 0
                    if (r7 != 0) goto L28
                    goto L17
                L15:
                    if (r7 != 0) goto L28
                L17:
                    r6 = r6 & 1
                    if (r6 == 0) goto L24
                    int r1 = r1 + 33
                    int r5 = r1 % 128
                    br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView.DefaultImpls.ColorUtils = r5
                    int r1 = r1 % r0
                    java.lang.String r5 = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde"
                L24:
                    r4.WakelockPlusApiCompanion(r5)
                    return
                L28:
                    java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
                    java.lang.String r5 = "Super calls with default arguments not supported in this target, function: showCreateOrderError"
                    r4.<init>(r5)
                    throw r4
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView.DefaultImpls.showCreateOrderError$default(br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView, java.lang.String, int, java.lang.Object):void");
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0012, code lost:
            
                if (r10 == null) goto L29;
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0015, code lost:
            
                if (r10 == null) goto L29;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x0019, code lost:
            
                if ((r9 & 8) == 0) goto L35;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x001b, code lost:
            
                r1 = r1 + 93;
                br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView.DefaultImpls.FlutterError = r1 % 128;
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x0022, code lost:
            
                if ((r1 % 2) == 0) goto L34;
             */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x0024, code lost:
            
                r5 = 2 % 5;
             */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x0026, code lost:
            
                r7 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x0029, code lost:
            
                if ((r9 & 16) == 0) goto L38;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x002b, code lost:
            
                r8 = false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x002c, code lost:
            
                r3.IsEnabledMessageCompanion(r4, r6, r7, r8);
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x002f, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:41:0x0037, code lost:
            
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateApplicationSummaryFragment");
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static /* synthetic */ void inflateApplicationSummaryFragment$default(br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView r3, br.com.xp.productoperations.flow.summary.InvestmentSummary r4, boolean r5, java.lang.String r6, java.lang.String r7, boolean r8, int r9, java.lang.Object r10) {
                /*
                    r5 = 2
                    int r0 = r5 % r5
                    int r0 = br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView.DefaultImpls.FlutterError
                    int r0 = r0 + 107
                    int r1 = r0 % 128
                    br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView.DefaultImpls.ColorUtils = r1
                    int r0 = r0 % r5
                    r2 = 0
                    if (r0 != 0) goto L15
                    r0 = 70
                    int r0 = r0 / r2
                    if (r10 != 0) goto L30
                    goto L17
                L15:
                    if (r10 != 0) goto L30
                L17:
                    r10 = r9 & 8
                    if (r10 == 0) goto L27
                    int r1 = r1 + 93
                    int r7 = r1 % 128
                    br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView.DefaultImpls.FlutterError = r7
                    int r1 = r1 % r5
                    if (r1 == 0) goto L26
                    int r5 = r5 % 5
                L26:
                    r7 = 0
                L27:
                    r5 = r9 & 16
                    if (r5 == 0) goto L2c
                    r8 = r2
                L2c:
                    r3.IsEnabledMessageCompanion(r4, r6, r7, r8)
                    return
                L30:
                    java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
                    java.lang.String r4 = "Super calls with default arguments not supported in this target, function: inflateApplicationSummaryFragment"
                    r3.<init>(r4)
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IView.DefaultImpls.inflateApplicationSummaryFragment$default(br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView, br.com.xp.productoperations.flow.summary.InvestmentSummary, boolean, java.lang.String, java.lang.String, boolean, int, java.lang.Object):void");
            }

            public static /* synthetic */ void inflatePDFTermsFragment$default(IView iView, String str, String str2, String str3, boolean z, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils;
                int i4 = i3 + 67;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflatePDFTermsFragment");
                }
                int i6 = i3 + 65;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                if ((i & 4) != 0) {
                    int i8 = i3 + 111;
                    FlutterError = i8 % 128;
                    str3 = null;
                    if (i8 % 2 != 0) {
                        str3.hashCode();
                        throw null;
                    }
                }
                iView.ColorUtils(str, str2, str3);
                int i9 = ColorUtils + 43;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
            }

            public static /* synthetic */ void inflateWebViewTermsFragment$default(IView iView, String str, String str2, String str3, boolean z, int i, Object obj) {
                int i2 = 2 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateWebViewTermsFragment");
                }
                if ((i & 4) != 0) {
                    int i3 = FlutterError + 123;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 == 0) {
                        throw null;
                    }
                    str3 = "";
                }
                iView.IsEnabledMessageCompanion(str, str2, str3);
                int i4 = ColorUtils + 111;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }

            public static /* synthetic */ void inflateModalityFragment$default(IView iView, List list, boolean z, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflateModalityFragment");
                }
                iView.IsEnabledMessage((List<ModalityValidation>) list);
                int i5 = ColorUtils + 63;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 71 / 0;
                }
            }

            public static /* synthetic */ void showCreateOrderSuccess$default(IView iView, SuccessViewInfo successViewInfo, List list, ProductOperationEnum productOperationEnum, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                int i4 = i3 % 128;
                ColorUtils = i4;
                int i5 = i3 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCreateOrderSuccess");
                }
                Object obj2 = null;
                if ((i & 4) != 0) {
                    int i6 = i4 + 69;
                    FlutterError = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 95 / 0;
                    }
                    productOperationEnum = null;
                }
                iView.IsEnabledMessage(successViewInfo, list, productOperationEnum);
                int i8 = FlutterError + 97;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JH\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H&J$\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0007H&¨\u0006\u0016"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;", "attachView", "", "productTypes", "", "selectedInvestmentID", "", "selectedInvestmentName", "scheduledDate", "notificationId", "risk", "savePushOrderId", "string", FirebaseAnalytics.Param.SUCCESS, "", "isNewFluxEnabled", "productType", "isTotalValueEnabled", "checkCheckoutTemplateAvailability", "Lkotlin/Pair;", "assetId", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
        void ColorUtils(int i, String str, String str2, String str3, String str4);

        void ColorUtilsCompanion(String str, boolean z);

        Pair<Boolean, String> FlutterError(int i, String str);

        boolean IsEnabledMessageCompanion(int i);

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            public static /* synthetic */ void attachView$default(IPresenter iPresenter, int i, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
                String str6;
                int i3 = 2 % 2;
                int i4 = FlutterError;
                int i5 = i4 + 17;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachView");
                }
                int i7 = i4 + 9;
                int i8 = i7 % 128;
                IsEnabledMessageCompanion = i8;
                int i9 = i7 % 2;
                if ((i2 & 8) != 0) {
                    int i10 = i8 + 95;
                    int i11 = i10 % 128;
                    FlutterError = i11;
                    int i12 = i10 % 2;
                    int i13 = i11 + 117;
                    IsEnabledMessageCompanion = i13 % 128;
                    int i14 = i13 % 2;
                    str6 = null;
                } else {
                    str6 = str3;
                }
                iPresenter.ColorUtils(i, str, str2, str6, (i2 & 16) != 0 ? null : str4);
            }
        }
    }
}
