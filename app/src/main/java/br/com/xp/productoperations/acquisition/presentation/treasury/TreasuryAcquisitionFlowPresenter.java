package br.com.xp.productoperations.acquisition.presentation.treasury;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.notificationcenter.observer.ApprovalsAnswerObserver;
import br.com.xp.notificationcenter.observer.ApprovalsAnswerResult;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.exception.TreasuryCreateOrderException;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidationKt;
import br.com.xp.productoperations.acquisition.domain.model.OrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.Validations;
import br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.success.domain.model.EventStatus;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.google.android.gms.internal.location.zzct;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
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
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u001f\u0010!\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010#J\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010$J\u000f\u0010%\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010\u001aJ\u001f\u0010!\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020&H\u0016¢\u0006\u0004\b!\u0010'J\r\u0010(\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060+0*¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060+0*¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u0010\u001aJ'\u00103\u001a\u00020\u00182\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020100j\b\u0012\u0004\u0012\u000201`2H\u0016¢\u0006\u0004\b3\u00104J'\u00105\u001a\u00020\u00182\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020100j\b\u0012\u0004\u0012\u000201`2H\u0016¢\u0006\u0004\b5\u00104J)\u00105\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u0002062\b\u0010\u0005\u001a\u0004\u0018\u0001072\u0006\u0010\u0007\u001a\u00020\u001bH\u0016¢\u0006\u0004\b5\u00108J'\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u0002072\u0006\u0010\u0005\u001a\u0002062\u0006\u0010\u0007\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u00109J\u001f\u00103\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u0002062\u0006\u0010\u0005\u001a\u00020\u001bH\u0002¢\u0006\u0004\b3\u0010:J'\u00105\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020;2\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010<J/\u0010\u0019\u001a\u00020\u00182\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00060+2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020>0=¢\u0006\u0004\b\u0019\u0010?J#\u00105\u001a\u00020\u00182\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020>0=H\u0002¢\u0006\u0004\b5\u0010@J#\u0010\u001d\u001a\u00020\u00182\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020>0=H\u0002¢\u0006\u0004\b\u001d\u0010@R\u001a\u00105\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u0019\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\u001d\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001a\u00103\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001d\u0010J\u001a\u0004\bM\u0010LR\u001a\u0010!\u001a\u00020\t8\u0017X\u0097\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0014\u0010/\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010RR\u0014\u0010I\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010RR\u0016\u0010N\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010%\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bP\u0010UR\u0014\u0010W\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b3\u0010VR\u0014\u0010P\u001a\u00020\u00068\u0002X\u0083D¢\u0006\u0006\n\u0004\b\u0019\u0010JR\u0016\u0010K\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u0010TR\u0016\u0010M\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bM\u0010TR\u0016\u0010G\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bC\u0010TR\u0016\u0010E\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bK\u0010JR\u0016\u0010S\u001a\u00020\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bG\u0010XR\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010+8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bW\u0010ZR\u0016\u0010,\u001a\u00020\u00068\u0004@\u0004X\u0085\f¢\u0006\u0006\n\u0004\b!\u0010JR\u0014\u0010A\u001a\u00020[8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u0010\\"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/treasury/TreasuryAcquisitionFlowPresenter;", "Lbr/com/xp/productoperations/acquisition/presentation/BaseProductPresenter;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "p0", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "p1", "", "p2", "p3", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "p4", "Lio/reactivex/Scheduler;", "p5", "p6", "", "p7", "", "p8", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p9", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;", "p10", "<init>", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;IDLbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;)V", "", "FlutterError", "()V", "", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "ColorUtils", "(ZDLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "(D)V", "", "ColorUtilsCompanion", "(Ljava/lang/Number;D)V", "(Ljava/lang/String;Z)V", "(Ljava/lang/String;)V", "ToggleMessageCompanion", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;", "(Ljava/lang/String;Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;)V", "ICustomTabsServiceDefault", "()I", "", "", "ICustomTabsCallback", "()Ljava/util/List;", "_BOUNDARY", "WakelockPlusApi", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "IsEnabledMessageCompanion", "(Ljava/util/ArrayList;)V", "IsEnabledMessage", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Z)V", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;ZLjava/lang/String;)V", "Lkotlin/Pair;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "(Ljava/util/List;Lkotlin/Pair;)V", "(Lkotlin/Pair;)V", "CoroutineDebuggingKt", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "_CREATION", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "ArtificialStackFrames", "()Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "Messages_gKt", "Ljava/lang/String;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Ljava/lang/String;", "WakelockPlusApiCompanioncodec2", "ToggleMessage", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "WakelockPlusApiCodec", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "Lio/reactivex/Scheduler;", "ICustomTabsCallbackDefault", "D", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;", "WakelockPlusApiCompanion", "Z", "Lbr/com/xp/productoperations/success/domain/model/EventStatus;", "Ljava/util/List;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryAcquisitionFlowPresenter extends BaseProductPresenter {
    private static int ICustomTabsService = 1;
    private static int _BOUNDARY;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private boolean ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    protected String ICustomTabsCallback;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IView IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private double WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private double ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable CoroutineDebuggingKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ApprovalsAnswerObserver WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Scheduler Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final IReporter ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private List<EventStatus> _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final OrderProductValidation FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda0;
    private double WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private double ArtificialStackFrames;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~i3;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i3 | i4 | i5);
        int i13 = i11 | i12;
        int i14 = i10 | i4;
        int i15 = i4 + i5 + i2 + (112060874 * i) + ((-1891258303) * i6);
        int i16 = i15 * i15;
        int i17 = (i4 * 1286644997) + 1783103488 + (1286644997 * i5) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i2) + ((-1427111936) * i) + (1712848896 * i6) + (159514624 * i16);
        int i18 = ((i4 * (-1669307009)) - 1771304782) + (i5 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i2 * (-1669306445)) + (i * (-1582645698)) + (i6 * (-198941581)) + (i16 * (-203030528));
        switch (i17 + (i18 * i18 * (-2008154112))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return Messages_gKt(objArr);
            case 9:
                return ToggleMessage(objArr);
            case 10:
                return WakelockPlusApiCodec(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TreasuryAcquisitionFlowPresenter(AcquisitionFlowContract.IView iView, OrderProductValidation orderProductValidation, String str, String str2, AcquisitionFlowContract.IInteractor iInteractor, Scheduler scheduler, Scheduler scheduler2, int i, double d, IReporter iReporter, ApprovalsAnswerObserver approvalsAnswerObserver) {
        super(iView, str, i, str2, orderProductValidation, d, iInteractor);
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(approvalsAnswerObserver, "");
        this.IsEnabledMessage = iView;
        this.FlutterError = orderProductValidation;
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = str2;
        this.ColorUtilsCompanion = iInteractor;
        this.WakelockPlusApi = scheduler;
        this.Messages_gKt = scheduler2;
        this.ToggleMessage = d;
        this.ToggleMessageCompanion = iReporter;
        this.WakelockPlusApiCompanion = approvalsAnswerObserver;
        this.WakelockPlusApiCodec = "Resumo da Aplicação";
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = "";
        this.ICustomTabsCallback = "";
        this.CoroutineDebuggingKt = new CompositeDisposable();
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void FlutterError() {
        int i = 2 % 2;
        Validations validationsCopy$default = Validations.copy$default(ArtificialStackFrames().getValidations(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, null, -1, null);
        validationsCopy$default.setUnityPrice(ArtificialStackFrames().getValidations().getMinimalInitialInvestment());
        validationsCopy$default.setMinimumQuantity(Double.valueOf(1.0d));
        _CREATION().IsEnabledMessage(new OrderProductValidation(ArtificialStackFrames().getAdditionalData(), validationsCopy$default, null, null, ArtificialStackFrames().getTreasuryOrder(), null, ArtificialStackFrames().getPlusData(), ArtificialStackFrames().getRiskGenius(), null, 256, null), this.ToggleMessage, "Valor da aplicação", new float[]{1.0f, 2.0f, 3.0f, 4.0f});
        int i2 = ICustomTabsService + 121;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter = (TreasuryAcquisitionFlowPresenter) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        double dDoubleValue = ((Number) objArr[2]).doubleValue();
        ValuePickerListener valuePickerListener = (ValuePickerListener) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerListener, "");
        Double minimalInitialInvestment = treasuryAcquisitionFlowPresenter.ArtificialStackFrames().getValidations().getMinimalInitialInvestment();
        Intrinsics.checkNotNull(minimalInitialInvestment);
        boolean zColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(dDoubleValue, minimalInitialInvestment.doubleValue());
        if (dDoubleValue != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i2 = _BOUNDARY + 67;
            ICustomTabsService = i2 % 128;
            if (i2 % 2 == 0) {
                KotlinExtensionsKt.IsEnabledMessageCompanion(dDoubleValue, treasuryAcquisitionFlowPresenter.ToggleMessage);
                throw null;
            }
            if (KotlinExtensionsKt.IsEnabledMessageCompanion(dDoubleValue, treasuryAcquisitionFlowPresenter.ToggleMessage)) {
                ValuePickerListener.DefaultImpls.FlutterError$default(valuePickerListener, "Saldo em conta insuficiente", false, 2, null);
                return null;
            }
            if (zColorUtilsCompanion) {
                ValuePickerListener.DefaultImpls.FlutterError$default(valuePickerListener, "Valor menor que aplicação mínima", false, 2, null);
                return null;
            }
            if (!zColorUtilsCompanion && zBooleanValue) {
                valuePickerListener.ColorUtils();
                return null;
            }
        }
        ValuePickerListener.DefaultImpls.FlutterError$default(valuePickerListener, "", false, 2, null);
        int i3 = _BOUNDARY + 1;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void FlutterError(double p0) {
        double dDoubleValue;
        int i = 2 % 2;
        int i2 = ICustomTabsService + 23;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Double unityPrice = ArtificialStackFrames().getValidations().getUnityPrice();
        if (unityPrice != null) {
            int i4 = ICustomTabsService + 55;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 != 0) {
                unityPrice.doubleValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            dDoubleValue = unityPrice.doubleValue();
        } else {
            int i5 = ICustomTabsService + 61;
            _BOUNDARY = i5 % 128;
            int i6 = i5 % 2;
            dDoubleValue = 0.0d;
        }
        this.ArtificialStackFrames = dDoubleValue;
        double d = p0 / dDoubleValue;
        this.WakelockPlusApiCompanioncodec2 = d;
        Double minimumQuantity = ArtificialStackFrames().getValidations().getMinimumQuantity();
        Intrinsics.checkNotNull(minimumQuantity);
        if (d % minimumQuantity.doubleValue() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            Double minimumQuantity2 = ArtificialStackFrames().getValidations().getMinimumQuantity();
            Intrinsics.checkNotNull(minimumQuantity2);
            if (d != minimumQuantity2.doubleValue()) {
                OrderProductValidation orderProductValidationCopy$default = OrderProductValidation.copy$default(ArtificialStackFrames(), null, null, null, null, null, null, null, null, null, 511, null);
                Validations validations = orderProductValidationCopy$default.getValidations();
                double d2 = this.ToggleMessage;
                Double unityPrice2 = ArtificialStackFrames().getValidations().getUnityPrice();
                Intrinsics.checkNotNull(unityPrice2);
                validations.setMaximumQuantity(Double.valueOf(d2 / unityPrice2.doubleValue()));
                orderProductValidationCopy$default.getValidations().setFactor(100);
                _CREATION().ColorUtilsCompanion(this.ToggleMessage, KotlinExtensionsKt.FlutterError(d), orderProductValidationCopy$default);
                return;
            }
        }
        if (ArtificialStackFrames().getValidations().getSchedulerDate() != null) {
            _CREATION().ColorUtils(R.layout.ICustomTabsCallbackDefault);
            return;
        }
        _CREATION().IsEnabledMessage(new FooterInfo(ICustomTabsCallback()), ICustomTabsServiceDefault(), ArtificialStackFrames().getValidations().getSchedulerDate(), this.WakelockPlusApiCodec);
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(Number p0, double p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.US)).format(p1);
        Intrinsics.checkNotNullExpressionValue(str, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Double.parseDouble(str);
        this.WakelockPlusApiCompanioncodec2 = p0.doubleValue();
        if (ArtificialStackFrames().getValidations().getSchedulerDate() != null) {
            int i2 = ICustomTabsService + 83;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            _CREATION().ColorUtils(R.layout.ICustomTabsCallbackDefault);
            return;
        }
        List<List<String>> listICustomTabsCallback = ICustomTabsCallback();
        _CREATION().IsEnabledMessage(new FooterInfo(listICustomTabsCallback), ICustomTabsServiceDefault(), ArtificialStackFrames().getValidations().getSchedulerDate(), this.WakelockPlusApiCodec);
        int i4 = _BOUNDARY + 115;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtils() {
        int i = 2 % 2;
        List<List<String>> listICustomTabsCallback = ICustomTabsCallback();
        _CREATION().IsEnabledMessage(new FooterInfo(listICustomTabsCallback), ICustomTabsServiceDefault(), ArtificialStackFrames().getValidations().getSchedulerDate(), this.WakelockPlusApiCodec);
        int i2 = ICustomTabsService + 21;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 30 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(String p0, boolean p1) {
        String str;
        int i = 2 % 2;
        int i2 = ICustomTabsService + 11;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p0;
            this.ICustomTabsCallbackDefault = p1;
            _CREATION();
            CoroutineDebuggingKt();
            ArtificialStackFrames().getValidations().getType();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = p0;
        this.ICustomTabsCallbackDefault = p1;
        AcquisitionFlowContract.IView iView_CREATION = _CREATION();
        int iCoroutineDebuggingKt = CoroutineDebuggingKt();
        String type = ArtificialStackFrames().getValidations().getType();
        if (type == null) {
            int i3 = ICustomTabsService + 89;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
            str = "";
        } else {
            str = type;
        }
        iView_CREATION.ColorUtilsCompanion(String.valueOf(iCoroutineDebuggingKt), str, this.WakelockPlusApiCompanionExternalSyntheticLambda1, WakelockPlusApiCompanioncodec2(), ArtificialStackFrames().getValidations().getDuration());
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ICustomTabsCallback = p0;
        AcquisitionFlowContract.IView.DefaultImpls.inflateApplicationSummaryFragment$default(_CREATION(), new InvestmentSummary(_BOUNDARY()), false, this.WakelockPlusApiCodec, null, false, 26, null);
        int i2 = ICustomTabsService + 35;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter = (TreasuryAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        AcquisitionFlowContract.IView.DefaultImpls.inflateApplicationSummaryFragment$default(treasuryAcquisitionFlowPresenter._CREATION(), new InvestmentSummary(treasuryAcquisitionFlowPresenter._BOUNDARY()), false, treasuryAcquisitionFlowPresenter.WakelockPlusApiCodec, null, false, 26, null);
        treasuryAcquisitionFlowPresenter._CREATION().ColorUtilsCompanion("SuitabilityFragment");
        int i2 = _BOUNDARY + 15;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final Unit ColorUtilsCompanion(DateValidatorCallback dateValidatorCallback) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 23;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
            dateValidatorCallback.ColorUtils();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
        dateValidatorCallback.ColorUtils();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 87;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter = (TreasuryAcquisitionFlowPresenter) objArr[0];
        String str = (String) objArr[1];
        final DateValidatorCallback dateValidatorCallback = (DateValidatorCallback) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
        Flowable<DateValid> flowableSubscribeOn = treasuryAcquisitionFlowPresenter.WakelockPlusApiCodec().ColorUtils(str).observeOn(treasuryAcquisitionFlowPresenter.WakelockPlusApi).subscribeOn(treasuryAcquisitionFlowPresenter.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DateValidatorCallback dateValidatorCallback2 = dateValidatorCallback;
                Subscription subscription = (Subscription) obj;
                if (i4 != 0) {
                    return TreasuryAcquisitionFlowPresenter.$r8$lambda$mtCWa_wY8K0kfZ7iJUnIqZHeBx4(dateValidatorCallback2, subscription);
                }
                Unit unit$r8$lambda$mtCWa_wY8K0kfZ7iJUnIqZHeBx4 = TreasuryAcquisitionFlowPresenter.$r8$lambda$mtCWa_wY8K0kfZ7iJUnIqZHeBx4(dateValidatorCallback2, subscription);
                int i5 = 25 / 0;
                return unit$r8$lambda$mtCWa_wY8K0kfZ7iJUnIqZHeBx4;
            }
        };
        Flowable<DateValid> flowableDoOnSubscribe = flowableSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.m283$r8$lambda$9KEaQhR5g6rboNtCHiJ0x3f5hg(function1, obj);
                int i5 = ColorUtils + 39;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 43;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    TreasuryAcquisitionFlowPresenter.$r8$lambda$ASavUCsWFeFLzw45AF1vCGJ9qL8(dateValidatorCallback, (DateValid) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$ASavUCsWFeFLzw45AF1vCGJ9qL8 = TreasuryAcquisitionFlowPresenter.$r8$lambda$ASavUCsWFeFLzw45AF1vCGJ9qL8(dateValidatorCallback, (DateValid) obj);
                int i4 = ColorUtilsCompanion + 55;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 86 / 0;
                }
                return unit$r8$lambda$ASavUCsWFeFLzw45AF1vCGJ9qL8;
            }
        };
        Consumer<? super DateValid> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.$r8$lambda$bcnGyamjiMqlVPXtlBOLls6Lz3Q(function12, obj);
                if (i4 == 0) {
                    int i5 = 82 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    TreasuryAcquisitionFlowPresenter.$r8$lambda$BarKLsGso5di6zhAXO4dTu_R0rU(dateValidatorCallback, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$BarKLsGso5di6zhAXO4dTu_R0rU = TreasuryAcquisitionFlowPresenter.$r8$lambda$BarKLsGso5di6zhAXO4dTu_R0rU(dateValidatorCallback, (Throwable) obj);
                int i4 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit$r8$lambda$BarKLsGso5di6zhAXO4dTu_R0rU;
            }
        };
        flowableDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasuryAcquisitionFlowPresenter.$r8$lambda$ZjGV2zYhBNhhxksoUJw5IUkMpXM(function13, obj);
                    throw null;
                }
                TreasuryAcquisitionFlowPresenter.$r8$lambda$ZjGV2zYhBNhhxksoUJw5IUkMpXM(function13, obj);
                int i4 = ColorUtils + 47;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = ICustomTabsService + 17;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 27;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService + 31;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        DateValidatorCallback dateValidatorCallback = (DateValidatorCallback) objArr[0];
        DateValid dateValid = (DateValid) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 41;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
            dateValidatorCallback.FlutterError(dateValid.isValidDate(), dateValid.getCalendarDate());
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
        dateValidatorCallback.FlutterError(dateValid.isValidDate(), dateValid.getCalendarDate());
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsService + 3;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 93;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = _BOUNDARY + 91;
        ICustomTabsService = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DateValidatorCallback dateValidatorCallback = (DateValidatorCallback) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 123;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dateValidatorCallback, "");
        dateValidatorCallback.ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService + 93;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private int ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 61;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 4;
        if (ArtificialStackFrames().getValidations().getSchedulerDate() != null) {
            int i5 = _BOUNDARY + 35;
            ICustomTabsService = i5 % 128;
            int i6 = i5 % 2;
        } else {
            int i7 = _BOUNDARY + 45;
            ICustomTabsService = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 4;
            }
            i4 = 3;
        }
        int i9 = ICustomTabsService + 65;
        _BOUNDARY = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 35 / 0;
        }
        return i4;
    }

    private List<List<String>> ICustomTabsCallback() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor da Aplicação", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Quantidade", String.valueOf(this.WakelockPlusApiCompanioncodec2)}));
        int i2 = ICustomTabsService + 79;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 25 / 0;
        }
        return arrayList;
    }

    private List<List<String>> _BOUNDARY() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        String strWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("Ativo");
        arrayList2.add(strWakelockPlusApiCompanionExternalSyntheticLambda1);
        arrayList.add(arrayList2);
        arrayList.addAll(ArtificialStackFrames().getPlusData());
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor da aplicação", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Quantidade", String.valueOf(this.WakelockPlusApiCompanioncodec2)}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data da aplicação", this.WakelockPlusApiCompanionExternalSyntheticLambda0}));
        int i2 = _BOUNDARY + 119;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 37;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            _CREATION().WakelockPlusApi();
            throw null;
        }
        _CREATION().WakelockPlusApi();
        int i3 = ICustomTabsService + 75;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void IsEnabledMessageCompanion(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 99;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessage(p0);
            int i3 = 4 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessage(p0);
        }
        int i4 = _BOUNDARY + 111;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final void IsEnabledMessage(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 111;
        _BOUNDARY = i2 % 128;
        SuitabilityAcceptRequest suitabilityAcceptRequest = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ArtificialStackFrames().getTreasuryOrder();
            suitabilityAcceptRequest.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        TreasuryOrderRequest treasuryOrder = ArtificialStackFrames().getTreasuryOrder();
        if (treasuryOrder != null) {
            treasuryOrder.setAssetValue(Double.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1));
        }
        TreasuryOrderRequest treasuryOrder2 = ArtificialStackFrames().getTreasuryOrder();
        if (treasuryOrder2 != null) {
            treasuryOrder2.setInitialDateOperation(this.ICustomTabsCallbackDefault ? KotlinExtensionsKt.ToggleMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0) : null);
        }
        TreasuryOrderRequest treasuryOrder3 = ArtificialStackFrames().getTreasuryOrder();
        if (treasuryOrder3 != null) {
            treasuryOrder3.setCodeBond(Integer.parseInt(WakelockPlusApiCompanioncodec2()));
        }
        TreasuryOrderRequest treasuryOrder4 = ArtificialStackFrames().getTreasuryOrder();
        if (treasuryOrder4 != null) {
            int i3 = ICustomTabsService + 85;
            _BOUNDARY = i3 % 128;
            if (i3 % 2 != 0) {
                treasuryOrder4.setQuantity(Double.valueOf(this.WakelockPlusApiCompanioncodec2));
                suitabilityAcceptRequest.hashCode();
                throw null;
            }
            treasuryOrder4.setQuantity(Double.valueOf(this.WakelockPlusApiCompanioncodec2));
        }
        TreasuryOrderRequest treasuryOrder5 = ArtificialStackFrames().getTreasuryOrder();
        if (treasuryOrder5 != null) {
            ArrayList<Key> arrayList = p0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Key) it.next()).getId());
                int i4 = ICustomTabsService + 89;
                _BOUNDARY = i4 % 128;
                int i5 = i4 % 2;
            }
            treasuryOrder5.setSignatureKeys(arrayList2);
        }
        TreasuryOrderRequest treasuryOrder6 = ArtificialStackFrames().getTreasuryOrder();
        if (treasuryOrder6 != null) {
            treasuryOrder6.setOrderTrackId(ArtificialStackFrames().getOrderTrackId());
        }
        if (this.ICustomTabsCallback.length() > 0) {
            int i6 = ICustomTabsService + 1;
            _BOUNDARY = i6 % 128;
            int i7 = i6 % 2;
            String type = ArtificialStackFrames().getValidations().getType();
            String str = type == null ? "" : type;
            String str2 = this.ICustomTabsCallback;
            ArrayList<Key> arrayList3 = p0;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator<T> it2 = arrayList3.iterator();
            while (!(!it2.hasNext())) {
                int i8 = _BOUNDARY + 117;
                ICustomTabsService = i8 % 128;
                int i9 = i8 % 2;
                arrayList4.add(((Key) it2.next()).getId());
            }
            suitabilityAcceptRequest = new SuitabilityAcceptRequest(str, str2, null, arrayList4, 4, null);
        }
        AcquisitionFlowContract.IView iView_CREATION = _CREATION();
        TreasuryOrderRequest treasuryOrder7 = ArtificialStackFrames().getTreasuryOrder();
        Intrinsics.checkNotNull(treasuryOrder7);
        iView_CREATION.ColorUtilsCompanion(treasuryOrder7, suitabilityAcceptRequest, this.ICustomTabsCallbackDefault);
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 89;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsService + 5;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest r3, br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter r4, br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest r5, boolean r6, java.lang.Boolean r7) {
        /*
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r3 == 0) goto L20
            int r0 = br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter._BOUNDARY
            int r0 = r0 + 109
            int r2 = r0 % 128
            br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter.ICustomTabsService = r2
            int r0 = r0 % r1
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L20
            r4.ColorUtils(r3, r5, r6)
            goto L2c
        L20:
            r4.IsEnabledMessageCompanion(r5, r6)
            int r3 = br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter.ICustomTabsService
            int r3 = r3 + 111
            int r4 = r3 % 128
            br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter._BOUNDARY = r4
            int r3 = r3 % r1
        L2c:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter.ColorUtils(br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest, br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest, boolean, java.lang.Boolean):kotlin.Unit");
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 35;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _BOUNDARY + 71;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 1;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
            IReporter iReporter = treasuryAcquisitionFlowPresenter.ToggleMessageCompanion;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
        IReporter iReporter2 = treasuryAcquisitionFlowPresenter.ToggleMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = _BOUNDARY + 37;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void IsEnabledMessage(final TreasuryOrderRequest p0, final SuitabilityAcceptRequest p1, final boolean p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Boolean> singleSubscribeOn = WakelockPlusApiCodec().ColorUtils().observeOn(this.WakelockPlusApi).subscribeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda17
            private static int IsEnabledMessage = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM284$r8$lambda$QMYlIsYU4ZgwzwMpUP00B9260 = TreasuryAcquisitionFlowPresenter.m284$r8$lambda$QMYlIsYU4ZgwzwMpUP00B9260(p1, this, p0, p2, (Boolean) obj);
                int i5 = ToggleMessageCompanion + 17;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitM284$r8$lambda$QMYlIsYU4ZgwzwMpUP00B9260;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 57;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.$r8$lambda$3J7OsbO5WG6rCVZdMeoEqvUXYvk(function1, obj);
                int i5 = ColorUtilsCompanion + 35;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter = this.ColorUtils;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return TreasuryAcquisitionFlowPresenter.m286$r8$lambda$USlPN3GgURogG2l4JXkutaX2OA(treasuryAcquisitionFlowPresenter, th);
                }
                TreasuryAcquisitionFlowPresenter.m286$r8$lambda$USlPN3GgURogG2l4JXkutaX2OA(treasuryAcquisitionFlowPresenter, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Disposable disposableSubscribe = singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda20
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 123;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.$r8$lambda$KqS0P5bQRbSeUfp3kuAiXJXhD4k(function12, obj);
                int i5 = IsEnabledMessage + 17;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.CoroutineDebuggingKt);
        int i2 = _BOUNDARY + 45;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtils(SuitabilityAcceptRequest p0, final TreasuryOrderRequest p1, final boolean p2) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.CoroutineDebuggingKt;
        Flowable<Integer> flowableSubscribeOn = WakelockPlusApiCodec().ColorUtils(p0).observeOn(this.WakelockPlusApi).subscribeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit$r8$lambda$nJ0KxVf_UuFH83ox10P9XUB2_x8;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unit$r8$lambda$nJ0KxVf_UuFH83ox10P9XUB2_x8 = TreasuryAcquisitionFlowPresenter.$r8$lambda$nJ0KxVf_UuFH83ox10P9XUB2_x8(this.ColorUtils, (Subscription) obj);
                    int i4 = 83 / 0;
                } else {
                    unit$r8$lambda$nJ0KxVf_UuFH83ox10P9XUB2_x8 = TreasuryAcquisitionFlowPresenter.$r8$lambda$nJ0KxVf_UuFH83ox10P9XUB2_x8(this.ColorUtils, (Subscription) obj);
                }
                int i5 = ColorUtilsCompanion + 71;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$nJ0KxVf_UuFH83ox10P9XUB2_x8;
            }
        };
        Flowable<Integer> flowableDoOnSubscribe = flowableSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.$r8$lambda$XtMXdl1hA3LUhSaYpnPFVWxDw34(function1, obj);
                int i5 = ColorUtils + 51;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$3bJ16pyHsn4Ged5moE3Texo_Nk0 = TreasuryAcquisitionFlowPresenter.$r8$lambda$3bJ16pyHsn4Ged5moE3Texo_Nk0(this.FlutterError, (Integer) obj);
                int i5 = IsEnabledMessageCompanion + 15;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 27 / 0;
                }
                return unit$r8$lambda$3bJ16pyHsn4Ged5moE3Texo_Nk0;
            }
        };
        Flowable<Integer> flowableDoOnError = flowableDoOnSubscribe.doOnNext(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.$r8$lambda$DcVxi5KmGrNvNc0FBmOcpotQLEM(function12, obj);
                int i5 = IsEnabledMessageCompanion + 59;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 35 / 0;
                }
            }
        }).doOnError(ICustomTabsCallbackDefault());
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$nZ6toonqTWRB7Uhwug9XVjBAA0k = TreasuryAcquisitionFlowPresenter.$r8$lambda$nZ6toonqTWRB7Uhwug9XVjBAA0k(this.IsEnabledMessage, p1, p2, (Integer) obj);
                int i5 = ColorUtils + 89;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit$r8$lambda$nZ6toonqTWRB7Uhwug9XVjBAA0k;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.$r8$lambda$Km37_9F_9kIZWqZdsmje_IRmDoc(function13, obj);
                int i5 = ColorUtilsCompanion + 13;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 11 / 0;
                }
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM280$r8$lambda$3oCCXKgRSkwDcPNW4dvYQL16_0 = TreasuryAcquisitionFlowPresenter.m280$r8$lambda$3oCCXKgRSkwDcPNW4dvYQL16_0(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessage + 93;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitM280$r8$lambda$3oCCXKgRSkwDcPNW4dvYQL16_0;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda16
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 67;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.m285$r8$lambda$SKWoLd2zMK0KpWZw1pR5_r6KcY(function14, obj);
                if (i4 != 0) {
                    int i5 = 56 / 0;
                }
            }
        }));
        int i2 = ICustomTabsService + 107;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 48 / 0;
        }
    }

    private static final Unit ColorUtils(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 27;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
        treasuryAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService + 73;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 15;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _BOUNDARY + 19;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 41;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
        treasuryAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService + 15;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 61;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 99;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _BOUNDARY + 31;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, TreasuryOrderRequest treasuryOrderRequest, boolean z, Integer num) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 59;
        ICustomTabsService = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
            Intrinsics.checkNotNullParameter(treasuryOrderRequest, "");
            Intrinsics.checkNotNull(num);
            KotlinExtensionsKt.IsEnabledMessage(num.intValue());
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(treasuryOrderRequest, "");
        Intrinsics.checkNotNull(num);
        if (KotlinExtensionsKt.IsEnabledMessage(num.intValue())) {
            treasuryAcquisitionFlowPresenter.IsEnabledMessage(treasuryOrderRequest, (SuitabilityAcceptRequest) null, z);
            int i3 = ICustomTabsService + 119;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
        } else if (!KotlinExtensionsKt.IsEnabledMessageCompanion(num.intValue())) {
            treasuryAcquisitionFlowPresenter._CREATION().ArtificialStackFrames();
            treasuryAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        } else {
            treasuryAcquisitionFlowPresenter._CREATION().ToggleMessageCompanion();
            treasuryAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 15;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    private static final Unit ColorUtils(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsService + 57;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
            treasuryAcquisitionFlowPresenter._CREATION().ArtificialStackFrames();
            treasuryAcquisitionFlowPresenter._CREATION().hideLoading();
            IReporter iReporter = treasuryAcquisitionFlowPresenter.ToggleMessageCompanion;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            unit = Unit.INSTANCE;
            int i3 = 81 / 0;
        } else {
            Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
            treasuryAcquisitionFlowPresenter._CREATION().ArtificialStackFrames();
            treasuryAcquisitionFlowPresenter._CREATION().hideLoading();
            IReporter iReporter2 = treasuryAcquisitionFlowPresenter.ToggleMessageCompanion;
            Intrinsics.checkNotNull(th);
            iReporter2.FlutterError(th);
            unit = Unit.INSTANCE;
        }
        int i4 = ICustomTabsService + 95;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(final TreasuryOrderRequest p0, final boolean p1) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.CoroutineDebuggingKt;
        Single<Pair<Boolean, Customer>> singleIsEnabledMessageCompanion = WakelockPlusApiCodec().IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean zM279$r8$lambda$2knk8X27DhtKXI9xF2uKis89Ck = TreasuryAcquisitionFlowPresenter.m279$r8$lambda$2knk8X27DhtKXI9xF2uKis89Ck((Pair) obj);
                if (i4 == 0) {
                    return Boolean.valueOf(zM279$r8$lambda$2knk8X27DhtKXI9xF2uKis89Ck);
                }
                Boolean.valueOf(zM279$r8$lambda$2knk8X27DhtKXI9xF2uKis89Ck);
                throw null;
            }
        };
        Single<Pair<Boolean, Customer>> single = singleIsEnabledMessageCompanion.filter(new Predicate() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda21
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                boolean z$r8$lambda$bfcwOMFi_aWZCoTfcXx2yKTx4Gs = TreasuryAcquisitionFlowPresenter.$r8$lambda$bfcwOMFi_aWZCoTfcXx2yKTx4Gs(function1, obj);
                int i5 = FlutterError + 89;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return z$r8$lambda$bfcwOMFi_aWZCoTfcXx2yKTx4Gs;
            }
        }).toSingle();
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 57;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceM288$r8$lambda$a0SOKdah_zswyVvzW3HK7qxBME = TreasuryAcquisitionFlowPresenter.m288$r8$lambda$a0SOKdah_zswyVvzW3HK7qxBME(this.IsEnabledMessageCompanion, p0, (Pair) obj);
                int i5 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceM288$r8$lambda$a0SOKdah_zswyVvzW3HK7qxBME;
            }
        };
        Single singleSubscribeOn = single.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda23
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasuryAcquisitionFlowPresenter.$r8$lambda$j454g_BBPHbVHUD8wsacwgSuYnc(function12, obj);
                    throw null;
                }
                SingleSource singleSource$r8$lambda$j454g_BBPHbVHUD8wsacwgSuYnc = TreasuryAcquisitionFlowPresenter.$r8$lambda$j454g_BBPHbVHUD8wsacwgSuYnc(function12, obj);
                int i4 = ColorUtils + 123;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleSource$r8$lambda$j454g_BBPHbVHUD8wsacwgSuYnc;
            }
        }).observeOn(this.WakelockPlusApi).subscribeOn(this.Messages_gKt);
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$oFMo_IIdX8oWLSFK_aqUrOmvNKI = TreasuryAcquisitionFlowPresenter.$r8$lambda$oFMo_IIdX8oWLSFK_aqUrOmvNKI(this.ColorUtils, (Disposable) obj);
                int i5 = IsEnabledMessageCompanion + 119;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$oFMo_IIdX8oWLSFK_aqUrOmvNKI;
                }
                throw null;
            }
        };
        Single singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda25
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.m287$r8$lambda$VyrRdQnRsbfPkvtNWHKf6Vxvg(function13, obj);
                int i5 = IsEnabledMessageCompanion + 125;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda26
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.$r8$lambda$m6ny_6Fs_pZeEQG18ZP17Ovhbj4(this.FlutterError);
                int i5 = ColorUtils + 77;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda27
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM281$r8$lambda$4VLz2HTPoe89kGGP6G6oYlnqls = TreasuryAcquisitionFlowPresenter.m281$r8$lambda$4VLz2HTPoe89kGGP6G6oYlnqls(this.ColorUtils, p0, p1, (Pair) obj);
                int i5 = FlutterError + 115;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitM281$r8$lambda$4VLz2HTPoe89kGGP6G6oYlnqls;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda28
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.$r8$lambda$bsZ0qfEKRdgKrPmyblTkfYmBIqg(function14, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter = this.IsEnabledMessage;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return TreasuryAcquisitionFlowPresenter.$r8$lambda$C25SmckSENVvhJgLzs_WJ0ROWJQ(treasuryAcquisitionFlowPresenter, th);
                }
                TreasuryAcquisitionFlowPresenter.$r8$lambda$C25SmckSENVvhJgLzs_WJ0ROWJQ(treasuryAcquisitionFlowPresenter, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TreasuryAcquisitionFlowPresenter.m282$r8$lambda$6PVmoLjrz8uhZR_iVlWBjqyGwQ(function15, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = _BOUNDARY + 99;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Pair pair = (Pair) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 25;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pair, "");
            ((Boolean) pair.getFirst()).booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pair, "");
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int i3 = ICustomTabsService + 43;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return Boolean.valueOf(zBooleanValue);
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 87;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return Boolean.valueOf(((Boolean) function1.invoke(obj)).booleanValue());
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ((Boolean) function1.invoke(obj)).booleanValue();
        throw null;
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 119;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ICustomTabsService + 17;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource ColorUtilsCompanion(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, TreasuryOrderRequest treasuryOrderRequest, Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 25;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(treasuryOrderRequest, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Single<Pair<Integer, CreateOrderGenericResponse>> singleColorUtils = treasuryAcquisitionFlowPresenter.WakelockPlusApiCodec().ColorUtils(treasuryOrderRequest, (Customer) pair.getSecond(), treasuryAcquisitionFlowPresenter.CoroutineDebuggingKt());
        int i4 = ICustomTabsService + 29;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 3;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService + 21;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 28 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter = (TreasuryAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService + 107;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
            treasuryAcquisitionFlowPresenter._CREATION().showLoading();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
        treasuryAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 9;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
            treasuryAcquisitionFlowPresenter._CREATION().hideLoadingNow();
            int i3 = 60 / 0;
        } else {
            Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
            treasuryAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        }
        int i4 = ICustomTabsService + 45;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 45;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 45 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ICustomTabsService + 89;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 73;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _BOUNDARY + 65;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter r10, br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest r11, boolean r12, kotlin.Pair r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter._BOUNDARY
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter.ICustomTabsService = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L2b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            java.lang.Object r1 = r13.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            boolean r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage(r1)
            r3 = 86
            int r3 = r3 / r2
            if (r1 == 0) goto L5a
            goto L41
        L2b:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            java.lang.Object r1 = r13.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            boolean r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage(r1)
            if (r1 == 0) goto L5a
        L41:
            int r1 = br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter._BOUNDARY
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter.ICustomTabsService = r2
            int r1 = r1 % r0
            br.com.xp.productoperations.acquisition.domain.model.OrderRequest r11 = (br.com.xp.productoperations.acquisition.domain.model.OrderRequest) r11
            java.lang.Object r13 = r13.getSecond()
            br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse r13 = (br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse) r13
            java.lang.String r13 = r13.getId()
            r10.IsEnabledMessage(r11, r12, r13)
            goto Lbb
        L5a:
            java.lang.Object r12 = r13.getFirst()
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            boolean r12 = br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r12)
            if (r12 == 0) goto L95
            java.util.List r11 = r11.getSignatureKeys()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            r12 = 3
            java.lang.Object[] r7 = new java.lang.Object[r12]
            r7[r2] = r10
            r10 = 1
            r7[r10] = r11
            r7[r0] = r13
            int r5 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r4 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r3 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r9 = com.google.android.gms.internal.location.zzct.ColorUtils()
            r6 = -1296298849(0xffffffffb2bc0c9f, float:-2.189182E-8)
            r8 = 1296298852(0x4d43f364, float:2.0546925E8)
            IsEnabledMessage(r3, r4, r5, r6, r7, r8, r9)
            goto Lbb
        L95:
            java.lang.Object r11 = r13.getFirst()
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            boolean r11 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r11)
            if (r11 == 0) goto Lac
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            r10.IsEnabledMessage(r13)
            goto Lbb
        Lac:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            r10.ColorUtils(r13)
            int r10 = br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter._BOUNDARY
            int r10 = r10 + 23
            int r11 = r10 % 128
            br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter.ICustomTabsService = r11
            int r10 = r10 % r0
        Lbb:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter.ColorUtilsCompanion(br.com.xp.productoperations.acquisition.presentation.treasury.TreasuryAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest, boolean, kotlin.Pair):kotlin.Unit");
    }

    private static final Unit IsEnabledMessage(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 101;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryAcquisitionFlowPresenter, "");
        IReporter iReporter = treasuryAcquisitionFlowPresenter.ToggleMessageCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        AcquisitionFlowContract.IView.DefaultImpls.showCreateOrderError$default(treasuryAcquisitionFlowPresenter._CREATION(), null, 1, null);
        treasuryAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService + 21;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final void IsEnabledMessage(OrderRequest p0, boolean p1, String p2) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        String strWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        ArrayList arrayList = new ArrayList();
        this.WakelockPlusApiCompanion.FlutterError(new ApprovalsAnswerResult.Success(p0.getSignatureKeys()));
        this._BOUNDARY = p1 ? CollectionsKt.listOf((Object[]) new EventStatus[]{new EventStatus("Solicitação", "Aplicação solicitada.", true), new EventStatus("Aplicação", "As aplicações solicitadas entre 9h30 e 18h serão processadas no próximo dia útil. Após às 18h, serão processadas em 2 dias úteis após a solicitação.", false)}) : CollectionsKt.listOf(new EventStatus("Aplicação", "As aplicações solicitadas entre 9h30 e 18h serão processadas no próximo dia útil. Após às 18h, serão processadas em 2 dias úteis após a solicitação.", false));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor da aplicação", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1))}));
        if (p1) {
            int i2 = _BOUNDARY + 1;
            ICustomTabsService = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data de agendamento", this.WakelockPlusApiCompanionExternalSyntheticLambda0}));
            int i4 = ICustomTabsService + 119;
            _BOUNDARY = i4 % 128;
            int i5 = i4 % 2;
            str = "Agendamento de aplicação realizado com sucesso.";
        } else {
            arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data da aplicação", this.WakelockPlusApiCompanionExternalSyntheticLambda0}));
            str = "Solicitação de aplicação realizada com sucesso.";
        }
        List<EventStatus> list = this._BOUNDARY;
        Intrinsics.checkNotNull(list);
        SuccessViewInfo successViewInfo = new SuccessViewInfo(str, strWakelockPlusApiCompanionExternalSyntheticLambda1, arrayList, list, "O recurso deve estar disponível em sua conta XP. Informamos que o valor da aplicação pode sofrer ajuste caso ocorra uma variação no preço do título na abertura do mercado.As informações sobre seu saldo e posição serão atualizadas após a efetivação da aplicação.");
        IsEnabledMessageCompanion(p2, ArtificialStackFrames());
        AcquisitionFlowContract.IView.DefaultImpls.showCreateOrderSuccess$default(_CREATION(), successViewInfo, OrderProductValidationKt.ColorUtilsCompanion(p0.getSignatureKeys()), null, 4, null);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter = (TreasuryAcquisitionFlowPresenter) objArr[0];
        List list = (List) objArr[1];
        Pair pair = (Pair) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(pair, "");
        treasuryAcquisitionFlowPresenter.WakelockPlusApiCompanion.FlutterError(new ApprovalsAnswerResult.Success(list));
        IReporter iReporter = treasuryAcquisitionFlowPresenter.ToggleMessageCompanion;
        String message = ((CreateOrderGenericResponse) pair.getSecond()).getMessage();
        String str = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde";
        if (message == null) {
            int i2 = _BOUNDARY + 103;
            ICustomTabsService = i2 % 128;
            int i3 = i2 % 2;
            message = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde";
        }
        StringBuilder sb = new StringBuilder("Partial Success - ");
        sb.append(message);
        iReporter.FlutterError(new TreasuryCreateOrderException(sb.toString(), ((Number) pair.getFirst()).intValue()));
        AcquisitionFlowContract.IView iView_CREATION = treasuryAcquisitionFlowPresenter._CREATION();
        String message2 = ((CreateOrderGenericResponse) pair.getSecond()).getMessage();
        if (message2 == null) {
            int i4 = _BOUNDARY + 97;
            ICustomTabsService = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str = message2;
        }
        iView_CREATION.Messages_gKt(str);
        return null;
    }

    private final void IsEnabledMessage(Pair<Integer, CreateOrderGenericResponse> p0) {
        int i = 2 % 2;
        this.ToggleMessageCompanion.FlutterError(new TreasuryCreateOrderException("Not Authorized - Digital Signature Error", p0.getFirst().intValue()));
        _CREATION().ToggleMessageCompanion();
        int i2 = ICustomTabsService + 45;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(Pair<Integer, CreateOrderGenericResponse> p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 1;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        IReporter iReporter = this.ToggleMessageCompanion;
        String message = p0.getSecond().getMessage();
        if (message == null) {
            int i4 = _BOUNDARY + 37;
            ICustomTabsService = i4 % 128;
            int i5 = i4 % 2;
            message = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde";
        }
        iReporter.FlutterError(new TreasuryCreateOrderException(message, p0.getFirst().intValue()));
        AcquisitionFlowContract.IView.DefaultImpls.showCreateOrderError$default(_CREATION(), null, 1, null);
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtils(boolean p0, double p1, ValuePickerListener p2) {
        Object[] objArr = {this, Boolean.valueOf(p0), Double.valueOf(p1), p2};
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), 1148900549, objArr, -1148900548, zzct.ColorUtils());
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ToggleMessageCompanion() {
        int iColorUtils = zzct.ColorUtils();
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, -403365222, new Object[]{this}, 403365229, zzct.ColorUtils());
    }

    private void FlutterError(List<String> p0, Pair<Integer, CreateOrderGenericResponse> p1) {
        int iColorUtils = zzct.ColorUtils();
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, -1296298849, new Object[]{this, p0, p1}, 1296298852, zzct.ColorUtils());
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(String p0, DateValidatorCallback p1) {
        int iColorUtils = zzct.ColorUtils();
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, 703677388, new Object[]{this, p0, p1}, -703677386, zzct.ColorUtils());
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final AcquisitionFlowContract.IView _CREATION() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 79;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        AcquisitionFlowContract.IView iView = this.IsEnabledMessage;
        int i5 = i3 + 33;
        ICustomTabsService = i5 % 128;
        int i6 = i5 % 2;
        return iView;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final OrderProductValidation ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 59;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final String WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 101;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final AcquisitionFlowContract.IInteractor WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 117;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final String WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 117;
        int i3 = i2 % 128;
        ICustomTabsService = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.IsEnabledMessageCompanion;
        int i4 = i3 + 33;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int iColorUtils = zzct.ColorUtils();
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, -799580801, new Object[]{function1, obj}, 799580811, zzct.ColorUtils());
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int iColorUtils = zzct.ColorUtils();
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, -179786816, new Object[]{function1, obj}, 179786822, zzct.ColorUtils());
    }

    private static final Unit IsEnabledMessageCompanion(DateValidatorCallback dateValidatorCallback) {
        Object[] objArr = {dateValidatorCallback};
        return (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), -1550963175, objArr, 1550963175, zzct.ColorUtils());
    }

    private static final Unit FlutterError(DateValidatorCallback dateValidatorCallback, DateValid dateValid) {
        Object[] objArr = {dateValidatorCallback, dateValid};
        return (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), 627170355, objArr, -627170347, zzct.ColorUtils());
    }

    private static final Unit IsEnabledMessageCompanion(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter) {
        Object[] objArr = {treasuryAcquisitionFlowPresenter};
        return (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), 803337271, objArr, -803337267, zzct.ColorUtils());
    }

    private static final boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return ((Boolean) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), 1969242175, objArr, -1969242170, zzct.ColorUtils())).booleanValue();
    }

    private static final boolean ColorUtilsCompanion(Pair pair) {
        Object[] objArr = {pair};
        return ((Boolean) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), -1201654596, objArr, 1201654605, zzct.ColorUtils())).booleanValue();
    }

    public static /* synthetic */ Unit $r8$lambda$oFMo_IIdX8oWLSFK_aqUrOmvNKI(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 23;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzct.ColorUtils();
        Unit unit = (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, 803337271, new Object[]{treasuryAcquisitionFlowPresenter}, -803337267, zzct.ColorUtils());
        int i4 = ICustomTabsService + 73;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$nZ6toonqTWRB7Uhwug9XVjBAA0k(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, TreasuryOrderRequest treasuryOrderRequest, boolean z, Integer num) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 71;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(treasuryAcquisitionFlowPresenter, treasuryOrderRequest, z, num);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(treasuryAcquisitionFlowPresenter, treasuryOrderRequest, z, num);
        int i3 = ICustomTabsService + 53;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$nJ0KxVf_UuFH83ox10P9XUB2_x8(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, Subscription subscription) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 91;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(treasuryAcquisitionFlowPresenter);
        int i4 = ICustomTabsService + 107;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit $r8$lambda$mtCWa_wY8K0kfZ7iJUnIqZHeBx4(DateValidatorCallback dateValidatorCallback, Subscription subscription) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 27;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(dateValidatorCallback);
        }
        ColorUtilsCompanion(dateValidatorCallback);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$m6ny_6Fs_pZeEQG18ZP17Ovhbj4(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 83;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(treasuryAcquisitionFlowPresenter);
        int i4 = _BOUNDARY + 115;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleSource $r8$lambda$j454g_BBPHbVHUD8wsacwgSuYnc(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 11;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ void $r8$lambda$bsZ0qfEKRdgKrPmyblTkfYmBIqg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 77;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = ICustomTabsService + 19;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean $r8$lambda$bfcwOMFi_aWZCoTfcXx2yKTx4Gs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 5;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzct.ColorUtils();
        boolean zBooleanValue = ((Boolean) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, 1969242175, new Object[]{function1, obj}, -1969242170, zzct.ColorUtils())).booleanValue();
        int i4 = _BOUNDARY + 51;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ void $r8$lambda$bcnGyamjiMqlVPXtlBOLls6Lz3Q(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 91;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = _BOUNDARY + 45;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 45 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$a0SOKdah_zswyVvzW3HK-7qxBME, reason: not valid java name */
    public static /* synthetic */ SingleSource m288$r8$lambda$a0SOKdah_zswyVvzW3HK7qxBME(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, TreasuryOrderRequest treasuryOrderRequest, Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 5;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(treasuryAcquisitionFlowPresenter, treasuryOrderRequest, pair);
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ void $r8$lambda$ZjGV2zYhBNhhxksoUJw5IUkMpXM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 65;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        int i4 = ICustomTabsService + 41;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$XtMXdl1hA3LUhSaYpnPFVWxDw34(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 61;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec(function1, obj);
        int i4 = _BOUNDARY + 97;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$VyrRdQ-nRsbfPkvtNWHKf6Vx-vg, reason: not valid java name */
    public static /* synthetic */ void m287$r8$lambda$VyrRdQnRsbfPkvtNWHKf6Vxvg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 121;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = _BOUNDARY + 5;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$USlPN3GgURogG2l4JXkut-aX2OA, reason: not valid java name */
    public static /* synthetic */ Unit m286$r8$lambda$USlPN3GgURogG2l4JXkutaX2OA(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 37;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasuryAcquisitionFlowPresenter, th);
        int i4 = ICustomTabsService + 23;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$SKWoLd2zMK0KpWZw1pR-5_r6KcY, reason: not valid java name */
    public static /* synthetic */ void m285$r8$lambda$SKWoLd2zMK0KpWZw1pR5_r6KcY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 27;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = zzct.ColorUtils();
            IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, -799580801, new Object[]{function1, obj}, 799580811, zzct.ColorUtils());
            throw null;
        }
        int iColorUtils2 = zzct.ColorUtils();
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils2, -799580801, new Object[]{function1, obj}, 799580811, zzct.ColorUtils());
        int i3 = ICustomTabsService + 119;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$QM-YlIsYU4ZgwzwMpUP00B-9260, reason: not valid java name */
    public static /* synthetic */ Unit m284$r8$lambda$QMYlIsYU4ZgwzwMpUP00B9260(SuitabilityAcceptRequest suitabilityAcceptRequest, TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, TreasuryOrderRequest treasuryOrderRequest, boolean z, Boolean bool) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 113;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(suitabilityAcceptRequest, treasuryAcquisitionFlowPresenter, treasuryOrderRequest, z, bool);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(suitabilityAcceptRequest, treasuryAcquisitionFlowPresenter, treasuryOrderRequest, z, bool);
        int i3 = ICustomTabsService + 111;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$KqS0P5bQRbSeUfp3kuAiXJXhD4k(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 107;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = _BOUNDARY + 45;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$Km37_9F_9kIZWqZdsmje_IRmDoc(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 59;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$DcVxi5KmGrNvNc0FBmOcpotQLEM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 99;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = zzct.ColorUtils();
            IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, -179786816, new Object[]{function1, obj}, 179786822, zzct.ColorUtils());
            int i3 = 74 / 0;
        } else {
            int iColorUtils2 = zzct.ColorUtils();
            IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils2, -179786816, new Object[]{function1, obj}, 179786822, zzct.ColorUtils());
        }
        int i4 = _BOUNDARY + 59;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$C25SmckSENVvhJgLzs_WJ0ROWJQ(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 99;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(treasuryAcquisitionFlowPresenter, th);
        int i4 = _BOUNDARY + 83;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$BarKLsGso5di6zhAXO4dTu_R0rU(DateValidatorCallback dateValidatorCallback, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 45;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {dateValidatorCallback};
            return (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), -1550963175, objArr, 1550963175, zzct.ColorUtils());
        }
        int iColorUtils = zzct.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$ASavUCsWFeFLzw45AF1vCGJ9qL8(DateValidatorCallback dateValidatorCallback, DateValid dateValid) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 115;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzct.ColorUtils();
        Unit unit = (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, 627170355, new Object[]{dateValidatorCallback, dateValid}, -627170347, zzct.ColorUtils());
        int i4 = ICustomTabsService + 15;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$9KEaQhR5g6rboNt-CHiJ0x3f5hg, reason: not valid java name */
    public static /* synthetic */ void m283$r8$lambda$9KEaQhR5g6rboNtCHiJ0x3f5hg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 113;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$6PV-moLjrz8uhZR_iVlWBjqyGwQ, reason: not valid java name */
    public static /* synthetic */ void m282$r8$lambda$6PVmoLjrz8uhZR_iVlWBjqyGwQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 47;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = _BOUNDARY + 51;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$4VLz2HTPoe89kGGP6G6oYlnql-s, reason: not valid java name */
    public static /* synthetic */ Unit m281$r8$lambda$4VLz2HTPoe89kGGP6G6oYlnqls(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, TreasuryOrderRequest treasuryOrderRequest, boolean z, Pair pair) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 101;
        ICustomTabsService = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(treasuryAcquisitionFlowPresenter, treasuryOrderRequest, z, pair);
        int i4 = ICustomTabsService + 81;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$3oC-CXKgRSkwDcPNW4dvYQL16_0, reason: not valid java name */
    public static /* synthetic */ Unit m280$r8$lambda$3oCCXKgRSkwDcPNW4dvYQL16_0(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 41;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(treasuryAcquisitionFlowPresenter, th);
        }
        ColorUtils(treasuryAcquisitionFlowPresenter, th);
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$3bJ16pyHsn4Ged5moE3Texo_Nk0(TreasuryAcquisitionFlowPresenter treasuryAcquisitionFlowPresenter, Integer num) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 57;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(treasuryAcquisitionFlowPresenter);
        }
        IsEnabledMessage(treasuryAcquisitionFlowPresenter);
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$3J7OsbO5WG6rCVZdMeoEqvUXYvk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 45;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = ICustomTabsService + 105;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$2knk8X27DhtKXI9xF2u-Kis89Ck, reason: not valid java name */
    public static /* synthetic */ boolean m279$r8$lambda$2knk8X27DhtKXI9xF2uKis89Ck(Pair pair) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 71;
        ICustomTabsService = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = zzct.ColorUtils();
            ((Boolean) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, -1201654596, new Object[]{pair}, 1201654605, zzct.ColorUtils())).booleanValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iColorUtils2 = zzct.ColorUtils();
        boolean zBooleanValue = ((Boolean) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils2, -1201654596, new Object[]{pair}, 1201654605, zzct.ColorUtils())).booleanValue();
        int i3 = ICustomTabsService + 99;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return zBooleanValue;
    }
}
