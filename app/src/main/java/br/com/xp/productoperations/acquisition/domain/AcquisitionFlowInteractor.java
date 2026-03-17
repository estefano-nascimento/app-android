package br.com.xp.productoperations.acquisition.domain;

import android.content.SharedPreferences;
import br.com.xp.base.SignatureKeys;
import br.com.xp.carteira.splash.domain.SplashIteractor;
import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache;
import br.com.xp.productoperations.acquisition.data.service.model.mapper.InvestmentMapperKt;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.exception.RequestNotMeetBaseValidationException;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.PrivateCreditValidation;
import br.com.xp.productoperations.acquisition.domain.model.RiskGenius;
import br.com.xp.productoperations.acquisition.domain.model.ToIntValueKt;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.productoperations.terms.data.service.model.AcceptTermResponse;
import br.com.xp.productoperations.terms.data.service.model.mapper.TermsWebViewMapperKt;
import br.com.xp.productoperations.terms.domain.model.AcceptTerm;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.PortfolioProvider;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import br.com.xpinc.mobile.soma.toggle.BuildConfig;
import br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase;
import br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase;
import br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate;
import com.squareup.moshi.Moshi;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.reactivestreams.Publisher;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u0000 ]2\u00020\u0001:\u0001]Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0!2\b\u0010\u0003\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020%0$0!H\u0016¢\u0006\u0004\b&\u0010'J;\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020*0$0)2\u0006\u0010\u0003\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010+J9\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020-0$0!2\u0006\u0010\u0003\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020(H\u0016¢\u0006\u0004\b&\u0010.JI\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u0002000$0!2\u0006\u0010\u0003\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020(2\u0006\u0010\t\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u00101J9\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u0002000$0!2\u0006\u0010\u0003\u001a\u0002022\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020(H\u0016¢\u0006\u0004\b\u001e\u00103J\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002040)2\u0006\u0010\u0003\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u00105J9\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020-0$0!2\u0006\u0010\u0003\u001a\u0002062\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020(H\u0016¢\u0006\u0004\b\"\u00107J'\u00109\u001a\u0002082\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u0002062\u0006\u0010\u0007\u001a\u00020*H\u0016¢\u0006\u0004\b9\u0010:J1\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020<0$0)2\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020;H\u0016¢\u0006\u0004\b\"\u0010=J\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020(0)2\u0006\u0010\u0003\u001a\u00020>H\u0016¢\u0006\u0004\b\u001e\u0010?J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020@0!2\u0006\u0010\u0003\u001a\u000206H\u0016¢\u0006\u0004\b\"\u0010AJ\u001f\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010BJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0!H\u0016¢\u0006\u0004\b\u001e\u0010'J\u000f\u0010C\u001a\u00020\u001dH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010C\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020(H\u0016¢\u0006\u0004\bC\u0010EJ\u0019\u0010&\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b&\u0010FJ+\u00109\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001c0$2\u0006\u0010\u0003\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u001cH\u0016¢\u0006\u0004\b9\u0010GJ!\u0010C\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0003\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\bC\u0010HJ\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!H\u0002¢\u0006\u0004\b\"\u0010'R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010C\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010MR\u0014\u0010\"\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010NR\u0014\u00109\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010OR\u0014\u0010R\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010P\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010SR\u0014\u0010V\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010K\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010WR\u0014\u0010X\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010ZR\u0014\u0010T\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\\"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowInteractor;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IRepository;", "p0", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;", "p1", "Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;", "p2", "Lbr/com/xpinc/riskgenius/availability/IsRiskGeniusEnabledUseCase;", "p3", "Lbr/com/xpinc/riskgenius/authorize/domain/AuthorizeUseCase;", "p4", "", "p5", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "p6", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p7", "Lcom/squareup/moshi/Moshi;", "p8", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p9", "Landroid/content/SharedPreferences;", "p10", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p11", "<init>", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IRepository;Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;Lbr/com/xpinc/riskgenius/availability/IsRiskGeniusEnabledUseCase;Lbr/com/xpinc/riskgenius/authorize/domain/AuthorizeUseCase;ZLbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lcom/squareup/moshi/Moshi;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "", "ColorUtils", "(Ljava/lang/String;Z)V", "", "Lio/reactivex/Single;", "ColorUtilsCompanion", "(Ljava/lang/Double;)Lio/reactivex/Single;", "Lkotlin/Pair;", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "(ILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;ILjava/lang/String;Z)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/exception/RequestNotMeetBaseValidationException;", "FlutterError", "(Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;)Lbr/com/xp/productoperations/acquisition/domain/exception/RequestNotMeetBaseValidationException;", "Lbr/com/xp/base/SignatureKeys;", "Lbr/com/xp/productoperations/terms/domain/model/AcceptTerm;", "(Ljava/lang/String;Lbr/com/xp/base/SignatureKeys;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditValidation;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;)Lio/reactivex/Single;", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;D)V", "IsEnabledMessage", "()V", "(I)Z", "(Ljava/lang/Boolean;)Z", "(ILjava/lang/String;)Lkotlin/Pair;", "(ILjava/lang/String;)Ljava/lang/String;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IRepository;", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;", "Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;", "Lbr/com/xpinc/riskgenius/availability/IsRiskGeniusEnabledUseCase;", "Lbr/com/xpinc/riskgenius/authorize/domain/AuthorizeUseCase;", "WakelockPlusApi", "Z", "WakelockPlusApiCompanion", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Messages_gKt", "Lcom/squareup/moshi/Moshi;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Landroid/content/SharedPreferences;", "ArtificialStackFrames", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFlowInteractor implements AcquisitionFlowContract.IInteractor {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallback = 1;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IsRiskGeniusEnabledUseCase ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DoRiskGeniusSimulate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CustomerCache WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AuthorizeUseCase FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AcquisitionFlowValidationCache WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SharedPreferences ArtificialStackFrames;
    private final RemoteConfig ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PortfolioProvider IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Moshi ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IRepository ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final IReporter Messages_gKt;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = (~(i7 | i)) | (~(i7 | i3)) | (~(i | i3));
        int i9 = (~(i6 | i3)) | i;
        int i10 = (~(i3 | i6 | i)) | (~(i7 | (~i) | (~i3)));
        int i11 = i6 + i + i4 + (862446602 * i5) + (395103901 * i2);
        int i12 = i11 * i11;
        int i13 = (((-1892237052) * i6) - 438566912) + ((-683246085) * i) + (i8 * 402996989) + ((-805993978) * i9) + (402996989 * i10) + ((-1489240064) * i4) + ((-128450560) * i5) + ((-674496512) * i2) + ((-1108934656) * i12);
        int i14 = (i6 * 1384179468) + 550727958 + (i * 1384180977) + (i8 * 503) + (i9 * (-1006)) + (i10 * 503) + (i4 * 1384179971) + (i5 * 1640285726) + (i2 * 120803543) + (i12 * 2025127936);
        switch (i13 + (i14 * i14 * (-275709952))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i15 = 2 % 2;
                int i16 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
                WakelockPlusApiCodec = i16 % 128;
                int i17 = i16 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(obj, "");
                Integer num = (Integer) function1.invoke(obj);
                int i18 = WakelockPlusApiCodec + 77;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i18 % 128;
                int i19 = i18 % 2;
                return num;
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                Function1 function12 = (Function1) objArr[0];
                Object obj2 = objArr[1];
                int i20 = 2 % 2;
                int i21 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
                WakelockPlusApiCodec = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(function12, "");
                Intrinsics.checkNotNullParameter(obj2, "");
                Pair pair = (Pair) function12.invoke(obj2);
                int i23 = WakelockPlusApiCodec + 65;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i23 % 128;
                int i24 = i23 % 2;
                return pair;
            case 10:
                return Messages_gKt(objArr);
            case 11:
                return ToggleMessageCompanion(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public AcquisitionFlowInteractor(AcquisitionFlowContract.IRepository iRepository, PortfolioProvider portfolioProvider, DoRiskGeniusSimulate doRiskGeniusSimulate, IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCase, AuthorizeUseCase authorizeUseCase, boolean z, AcquisitionFlowValidationCache acquisitionFlowValidationCache, IReporter iReporter, Moshi moshi, RemoteConfig remoteConfig, SharedPreferences sharedPreferences, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(portfolioProvider, "");
        Intrinsics.checkNotNullParameter(doRiskGeniusSimulate, "");
        Intrinsics.checkNotNullParameter(isRiskGeniusEnabledUseCase, "");
        Intrinsics.checkNotNullParameter(authorizeUseCase, "");
        Intrinsics.checkNotNullParameter(acquisitionFlowValidationCache, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.ColorUtils = iRepository;
        this.IsEnabledMessage = portfolioProvider;
        this.IsEnabledMessageCompanion = doRiskGeniusSimulate;
        this.ColorUtilsCompanion = isRiskGeniusEnabledUseCase;
        this.FlutterError = authorizeUseCase;
        this.WakelockPlusApiCompanion = z;
        this.WakelockPlusApi = acquisitionFlowValidationCache;
        this.Messages_gKt = iReporter;
        this.ToggleMessageCompanion = moshi;
        this.ToggleMessage = remoteConfig;
        this.ArtificialStackFrames = sharedPreferences;
        this.WakelockPlusApiCompanioncodec2 = customerCache;
    }

    private static final Double WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Double) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Single<Double> ColorUtilsCompanion(final Double p0) {
        int i = 2 % 2;
        Single<Double> singleAndThen = this.IsEnabledMessage.IsEnabledMessageCompanion().andThen(this.IsEnabledMessage.ColorUtils().firstOrError().map(new AcquisitionFlowInteractor$$ExternalSyntheticLambda37(new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda36
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Double d$r8$lambda$GhkUawf61DAO3ctaGpnrzFARYUg = AcquisitionFlowInteractor.$r8$lambda$GhkUawf61DAO3ctaGpnrzFARYUg(p0, (UserPortfolio) obj);
                int i5 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 99 / 0;
                }
                return d$r8$lambda$GhkUawf61DAO3ctaGpnrzFARYUg;
            }
        })).onErrorReturn(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda38
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 99;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    AcquisitionFlowInteractor.$r8$lambda$OaRjDc0DF75K99KraPPpALso_ws(p0, (Throwable) obj);
                    throw null;
                }
                Double d$r8$lambda$OaRjDc0DF75K99KraPPpALso_ws = AcquisitionFlowInteractor.$r8$lambda$OaRjDc0DF75K99KraPPpALso_ws(p0, (Throwable) obj);
                int i4 = FlutterError + 11;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return d$r8$lambda$OaRjDc0DF75K99KraPPpALso_ws;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(singleAndThen, "");
        int i2 = WakelockPlusApiCodec + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return singleAndThen;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Double FlutterError(Double d, UserPortfolio userPortfolio) {
        double balance;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(userPortfolio, "");
        if (d != null) {
            balance = d.doubleValue();
            int i4 = WakelockPlusApiCodec + 11;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
        } else {
            balance = userPortfolio.getBalance();
        }
        return Double.valueOf(balance);
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Single<Pair<Boolean, Customer>> IsEnabledMessageCompanion() {
        Single<Pair<Boolean, Customer>> singleJust;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils = this.WakelockPlusApiCompanioncodec2.ColorUtils();
        if (customerColorUtils != null) {
            singleJust = Single.just(new Pair(Boolean.TRUE, customerColorUtils));
            Intrinsics.checkNotNull(singleJust);
        } else {
            singleJust = Single.just(new Pair(Boolean.FALSE, new Customer("", "", "", 0, 0, null, null, null, null, 0, false, false, null, null, 0, null, null, null, false, false, null, null, null, null, null, null, null, 134217696, null)));
            Intrinsics.checkNotNull(singleJust);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return singleJust;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Publisher WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 9;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return publisher;
    }

    private static final Pair ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 42 / 0;
        }
        return pair;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final org.reactivestreams.Publisher FlutterError(br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor r13, retrofit2.Response r14) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCodec
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            java.lang.String r4 = ""
            r5 = 0
            if (r1 == 0) goto L2b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r4)
            kotlin.Pair r14 = br.com.xp.productoperations.acquisition.domain.model.ToIntValueKt.ColorUtilsCompanion$default(r14, r5, r5, r2)
            br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache r1 = r13.WakelockPlusApi
            java.lang.Object r4 = r14.getSecond()
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r4 = (br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation) r4
            br.com.xp.productoperations.acquisition.domain.model.RiskGenius r4 = r4.getRiskGenius()
        L29:
            r4 = r3
            goto L45
        L2b:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r4)
            kotlin.Pair r14 = br.com.xp.productoperations.acquisition.domain.model.ToIntValueKt.ColorUtilsCompanion$default(r14, r5, r3, r2)
            br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache r1 = r13.WakelockPlusApi
            java.lang.Object r4 = r14.getSecond()
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r4 = (br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation) r4
            br.com.xp.productoperations.acquisition.domain.model.RiskGenius r4 = r4.getRiskGenius()
            if (r4 == 0) goto L44
            goto L29
        L44:
            r4 = r5
        L45:
            r1.ColorUtils(r4)
            java.lang.Object[] r6 = new java.lang.Object[r3]
            r6[r5] = r13
            int r9 = br.com.xpinc.mobile.soma.toggle.BuildConfig.ColorUtilsCompanion()
            int r10 = br.com.xpinc.mobile.soma.toggle.BuildConfig.ColorUtilsCompanion()
            int r11 = br.com.xpinc.mobile.soma.toggle.BuildConfig.ColorUtilsCompanion()
            int r8 = br.com.xpinc.mobile.soma.toggle.BuildConfig.ColorUtilsCompanion()
            r12 = -91951039(0xfffffffffa84f041, float:-3.4512806E35)
            r7 = 91951043(0x57b0fc3, float:1.1804858E-35)
            java.lang.Object r13 = ColorUtils(r6, r7, r8, r9, r10, r11, r12)
            io.reactivex.Single r13 = (io.reactivex.Single) r13
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda35 r1 = new br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda35
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda34 r3 = new br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda34
            r3.<init>()
            r1.<init>()
            io.reactivex.Single r13 = r13.map(r1)
            io.reactivex.Flowable r13 = r13.toFlowable()
            org.reactivestreams.Publisher r13 = (org.reactivestreams.Publisher) r13
            int r14 = br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r14 = r14 + 37
            int r1 = r14 % 128
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCodec = r1
            int r14 = r14 % r0
            if (r14 == 0) goto L88
            return r13
        L88:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.FlutterError(br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor, retrofit2.Response):org.reactivestreams.Publisher");
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return pair;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Flowable<Pair<Integer, OrderProductValidation>> ColorUtils(int p0, String p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<Response<OrderProductValidation>> flowableIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(p0, p1, p2);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisher$r8$lambda$DX6jMcpHKZ2TuPtekOhps0hObTo = AcquisitionFlowInteractor.$r8$lambda$DX6jMcpHKZ2TuPtekOhps0hObTo(this.ColorUtilsCompanion, (Response) obj);
                int i5 = IsEnabledMessage + 49;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return publisher$r8$lambda$DX6jMcpHKZ2TuPtekOhps0hObTo;
            }
        };
        Flowable<R> flowableFlatMap = flowableIsEnabledMessageCompanion.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    AcquisitionFlowInteractor.$r8$lambda$uaTTzQZ08tGI6RJRRRTaxT8kz3g(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Publisher publisher$r8$lambda$uaTTzQZ08tGI6RJRRRTaxT8kz3g = AcquisitionFlowInteractor.$r8$lambda$uaTTzQZ08tGI6RJRRRTaxT8kz3g(function1, obj);
                int i4 = ColorUtils + 45;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return publisher$r8$lambda$uaTTzQZ08tGI6RJRRRTaxT8kz3g;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda22
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pairM240$r8$lambda$GKawis7w4dOCUdpzQFoTKKrgd4 = AcquisitionFlowInteractor.m240$r8$lambda$GKawis7w4dOCUdpzQFoTKKrgd4((Pair) obj);
                int i5 = ColorUtils + 43;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return pairM240$r8$lambda$GKawis7w4dOCUdpzQFoTKKrgd4;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable<Pair<Integer, OrderProductValidation>> map = flowableFlatMap.map(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda33
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                Pair pairM243$r8$lambda$fmPlMoe2uXOVgLwACoCuXjUzf8;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    pairM243$r8$lambda$fmPlMoe2uXOVgLwACoCuXjUzf8 = AcquisitionFlowInteractor.m243$r8$lambda$fmPlMoe2uXOVgLwACoCuXjUzf8(function12, obj);
                    int i4 = 60 / 0;
                } else {
                    pairM243$r8$lambda$fmPlMoe2uXOVgLwACoCuXjUzf8 = AcquisitionFlowInteractor.m243$r8$lambda$fmPlMoe2uXOVgLwACoCuXjUzf8(function12, obj);
                }
                int i5 = ColorUtils + 13;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 47 / 0;
                }
                return pairM243$r8$lambda$fmPlMoe2uXOVgLwACoCuXjUzf8;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCodec + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 26 / 0;
        return singleSource;
    }

    private static final SingleSource IsEnabledMessageCompanion(AcquisitionFlowInteractor acquisitionFlowInteractor, FundsOrderRequest fundsOrderRequest, int i, Boolean bool) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 9;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
            Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
            Intrinsics.checkNotNullParameter(bool, "");
            return acquisitionFlowInteractor.ColorUtils.IsEnabledMessage(fundsOrderRequest, i, fundsOrderRequest.getFundId());
        }
        Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
        Intrinsics.checkNotNullParameter(bool, "");
        acquisitionFlowInteractor.ColorUtils.IsEnabledMessage(fundsOrderRequest, i, fundsOrderRequest.getFundId());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Pair pair;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            pair = (Pair) function1.invoke(obj);
            int i3 = 66 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            pair = (Pair) function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return pair;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Single<Pair<Integer, BaseOrderResponse>> IsEnabledMessageCompanion(final FundsOrderRequest p0, Customer p1, final int p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        p0.setRequesterLogin(p1.getAccount());
        if (p0.getNotificationId() != null) {
            p0.setCloseMobileNotification(Boolean.FALSE);
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
        }
        Single<Boolean> singleColorUtilsCompanion = ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 123;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                AcquisitionFlowInteractor acquisitionFlowInteractor = this.FlutterError;
                if (i6 != 0) {
                    return AcquisitionFlowInteractor.$r8$lambda$9Jsww_SqcMHs6nhn9_9W9KmAinQ(acquisitionFlowInteractor, p0, p2, (Boolean) obj);
                }
                SingleSource singleSource$r8$lambda$9Jsww_SqcMHs6nhn9_9W9KmAinQ = AcquisitionFlowInteractor.$r8$lambda$9Jsww_SqcMHs6nhn9_9W9KmAinQ(acquisitionFlowInteractor, p0, p2, (Boolean) obj);
                int i7 = 72 / 0;
                return singleSource$r8$lambda$9Jsww_SqcMHs6nhn9_9W9KmAinQ;
            }
        };
        Single<R> singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 125;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    AcquisitionFlowInteractor.$r8$lambda$6kFqhAvtrnJmd7hBxs2jrkpGT0I(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSource$r8$lambda$6kFqhAvtrnJmd7hBxs2jrkpGT0I = AcquisitionFlowInteractor.$r8$lambda$6kFqhAvtrnJmd7hBxs2jrkpGT0I(function1, obj);
                int i6 = ColorUtils + 121;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 26 / 0;
                }
                return singleSource$r8$lambda$6kFqhAvtrnJmd7hBxs2jrkpGT0I;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 111;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Pair pairM238$r8$lambda$68ohc7D7ptoDsj3rn170rZg_Vc = AcquisitionFlowInteractor.m238$r8$lambda$68ohc7D7ptoDsj3rn170rZg_Vc(this.IsEnabledMessageCompanion, (Response) obj);
                int i7 = IsEnabledMessage + 111;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    return pairM238$r8$lambda$68ohc7D7ptoDsj3rn170rZg_Vc;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<Pair<Integer, BaseOrderResponse>> map = singleFlatMap.map(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 105;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                Pair pair$r8$lambda$rOkLty88R4qtds4DskbSlbIwRTw = AcquisitionFlowInteractor.$r8$lambda$rOkLty88R4qtds4DskbSlbIwRTw(function12, obj);
                int i7 = IsEnabledMessage + 83;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 60 / 0;
                }
                return pair$r8$lambda$rOkLty88R4qtds4DskbSlbIwRTw;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i4 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        AcquisitionFlowInteractor acquisitionFlowInteractor = (AcquisitionFlowInteractor) objArr[0];
        Response response = (Response) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
            Intrinsics.checkNotNullParameter(response, "");
            return InvestmentMapperKt.IsEnabledMessageCompanion(response, acquisitionFlowInteractor.ToggleMessageCompanion);
        }
        Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, BaseOrderResponse> pairIsEnabledMessageCompanion = InvestmentMapperKt.IsEnabledMessageCompanion(response, acquisitionFlowInteractor.ToggleMessageCompanion);
        int i3 = 6 / 0;
        return pairIsEnabledMessageCompanion;
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource ColorUtilsCompanion(Single single, Boolean bool) {
        Single single2;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(single, "");
            Intrinsics.checkNotNullParameter(bool, "");
            single2 = single;
            int i3 = 93 / 0;
        } else {
            Intrinsics.checkNotNullParameter(single, "");
            Intrinsics.checkNotNullParameter(bool, "");
            single2 = single;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return single2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Single<Pair<Integer, CreateOrderGenericResponse>> ColorUtils(CoeOrderRequest p0, Customer p1, int p2, String p3, boolean p4) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p3, "");
        p0.setCustomerCode(p1.getAccount());
        p0.setLogin(p1.getAccount());
        p0.setIp(this.ArtificialStackFrames.getString(SplashIteractor.PREF_USER_IP, ""));
        if (p0.getNotificationId() != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 9;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            p0.setCloseMobileNotification(Boolean.FALSE);
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
            WakelockPlusApiCodec = i6 % 128;
            int i7 = i6 % 2;
        }
        final Single<Response<CreateOrderGenericResponse>> singleColorUtils = p4 ? this.ColorUtils.ColorUtils(p0, p2, p3) : this.ColorUtils.IsEnabledMessage(p0, p2);
        Single<Boolean> singleColorUtilsCompanion = ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda26
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 71;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                SingleSource singleSource$r8$lambda$tX3O4wT0_03CcPGKFO8v8CGKHe0 = AcquisitionFlowInteractor.$r8$lambda$tX3O4wT0_03CcPGKFO8v8CGKHe0(singleColorUtils, (Boolean) obj);
                int i11 = IsEnabledMessageCompanion + 17;
                FlutterError = i11 % 128;
                int i12 = i11 % 2;
                return singleSource$r8$lambda$tX3O4wT0_03CcPGKFO8v8CGKHe0;
            }
        };
        Single<R> singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda27
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 23;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                SingleSource singleSourceM248$r8$lambda$xQmGWaxFknmFuFy77DXJWeykg = AcquisitionFlowInteractor.m248$r8$lambda$xQmGWaxFknmFuFy77DXJWeykg(function1, obj);
                int i11 = IsEnabledMessageCompanion + 15;
                ColorUtils = i11 % 128;
                int i12 = i11 % 2;
                return singleSourceM248$r8$lambda$xQmGWaxFknmFuFy77DXJWeykg;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda28
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 109;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                Pair pair$r8$lambda$AveRpKFEDK7e75Mw_JKjACFLW4M = AcquisitionFlowInteractor.$r8$lambda$AveRpKFEDK7e75Mw_JKjACFLW4M((Response) obj);
                int i11 = ColorUtils + 57;
                IsEnabledMessageCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    return pair$r8$lambda$AveRpKFEDK7e75Mw_JKjACFLW4M;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<Pair<Integer, CreateOrderGenericResponse>> map = singleFlatMap.map(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda29
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 57;
                FlutterError = i9 % 128;
                Object obj2 = null;
                if (i9 % 2 == 0) {
                    AcquisitionFlowInteractor.$r8$lambda$USuDRsbnIPwcHVcoqELnU_M0A0o(function12, obj);
                    obj2.hashCode();
                    throw null;
                }
                Pair pair$r8$lambda$USuDRsbnIPwcHVcoqELnU_M0A0o = AcquisitionFlowInteractor.$r8$lambda$USuDRsbnIPwcHVcoqELnU_M0A0o(function12, obj);
                int i10 = FlutterError + 91;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    return pair$r8$lambda$USuDRsbnIPwcHVcoqELnU_M0A0o;
                }
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    private static final Pair IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, CreateOrderGenericResponse> pairIsEnabledMessage = InvestmentMapperKt.IsEnabledMessage(response);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return pairIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = WakelockPlusApiCodec + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    private static final SingleSource IsEnabledMessage(AcquisitionFlowInteractor acquisitionFlowInteractor, TreasuryOrderRequest treasuryOrderRequest, int i, Boolean bool) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(treasuryOrderRequest, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Single<Response<CreateOrderGenericResponse>> singleIsEnabledMessageCompanion = acquisitionFlowInteractor.ColorUtils.IsEnabledMessageCompanion(treasuryOrderRequest, i, String.valueOf(treasuryOrderRequest.getCodeBond()));
        int i5 = WakelockPlusApiCodec + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            return singleIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Pair WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
        return pair;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002d  */
    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<kotlin.Pair<java.lang.Integer, br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse>> ColorUtils(final br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest r4, br.com.xpinc.mobile.commons.session.customer.data.model.Customer r5, final int r6) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCodec = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.lang.String r5 = r4.getNotificationId()
            r1 = 12
            int r1 = r1 / 0
            if (r5 == 0) goto L47
            goto L2d
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.lang.String r5 = r4.getNotificationId()
            if (r5 == 0) goto L47
        L2d:
            int r5 = br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCodec
            int r5 = r5 + 101
            int r1 = r5 % 128
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L42
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.setCloseMobileNotification(r5)
            r5 = 82
            int r5 = r5 / 0
            goto L47
        L42:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.setCloseMobileNotification(r5)
        L47:
            io.reactivex.Single r5 = r3.ColorUtilsCompanion()
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda3 r0 = new br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda3
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda2 r1 = new br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda2
            r1.<init>()
            r0.<init>()
            io.reactivex.Single r4 = r5.flatMap(r0)
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda4 r5 = new br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda4
            r5.<init>()
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda5 r6 = new br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda5
            r6.<init>()
            io.reactivex.Single r4 = r4.map(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.ColorUtils(br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest, br.com.xpinc.mobile.commons.session.customer.data.model.Customer, int):io.reactivex.Single");
    }

    private static final Pair FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, CreateOrderGenericResponse> pairIsEnabledMessage = InvestmentMapperKt.IsEnabledMessage(response);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return pairIsEnabledMessage;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Flowable<DateValid> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtils.IsEnabledMessage(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.IsEnabledMessage(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        SingleSource singleSource;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 66 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        AcquisitionFlowInteractor acquisitionFlowInteractor = (AcquisitionFlowInteractor) objArr[0];
        FixedIncomeOrderRequest fixedIncomeOrderRequest = (FixedIncomeOrderRequest) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        Boolean bool = (Boolean) objArr[3];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(fixedIncomeOrderRequest, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Single<Response<BaseOrderResponse>> singleIsEnabledMessage = acquisitionFlowInteractor.ColorUtils.IsEnabledMessage(fixedIncomeOrderRequest, iIntValue, String.valueOf(fixedIncomeOrderRequest.getId()));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    private static final Pair Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return pair;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Single<Pair<Integer, BaseOrderResponse>> ColorUtilsCompanion(final FixedIncomeOrderRequest p0, Customer p1, final int p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            p0.setCustomerAccountNumber(Long.parseLong(p1.getAccount()));
            p0.setIp(this.ArtificialStackFrames.getString(SplashIteractor.PREF_USER_IP, ""));
            p0.getNotificationId();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        p0.setCustomerAccountNumber(Long.parseLong(p1.getAccount()));
        p0.setIp(this.ArtificialStackFrames.getString(SplashIteractor.PREF_USER_IP, ""));
        if (p0.getNotificationId() != null) {
            p0.setCloseMobileNotification(Boolean.FALSE);
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
        }
        Single<Boolean> singleColorUtilsCompanion = ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda39
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    AcquisitionFlowInteractor.$r8$lambda$Bee_4YMb3ByCtYX14_zjwVoyP5k(this.FlutterError, p0, p2, (Boolean) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSource$r8$lambda$Bee_4YMb3ByCtYX14_zjwVoyP5k = AcquisitionFlowInteractor.$r8$lambda$Bee_4YMb3ByCtYX14_zjwVoyP5k(this.FlutterError, p0, p2, (Boolean) obj);
                int i7 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 95 / 0;
                }
                return singleSource$r8$lambda$Bee_4YMb3ByCtYX14_zjwVoyP5k;
            }
        };
        Single<R> singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda40
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 67;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                SingleSource singleSourceM236$r8$lambda$1Jdm34MteJkKyIDUSkYKr713Ak = AcquisitionFlowInteractor.m236$r8$lambda$1Jdm34MteJkKyIDUSkYKr713Ak(function1, obj);
                if (i7 != 0) {
                    int i8 = 66 / 0;
                }
                return singleSourceM236$r8$lambda$1Jdm34MteJkKyIDUSkYKr713Ak;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda41
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 17;
                IsEnabledMessage = i6 % 128;
                Object obj2 = null;
                if (i6 % 2 != 0) {
                    AcquisitionFlowInteractor.$r8$lambda$AnEpArQ2jkxyircmNfka_8KMfrw(this.ColorUtils, (Response) obj);
                    obj2.hashCode();
                    throw null;
                }
                Pair pair$r8$lambda$AnEpArQ2jkxyircmNfka_8KMfrw = AcquisitionFlowInteractor.$r8$lambda$AnEpArQ2jkxyircmNfka_8KMfrw(this.ColorUtils, (Response) obj);
                int i7 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return pair$r8$lambda$AnEpArQ2jkxyircmNfka_8KMfrw;
                }
                throw null;
            }
        };
        Single<Pair<Integer, BaseOrderResponse>> map = singleFlatMap.map(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 121;
                FlutterError = i6 % 128;
                Object obj2 = null;
                if (i6 % 2 != 0) {
                    AcquisitionFlowInteractor.$r8$lambda$svg21ohWDyYGcHRArGlY5qcbWtk(function12, obj);
                    throw null;
                }
                Pair pair$r8$lambda$svg21ohWDyYGcHRArGlY5qcbWtk = AcquisitionFlowInteractor.$r8$lambda$svg21ohWDyYGcHRArGlY5qcbWtk(function12, obj);
                int i7 = FlutterError + 109;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return pair$r8$lambda$svg21ohWDyYGcHRArGlY5qcbWtk;
                }
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i5 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    private static final Pair ColorUtils(AcquisitionFlowInteractor acquisitionFlowInteractor, Response response) {
        Pair<Integer, BaseOrderResponse> pairIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
            Intrinsics.checkNotNullParameter(response, "");
            pairIsEnabledMessageCompanion = InvestmentMapperKt.IsEnabledMessageCompanion(response, acquisitionFlowInteractor.ToggleMessageCompanion);
            int i3 = 64 / 0;
        } else {
            Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
            Intrinsics.checkNotNullParameter(response, "");
            pairIsEnabledMessageCompanion = InvestmentMapperKt.IsEnabledMessageCompanion(response, acquisitionFlowInteractor.ToggleMessageCompanion);
        }
        int i4 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return pairIsEnabledMessageCompanion;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final RequestNotMeetBaseValidationException FlutterError(String p0, FixedIncomeOrderRequest p1, OrderProductValidation p2) {
        String string;
        String string2;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            p2.getValidations().getMinimumQuantity();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Double minimumQuantity = p2.getValidations().getMinimumQuantity();
        if (minimumQuantity == null || (string = minimumQuantity.toString()) == null) {
            string = "Order validation: min quantity missing";
        }
        Integer assetQuantity = p1.getAssetQuantity();
        if (assetQuantity == null || (string2 = assetQuantity.toString()) == null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            string2 = "Value missing";
        }
        return new RequestNotMeetBaseValidationException(string, p0, string2);
    }

    private static final Pair ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Flowable<Pair<Integer, AcceptTerm>> ColorUtilsCompanion(String p0, SignatureKeys p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<Response<AcceptTermResponse>> flowableColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(p0, p1);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda23
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                IsEnabledMessage = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    return AcquisitionFlowInteractor.$r8$lambda$dybpllPHC6Hjv0sZ04da0Z3hldI(response);
                }
                AcquisitionFlowInteractor.$r8$lambda$dybpllPHC6Hjv0sZ04da0Z3hldI(response);
                throw null;
            }
        };
        Flowable map = flowableColorUtilsCompanion.map(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$MTyTTRmtYiqZnZlYpVLZyaJ9BxU = AcquisitionFlowInteractor.$r8$lambda$MTyTTRmtYiqZnZlYpVLZyaJ9BxU(function1, obj);
                int i5 = ColorUtilsCompanion + 43;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return pair$r8$lambda$MTyTTRmtYiqZnZlYpVLZyaJ9BxU;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCodec + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Pair IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, AcceptTerm> pairIsEnabledMessage = TermsWebViewMapperKt.IsEnabledMessage((Response<AcceptTermResponse>) response);
        int i4 = WakelockPlusApiCodec + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return pairIsEnabledMessage;
    }

    private static final SuitabilityAcceptRequest _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SuitabilityAcceptRequest suitabilityAcceptRequest = (SuitabilityAcceptRequest) function1.invoke(obj);
        int i3 = WakelockPlusApiCodec + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            return suitabilityAcceptRequest;
        }
        throw null;
    }

    private static final SuitabilityAcceptRequest FlutterError(SuitabilityAcceptRequest suitabilityAcceptRequest, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(suitabilityAcceptRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        suitabilityAcceptRequest.setIp(str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return suitabilityAcceptRequest;
        }
        throw null;
    }

    private static final Publisher _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return publisher;
    }

    private static final Boolean ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            Boolean bool = Boolean.FALSE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        Boolean bool2 = Boolean.FALSE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return bool2;
    }

    private static final Publisher ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final AcquisitionFlowInteractor acquisitionFlowInteractor = (AcquisitionFlowInteractor) objArr[0];
        final SuitabilityAcceptRequest suitabilityAcceptRequest = (SuitabilityAcceptRequest) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(suitabilityAcceptRequest, "");
        Flowable<Boolean> flowable = acquisitionFlowInteractor.ColorUtils.IsEnabledMessage().onErrorReturn(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda30
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolM241$r8$lambda$bF90Kxg13akOd_SSfE3FAR2t8 = AcquisitionFlowInteractor.m241$r8$lambda$bF90Kxg13akOd_SSfE3FAR2t8((Throwable) obj);
                int i5 = ColorUtils + 45;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolM241$r8$lambda$bF90Kxg13akOd_SSfE3FAR2t8;
            }
        }).toFlowable();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda31
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherM246$r8$lambda$v9xP_wCweuzxa4Y9lATx4A642E = AcquisitionFlowInteractor.m246$r8$lambda$v9xP_wCweuzxa4Y9lATx4A642E(this.IsEnabledMessageCompanion, suitabilityAcceptRequest, (Boolean) obj);
                int i5 = ColorUtilsCompanion + 93;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return publisherM246$r8$lambda$v9xP_wCweuzxa4Y9lATx4A642E;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Publisher publisherFlatMap = flowable.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda32
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 35;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    AcquisitionFlowInteractor.m242$r8$lambda$biz6xODEeOTpDvMzqqfAuKomdw(function1, obj);
                    throw null;
                }
                Publisher publisherM242$r8$lambda$biz6xODEeOTpDvMzqqfAuKomdw = AcquisitionFlowInteractor.m242$r8$lambda$biz6xODEeOTpDvMzqqfAuKomdw(function1, obj);
                int i4 = ColorUtils + 87;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return publisherM242$r8$lambda$biz6xODEeOTpDvMzqqfAuKomdw;
                }
                throw null;
            }
        });
        int i2 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return publisherFlatMap;
        }
        throw null;
    }

    private static final Publisher ColorUtils(AcquisitionFlowInteractor acquisitionFlowInteractor, SuitabilityAcceptRequest suitabilityAcceptRequest, Boolean bool) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(suitabilityAcceptRequest, "");
        Intrinsics.checkNotNullParameter(bool, "");
        if (bool.booleanValue()) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            str = "portfolio/suitability/v1/add-operation-permission";
        } else {
            str = "mobile-center/v1/suitability/add-operation-permission";
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        }
        return acquisitionFlowInteractor.ColorUtils.FlutterError(str, suitabilityAcceptRequest);
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Flowable<Integer> ColorUtils(final SuitabilityAcceptRequest p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable flowableJust = Flowable.just(this.ArtificialStackFrames.getString(SplashIteractor.PREF_USER_IP, ""));
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda16
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 33;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SuitabilityAcceptRequest suitabilityAcceptRequestM239$r8$lambda$EQEFKCaxG_ZKPe4YPie7Mfly4 = AcquisitionFlowInteractor.m239$r8$lambda$EQEFKCaxG_ZKPe4YPie7Mfly4(p0, (String) obj);
                int i5 = IsEnabledMessageCompanion + 3;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return suitabilityAcceptRequestM239$r8$lambda$EQEFKCaxG_ZKPe4YPie7Mfly4;
            }
        };
        Flowable map = flowableJust.map(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 19;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SuitabilityAcceptRequest suitabilityAcceptRequest$r8$lambda$CY1DFHgZ2w2AKQpCmVa1LKcBRWw = AcquisitionFlowInteractor.$r8$lambda$CY1DFHgZ2w2AKQpCmVa1LKcBRWw(function1, obj);
                int i5 = IsEnabledMessageCompanion + 97;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return suitabilityAcceptRequest$r8$lambda$CY1DFHgZ2w2AKQpCmVa1LKcBRWw;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda18
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionFlowInteractor acquisitionFlowInteractor = this.ColorUtilsCompanion;
                SuitabilityAcceptRequest suitabilityAcceptRequest = (SuitabilityAcceptRequest) obj;
                if (i4 != 0) {
                    return AcquisitionFlowInteractor.$r8$lambda$z1v4p7JnQ87ide9krdLOUHKmTbI(acquisitionFlowInteractor, suitabilityAcceptRequest);
                }
                AcquisitionFlowInteractor.$r8$lambda$z1v4p7JnQ87ide9krdLOUHKmTbI(acquisitionFlowInteractor, suitabilityAcceptRequest);
                throw null;
            }
        };
        Flowable flowableFlatMap = map.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherM245$r8$lambda$t7KoE28DUbSaPTN0xGFflYDUqQ = AcquisitionFlowInteractor.m245$r8$lambda$t7KoE28DUbSaPTN0xGFflYDUqQ(function12, obj);
                int i5 = ColorUtilsCompanion + 1;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 22 / 0;
                }
                return publisherM245$r8$lambda$t7KoE28DUbSaPTN0xGFflYDUqQ;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda20
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Integer num$r8$lambda$saRHACYQd_xHBEMQZ1iJrItxal4 = AcquisitionFlowInteractor.$r8$lambda$saRHACYQd_xHBEMQZ1iJrItxal4((Response) obj);
                int i5 = ColorUtils + 89;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return num$r8$lambda$saRHACYQd_xHBEMQZ1iJrItxal4;
            }
        };
        Flowable<Integer> map2 = flowableFlatMap.map(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda21
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    AcquisitionFlowInteractor.$r8$lambda$Tg5jxbkjkiC_C31xzw1dBiVU0WA(function13, obj);
                    throw null;
                }
                Integer num$r8$lambda$Tg5jxbkjkiC_C31xzw1dBiVU0WA = AcquisitionFlowInteractor.$r8$lambda$Tg5jxbkjkiC_C31xzw1dBiVU0WA(function13, obj);
                int i4 = FlutterError + 123;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return num$r8$lambda$Tg5jxbkjkiC_C31xzw1dBiVU0WA;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return map2;
    }

    private static final Integer ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Integer numValueOf = Integer.valueOf(ToIntValueKt.ColorUtils(response));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return numValueOf;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Single<PrivateCreditValidation> ColorUtilsCompanion(FixedIncomeOrderRequest p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<PrivateCreditValidation> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage(p0);
        int i4 = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return singleIsEnabledMessage;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final void ColorUtilsCompanion(OrderProductValidation p0, double p1) {
        String ticker;
        Boolean shouldAuthorize;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        String classOrAsset = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getValidations().getSchedulerDate();
            classOrAsset.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        String schedulerDate = p0.getValidations().getSchedulerDate();
        boolean zBooleanValue = true;
        boolean z = schedulerDate != null && (StringsKt.isBlank(schedulerDate) ^ true);
        RiskGenius riskGenius = p0.getRiskGenius();
        if (riskGenius != null && (shouldAuthorize = riskGenius.getShouldAuthorize()) != null) {
            int i3 = WakelockPlusApiCodec + 109;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            zBooleanValue = shouldAuthorize.booleanValue();
        }
        boolean z2 = zBooleanValue;
        RiskGenius riskGenius2 = p0.getRiskGenius();
        DoRiskGeniusSimulate doRiskGeniusSimulate = this.IsEnabledMessageCompanion;
        String str = (riskGenius2 == null || (ticker = riskGenius2.getTicker()) == null) ? "" : ticker;
        String termClass = riskGenius2 != null ? riskGenius2.getTermClass() : null;
        if (riskGenius2 != null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            classOrAsset = riskGenius2.getClassOrAsset();
        }
        doRiskGeniusSimulate.ColorUtilsCompanion(str, termClass, classOrAsset, p1, z, z2);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final AcquisitionFlowInteractor acquisitionFlowInteractor = (AcquisitionFlowInteractor) objArr[0];
        int i = 2 % 2;
        Single<Boolean> singleColorUtils = acquisitionFlowInteractor.ColorUtilsCompanion.ColorUtils(CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.valueOf(acquisitionFlowInteractor.WakelockPlusApiCompanion), Boolean.valueOf(acquisitionFlowInteractor.WakelockPlusApi.FlutterError())}));
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionFlowInteractor acquisitionFlowInteractor2 = this.ColorUtilsCompanion;
                Boolean bool = (Boolean) obj;
                if (i4 != 0) {
                    return AcquisitionFlowInteractor.m249$r8$lambda$yvBKio1CLKwtRGtyaY3AM1lXEA(acquisitionFlowInteractor2, bool);
                }
                AcquisitionFlowInteractor.m249$r8$lambda$yvBKio1CLKwtRGtyaY3AM1lXEA(acquisitionFlowInteractor2, bool);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleOnErrorReturn = singleColorUtils.map(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 11;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Boolean bool$r8$lambda$66N_Ya8Pq1Qlj2ev3DfpN6z1dIo = AcquisitionFlowInteractor.$r8$lambda$66N_Ya8Pq1Qlj2ev3DfpN6z1dIo(function1, obj);
                int i5 = FlutterError + 53;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return bool$r8$lambda$66N_Ya8Pq1Qlj2ev3DfpN6z1dIo;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolM247$r8$lambda$wopH7iRVzov_nv61PgqoZsAWOA = AcquisitionFlowInteractor.m247$r8$lambda$wopH7iRVzov_nv61PgqoZsAWOA(this.ColorUtilsCompanion, (Throwable) obj);
                if (i4 == 0) {
                    int i5 = 78 / 0;
                }
                return boolM247$r8$lambda$wopH7iRVzov_nv61PgqoZsAWOA;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return singleOnErrorReturn;
        }
        throw null;
    }

    private static final Boolean WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        AcquisitionFlowInteractor acquisitionFlowInteractor = (AcquisitionFlowInteractor) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(bool, "");
        acquisitionFlowInteractor.WakelockPlusApi.ColorUtilsCompanion(bool.booleanValue());
        Boolean boolValueOf = Boolean.valueOf(acquisitionFlowInteractor.WakelockPlusApi.IsEnabledMessage());
        int i4 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
        return boolValueOf;
    }

    private static final Boolean FlutterError(AcquisitionFlowInteractor acquisitionFlowInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
            Intrinsics.checkNotNullParameter(th, "");
        } else {
            Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
            Intrinsics.checkNotNullParameter(th, "");
        }
        acquisitionFlowInteractor.Messages_gKt.FlutterError(th);
        acquisitionFlowInteractor.WakelockPlusApi.ColorUtilsCompanion(false);
        return Boolean.valueOf(acquisitionFlowInteractor.WakelockPlusApi.IsEnabledMessage());
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApi.ColorUtils();
        int i4 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessage(int r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig r1 = r6.ToggleMessage
            java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            java.lang.Class r3 = java.lang.Boolean.TYPE
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            java.lang.String r4 = "investments_funds_total_button_enabled"
            r5 = 0
            if (r3 == 0) goto L27
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            boolean r1 = r1.getBoolean(r4)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L8c
        L27:
            java.lang.Class r3 = java.lang.Long.TYPE
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto L3c
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            r1.getLong(r4)
        L3a:
            r1 = r5
            goto L8c
        L3c:
            java.lang.Class r3 = java.lang.Double.TYPE
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto L50
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            r1.getDouble(r4)
            goto L3a
        L50:
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L64
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            r1.getString(r4)
            goto L3a
        L64:
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()     // Catch: java.lang.Exception -> L3a
            java.lang.String r1 = r1.getString(r4)     // Catch: java.lang.Exception -> L3a
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Exception -> L3a
            com.squareup.moshi.Moshi r2 = br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt.FlutterError()     // Catch: java.lang.Exception -> L3a
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            com.squareup.moshi.JsonAdapter r2 = r2.adapter(r3)     // Catch: java.lang.Exception -> L3a
            com.squareup.moshi.JsonAdapter r2 = r2.lenient()     // Catch: java.lang.Exception -> L3a
            java.lang.Object r1 = r2.fromJson(r1)     // Catch: java.lang.Exception -> L3a
            int r2 = br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCodec
            int r2 = r2 + 95
            int r3 = r2 % 128
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r2 = r2 % r0
        L8c:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto La5
            int r1 = br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCodec
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 == 0) goto La3
            if (r7 == r2) goto La6
            goto La5
        La3:
            if (r7 == r2) goto La6
        La5:
            r2 = 0
        La6:
            int r7 = br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r7 = r7 + 11
            int r1 = r7 % 128
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.WakelockPlusApiCodec = r1
            int r7 = r7 % r0
            if (r7 == 0) goto Lb2
            return r2
        Lb2:
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.IsEnabledMessage(int):boolean");
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final boolean IsEnabledMessageCompanion(Boolean p0) {
        Object objFromJson;
        int i = 2 % 2;
        if (!Intrinsics.areEqual(p0, Boolean.FALSE)) {
            return false;
        }
        RemoteConfig remoteConfig = this.ToggleMessage;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("funds_warranty_enabled"));
            int i2 = WakelockPlusApiCodec + 81;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
        } else {
            if (!(!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE)))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("funds_warranty_enabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("funds_warranty_enabled");
            } else if (!(!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class)))) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
                WakelockPlusApiCodec = i4 % 128;
                int i5 = i4 % 2;
                remoteConfig.IsEnabledMessageCompanion().getString("funds_warranty_enabled");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("funds_warranty_enabled");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            }
            objFromJson = null;
        }
        return Intrinsics.areEqual(objFromJson, Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x01d0 A[Catch: Exception -> 0x02b5, TryCatch #3 {Exception -> 0x02b5, blocks: (B:135:0x0018, B:138:0x002e, B:152:0x0095, B:155:0x009a, B:159:0x00b9, B:160:0x00c5, B:162:0x00cb, B:166:0x00da, B:168:0x00de, B:170:0x00e8, B:175:0x00fb, B:179:0x011a, B:201:0x01b0, B:204:0x01be, B:206:0x01d0, B:220:0x0240, B:222:0x0244, B:224:0x0250, B:229:0x025b, B:207:0x01dd, B:209:0x01e9, B:211:0x01fa, B:213:0x0206, B:214:0x020e, B:219:0x0239, B:181:0x0126, B:183:0x0130, B:186:0x0145, B:187:0x014d, B:189:0x0159, B:190:0x0161, B:194:0x0178, B:197:0x0185, B:223:0x0249, B:231:0x0265, B:233:0x0270, B:234:0x027b, B:237:0x027e, B:238:0x029b, B:140:0x0037, B:142:0x0043, B:143:0x004b, B:145:0x0057, B:146:0x005f, B:148:0x006b, B:240:0x02a2), top: B:254:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01dd A[Catch: Exception -> 0x02b5, TryCatch #3 {Exception -> 0x02b5, blocks: (B:135:0x0018, B:138:0x002e, B:152:0x0095, B:155:0x009a, B:159:0x00b9, B:160:0x00c5, B:162:0x00cb, B:166:0x00da, B:168:0x00de, B:170:0x00e8, B:175:0x00fb, B:179:0x011a, B:201:0x01b0, B:204:0x01be, B:206:0x01d0, B:220:0x0240, B:222:0x0244, B:224:0x0250, B:229:0x025b, B:207:0x01dd, B:209:0x01e9, B:211:0x01fa, B:213:0x0206, B:214:0x020e, B:219:0x0239, B:181:0x0126, B:183:0x0130, B:186:0x0145, B:187:0x014d, B:189:0x0159, B:190:0x0161, B:194:0x0178, B:197:0x0185, B:223:0x0249, B:231:0x0265, B:233:0x0270, B:234:0x027b, B:237:0x027e, B:238:0x029b, B:140:0x0037, B:142:0x0043, B:143:0x004b, B:145:0x0057, B:146:0x005f, B:148:0x006b, B:240:0x02a2), top: B:254:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0244 A[Catch: Exception -> 0x02b5, TryCatch #3 {Exception -> 0x02b5, blocks: (B:135:0x0018, B:138:0x002e, B:152:0x0095, B:155:0x009a, B:159:0x00b9, B:160:0x00c5, B:162:0x00cb, B:166:0x00da, B:168:0x00de, B:170:0x00e8, B:175:0x00fb, B:179:0x011a, B:201:0x01b0, B:204:0x01be, B:206:0x01d0, B:220:0x0240, B:222:0x0244, B:224:0x0250, B:229:0x025b, B:207:0x01dd, B:209:0x01e9, B:211:0x01fa, B:213:0x0206, B:214:0x020e, B:219:0x0239, B:181:0x0126, B:183:0x0130, B:186:0x0145, B:187:0x014d, B:189:0x0159, B:190:0x0161, B:194:0x0178, B:197:0x0185, B:223:0x0249, B:231:0x0265, B:233:0x0270, B:234:0x027b, B:237:0x027e, B:238:0x029b, B:140:0x0037, B:142:0x0043, B:143:0x004b, B:145:0x0057, B:146:0x005f, B:148:0x006b, B:240:0x02a2), top: B:254:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0249 A[Catch: Exception -> 0x02b5, TryCatch #3 {Exception -> 0x02b5, blocks: (B:135:0x0018, B:138:0x002e, B:152:0x0095, B:155:0x009a, B:159:0x00b9, B:160:0x00c5, B:162:0x00cb, B:166:0x00da, B:168:0x00de, B:170:0x00e8, B:175:0x00fb, B:179:0x011a, B:201:0x01b0, B:204:0x01be, B:206:0x01d0, B:220:0x0240, B:222:0x0244, B:224:0x0250, B:229:0x025b, B:207:0x01dd, B:209:0x01e9, B:211:0x01fa, B:213:0x0206, B:214:0x020e, B:219:0x0239, B:181:0x0126, B:183:0x0130, B:186:0x0145, B:187:0x014d, B:189:0x0159, B:190:0x0161, B:194:0x0178, B:197:0x0185, B:223:0x0249, B:231:0x0265, B:233:0x0270, B:234:0x027b, B:237:0x027e, B:238:0x029b, B:140:0x0037, B:142:0x0043, B:143:0x004b, B:145:0x0057, B:146:0x005f, B:148:0x006b, B:240:0x02a2), top: B:254:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x027e A[Catch: Exception -> 0x02b5, TRY_ENTER, TryCatch #3 {Exception -> 0x02b5, blocks: (B:135:0x0018, B:138:0x002e, B:152:0x0095, B:155:0x009a, B:159:0x00b9, B:160:0x00c5, B:162:0x00cb, B:166:0x00da, B:168:0x00de, B:170:0x00e8, B:175:0x00fb, B:179:0x011a, B:201:0x01b0, B:204:0x01be, B:206:0x01d0, B:220:0x0240, B:222:0x0244, B:224:0x0250, B:229:0x025b, B:207:0x01dd, B:209:0x01e9, B:211:0x01fa, B:213:0x0206, B:214:0x020e, B:219:0x0239, B:181:0x0126, B:183:0x0130, B:186:0x0145, B:187:0x014d, B:189:0x0159, B:190:0x0161, B:194:0x0178, B:197:0x0185, B:223:0x0249, B:231:0x0265, B:233:0x0270, B:234:0x027b, B:237:0x027e, B:238:0x029b, B:140:0x0037, B:142:0x0043, B:143:0x004b, B:145:0x0057, B:146:0x005f, B:148:0x006b, B:240:0x02a2), top: B:254:0x000f }] */
    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.String> FlutterError(int r8, java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor.FlutterError(int, java.lang.String):kotlin.Pair");
    }

    private static String IsEnabledMessage(int p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        if (p0 == 1) {
            StringBuilder sb = new StringBuilder("appxpinvestimentos://flutter/solutions/investments_checkout?checkoutType=buy&checkoutProductType=investmentsFunds&isInternalDeeplink=true&endpoint=corporate-ams-mobile/v1/orders/application/new?fundId=");
            sb.append(p1);
            return sb.toString();
        }
        int i5 = i3 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private final Single<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single single = (Single) ColorUtils(new Object[]{this}, 91951043, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -91951039);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource$r8$lambda$gcDsFpbCcMYbNrgMHUfdTn6HUjE = AcquisitionFlowInteractor.$r8$lambda$gcDsFpbCcMYbNrgMHUfdTn6HUjE(this.FlutterError, (Boolean) obj);
                int i5 = IsEnabledMessageCompanion + 5;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSource$r8$lambda$gcDsFpbCcMYbNrgMHUfdTn6HUjE;
            }
        };
        Single<Boolean> singleFlatMap = single.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return AcquisitionFlowInteractor.m244$r8$lambda$qsGLLHsBSMJ9lykXYoznyhOXPI(function12, obj);
                }
                AcquisitionFlowInteractor.m244$r8$lambda$qsGLLHsBSMJ9lykXYoznyhOXPI(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = WakelockPlusApiCodec + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(AcquisitionFlowInteractor acquisitionFlowInteractor, final Boolean bool) {
        Single singleJust;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
            Intrinsics.checkNotNullParameter(bool, "");
            bool.booleanValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(bool, "");
        if (bool.booleanValue()) {
            singleJust = acquisitionFlowInteractor.FlutterError.ColorUtils().toSingle(new Callable() { // from class: br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor$$ExternalSyntheticLambda25
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Boolean bool$r8$lambda$kUkgNFmGHyEAmL_TnSr746SQ4kg;
                    int i3 = 2 % 2;
                    int i4 = ColorUtils + 3;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
                        bool$r8$lambda$kUkgNFmGHyEAmL_TnSr746SQ4kg = AcquisitionFlowInteractor.$r8$lambda$kUkgNFmGHyEAmL_TnSr746SQ4kg(bool);
                        int i5 = 98 / 0;
                    } else {
                        bool$r8$lambda$kUkgNFmGHyEAmL_TnSr746SQ4kg = AcquisitionFlowInteractor.$r8$lambda$kUkgNFmGHyEAmL_TnSr746SQ4kg(bool);
                    }
                    int i6 = ColorUtils + 75;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    return bool$r8$lambda$kUkgNFmGHyEAmL_TnSr746SQ4kg;
                }
            });
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
        } else {
            singleJust = Single.just(bool);
        }
        return singleJust;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final void ColorUtils(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            SharedPreferences.Editor editorEdit = this.ArtificialStackFrames.edit();
            Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
            editorEdit.putBoolean(p0, p1);
            editorEdit.apply();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        SharedPreferences.Editor editorEdit2 = this.ArtificialStackFrames.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit2, "");
        editorEdit2.putBoolean(p0, p1);
        editorEdit2.apply();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 27 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IInteractor
    public final Single<Boolean> ColorUtils() {
        return (Single) ColorUtils(new Object[]{this}, 91951043, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -91951039);
    }

    private static final Integer ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        return (Integer) ColorUtils(new Object[]{function1, obj}, 263258870, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -263258868);
    }

    private static final Publisher IsEnabledMessage(AcquisitionFlowInteractor acquisitionFlowInteractor, SuitabilityAcceptRequest suitabilityAcceptRequest) {
        return (Publisher) ColorUtils(new Object[]{acquisitionFlowInteractor, suitabilityAcceptRequest}, -1094695545, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1094695546);
    }

    private static final Boolean ColorUtils(AcquisitionFlowInteractor acquisitionFlowInteractor, Boolean bool) {
        return (Boolean) ColorUtils(new Object[]{acquisitionFlowInteractor, bool}, -159838078, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 159838084);
    }

    private static final Double ColorUtilsCompanion(Double d, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        return d;
    }

    private static final Pair WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        return (Pair) ColorUtils(new Object[]{function1, obj}, 9781929, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -9781919);
    }

    private static final Pair ColorUtils(Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        if (i3 == 0) {
            return pair;
        }
        throw null;
    }

    private static final Pair IsEnabledMessageCompanion(Pair pair, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Intrinsics.checkNotNullParameter(bool, "");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource ToggleMessage(Function1 function1, Object obj) {
        return (SingleSource) ColorUtils(new Object[]{function1, obj}, 1189024124, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1189024121);
    }

    private static final Pair WakelockPlusApi(Function1 function1, Object obj) {
        return (Pair) ColorUtils(new Object[]{function1, obj}, -437024220, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 437024220);
    }

    private static final Pair IsEnabledMessage(AcquisitionFlowInteractor acquisitionFlowInteractor, Response response) {
        return (Pair) ColorUtils(new Object[]{acquisitionFlowInteractor, response}, 350360802, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -350360797);
    }

    private static final SingleSource ToggleMessageCompanion(Function1 function1, Object obj) {
        return (SingleSource) ColorUtils(new Object[]{function1, obj}, -1595847146, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1595847157);
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (SingleSource) ColorUtils(new Object[]{function1, obj}, -1920680999, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1920681007);
    }

    private static final SingleSource ColorUtilsCompanion(AcquisitionFlowInteractor acquisitionFlowInteractor, FixedIncomeOrderRequest fixedIncomeOrderRequest, int i, Boolean bool) {
        return (SingleSource) ColorUtils(new Object[]{acquisitionFlowInteractor, fixedIncomeOrderRequest, Integer.valueOf(i), bool}, 1183307161, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1183307154);
    }

    private static final Pair ColorUtils(Function1 function1, Object obj) {
        return (Pair) ColorUtils(new Object[]{function1, obj}, 1157241594, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1157241585);
    }

    private static final Boolean ColorUtilsCompanion(Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bool, "");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    static {
        int i = ArtificialStackFrames + 59;
        ICustomTabsCallback = i % 128;
        if (i % 2 == 0) {
            int i2 = 68 / 0;
        }
    }

    public static /* synthetic */ Publisher $r8$lambda$z1v4p7JnQ87ide9krdLOUHKmTbI(AcquisitionFlowInteractor acquisitionFlowInteractor, SuitabilityAcceptRequest suitabilityAcceptRequest) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Publisher publisher = (Publisher) ColorUtils(new Object[]{acquisitionFlowInteractor, suitabilityAcceptRequest}, -1094695545, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1094695546);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return publisher;
    }

    /* JADX INFO: renamed from: $r8$lambda$yvBKio1CLKwtRGtyaY-3AM1lXEA */
    public static /* synthetic */ Boolean m249$r8$lambda$yvBKio1CLKwtRGtyaY3AM1lXEA(AcquisitionFlowInteractor acquisitionFlowInteractor, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool2 = (Boolean) ColorUtils(new Object[]{acquisitionFlowInteractor, bool}, -159838078, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 159838084);
        int i4 = WakelockPlusApiCodec + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return bool2;
    }

    public static /* synthetic */ Pair $r8$lambda$y9BJZrMmKheEmYSO11ADQXriqY0(Pair pair, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(pair, bool);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return pairIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$xQmGWaxFknmFuFy7-7DXJW-eykg */
    public static /* synthetic */ SingleSource m248$r8$lambda$xQmGWaxFknmFuFy77DXJWeykg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return singleSourceIsEnabledMessage;
    }

    /* JADX INFO: renamed from: $r8$lambda$wopH7iRVzov_nv61-PgqoZsAWOA */
    public static /* synthetic */ Boolean m247$r8$lambda$wopH7iRVzov_nv61PgqoZsAWOA(AcquisitionFlowInteractor acquisitionFlowInteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = FlutterError(acquisitionFlowInteractor, th);
        int i4 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return boolFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$v9xP_wCweuzxa4Y9lA-Tx4A642E */
    public static /* synthetic */ Publisher m246$r8$lambda$v9xP_wCweuzxa4Y9lATx4A642E(AcquisitionFlowInteractor acquisitionFlowInteractor, SuitabilityAcceptRequest suitabilityAcceptRequest, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherColorUtils = ColorUtils(acquisitionFlowInteractor, suitabilityAcceptRequest, bool);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
        return publisherColorUtils;
    }

    public static /* synthetic */ Publisher $r8$lambda$uaTTzQZ08tGI6RJRRRTaxT8kz3g(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return publisherWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ SingleSource $r8$lambda$tX3O4wT0_03CcPGKFO8v8CGKHe0(Single single, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(single, bool);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$t7KoE28DUbSaP-TN0xGFflYDUqQ */
    public static /* synthetic */ Publisher m245$r8$lambda$t7KoE28DUbSaPTN0xGFflYDUqQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return _CREATION(function1, obj);
        }
        _CREATION(function1, obj);
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$svg21ohWDyYGcHRArGlY5qcbWtk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(function1, obj);
        }
        Messages_gKt(function1, obj);
        throw null;
    }

    public static /* synthetic */ Integer $r8$lambda$saRHACYQd_xHBEMQZ1iJrItxal4(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Integer numColorUtilsCompanion = ColorUtilsCompanion(response);
        int i4 = WakelockPlusApiCodec + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
        return numColorUtilsCompanion;
    }

    public static /* synthetic */ Double $r8$lambda$rVH2v6jgpLan8nzu9Qci0XbDs5U(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Double dWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return dWakelockPlusApiCodec;
    }

    public static /* synthetic */ Pair $r8$lambda$rOkLty88R4qtds4DskbSlbIwRTw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return (Pair) ColorUtils(new Object[]{function1, obj}, -437024220, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 437024220);
        }
        Object[] objArr = {function1, obj};
        int i3 = 13 / 0;
        return (Pair) ColorUtils(objArr, -437024220, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 437024220);
    }

    /* JADX INFO: renamed from: $r8$lambda$qsG-LLHsBSMJ9lykXYoznyhOXPI */
    public static /* synthetic */ SingleSource m244$r8$lambda$qsGLLHsBSMJ9lykXYoznyhOXPI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ Pair $r8$lambda$mj5KpqwAOPqpadB5oytYF2mEIvE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Pair pairWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = WakelockPlusApiCodec + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return pairWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Boolean $r8$lambda$kUkgNFmGHyEAmL_TnSr746SQ4kg(Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(bool);
        int i4 = WakelockPlusApiCodec + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource $r8$lambda$gcDsFpbCcMYbNrgMHUfdTn6HUjE(AcquisitionFlowInteractor acquisitionFlowInteractor, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(acquisitionFlowInteractor, bool);
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return singleSourceColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$fmPlMoe2uX-OVgLwACoCuXjUzf8 */
    public static /* synthetic */ Pair m243$r8$lambda$fmPlMoe2uXOVgLwACoCuXjUzf8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Pair pair = (Pair) ColorUtils(new Object[]{function1, obj}, 9781929, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -9781919);
        int i4 = WakelockPlusApiCodec + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return pair;
    }

    public static /* synthetic */ Pair $r8$lambda$dybpllPHC6Hjv0sZ04da0Z3hldI(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(response);
        int i4 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return pairIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource $r8$lambda$dqtN0zUi8e2Supd1_XBw_wS8MLs(AcquisitionFlowInteractor acquisitionFlowInteractor, TreasuryOrderRequest treasuryOrderRequest, int i, Boolean bool) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            return IsEnabledMessage(acquisitionFlowInteractor, treasuryOrderRequest, i, bool);
        }
        IsEnabledMessage(acquisitionFlowInteractor, treasuryOrderRequest, i, bool);
        throw null;
    }

    public static /* synthetic */ SingleSource $r8$lambda$cbe_tzu3WK8hfKY1rxKCB_ugolU(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleSource) ColorUtils(new Object[]{function1, obj}, 1189024124, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1189024121);
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$biz6xODEeOTp-DvMzqqfAuKomdw */
    public static /* synthetic */ Publisher m242$r8$lambda$biz6xODEeOTpDvMzqqfAuKomdw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsCallback(function1, obj);
            throw null;
        }
        Publisher publisherICustomTabsCallback = ICustomTabsCallback(function1, obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return publisherICustomTabsCallback;
    }

    /* JADX INFO: renamed from: $r8$lambda$bF90K-xg13-akOd_SSfE3FAR2t8 */
    public static /* synthetic */ Boolean m241$r8$lambda$bF90Kxg13akOd_SSfE3FAR2t8(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean boolColorUtils = ColorUtils(th);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 27;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return boolColorUtils;
    }

    public static /* synthetic */ Pair $r8$lambda$USuDRsbnIPwcHVcoqELnU_M0A0o(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Pair pair = (Pair) ColorUtils(new Object[]{function1, obj}, 1157241594, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1157241585);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return pair;
    }

    public static /* synthetic */ Integer $r8$lambda$Tg5jxbkjkiC_C31xzw1dBiVU0WA(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Integer num = (Integer) ColorUtils(new Object[]{function1, obj}, 263258870, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -263258868);
        int i4 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public static /* synthetic */ Double $r8$lambda$OaRjDc0DF75K99KraPPpALso_ws(Double d, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Double dColorUtilsCompanion = ColorUtilsCompanion(d, th);
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return dColorUtilsCompanion;
    }

    public static /* synthetic */ Pair $r8$lambda$MTyTTRmtYiqZnZlYpVLZyaJ9BxU(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Pair pairColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 44 / 0;
        }
        return pairColorUtilsCompanion;
    }

    public static /* synthetic */ Double $r8$lambda$GhkUawf61DAO3ctaGpnrzFARYUg(Double d, UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Double dFlutterError = FlutterError(d, userPortfolio);
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return dFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$GKawis-7w4dOCUdpzQFoTKKrgd4 */
    public static /* synthetic */ Pair m240$r8$lambda$GKawis7w4dOCUdpzQFoTKKrgd4(Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtils = ColorUtils(pair);
        int i4 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return pairColorUtils;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$EQEFKCa-xG_ZKPe4YPie7M-fly4 */
    public static /* synthetic */ SuitabilityAcceptRequest m239$r8$lambda$EQEFKCaxG_ZKPe4YPie7Mfly4(SuitabilityAcceptRequest suitabilityAcceptRequest, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityAcceptRequest suitabilityAcceptRequestFlutterError = FlutterError(suitabilityAcceptRequest, str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return suitabilityAcceptRequestFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher $r8$lambda$DX6jMcpHKZ2TuPtekOhps0hObTo(AcquisitionFlowInteractor acquisitionFlowInteractor, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(acquisitionFlowInteractor, response);
        }
        FlutterError(acquisitionFlowInteractor, response);
        throw null;
    }

    public static /* synthetic */ SuitabilityAcceptRequest $r8$lambda$CY1DFHgZ2w2AKQpCmVa1LKcBRWw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityAcceptRequest suitabilityAcceptRequest_BOUNDARY = _BOUNDARY(function1, obj);
        if (i3 == 0) {
            int i4 = 48 / 0;
        }
        return suitabilityAcceptRequest_BOUNDARY;
    }

    public static /* synthetic */ SingleSource $r8$lambda$Bee_4YMb3ByCtYX14_zjwVoyP5k(AcquisitionFlowInteractor acquisitionFlowInteractor, FixedIncomeOrderRequest fixedIncomeOrderRequest, int i, Boolean bool) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        SingleSource singleSource = (SingleSource) ColorUtils(new Object[]{acquisitionFlowInteractor, fixedIncomeOrderRequest, Integer.valueOf(i), bool}, 1183307161, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1183307154);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$AveRpKFEDK7e75Mw_JKjACFLW4M(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(response);
        }
        IsEnabledMessage(response);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$AofQT6PG5OEXN9aFyoQiztH0vis(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Pair pairArtificialStackFrames = ArtificialStackFrames(function1, obj);
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return pairArtificialStackFrames;
        }
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$AnEpArQ2jkxyircmNfka_8KMfrw(AcquisitionFlowInteractor acquisitionFlowInteractor, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtils = ColorUtils(acquisitionFlowInteractor, response);
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        return pairColorUtils;
    }

    public static /* synthetic */ SingleSource $r8$lambda$9Jsww_SqcMHs6nhn9_9W9KmAinQ(AcquisitionFlowInteractor acquisitionFlowInteractor, FundsOrderRequest fundsOrderRequest, int i, Boolean bool) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionFlowInteractor, fundsOrderRequest, i, bool);
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ SingleSource $r8$lambda$6kFqhAvtrnJmd7hBxs2jrkpGT0I(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) ColorUtils(new Object[]{function1, obj}, -1595847146, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1595847157);
        int i4 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return singleSource;
    }

    /* JADX INFO: renamed from: $r8$lambda$68oh-c7D7ptoDsj3rn170rZg_Vc */
    public static /* synthetic */ Pair m238$r8$lambda$68ohc7D7ptoDsj3rn170rZg_Vc(AcquisitionFlowInteractor acquisitionFlowInteractor, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return (Pair) ColorUtils(new Object[]{acquisitionFlowInteractor, response}, 350360802, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -350360797);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Boolean $r8$lambda$66N_Ya8Pq1Qlj2ev3DfpN6z1dIo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return boolWakelockPlusApiCompanioncodec2;
    }

    /* JADX INFO: renamed from: $r8$lambda$2jsyeVyo3e7FUbuWz-OdAhgUiOQ */
    public static /* synthetic */ Pair m237$r8$lambda$2jsyeVyo3e7FUbuWzOdAhgUiOQ(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(response);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return pairFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$1Jdm34MteJkKyIDUSkYKr-713Ak */
    public static /* synthetic */ SingleSource m236$r8$lambda$1Jdm34MteJkKyIDUSkYKr713Ak(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleSource) ColorUtils(new Object[]{function1, obj}, -1920680999, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1920681007);
        }
        Object[] objArr = {function1, obj};
        int i3 = 76 / 0;
        return (SingleSource) ColorUtils(objArr, -1920680999, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1920681007);
    }
}
