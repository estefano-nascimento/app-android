package br.com.xp.productoperations.acquisition.presentation.rf;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.exception.FixedIncomeCreateOrderException;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CustomerBoundCompany;
import br.com.xp.productoperations.acquisition.domain.model.FGCInfo;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidationKt;
import br.com.xp.productoperations.acquisition.domain.model.OrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.PrivateCreditTerm;
import br.com.xp.productoperations.acquisition.domain.model.PrivateCreditValidation;
import br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.success.domain.model.EventStatus;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.rxkotlin.DisposableKt;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 k2\u00020\u0001:\u0001kB_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u001fJ'\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\"J'\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010#J\u001f\u0010\u001b\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010%J\u001f\u0010\u001b\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010&J\u0017\u0010'\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010*J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010+J\r\u0010,\u001a\u00020\u000e¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060/0.¢\u0006\u0004\b0\u00101J\u001f\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u00102J\u000f\u00103\u001a\u00020\u001aH\u0002¢\u0006\u0004\b3\u0010+J\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u00104J\u000f\u00105\u001a\u00020\u001aH\u0002¢\u0006\u0004\b5\u0010+J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u00106J\r\u00107\u001a\u00020\u0018¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001aH\u0016¢\u0006\u0004\b9\u0010+J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u00104J\u0017\u0010:\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u00106J\u0019\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060/0.¢\u0006\u0004\b;\u00101J\u000f\u0010<\u001a\u00020\u001aH\u0016¢\u0006\u0004\b<\u0010+J\u000f\u0010:\u001a\u00020\u001aH\u0016¢\u0006\u0004\b:\u0010+J'\u0010 \u001a\u00020\u001a2\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020>0=j\b\u0012\u0004\u0012\u00020>`?H\u0016¢\u0006\u0004\b \u0010@J'\u0010:\u001a\u00020\u001a2\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020>0=j\b\u0012\u0004\u0012\u00020>`?H\u0016¢\u0006\u0004\b:\u0010@J)\u0010'\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020A2\b\u0010\u0005\u001a\u0004\u0018\u00010B2\u0006\u0010\u0007\u001a\u00020\u0018H\u0016¢\u0006\u0004\b'\u0010CJ'\u0010:\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020B2\u0006\u0010\u0005\u001a\u00020A2\u0006\u0010\u0007\u001a\u00020\u0018H\u0002¢\u0006\u0004\b:\u0010DJ\u001f\u0010'\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020A2\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010EJ'\u0010:\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020F2\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010GJ#\u0010:\u001a\u00020\u001a2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020I0HH\u0002¢\u0006\u0004\b:\u0010JJ#\u0010\u001d\u001a\u00020\u001a2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020I0HH\u0002¢\u0006\u0004\b\u001d\u0010JJ#\u0010 \u001a\u00020\u001a2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020I0HH\u0002¢\u0006\u0004\b \u0010JJ+\u0010:\u001a\u00020\u001a2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020I0H2\u0006\u0010\u0005\u001a\u00020AH\u0002¢\u0006\u0004\b:\u0010KR\u001a\u0010 \u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001c\u0010:\u001a\u00020\u00048\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001a\u0010\u001b\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010'\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b:\u0010U\u001a\u0004\bX\u0010WR\u001a\u0010\u001d\u001a\u00020\t8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b9\u0010Y\u001a\u0004\bZ\u0010[R\u0014\u0010<\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010\\R\u0014\u00109\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\\R\u001a\u0010T\u001a\u00020\u000e8\u0017X\u0097\u0004¢\u0006\f\n\u0004\bX\u0010]\u001a\u0004\b^\u0010-R\u0016\u0010`\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u0010_R\u0014\u0010b\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u0010aR\u0014\u0010X\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010P\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bV\u0010fR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bZ\u0010gR\u0014\u0010V\u001a\u00020\u000e8\u0002X\u0083D¢\u0006\u0006\n\u0004\b \u0010]R\u0014\u0010R\u001a\u00020\u000e8\u0002X\u0083D¢\u0006\u0006\n\u0004\bb\u0010]R\u0014\u0010c\u001a\u00020\u000e8\u0002X\u0083D¢\u0006\u0006\n\u0004\b\u001d\u0010]R\u0016\u0010N\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u0010_R\u0016\u0010^\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010UR\u0016\u00105\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u0010_R\u0016\u00103\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b^\u0010hR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b;\u0010UR\u0016\u00107\u001a\u00020\u000e8\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u001b\u0010]R\u0016\u0010,\u001a\u00020\u000e8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b'\u0010]R\u0014\u0010;\u001a\u00020i8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b`\u0010j"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/rf/FixedIncomeAcquisitionFlowPresenter;", "Lbr/com/xp/productoperations/acquisition/presentation/BaseProductPresenter;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "p0", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "p1", "", "p2", "p3", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "p4", "Lio/reactivex/Scheduler;", "p5", "p6", "", "p7", "", "p8", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p9", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p10", "<init>", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;IDLbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "", "ColorUtils", "(ZDLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "ColorUtilsCompanion", "(DLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "(D)Z", "IsEnabledMessageCompanion", "", "(DFD)Z", "(DDD)Z", "Ljava/math/BigDecimal;", "(FD)Ljava/math/BigDecimal;", "(DD)Ljava/math/BigDecimal;", "FlutterError", "(D)V", "", "(Ljava/lang/Number;D)V", "()V", "ICustomTabsCallback_Parcel", "()I", "", "", "ICustomTabsCallbackStub", "()Ljava/util/List;", "(Ljava/lang/String;Z)V", "ICustomTabsCallback", "(Z)V", "_BOUNDARY", "(Ljava/lang/String;)V", "ICustomTabsService", "()Z", "ToggleMessageCompanion", "IsEnabledMessage", "ICustomTabsServiceDefault", "WakelockPlusApi", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Z)V", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;ZLjava/lang/String;)V", "Lkotlin/Pair;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "(Lkotlin/Pair;)V", "(Lkotlin/Pair;Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;)V", "ICustomTabsCallbackStubProxy", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "_CREATION", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "ArtificialStackFrames", "()Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "ToggleMessage", "Ljava/lang/String;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Ljava/lang/String;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "WakelockPlusApiCodec", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "Lio/reactivex/Scheduler;", "I", "CoroutineDebuggingKt", "D", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "WakelockPlusApiCompanion", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditValidation;", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditValidation;", "Ljava/lang/Boolean;", "Z", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeAcquisitionFlowPresenter extends BaseProductPresenter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsServiceStubProxy = 1;
    private static int ICustomTabsService_Parcel = 1;
    private static int IEngagementSignalsCallback;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Scheduler WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int ICustomTabsService;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private boolean ICustomTabsCallback;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private double _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final RemoteConfig WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IView IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private double _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private double Messages_gKt;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private String ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CompositeDisposable ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Scheduler ToggleMessageCompanion;
    private Boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private OrderProductValidation IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private PrivateCreditValidation WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final int ToggleMessage;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final IReporter WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private String CoroutineDebuggingKt;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = (~((~i5) | i8)) | i9;
        int i11 = i | i4;
        int i12 = (~(i5 | i8)) | i9;
        int i13 = i + i4 + i3 + (1258674323 * i2) + ((-126594725) * i6);
        int i14 = i13 * i13;
        int i15 = ((-1449289074) * i) + 1954676736 + ((-212912869) * i4) + (i10 * (-1236376205)) + (i11 * (-1236376205)) + ((-1236376205) * i12) + (1609302016 * i3) + (881065984 * i2) + ((-991690752) * i6) + ((-541982720) * i14);
        int i16 = ((i * (-1656160718)) - 817430035) + (i4 * (-1656161339)) + (i10 * 621) + (i11 * 621) + (i12 * 621) + (i3 * (-1656160097)) + (i2 * (-2121497779)) + (i6 * 1378977669) + (i14 * (-275906560));
        switch (i15 + (i16 * i16 * (-372375552))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                final FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter = (FixedIncomeAcquisitionFlowPresenter) objArr[0];
                SuitabilityAcceptRequest suitabilityAcceptRequest = (SuitabilityAcceptRequest) objArr[1];
                final FixedIncomeOrderRequest fixedIncomeOrderRequest = (FixedIncomeOrderRequest) objArr[2];
                final boolean zBooleanValue = ((Boolean) objArr[3]).booleanValue();
                int i17 = 2 % 2;
                CompositeDisposable compositeDisposable = fixedIncomeAcquisitionFlowPresenter.ICustomTabsServiceDefault;
                Flowable<Integer> flowableSubscribeOn = fixedIncomeAcquisitionFlowPresenter.WakelockPlusApiCodec().ColorUtils(suitabilityAcceptRequest).observeOn(fixedIncomeAcquisitionFlowPresenter.WakelockPlusApi).subscribeOn(fixedIncomeAcquisitionFlowPresenter.ToggleMessageCompanion);
                final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda0
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i18 = 2 % 2;
                        int i19 = IsEnabledMessageCompanion + 103;
                        IsEnabledMessage = i19 % 128;
                        int i20 = i19 % 2;
                        Unit unit$r8$lambda$twdAMLru9pXvAzSJST3BapTBlUs = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$twdAMLru9pXvAzSJST3BapTBlUs(this.ColorUtilsCompanion, (Subscription) obj);
                        int i21 = IsEnabledMessage + 59;
                        IsEnabledMessageCompanion = i21 % 128;
                        if (i21 % 2 == 0) {
                            int i22 = 30 / 0;
                        }
                        return unit$r8$lambda$twdAMLru9pXvAzSJST3BapTBlUs;
                    }
                };
                Flowable<Integer> flowableDoOnSubscribe = flowableSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda11
                    private static int FlutterError = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        int i18 = 2 % 2;
                        int i19 = FlutterError + 119;
                        IsEnabledMessageCompanion = i19 % 128;
                        if (i19 % 2 != 0) {
                            FixedIncomeAcquisitionFlowPresenter.$r8$lambda$tBWt7uQ9Ucg0nMKu1NRkFsHWcSk(function1, obj);
                            int i20 = 80 / 0;
                        } else {
                            FixedIncomeAcquisitionFlowPresenter.$r8$lambda$tBWt7uQ9Ucg0nMKu1NRkFsHWcSk(function1, obj);
                        }
                        int i21 = FlutterError + 121;
                        IsEnabledMessageCompanion = i21 % 128;
                        int i22 = i21 % 2;
                    }
                });
                final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda22
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i18 = 2 % 2;
                        int i19 = FlutterError + 39;
                        ColorUtilsCompanion = i19 % 128;
                        int i20 = i19 % 2;
                        Unit unit$r8$lambda$76kvdrV6WQscedp7l22bw9WosUs = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$76kvdrV6WQscedp7l22bw9WosUs(this.IsEnabledMessage, (Integer) obj);
                        int i21 = ColorUtilsCompanion + 93;
                        FlutterError = i21 % 128;
                        int i22 = i21 % 2;
                        return unit$r8$lambda$76kvdrV6WQscedp7l22bw9WosUs;
                    }
                };
                Flowable<Integer> flowableDoOnError = flowableDoOnSubscribe.doOnNext(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda23
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        int i18 = 2 % 2;
                        int i19 = ColorUtils + 53;
                        IsEnabledMessageCompanion = i19 % 128;
                        if (i19 % 2 == 0) {
                            FixedIncomeAcquisitionFlowPresenter.$r8$lambda$wujFCb6LewlH0QHGr4G2NBngDpY(function12, obj);
                            Object obj2 = null;
                            obj2.hashCode();
                            throw null;
                        }
                        FixedIncomeAcquisitionFlowPresenter.$r8$lambda$wujFCb6LewlH0QHGr4G2NBngDpY(function12, obj);
                        int i20 = ColorUtils + 45;
                        IsEnabledMessageCompanion = i20 % 128;
                        int i21 = i20 % 2;
                    }
                }).doOnError(fixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackDefault());
                final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda24
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i18 = 2 % 2;
                        int i19 = IsEnabledMessage + 9;
                        FlutterError = i19 % 128;
                        int i20 = i19 % 2;
                        FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter2 = this.ColorUtilsCompanion;
                        if (i20 == 0) {
                            return FixedIncomeAcquisitionFlowPresenter.$r8$lambda$dlAks88_G8hIhJKZPgayLNusTp0(fixedIncomeAcquisitionFlowPresenter2, fixedIncomeOrderRequest, zBooleanValue, (Integer) obj);
                        }
                        Unit unit$r8$lambda$dlAks88_G8hIhJKZPgayLNusTp0 = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$dlAks88_G8hIhJKZPgayLNusTp0(fixedIncomeAcquisitionFlowPresenter2, fixedIncomeOrderRequest, zBooleanValue, (Integer) obj);
                        int i21 = 98 / 0;
                        return unit$r8$lambda$dlAks88_G8hIhJKZPgayLNusTp0;
                    }
                };
                Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda25
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        int i18 = 2 % 2;
                        int i19 = IsEnabledMessage + 89;
                        ColorUtils = i19 % 128;
                        int i20 = i19 % 2;
                        FixedIncomeAcquisitionFlowPresenter.m277$r8$lambda$wuhBuE52x5s3ePMYqgnY1YxyY(function13, obj);
                        if (i20 != 0) {
                            throw null;
                        }
                    }
                };
                final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda26
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i18 = 2 % 2;
                        int i19 = IsEnabledMessageCompanion + 79;
                        IsEnabledMessage = i19 % 128;
                        int i20 = i19 % 2;
                        Unit unit$r8$lambda$8CdY4I8bXx37xf7wEJjHPR6CytA = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$8CdY4I8bXx37xf7wEJjHPR6CytA(this.FlutterError, (Throwable) obj);
                        int i21 = IsEnabledMessageCompanion + 31;
                        IsEnabledMessage = i21 % 128;
                        if (i21 % 2 == 0) {
                            return unit$r8$lambda$8CdY4I8bXx37xf7wEJjHPR6CytA;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                };
                compositeDisposable.ColorUtilsCompanion(flowableDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda27
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        int i18 = 2 % 2;
                        int i19 = IsEnabledMessage + 19;
                        ColorUtils = i19 % 128;
                        int i20 = i19 % 2;
                        FixedIncomeAcquisitionFlowPresenter.$r8$lambda$rUYump9Q9kAeI769d8DPBbxEWeE(function14, obj);
                        int i21 = IsEnabledMessage + 101;
                        ColorUtils = i21 % 128;
                        int i22 = i21 % 2;
                    }
                }));
                int i18 = ICustomTabsService_Parcel + 81;
                ICustomTabsCallbackStub = i18 % 128;
                int i19 = i18 % 2;
                return null;
            case 5:
                return ColorUtils(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            case 10:
                Function1 function15 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i20 = 2 % 2;
                int i21 = ICustomTabsCallbackStub + 77;
                ICustomTabsService_Parcel = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(function15, "");
                function15.invoke(obj);
                int i23 = ICustomTabsService_Parcel + 123;
                ICustomTabsCallbackStub = i23 % 128;
                int i24 = i23 % 2;
                return null;
            case 11:
                FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter2 = (FixedIncomeAcquisitionFlowPresenter) objArr[0];
                int i25 = 2 % 2;
                int i26 = ICustomTabsService_Parcel + 7;
                ICustomTabsCallbackStub = i26 % 128;
                int i27 = i26 % 2;
                fixedIncomeAcquisitionFlowPresenter2.ColorUtils(false);
                fixedIncomeAcquisitionFlowPresenter2._CREATION().ColorUtilsCompanion("SuitabilityFragment");
                int i28 = ICustomTabsCallbackStub + 55;
                ICustomTabsService_Parcel = i28 % 128;
                int i29 = i28 % 2;
                return null;
            case 12:
                return Messages_gKt(objArr);
            case 13:
                return WakelockPlusApiCompanioncodec2(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedIncomeAcquisitionFlowPresenter(AcquisitionFlowContract.IView iView, OrderProductValidation orderProductValidation, String str, String str2, AcquisitionFlowContract.IInteractor iInteractor, Scheduler scheduler, Scheduler scheduler2, int i, double d, IReporter iReporter, RemoteConfig remoteConfig) {
        super(iView, str, i, str2, orderProductValidation, d, iInteractor);
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessageCompanion = iView;
        this.IsEnabledMessage = orderProductValidation;
        this.ColorUtils = str;
        this.FlutterError = str2;
        this.ColorUtilsCompanion = iInteractor;
        this.WakelockPlusApi = scheduler;
        this.ToggleMessageCompanion = scheduler2;
        this.ToggleMessage = i;
        this.Messages_gKt = d;
        this.WakelockPlusApiCompanion = iReporter;
        this.WakelockPlusApiCompanioncodec2 = remoteConfig;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
        this.ArtificialStackFrames = 2;
        this.ICustomTabsCallbackDefault = 3;
        this.CoroutineDebuggingKt = "";
        this.ICustomTabsCallbackStubProxy = "";
        this.ICustomTabsServiceDefault = new CompositeDisposable();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004a  */
    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(boolean r15, double r16, br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener r18) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ColorUtils(boolean, double, br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r15) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final boolean ColorUtils(double p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 29;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Double maximumQuantity = ArtificialStackFrames().getValidations().getMaximumQuantity();
        Intrinsics.checkNotNull(maximumQuantity);
        double dDoubleValue = maximumQuantity.doubleValue();
        Intrinsics.checkNotNull(ArtificialStackFrames().getValidations().getQuantityAvailable());
        if (dDoubleValue > r3.floatValue()) {
            Float quantityAvailable = ArtificialStackFrames().getValidations().getQuantityAvailable();
            Intrinsics.checkNotNull(quantityAvailable);
            float fFloatValue = quantityAvailable.floatValue();
            Double unityPrice = ArtificialStackFrames().getValidations().getUnityPrice();
            Intrinsics.checkNotNull(unityPrice);
            if (!ColorUtilsCompanion(p0, fFloatValue, unityPrice.doubleValue())) {
                return true;
            }
        } else {
            Double maximumQuantity2 = ArtificialStackFrames().getValidations().getMaximumQuantity();
            Intrinsics.checkNotNull(maximumQuantity2);
            double dDoubleValue2 = maximumQuantity2.doubleValue();
            Double unityPrice2 = ArtificialStackFrames().getValidations().getUnityPrice();
            Intrinsics.checkNotNull(unityPrice2);
            if (!ColorUtilsCompanion(p0, dDoubleValue2, unityPrice2.doubleValue())) {
                return true;
            }
        }
        int i4 = ICustomTabsCallbackStub + 87;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessage(java.lang.Object[] r9) {
        /*
            r0 = 0
            r1 = r9[r0]
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter r1 = (br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter) r1
            r2 = 1
            r9 = r9[r2]
            java.lang.Number r9 = (java.lang.Number) r9
            double r3 = r9.doubleValue()
            r9 = 2
            int r5 = r9 % r9
            int r5 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel
            int r5 = r5 + 93
            int r6 = r5 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub = r6
            int r5 = r5 % r9
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r5 = r1.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.model.Validations r5 = r5.getValidations()
            java.lang.Double r5 = r5.getMaximumQuantity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            double r5 = r5.doubleValue()
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r7 = r1.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.model.Validations r7 = r7.getValidations()
            java.lang.Float r7 = r7.getQuantityAvailable()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            float r7 = r7.floatValue()
            double r7 = (double) r7
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L89
            int r5 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub
            int r5 = r5 + 89
            int r6 = r5 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel = r6
            int r5 = r5 % r9
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r5 = r1.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.model.Validations r5 = r5.getValidations()
            java.lang.Float r5 = r5.getQuantityAvailable()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            float r5 = r5.floatValue()
            double r5 = (double) r5
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r1 = r1.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.model.Validations r1 = r1.getValidations()
            java.lang.Double r1 = r1.getUnityPrice()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            double r7 = r1.doubleValue()
            double r5 = r5 * r7
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto Lb4
            int r1 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub = r2
            int r1 = r1 % r9
            if (r1 == 0) goto Lb5
            r9 = 4
            int r9 = r9 % 5
            goto Lb5
        L89:
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r9 = r1.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.model.Validations r9 = r9.getValidations()
            java.lang.Double r9 = r9.getMaximumQuantity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            double r5 = r9.doubleValue()
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r9 = r1.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.model.Validations r9 = r9.getValidations()
            java.lang.Double r9 = r9.getUnityPrice()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            double r7 = r9.doubleValue()
            double r5 = r5 * r7
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 > 0) goto Lb5
        Lb4:
            r0 = r2
        Lb5:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ToggleMessage(java.lang.Object[]):java.lang.Object");
    }

    private static boolean ColorUtilsCompanion(double p0, float p1, double p2) {
        boolean z;
        int i = 2 % 2;
        if (new BigDecimal(String.valueOf(p0)).compareTo(ColorUtils(p1, p2)) > 0) {
            z = true;
        } else {
            int i2 = ICustomTabsService_Parcel + 111;
            ICustomTabsCallbackStub = i2 % 128;
            int i3 = i2 % 2;
            z = false;
        }
        int i4 = ICustomTabsCallbackStub + 51;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static boolean ColorUtilsCompanion(double p0, double p1, double p2) {
        boolean z;
        int i = 2 % 2;
        if (new BigDecimal(String.valueOf(p0)).compareTo(ColorUtils(p1, p2)) > 0) {
            int i2 = ICustomTabsService_Parcel + 39;
            ICustomTabsCallbackStub = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        int i4 = ICustomTabsCallbackStub + 103;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static BigDecimal ColorUtils(float p0, double p1) {
        int i = 2 % 2;
        BigDecimal bigDecimalMultiply = new BigDecimal(String.valueOf(p0)).multiply(new BigDecimal(String.valueOf(p1)));
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        int i2 = ICustomTabsCallbackStub + 19;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return bigDecimalMultiply;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static BigDecimal ColorUtils(double p0, double p1) {
        int i = 2 % 2;
        BigDecimal bigDecimalMultiply = new BigDecimal(String.valueOf(p0)).multiply(new BigDecimal(String.valueOf(p1)));
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        int i2 = ICustomTabsService_Parcel + 45;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        return bigDecimalMultiply;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void FlutterError(double p0) {
        double dDoubleValue;
        int i = 2 % 2;
        this._CREATION = p0;
        Double unityPrice = ArtificialStackFrames().getValidations().getUnityPrice();
        if (unityPrice != null) {
            int i2 = ICustomTabsCallbackStub + 1;
            ICustomTabsService_Parcel = i2 % 128;
            if (i2 % 2 == 0) {
                dDoubleValue = unityPrice.doubleValue();
                int i3 = 14 / 0;
            } else {
                dDoubleValue = unityPrice.doubleValue();
            }
        } else {
            dDoubleValue = 0.0d;
        }
        this._BOUNDARY = dDoubleValue;
        double d = p0 / dDoubleValue;
        this.ICustomTabsService = (int) KotlinExtensionsKt.ColorUtils(d, 2);
        ArtificialStackFrames().getValidations().setFactor(1);
        if (p0 % this._BOUNDARY != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            Double minimumQuantity = ArtificialStackFrames().getValidations().getMinimumQuantity();
            Intrinsics.checkNotNull(minimumQuantity);
            if (d != minimumQuantity.doubleValue()) {
                _CREATION().ColorUtilsCompanion(this.Messages_gKt, this.ICustomTabsService, ArtificialStackFrames());
                int i4 = ICustomTabsCallbackStub + 67;
                ICustomTabsService_Parcel = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
                return;
            }
        }
        if (ArtificialStackFrames().getValidations().getSchedulerDate() == null) {
            _CREATION().IsEnabledMessage(new FooterInfo((List) ColorUtilsCompanion(410873093, new Object[]{this}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -410873092, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion())), ICustomTabsCallback_Parcel(), ArtificialStackFrames().getValidations().getSchedulerDate(), "Resumo da aplicação");
        } else {
            int i5 = ICustomTabsService_Parcel + 93;
            ICustomTabsCallbackStub = i5 % 128;
            int i6 = i5 % 2;
            _CREATION().ColorUtils(R.layout._BOUNDARY);
        }
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(Number p0, double p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 121;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this._CREATION = p1;
            this.ICustomTabsService = p0.intValue();
            ArtificialStackFrames().getValidations().getSchedulerDate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this._CREATION = p1;
        this.ICustomTabsService = p0.intValue();
        if (ArtificialStackFrames().getValidations().getSchedulerDate() == null) {
            _CREATION().IsEnabledMessage(new FooterInfo((List) ColorUtilsCompanion(410873093, new Object[]{this}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -410873092, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion())), ICustomTabsCallback_Parcel(), ArtificialStackFrames().getValidations().getSchedulerDate(), "Resumo da aplicação");
        } else {
            _CREATION().ColorUtils(R.layout._BOUNDARY);
            int i3 = ICustomTabsService_Parcel + 89;
            ICustomTabsCallbackStub = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtils() {
        int i = 2 % 2;
        _CREATION().IsEnabledMessage(new FooterInfo((List) ColorUtilsCompanion(410873093, new Object[]{this}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -410873092, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion())), ICustomTabsCallback_Parcel(), ArtificialStackFrames().getValidations().getSchedulerDate(), "Resumo da aplicação");
        int i2 = ICustomTabsCallbackStub + 95;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private int ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 77;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 52 / 0;
            if (ArtificialStackFrames().getValidations().getSchedulerDate() == null) {
                return 2;
            }
        } else if (ArtificialStackFrames().getValidations().getSchedulerDate() == null) {
            return 2;
        }
        int i4 = ICustomTabsService_Parcel + 69;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return 1;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter = (FixedIncomeAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor da Aplicação", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(fixedIncomeAcquisitionFlowPresenter._CREATION))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Quantidade", String.valueOf(fixedIncomeAcquisitionFlowPresenter.ICustomTabsService)}));
        int i2 = ICustomTabsCallbackStub + 107;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 9;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        fixedIncomeAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService_Parcel + 111;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 111;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 67;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessage(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 47;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
            fixedIncomeAcquisitionFlowPresenter._CREATION().hideLoadingNow();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        fixedIncomeAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        int i3 = ICustomTabsCallbackStub + 83;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 55;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsService_Parcel + 71;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtils(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, PrivateCreditValidation privateCreditValidation) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 91;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        fixedIncomeAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0 = privateCreditValidation;
        fixedIncomeAcquisitionFlowPresenter.ICustomTabsCallback();
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackStub + 85;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 67;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackStub + 13;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 19;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
            fixedIncomeAcquisitionFlowPresenter.ICustomTabsCallback();
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        fixedIncomeAcquisitionFlowPresenter.ICustomTabsCallback();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsCallbackStub + 97;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 15 / 0;
        }
        return unit2;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 97;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.CoroutineDebuggingKt = p0;
        this.ICustomTabsCallback = p1;
        if (!ArtificialStackFrames().getValidations().getValidatePrivateCredit()) {
            ICustomTabsCallback();
            return;
        }
        FixedIncomeOrderRequest fixedIncomeOrder = ArtificialStackFrames().getFixedIncomeOrder();
        Intrinsics.checkNotNull(fixedIncomeOrder);
        fixedIncomeOrder.setAssetQuantity(Integer.valueOf(this.ICustomTabsService));
        CompositeDisposable compositeDisposable = this.ICustomTabsServiceDefault;
        AcquisitionFlowContract.IInteractor iInteractorWakelockPlusApiCodec = WakelockPlusApiCodec();
        FixedIncomeOrderRequest fixedIncomeOrder2 = ArtificialStackFrames().getFixedIncomeOrder();
        Intrinsics.checkNotNull(fixedIncomeOrder2);
        Single<PrivateCreditValidation> singleColorUtilsCompanion = iInteractorWakelockPlusApiCodec.ColorUtilsCompanion(fixedIncomeOrder2);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 79;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Unit unit$r8$lambda$zTXzO5fov1rysPgUbILQoAdWjKE = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$zTXzO5fov1rysPgUbILQoAdWjKE(this.ColorUtils, (Disposable) obj);
                int i7 = IsEnabledMessageCompanion + 99;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return unit$r8$lambda$zTXzO5fov1rysPgUbILQoAdWjKE;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<PrivateCreditValidation> singleSubscribeOn = singleColorUtilsCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 87;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                FixedIncomeAcquisitionFlowPresenter.m270$r8$lambda$2rVTORGcY3VYH5mGZvvbTHmfs(function1, obj);
                if (i6 != 0) {
                    int i7 = 26 / 0;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i4 = 2 % 2;
                int i5 = FlutterError + 61;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                FixedIncomeAcquisitionFlowPresenter.$r8$lambda$WGjrZM6hHVkehquWXVE9uB4fWps(this.ColorUtils);
                int i7 = FlutterError + 37;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).observeOn(this.WakelockPlusApi).subscribeOn(this.ToggleMessageCompanion);
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 71;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    FixedIncomeAcquisitionFlowPresenter.m271$r8$lambda$FjWcfBZGrIuWQdcC8Mk8vemU(this.ColorUtilsCompanion, (PrivateCreditValidation) obj);
                    throw null;
                }
                Unit unitM271$r8$lambda$FjWcfBZGrIuWQdcC8Mk8vemU = FixedIncomeAcquisitionFlowPresenter.m271$r8$lambda$FjWcfBZGrIuWQdcC8Mk8vemU(this.ColorUtilsCompanion, (PrivateCreditValidation) obj);
                int i6 = ColorUtils + 45;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return unitM271$r8$lambda$FjWcfBZGrIuWQdcC8Mk8vemU;
            }
        };
        Consumer<? super PrivateCreditValidation> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 9;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                FixedIncomeAcquisitionFlowPresenter.$r8$lambda$53luZgV679fRf6lKJlOYQsj5U9E(function12, obj);
                int i7 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit$r8$lambda$C29N5wYZeKwMXJ8c7JES33C0iUw;
                int i4 = 2 % 2;
                int i5 = ColorUtils + 69;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    unit$r8$lambda$C29N5wYZeKwMXJ8c7JES33C0iUw = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$C29N5wYZeKwMXJ8c7JES33C0iUw(this.IsEnabledMessage, (Throwable) obj);
                    int i6 = 46 / 0;
                } else {
                    unit$r8$lambda$C29N5wYZeKwMXJ8c7JES33C0iUw = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$C29N5wYZeKwMXJ8c7JES33C0iUw(this.IsEnabledMessage, (Throwable) obj);
                }
                int i7 = IsEnabledMessageCompanion + 89;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return unit$r8$lambda$C29N5wYZeKwMXJ8c7JES33C0iUw;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 59;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                FixedIncomeAcquisitionFlowPresenter.$r8$lambda$2n75yhcLl5sPsbuL2zysMaDzvCg(function13, obj);
                int i7 = IsEnabledMessageCompanion + 107;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            }
        }));
        int i4 = ICustomTabsService_Parcel + 89;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 17;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            if (ArtificialStackFrames().getValidations().getCustomerBoundCompany() == null) {
                _BOUNDARY();
                return;
            }
            int i3 = ICustomTabsService_Parcel + 11;
            ICustomTabsCallbackStub = i3 % 128;
            int i4 = i3 % 2;
            AcquisitionFlowContract.IView iView_CREATION = _CREATION();
            CustomerBoundCompany customerBoundCompany = ArtificialStackFrames().getValidations().getCustomerBoundCompany();
            Intrinsics.checkNotNull(customerBoundCompany);
            iView_CREATION.IsEnabledMessageCompanion(customerBoundCompany);
            int i5 = ICustomTabsCallbackStub + 19;
            ICustomTabsService_Parcel = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        ArtificialStackFrames().getValidations().getCustomerBoundCompany();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r1
      0x0027: PHI (r1v6 br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest) = 
      (r1v5 br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest)
      (r1v9 br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest)
     binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(boolean r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r1 = r3.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest r1 = r1.getFixedIncomeOrder()
            r2 = 67
            int r2 = r2 / 0
            if (r1 == 0) goto L37
            goto L27
        L1d:
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r1 = r3.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest r1 = r1.getFixedIncomeOrder()
            if (r1 == 0) goto L37
        L27:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r1.setCustomerBoundCompany(r4)
            int r4 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel
            int r4 = r4 + 97
            int r1 = r4 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub = r1
            int r4 = r4 % r0
        L37:
            r3._BOUNDARY()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ColorUtilsCompanion(boolean):void");
    }

    private final void _BOUNDARY() {
        String str;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 79;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowContract.IView iView_CREATION = _CREATION();
        int iCoroutineDebuggingKt = CoroutineDebuggingKt();
        String type = ArtificialStackFrames().getValidations().getType();
        if (type == null) {
            int i4 = ICustomTabsCallbackStub + 39;
            ICustomTabsService_Parcel = i4 % 128;
            if (i4 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            str = "";
        } else {
            str = type;
        }
        AcquisitionFlowContract.IView.DefaultImpls.inflateSuitabilityTermsFragment$default(iView_CREATION, String.valueOf(iCoroutineDebuggingKt), str, this._CREATION, WakelockPlusApiCompanioncodec2(), null, 16, null);
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtils(String p0) {
        boolean z;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 83;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ICustomTabsCallbackStubProxy = p0;
            z = false;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ICustomTabsCallbackStubProxy = p0;
            z = true;
        }
        ColorUtils(z);
    }

    private boolean ICustomTabsService() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 61;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        if (ArtificialStackFrames().getFixedIncomeOrder() != null) {
            int i4 = ICustomTabsService_Parcel + 59;
            ICustomTabsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
            if (ArtificialStackFrames().getValidations().getFgc() != null) {
                int i6 = ICustomTabsService_Parcel + 7;
                ICustomTabsCallbackStub = i6 % 128;
                int i7 = i6 % 2;
                double d = this._CREATION;
                FGCInfo fgc = ArtificialStackFrames().getValidations().getFgc();
                Intrinsics.checkNotNull(fgc);
                Double issuerAmount = fgc.getIssuerAmount();
                Intrinsics.checkNotNull(issuerAmount);
                double dDoubleValue = issuerAmount.doubleValue();
                FGCInfo fgc2 = ArtificialStackFrames().getValidations().getFgc();
                Intrinsics.checkNotNull(fgc2);
                Double fgcLimit = fgc2.getFgcLimit();
                Intrinsics.checkNotNull(fgcLimit);
                if (d + dDoubleValue > fgcLimit.doubleValue()) {
                    int i8 = ICustomTabsCallbackStub + 117;
                    ICustomTabsService_Parcel = i8 % 128;
                    int i9 = i8 % 2;
                    return true;
                }
            }
        }
        return false;
    }

    private final void ColorUtils(boolean p0) {
        int i = 2 % 2;
        if (ArtificialStackFrames().getValidations().getCategory() != null) {
            int i2 = ICustomTabsService_Parcel + 53;
            ICustomTabsCallbackStub = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionFlowContract.IView iView_CREATION = _CREATION();
            String category = ArtificialStackFrames().getValidations().getCategory();
            Intrinsics.checkNotNull(category);
            AcquisitionFlowContract.IView.DefaultImpls.inflatePDFTermsFragment$default(iView_CREATION, category, String.valueOf(this.ArtificialStackFrames), null, p0, 4, null);
            _CREATION().IsEnabledMessage();
            return;
        }
        if (!ICustomTabsService()) {
            AcquisitionFlowContract.IView iView_CREATION2 = _CREATION();
            InvestmentSummary investmentSummary = new InvestmentSummary(ICustomTabsServiceDefault());
            PrivateCreditValidation privateCreditValidation = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            AcquisitionFlowContract.IView.DefaultImpls.inflateApplicationSummaryFragment$default(iView_CREATION2, investmentSummary, p0, "Resumo da aplicação", privateCreditValidation != null ? privateCreditValidation.getDisclaimer() : null, false, 16, null);
            return;
        }
        int i4 = ICustomTabsCallbackStub + 33;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        AcquisitionFlowContract.IView iView_CREATION3 = _CREATION();
        FGCInfo fgc = ArtificialStackFrames().getValidations().getFgc();
        Intrinsics.checkNotNull(fgc);
        String link = fgc.getLink();
        Intrinsics.checkNotNull(link);
        AcquisitionFlowContract.IView.DefaultImpls.inflatePDFTermsFragment$default(iView_CREATION3, link, String.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1), null, p0, 4, null);
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter = (FixedIncomeAcquisitionFlowPresenter) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        if (fixedIncomeAcquisitionFlowPresenter.ICustomTabsCallback_Parcel == 2 && Integer.parseInt(str) == 1) {
            fixedIncomeAcquisitionFlowPresenter.ICustomTabsCallback_Parcel = fixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackDefault;
            int i2 = ICustomTabsService_Parcel + 37;
            ICustomTabsCallbackStub = i2 % 128;
            int i3 = i2 % 2;
        } else {
            fixedIncomeAcquisitionFlowPresenter.ICustomTabsCallback_Parcel = Integer.parseInt(str);
        }
        if (Integer.parseInt(str) == fixedIncomeAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1 || !fixedIncomeAcquisitionFlowPresenter.ICustomTabsService()) {
            AcquisitionFlowContract.IView iView_CREATION = fixedIncomeAcquisitionFlowPresenter._CREATION();
            InvestmentSummary investmentSummary = new InvestmentSummary(fixedIncomeAcquisitionFlowPresenter.ICustomTabsServiceDefault());
            PrivateCreditValidation privateCreditValidation = fixedIncomeAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0;
            AcquisitionFlowContract.IView.DefaultImpls.inflateApplicationSummaryFragment$default(iView_CREATION, investmentSummary, false, "Resumo da aplicação", privateCreditValidation != null ? privateCreditValidation.getDisclaimer() : null, false, 18, null);
            return null;
        }
        int i4 = ICustomTabsCallbackStub + 45;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        AcquisitionFlowContract.IView iView_CREATION2 = fixedIncomeAcquisitionFlowPresenter._CREATION();
        FGCInfo fgc = fixedIncomeAcquisitionFlowPresenter.ArtificialStackFrames().getValidations().getFgc();
        Intrinsics.checkNotNull(fgc);
        String link = fgc.getLink();
        Intrinsics.checkNotNull(link);
        AcquisitionFlowContract.IView.DefaultImpls.inflatePDFTermsFragment$default(iView_CREATION2, link, String.valueOf(fixedIncomeAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1), null, false, 12, null);
        return null;
    }

    private List<List<String>> ICustomTabsServiceDefault() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        String strWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("Ativo");
        arrayList2.add(strWakelockPlusApiCompanionExternalSyntheticLambda1);
        arrayList.add(arrayList2);
        arrayList.addAll(ArtificialStackFrames().getAdditionalData());
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor da aplicação", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this._CREATION))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Quantidade", String.valueOf(this.ICustomTabsService)}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data da aplicação", this.CoroutineDebuggingKt}));
        int i2 = ICustomTabsCallbackStub + 23;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 33;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        PrivateCreditValidation privateCreditValidation = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (privateCreditValidation != null) {
            int i5 = i2 + 43;
            ICustomTabsService_Parcel = i5 % 128;
            int i6 = i5 % 2;
            PrivateCreditTerm term = privateCreditValidation.getTerm();
            if (term != null) {
                _CREATION().FlutterError(term);
                return;
            }
        }
        _CREATION().WakelockPlusApi();
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 123;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApiCodec = Boolean.TRUE;
            _CREATION().WakelockPlusApi();
        } else {
            this.WakelockPlusApiCodec = Boolean.TRUE;
            _CREATION().WakelockPlusApi();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void IsEnabledMessageCompanion(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 117;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessage(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessage(p0);
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final void IsEnabledMessage(ArrayList<Key> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FixedIncomeOrderRequest fixedIncomeOrder = ArtificialStackFrames().getFixedIncomeOrder();
        if (fixedIncomeOrder != null) {
            fixedIncomeOrder.setAssetQuantity(Integer.valueOf(this.ICustomTabsService));
        }
        FixedIncomeOrderRequest fixedIncomeOrder2 = ArtificialStackFrames().getFixedIncomeOrder();
        if (fixedIncomeOrder2 != null) {
            fixedIncomeOrder2.setPrivateCredit(this.WakelockPlusApiCodec);
        }
        FixedIncomeOrderRequest fixedIncomeOrder3 = ArtificialStackFrames().getFixedIncomeOrder();
        if (fixedIncomeOrder3 != null) {
            int i2 = ICustomTabsCallbackStub + 87;
            ICustomTabsService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            fixedIncomeOrder3.setTypeTerm(Integer.valueOf(this.ICustomTabsCallback_Parcel));
        }
        FixedIncomeOrderRequest fixedIncomeOrder4 = ArtificialStackFrames().getFixedIncomeOrder();
        if (fixedIncomeOrder4 != null) {
            int i4 = ICustomTabsCallbackStub + 47;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            fixedIncomeOrder4.setId(Integer.parseInt(WakelockPlusApiCompanioncodec2()));
            int i6 = ICustomTabsCallbackStub + 53;
            ICustomTabsService_Parcel = i6 % 128;
            int i7 = i6 % 2;
        }
        FixedIncomeOrderRequest fixedIncomeOrder5 = ArtificialStackFrames().getFixedIncomeOrder();
        SuitabilityAcceptRequest suitabilityAcceptRequest = null;
        if (fixedIncomeOrder5 != null) {
            ArrayList<Key> arrayList = p0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<T> it = arrayList.iterator();
            while (!(!it.hasNext())) {
                int i8 = ICustomTabsService_Parcel + 15;
                ICustomTabsCallbackStub = i8 % 128;
                if (i8 % 2 != 0) {
                    arrayList2.add(((Key) it.next()).getId());
                    throw null;
                }
                arrayList2.add(((Key) it.next()).getId());
            }
            fixedIncomeOrder5.setSignatureKeys(arrayList2);
        }
        FixedIncomeOrderRequest fixedIncomeOrder6 = ArtificialStackFrames().getFixedIncomeOrder();
        if (fixedIncomeOrder6 != null) {
            fixedIncomeOrder6.setOrderTrackId(ArtificialStackFrames().getOrderTrackId());
        }
        if (this.ICustomTabsCallbackStubProxy.length() > 0) {
            int i9 = ICustomTabsCallbackStub + 79;
            ICustomTabsService_Parcel = i9 % 128;
            if (i9 % 2 == 0) {
                ArtificialStackFrames().getValidations().getType();
                suitabilityAcceptRequest.hashCode();
                throw null;
            }
            String type = ArtificialStackFrames().getValidations().getType();
            String str = type == null ? "" : type;
            String str2 = this.ICustomTabsCallbackStubProxy;
            ArrayList<Key> arrayList3 = p0;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator<T> it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((Key) it2.next()).getId());
            }
            suitabilityAcceptRequest = new SuitabilityAcceptRequest(str, str2, null, arrayList4, 4, null);
        }
        AcquisitionFlowContract.IView iView_CREATION = _CREATION();
        FixedIncomeOrderRequest fixedIncomeOrder7 = ArtificialStackFrames().getFixedIncomeOrder();
        Intrinsics.checkNotNull(fixedIncomeOrder7);
        iView_CREATION.ColorUtilsCompanion(fixedIncomeOrder7, suitabilityAcceptRequest, this.ICustomTabsCallback);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 1;
        ICustomTabsCallbackStub = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest r10, br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter r11, br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest r12, boolean r13, java.lang.Boolean r14) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            r1 = 76
            int r1 = r1 / r2
            if (r10 == 0) goto L69
            goto L25
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            if (r10 == 0) goto L69
        L25:
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L2c
            goto L69
        L2c:
            int r14 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub
            int r14 = r14 + 65
            int r1 = r14 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel = r1
            int r14 = r14 % r0
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            r14 = 4
            java.lang.Object[] r4 = new java.lang.Object[r14]
            r4[r2] = r11
            r11 = 1
            r4[r11] = r10
            r4[r0] = r12
            r10 = 3
            r4[r10] = r13
            int r8 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r6 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r5 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r9 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            r3 = 1138755573(0x43e007f5, float:448.06216)
            r7 = -1138755569(0xffffffffbc1ff80f, float:-0.009763732)
            ColorUtilsCompanion(r3, r4, r5, r6, r7, r8, r9)
            int r10 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel
            int r10 = r10 + 77
            int r11 = r10 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub = r11
            int r10 = r10 % r0
            goto L6c
        L69:
            r11.FlutterError(r12, r13)
        L6c:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.IsEnabledMessageCompanion(br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest, br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest, boolean, java.lang.Boolean):kotlin.Unit");
    }

    private static final Unit FlutterError(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 89;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
            IReporter iReporter = fixedIncomeAcquisitionFlowPresenter.WakelockPlusApiCompanion;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        IReporter iReporter2 = fixedIncomeAcquisitionFlowPresenter.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void FlutterError(final FixedIncomeOrderRequest p0, final SuitabilityAcceptRequest p1, final boolean p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Boolean> singleSubscribeOn = WakelockPlusApiCodec().ColorUtils().observeOn(this.WakelockPlusApi).subscribeOn(this.ToggleMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda28
            private static int ColorUtils = 0;
            private static int ToggleMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessage + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SuitabilityAcceptRequest suitabilityAcceptRequest = p1;
                if (i4 == 0) {
                    return FixedIncomeAcquisitionFlowPresenter.$r8$lambda$SPoFqSTVlKCUyfSxjGbtQRlO8Pw(suitabilityAcceptRequest, this, p0, p2, (Boolean) obj);
                }
                Unit unit$r8$lambda$SPoFqSTVlKCUyfSxjGbtQRlO8Pw = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$SPoFqSTVlKCUyfSxjGbtQRlO8Pw(suitabilityAcceptRequest, this, p0, p2, (Boolean) obj);
                int i5 = 72 / 0;
                return unit$r8$lambda$SPoFqSTVlKCUyfSxjGbtQRlO8Pw;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda29
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeAcquisitionFlowPresenter.$r8$lambda$Xo0OY9TunIr00wWfjx1AbariGU4(function1, obj);
                int i5 = IsEnabledMessage + 17;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM275$r8$lambda$jmWPiIR5UZRj8_n8V80Yini9NI = FixedIncomeAcquisitionFlowPresenter.m275$r8$lambda$jmWPiIR5UZRj8_n8V80Yini9NI(this.FlutterError, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitM275$r8$lambda$jmWPiIR5UZRj8_n8V80Yini9NI;
            }
        };
        Disposable disposableSubscribe = singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeAcquisitionFlowPresenter.m272$r8$lambda$OElh4Ni04glBU92fMTkKGjUQdc(function12, obj);
                int i5 = IsEnabledMessage + 93;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.ICustomTabsServiceDefault);
        int i2 = ICustomTabsService_Parcel + 3;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter = (FixedIncomeAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 87;
        ICustomTabsCallbackStub = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
            fixedIncomeAcquisitionFlowPresenter._CREATION().showLoading();
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        fixedIncomeAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsCallbackStub + 107;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 73;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 92 / 0;
        }
    }

    private static final Unit Messages_gKt(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 33;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        fixedIncomeAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService_Parcel + 25;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
        return unit;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 41;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsService_Parcel + 27;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 85;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 111;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, boolean z, Integer num) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 39;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(fixedIncomeOrderRequest, "");
        Intrinsics.checkNotNull(num);
        Object obj = null;
        if (KotlinExtensionsKt.IsEnabledMessage(num.intValue())) {
            fixedIncomeAcquisitionFlowPresenter.FlutterError(fixedIncomeOrderRequest, null, z);
        } else if (KotlinExtensionsKt.IsEnabledMessageCompanion(num.intValue())) {
            int i4 = ICustomTabsService_Parcel + 53;
            ICustomTabsCallbackStub = i4 % 128;
            if (i4 % 2 != 0) {
                fixedIncomeAcquisitionFlowPresenter._CREATION().ToggleMessageCompanion();
                fixedIncomeAcquisitionFlowPresenter._CREATION().hideLoadingNow();
                obj.hashCode();
                throw null;
            }
            fixedIncomeAcquisitionFlowPresenter._CREATION().ToggleMessageCompanion();
            fixedIncomeAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        } else {
            fixedIncomeAcquisitionFlowPresenter._CREATION().ArtificialStackFrames();
            fixedIncomeAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        }
        Unit unit = Unit.INSTANCE;
        int i5 = ICustomTabsService_Parcel + 93;
        ICustomTabsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 115;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsService_Parcel + 125;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 50 / 0;
        }
    }

    private static final Unit ToggleMessage(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 123;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
            fixedIncomeAcquisitionFlowPresenter._CREATION().ArtificialStackFrames();
            fixedIncomeAcquisitionFlowPresenter._CREATION().hideLoading();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        fixedIncomeAcquisitionFlowPresenter._CREATION().ArtificialStackFrames();
        fixedIncomeAcquisitionFlowPresenter._CREATION().hideLoading();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsCallbackStub + 15;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void FlutterError(final FixedIncomeOrderRequest p0, final boolean p1) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.ICustomTabsServiceDefault;
        Single<Pair<Boolean, Customer>> singleIsEnabledMessageCompanion = WakelockPlusApiCodec().IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean zM274$r8$lambda$a81PtLk97OUS2h2u643Bdx0lb0 = FixedIncomeAcquisitionFlowPresenter.m274$r8$lambda$a81PtLk97OUS2h2u643Bdx0lb0((Pair) obj);
                if (i4 == 0) {
                    Boolean.valueOf(zM274$r8$lambda$a81PtLk97OUS2h2u643Bdx0lb0);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(zM274$r8$lambda$a81PtLk97OUS2h2u643Bdx0lb0);
                int i5 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 51 / 0;
                }
                return boolValueOf;
            }
        };
        Single<Pair<Boolean, Customer>> single = singleIsEnabledMessageCompanion.filter(new Predicate() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return FixedIncomeAcquisitionFlowPresenter.$r8$lambda$M0850B_9xAZE7nSrqSnIsMCPKTA(function12, obj);
                }
                FixedIncomeAcquisitionFlowPresenter.$r8$lambda$M0850B_9xAZE7nSrqSnIsMCPKTA(function12, obj);
                throw null;
            }
        }).toSingle();
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource$r8$lambda$2mdFURq6Vapg2ELfHhmGwQ8Z8fw = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$2mdFURq6Vapg2ELfHhmGwQ8Z8fw(this.ColorUtilsCompanion, p0, (Pair) obj);
                int i5 = FlutterError + 125;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSource$r8$lambda$2mdFURq6Vapg2ELfHhmGwQ8Z8fw;
            }
        };
        Single singleSubscribeOn = single.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource$r8$lambda$564UzI3pyz1rRER1UM_46mA4zhw = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$564UzI3pyz1rRER1UM_46mA4zhw(function12, obj);
                int i5 = ColorUtils + 77;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 77 / 0;
                }
                return singleSource$r8$lambda$564UzI3pyz1rRER1UM_46mA4zhw;
            }
        }).observeOn(this.WakelockPlusApi).subscribeOn(this.ToggleMessageCompanion);
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda16
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 37;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$WjSowSbobvPX0xlqxt_yvWE5sP8 = FixedIncomeAcquisitionFlowPresenter.$r8$lambda$WjSowSbobvPX0xlqxt_yvWE5sP8(this.IsEnabledMessageCompanion, (Disposable) obj);
                int i5 = ColorUtils + 35;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 16 / 0;
                }
                return unit$r8$lambda$WjSowSbobvPX0xlqxt_yvWE5sP8;
            }
        };
        Single singleDoOnError = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeAcquisitionFlowPresenter.$r8$lambda$FF2vFJNxjNNwYJ3Vx4nKtL8YxgY(function13, obj);
                int i5 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda18
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeAcquisitionFlowPresenter.$r8$lambda$wRmxWAsBWeB3LOSksXXHGNZ0rm8(this.ColorUtils);
                int i5 = IsEnabledMessageCompanion + 105;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }).doOnError(ICustomTabsCallbackDefault());
        final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda19
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitM273$r8$lambda$TUx1OouQBV6zvoc_yyKdBF8zzs;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 41;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitM273$r8$lambda$TUx1OouQBV6zvoc_yyKdBF8zzs = FixedIncomeAcquisitionFlowPresenter.m273$r8$lambda$TUx1OouQBV6zvoc_yyKdBF8zzs(this.FlutterError, p0, p1, (Pair) obj);
                    int i4 = 7 / 0;
                } else {
                    unitM273$r8$lambda$TUx1OouQBV6zvoc_yyKdBF8zzs = FixedIncomeAcquisitionFlowPresenter.m273$r8$lambda$TUx1OouQBV6zvoc_yyKdBF8zzs(this.FlutterError, p0, p1, (Pair) obj);
                }
                int i5 = IsEnabledMessage + 33;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitM273$r8$lambda$TUx1OouQBV6zvoc_yyKdBF8zzs;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeAcquisitionFlowPresenter.m276$r8$lambda$juzGcqwmC3kNByA_IjFedVLMmQ(function14, obj);
                int i5 = FlutterError + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter = this.FlutterError;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return FixedIncomeAcquisitionFlowPresenter.m278$r8$lambda$zD6Df8o8JkaY8pCje9Z3sDKThM(fixedIncomeAcquisitionFlowPresenter, th);
                }
                FixedIncomeAcquisitionFlowPresenter.m278$r8$lambda$zD6Df8o8JkaY8pCje9Z3sDKThM(fixedIncomeAcquisitionFlowPresenter, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeAcquisitionFlowPresenter.$r8$lambda$iNXCE7b9WfdDqhXux9aWpiBXs1I(function15, obj);
                int i5 = IsEnabledMessage + 5;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ICustomTabsCallbackStub + 11;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean FlutterError(Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 37;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int i4 = ICustomTabsService_Parcel + 11;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 45;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 75 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = ICustomTabsCallbackStub + 81;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 95;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 101;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource IsEnabledMessageCompanion(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 89;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(fixedIncomeOrderRequest, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Single<Pair<Integer, BaseOrderResponse>> singleColorUtilsCompanion = fixedIncomeAcquisitionFlowPresenter.WakelockPlusApiCodec().ColorUtilsCompanion(fixedIncomeOrderRequest, (Customer) pair.getSecond(), fixedIncomeAcquisitionFlowPresenter.CoroutineDebuggingKt());
        int i4 = ICustomTabsCallbackStub + 121;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 77;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 77;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
    }

    private static final Unit FlutterError(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 39;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
            fixedIncomeAcquisitionFlowPresenter._CREATION().showLoading();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        fixedIncomeAcquisitionFlowPresenter._CREATION().showLoading();
        int i3 = 98 / 0;
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessageCompanion(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 65;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
            fixedIncomeAcquisitionFlowPresenter._CREATION().hideLoadingNow();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        fixedIncomeAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        int i3 = ICustomTabsService_Parcel + 105;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 31;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 71;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsService_Parcel + 17;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 95 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066 A[PHI: r15
      0x0066: PHI (r15v14 java.lang.String) = (r15v13 java.lang.String), (r15v15 java.lang.String) binds: [B:14:0x0063, B:11:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApi(java.lang.Object[] r15) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.WakelockPlusApi(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter = (FixedIncomeAcquisitionFlowPresenter) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 93;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeAcquisitionFlowPresenter, "");
        IReporter iReporter = fixedIncomeAcquisitionFlowPresenter.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        AcquisitionFlowContract.IView.DefaultImpls.showCreateOrderError$default(fixedIncomeAcquisitionFlowPresenter._CREATION(), null, 1, null);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackStub + 71;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final void IsEnabledMessage(OrderRequest p0, boolean p1, String p2) {
        String str;
        List listListOf;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        String strWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        ArrayList arrayList = new ArrayList();
        List listListOf2 = CollectionsKt.listOf((Object[]) new EventStatus[]{new EventStatus("Solicitação", "Aplicação solicitada.", true), new EventStatus("Cotização", "A aplicação será processada até às 15h. Para concluir é necessário ter o valor aplicado em sua conta XP.", false)});
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor da aplicação", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this._CREATION))}));
        if (p1) {
            int i2 = ICustomTabsCallbackStub + 123;
            ICustomTabsService_Parcel = i2 % 128;
            if (i2 % 2 == 0) {
                String str2 = this.CoroutineDebuggingKt;
                String[] strArr = new String[5];
                strArr[1] = "Data de agendamento";
                strArr[0] = str2;
                listListOf = CollectionsKt.listOf((Object[]) strArr);
            } else {
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"Data de agendamento", this.CoroutineDebuggingKt});
            }
            arrayList.add(listListOf);
            str = "Agendamento de aplicação realizado com sucesso.";
        } else {
            arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data da aplicação", this.CoroutineDebuggingKt}));
            int i3 = ICustomTabsCallbackStub + 71;
            ICustomTabsService_Parcel = i3 % 128;
            int i4 = i3 % 2;
            str = "Solicitação de aplicação realizada com sucesso.";
        }
        SuccessViewInfo successViewInfo = new SuccessViewInfo(str, strWakelockPlusApiCompanionExternalSyntheticLambda1, arrayList, listListOf2, "As aplicações solicitadas até às 15h (em dias úteis) serão processadas no mesmo dia. Caso sejam solicitadas após esse horário ou em dias não úteis, serão processadas até às 15h do dia útil subsequente.\n\nA XP Investimentos CCTVM S/A é instituição autorizada a funcionar pelo Banco Central do Brasil e, por conta da relação comercial com os Emissores, garante o melhor rendimento bruto para os CDBs acima. A garantia não se estende aos demais produtos/emissores distribuídos pela XP Investimentos, nem compreende o pagamento da rentabilidade em caso de liquidação do Emissor, quando o pagamento seguirá as regras do Fundo Garantidor de Crédito - FGC.");
        IsEnabledMessageCompanion(p2, ArtificialStackFrames());
        AcquisitionFlowContract.IView.DefaultImpls.showCreateOrderSuccess$default(_CREATION(), successViewInfo, OrderProductValidationKt.ColorUtilsCompanion(p0.getSignatureKeys()), null, 4, null);
    }

    private final void IsEnabledMessage(Pair<Integer, BaseOrderResponse> p0) {
        int i = 2 % 2;
        this.WakelockPlusApiCompanion.FlutterError(new FixedIncomeCreateOrderException("Is not content success", p0.getFirst().intValue()));
        _CREATION().ColorUtilsCompanion("Desculpe, este ativo não está mais disponível.", "Infelizmente, a quantidade oferecida do ativo esgotou-se antes da sua operação ser concluída.\n\nConfira outras oportunidades de investimentos disponíveis.", "SuitabilityFragment");
        int i2 = ICustomTabsService_Parcel + 77;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(kotlin.Pair<java.lang.Integer, br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse> r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub = r2
            int r1 = r1 % r0
            br.com.xpinc.mobile.commons.reporter.IReporter r1 = r6.WakelockPlusApiCompanion
            java.lang.Object r2 = r7.getSecond()
            br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse r2 = (br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse) r2
            br.com.xp.base.ResponseStatus r2 = r2.getResponseStatus()
            java.lang.String r3 = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde"
            if (r2 == 0) goto L38
            int r4 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub
            int r4 = r4 + 43
            int r5 = r4 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L32
            java.lang.String r2 = r2.getMessage()
            r4 = 19
            int r4 = r4 / 0
            if (r2 != 0) goto L39
            goto L38
        L32:
            java.lang.String r2 = r2.getMessage()
            if (r2 != 0) goto L39
        L38:
            r2 = r3
        L39:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Partial Success - "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            java.lang.Object r4 = r7.getFirst()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            br.com.xp.productoperations.acquisition.domain.exception.FixedIncomeCreateOrderException r5 = new br.com.xp.productoperations.acquisition.domain.exception.FixedIncomeCreateOrderException
            r5.<init>(r2, r4)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            r1.FlutterError(r5)
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r1 = r6._CREATION()
            java.lang.Object r7 = r7.getSecond()
            br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse r7 = (br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse) r7
            br.com.xp.base.ResponseStatus r7 = r7.getResponseStatus()
            if (r7 == 0) goto L73
            java.lang.String r7 = r7.getMessage()
            if (r7 != 0) goto L72
            goto L73
        L72:
            r3 = r7
        L73:
            r1.IsEnabledMessageCompanion(r3)
            int r7 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub
            int r7 = r7 + 57
            int r1 = r7 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L82
            return
        L82:
            r7 = 0
            r7.hashCode()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ColorUtilsCompanion(kotlin.Pair):void");
    }

    private final void IsEnabledMessageCompanion(Pair<Integer, BaseOrderResponse> p0) {
        int i = 2 % 2;
        this.WakelockPlusApiCompanion.FlutterError(new FixedIncomeCreateOrderException("Not Authorized - Digital Signature Error", p0.getFirst().intValue()));
        _CREATION().ToggleMessageCompanion();
        int i2 = ICustomTabsService_Parcel + 125;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 54 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042 A[PHI: r1
      0x0042: PHI (r1v8 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView) = 
      (r1v4 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView)
      (r1v5 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView)
      (r1v9 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView)
     binds: [B:8:0x0031, B:10:0x0040, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033 A[PHI: r1 r5
      0x0033: PHI (r1v5 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView) = 
      (r1v4 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView)
      (r1v9 br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView)
     binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r5v4 br.com.xp.base.ResponseStatus) = (r5v3 br.com.xp.base.ResponseStatus), (r5v13 br.com.xp.base.ResponseStatus) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(kotlin.Pair<java.lang.Integer, br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse> r5, br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L23
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r1 = r4._CREATION()
            java.lang.Object r5 = r5.getSecond()
            br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse r5 = (br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse) r5
            br.com.xp.base.ResponseStatus r5 = r5.getResponseStatus()
            r2 = 96
            int r2 = r2 / 0
            if (r5 == 0) goto L42
            goto L33
        L23:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r1 = r4._CREATION()
            java.lang.Object r5 = r5.getSecond()
            br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse r5 = (br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse) r5
            br.com.xp.base.ResponseStatus r5 = r5.getResponseStatus()
            if (r5 == 0) goto L42
        L33:
            int r2 = br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsCallbackStub
            int r2 = r2 + 43
            int r3 = r2 % 128
            br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.ICustomTabsService_Parcel = r3
            int r2 = r2 % r0
            java.lang.String r5 = r5.getMessage()
            if (r5 != 0) goto L44
        L42:
            java.lang.String r5 = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde"
        L44:
            r1.WakelockPlusApiCompanion(r5)
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IInteractor r5 = r4.WakelockPlusApiCodec()
            int r0 = r4.ICustomTabsService
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r1 = r4.ArtificialStackFrames()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            br.com.xp.productoperations.acquisition.domain.exception.RequestNotMeetBaseValidationException r5 = r5.FlutterError(r0, r6, r1)
            br.com.xpinc.mobile.commons.reporter.IReporter r6 = r4.WakelockPlusApiCompanion
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            r6.FlutterError(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.rf.FixedIncomeAcquisitionFlowPresenter.IsEnabledMessage(kotlin.Pair, br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest):void");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/rf/FixedIncomeAcquisitionFlowPresenter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter = (FixedIncomeAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel;
        int i3 = i2 + 17;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        String str = fixedIncomeAcquisitionFlowPresenter.FlutterError;
        int i5 = i2 + 109;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter = (FixedIncomeAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel;
        int i3 = i2 + 49;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        OrderProductValidation orderProductValidation = fixedIncomeAcquisitionFlowPresenter.IsEnabledMessage;
        int i5 = i2 + 69;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return orderProductValidation;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter = (FixedIncomeAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 7;
        int i3 = i2 % 128;
        ICustomTabsService_Parcel = i3;
        int i4 = i2 % 2;
        AcquisitionFlowContract.IView iView = fixedIncomeAcquisitionFlowPresenter.IsEnabledMessageCompanion;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 109;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return iView;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ToggleMessageCompanion() {
        ColorUtilsCompanion(-1444130958, new Object[]{this}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1444130969, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void IsEnabledMessage(String p0) {
        ColorUtilsCompanion(-1732759154, new Object[]{this, p0}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1732759167, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final AcquisitionFlowContract.IView _CREATION() {
        return (AcquisitionFlowContract.IView) ColorUtilsCompanion(-796162002, new Object[]{this}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 796162002, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final int CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 63;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.ToggleMessage;
        int i6 = i2 + 79;
        ICustomTabsService_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final OrderProductValidation ArtificialStackFrames() {
        return (OrderProductValidation) ColorUtilsCompanion(383990791, new Object[]{this}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -383990783, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final String WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel;
        int i3 = i2 + 105;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ColorUtils;
        int i5 = i2 + 13;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final AcquisitionFlowContract.IInteractor WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 39;
        int i3 = i2 % 128;
        ICustomTabsCallbackStub = i3;
        int i4 = i2 % 2;
        AcquisitionFlowContract.IInteractor iInteractor = this.ColorUtilsCompanion;
        int i5 = i3 + 57;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return iInteractor;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final String WakelockPlusApiCompanioncodec2() {
        return (String) ColorUtilsCompanion(1852629529, new Object[]{this}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1852629517, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    private List<List<String>> ICustomTabsCallbackStub() {
        return (List) ColorUtilsCompanion(410873093, new Object[]{this}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -410873092, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    private final void ColorUtilsCompanion(double p0, ValuePickerListener p1) {
        ColorUtilsCompanion(1977919887, new Object[]{this, Double.valueOf(p0), p1}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1977919884, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    private static final Unit ToggleMessageCompanion(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter) {
        return (Unit) ColorUtilsCompanion(-1632401573, new Object[]{fixedIncomeAcquisitionFlowPresenter}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1632401582, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    private final void IsEnabledMessage(SuitabilityAcceptRequest p0, FixedIncomeOrderRequest p1, boolean p2) {
        ColorUtilsCompanion(1138755573, new Object[]{this, p0, p1, Boolean.valueOf(p2)}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1138755569, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    private final boolean IsEnabledMessageCompanion(double p0) {
        return ((Boolean) ColorUtilsCompanion(-1316142327, new Object[]{this, Double.valueOf(p0)}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1316142334, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion())).booleanValue();
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        ColorUtilsCompanion(-235681557, new Object[]{function1, obj}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 235681567, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        ColorUtilsCompanion(1062482531, new Object[]{function1, obj}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1062482526, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    private static final Unit ColorUtils(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, Throwable th) {
        return (Unit) ColorUtilsCompanion(1290189174, new Object[]{fixedIncomeAcquisitionFlowPresenter, th}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1290189172, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, boolean z, Pair pair) {
        return (Unit) ColorUtilsCompanion(364487403, new Object[]{fixedIncomeAcquisitionFlowPresenter, fixedIncomeOrderRequest, Boolean.valueOf(z), pair}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -364487397, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    static {
        int i = IEngagementSignalsCallback + 39;
        ICustomTabsServiceStubProxy = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$zTXzO5fov1rysPgUbILQoAdWjKE(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 109;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(fixedIncomeAcquisitionFlowPresenter);
        int i4 = ICustomTabsService_Parcel + 13;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$zD6Df8o8JkaY8pCje9-Z3sDKThM, reason: not valid java name */
    public static /* synthetic */ Unit m278$r8$lambda$zD6Df8o8JkaY8pCje9Z3sDKThM(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 77;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(1290189174, new Object[]{fixedIncomeAcquisitionFlowPresenter, th}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1290189172, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
        int i4 = ICustomTabsCallbackStub + 65;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$wujFCb6LewlH0QHGr4G2NBngDpY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 45;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$wuhB-uE52x5s3e-PMYqgnY1YxyY, reason: not valid java name */
    public static /* synthetic */ void m277$r8$lambda$wuhBuE52x5s3ePMYqgnY1YxyY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 3;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        int i4 = ICustomTabsCallbackStub + 51;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$wRmxWAsBWeB3LOSksXXHGNZ0rm8(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 55;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(fixedIncomeAcquisitionFlowPresenter);
        int i4 = ICustomTabsService_Parcel + 59;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$twdAMLru9pXvAzSJST3BapTBlUs(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, Subscription subscription) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 31;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) ColorUtilsCompanion(-1632401573, new Object[]{fixedIncomeAcquisitionFlowPresenter}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1632401582, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
        int i3 = ICustomTabsCallbackStub + 81;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ void $r8$lambda$tBWt7uQ9Ucg0nMKu1NRkFsHWcSk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 25;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$rUYump9Q9kAeI769d8DPBbxEWeE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 97;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ICustomTabsService_Parcel + 83;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$juzGcqwmC3kNByA_IjFedVLM-mQ, reason: not valid java name */
    public static /* synthetic */ void m276$r8$lambda$juzGcqwmC3kNByA_IjFedVLMmQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 65;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$jmWPiIR5UZRj8_n8V8-0Yini9NI, reason: not valid java name */
    public static /* synthetic */ Unit m275$r8$lambda$jmWPiIR5UZRj8_n8V80Yini9NI(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 67;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(fixedIncomeAcquisitionFlowPresenter, th);
        int i4 = ICustomTabsCallbackStub + 69;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$iNXCE7b9WfdDqhXux9aWpiBXs1I(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 117;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallbackStub + 7;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$dlAks88_G8hIhJKZPgayLNusTp0(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, boolean z, Integer num) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 49;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(fixedIncomeAcquisitionFlowPresenter, fixedIncomeOrderRequest, z, num);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(fixedIncomeAcquisitionFlowPresenter, fixedIncomeOrderRequest, z, num);
        int i3 = ICustomTabsService_Parcel + 109;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$a81PtLk97OUS2h2u643Bd-x0lb0, reason: not valid java name */
    public static /* synthetic */ boolean m274$r8$lambda$a81PtLk97OUS2h2u643Bdx0lb0(Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 123;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = FlutterError(pair);
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        int i5 = ICustomTabsCallbackStub + 9;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return zFlutterError;
    }

    public static /* synthetic */ void $r8$lambda$Xo0OY9TunIr00wWfjx1AbariGU4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 45;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(1062482531, new Object[]{function1, obj}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1062482526, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
        int i4 = ICustomTabsCallbackStub + 23;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$WjSowSbobvPX0xlqxt_yvWE5sP8(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 77;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(fixedIncomeAcquisitionFlowPresenter);
        int i4 = ICustomTabsService_Parcel + 81;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void $r8$lambda$WGjrZM6hHVkehquWXVE9uB4fWps(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 55;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(fixedIncomeAcquisitionFlowPresenter);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$TU-x1OouQBV6zvoc_yyKdBF8zzs, reason: not valid java name */
    public static /* synthetic */ Unit m273$r8$lambda$TUx1OouQBV6zvoc_yyKdBF8zzs(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, boolean z, Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 109;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) ColorUtilsCompanion(364487403, new Object[]{fixedIncomeAcquisitionFlowPresenter, fixedIncomeOrderRequest, Boolean.valueOf(z), pair}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -364487397, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
        int i3 = ICustomTabsService_Parcel + 125;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$SPoFqSTVlKCUyfSxjGbtQRlO8Pw(SuitabilityAcceptRequest suitabilityAcceptRequest, FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, boolean z, Boolean bool) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 31;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(suitabilityAcceptRequest, fixedIncomeAcquisitionFlowPresenter, fixedIncomeOrderRequest, z, bool);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(suitabilityAcceptRequest, fixedIncomeAcquisitionFlowPresenter, fixedIncomeOrderRequest, z, bool);
        int i3 = ICustomTabsService_Parcel + 43;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$OElh4Ni04glBU92fMTkK-GjUQdc, reason: not valid java name */
    public static /* synthetic */ void m272$r8$lambda$OElh4Ni04glBU92fMTkKGjUQdc(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 79;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(-235681557, new Object[]{function1, obj}, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 235681567, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
        int i4 = ICustomTabsService_Parcel + 11;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean $r8$lambda$M0850B_9xAZE7nSrqSnIsMCPKTA(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 101;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
        return zIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$FjWcfBZ-GrIu-WQdcC8Mk8v-emU, reason: not valid java name */
    public static /* synthetic */ Unit m271$r8$lambda$FjWcfBZGrIuWQdcC8Mk8vemU(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, PrivateCreditValidation privateCreditValidation) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 97;
        ICustomTabsService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(fixedIncomeAcquisitionFlowPresenter, privateCreditValidation);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(fixedIncomeAcquisitionFlowPresenter, privateCreditValidation);
        int i3 = ICustomTabsService_Parcel + 123;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$FF2vFJNxjNNwYJ3Vx4nKtL8YxgY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 39;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = ICustomTabsCallbackStub + 21;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$C29N5wYZeKwMXJ8c7JES33C0iUw(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 25;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(fixedIncomeAcquisitionFlowPresenter);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(fixedIncomeAcquisitionFlowPresenter);
        int i3 = ICustomTabsCallbackStub + 103;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit $r8$lambda$8CdY4I8bXx37xf7wEJjHPR6CytA(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 39;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(fixedIncomeAcquisitionFlowPresenter);
        int i4 = ICustomTabsCallbackStub + 101;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit $r8$lambda$76kvdrV6WQscedp7l22bw9WosUs(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, Integer num) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 9;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(fixedIncomeAcquisitionFlowPresenter);
        int i4 = ICustomTabsService_Parcel + 105;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ SingleSource $r8$lambda$564UzI3pyz1rRER1UM_46mA4zhw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 37;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ICustomTabsService_Parcel + 83;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$53luZgV679fRf6lKJlOYQsj5U9E(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 77;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = ICustomTabsService_Parcel + 111;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$2rVTORGcY3VYH5m--GZvvbTHmfs, reason: not valid java name */
    public static /* synthetic */ void m270$r8$lambda$2rVTORGcY3VYH5mGZvvbTHmfs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 115;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = ICustomTabsService_Parcel + 109;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$2n75yhcLl5sPsbuL2zysMaDzvCg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 23;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = ICustomTabsCallbackStub + 93;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleSource $r8$lambda$2mdFURq6Vapg2ELfHhmGwQ8Z8fw(FixedIncomeAcquisitionFlowPresenter fixedIncomeAcquisitionFlowPresenter, FixedIncomeOrderRequest fixedIncomeOrderRequest, Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 125;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(fixedIncomeAcquisitionFlowPresenter, fixedIncomeOrderRequest, pair);
            throw null;
        }
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(fixedIncomeAcquisitionFlowPresenter, fixedIncomeOrderRequest, pair);
        int i3 = ICustomTabsService_Parcel + 21;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSourceIsEnabledMessageCompanion;
        }
        throw null;
    }
}
