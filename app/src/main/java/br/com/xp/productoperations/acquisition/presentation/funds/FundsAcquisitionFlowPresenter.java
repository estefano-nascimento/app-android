package br.com.xp.productoperations.acquisition.presentation.funds;

import br.com.xp.base.SignatureKeys;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.exception.FundsCreateOrderException;
import br.com.xp.productoperations.acquisition.domain.model.AcquisitionType;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.MaximalPosition;
import br.com.xp.productoperations.acquisition.domain.model.ModalityValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.TermItem;
import br.com.xp.productoperations.acquisition.domain.model.Validations;
import br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.productoperations.terms.domain.model.AcceptTerm;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.analytics.AnalyticsCache;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.google.crypto.tink.jwt.JwtHmacParameters;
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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 X2\u00020\u0001:\u0001XBq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ'\u0010!\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010#J\u0017\u0010!\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010$J\u0017\u0010%\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010'J\u0017\u0010!\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010&J%\u0010\u001e\u001a\u00020\u001b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010\u0005\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\u001e\u0010*J\u001f\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\u001e\u0010,J\u000f\u0010-\u001a\u00020\u001bH\u0016¢\u0006\u0004\b-\u0010\u001dJ\u000f\u0010.\u001a\u00020\u001bH\u0002¢\u0006\u0004\b.\u0010\u001dJ\u000f\u0010/\u001a\u00020\u001bH\u0016¢\u0006\u0004\b/\u0010\u001dJ\u0017\u00100\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010$J\u001d\u00100\u001a\u00020\u001b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020201H\u0016¢\u0006\u0004\b0\u00103J3\u00106\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u0002042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u0001052\u0006\u0010\b\u001a\u00020\u001fH\u0016¢\u0006\u0004\b6\u00107J'\u0010!\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u00108J1\u00100\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u0002052\u0006\u0010\u0005\u001a\u0002042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u001fH\u0002¢\u0006\u0004\b0\u00109J\u001f\u00106\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u001fH\u0002¢\u0006\u0004\b6\u0010:J'\u00100\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020;2\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010<J#\u0010\u001e\u001a\u00020\u001b2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020>0=H\u0002¢\u0006\u0004\b\u001e\u0010?J#\u00100\u001a\u00020\u001b2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020>0=H\u0002¢\u0006\u0004\b0\u0010?R\u001a\u0010\u001e\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001c\u00106\u001a\u00020\u00048\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b-\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010!\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001a\u00100\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b6\u0010H\u001a\u0004\b@\u0010JR\u001a\u0010\u001c\u001a\u00020\t8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b%\u0010K\u001a\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010-\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bP\u0010OR\u0018\u0010N\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u0010HR\u0016\u0010%\u001a\u00020\u00118\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001c\u0010QR\u0014\u0010G\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010RR\u0014\u0010I\u001a\u00020\u00158\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bI\u0010SR\u0016\u0010E\u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bL\u0010TR\u0018\u0010/\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010UR\u0014\u0010@\u001a\u00020V8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u0010W"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/funds/FundsAcquisitionFlowPresenter;", "Lbr/com/xp/productoperations/acquisition/presentation/QuantityAcquisitionFlowPresenter;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "p0", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "p1", "", "p2", "p3", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "p4", "Lio/reactivex/Scheduler;", "p5", "p6", "p7", "", "p8", "", "p9", "Ljava/text/SimpleDateFormat;", "p10", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p11", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;", "p12", "<init>", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Ljava/lang/String;IDLjava/text/SimpleDateFormat;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;)V", "", "IsEnabledMessageCompanion", "()V", "FlutterError", "", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "ColorUtils", "(ZDLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "(D)V", "(Ljava/lang/String;)V", "Messages_gKt", "(Z)V", "(I)V", "", "Lbr/com/xp/productoperations/acquisition/domain/model/TermItem;", "(Ljava/util/List;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/Validations;", "(Lbr/com/xp/productoperations/acquisition/domain/model/Validations;Z)V", "ToggleMessageCompanion", "ICustomTabsServiceStub", "WakelockPlusApiCompanionExternalSyntheticLambda0", "IsEnabledMessage", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "(Ljava/util/ArrayList;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "ColorUtilsCompanion", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Ljava/lang/String;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Ljava/lang/String;Z)V", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Ljava/lang/String;Z)V", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;ZLjava/lang/String;)V", "Lkotlin/Pair;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "(Lkotlin/Pair;)V", "WakelockPlusApiCompanioncodec2", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "_CREATION", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "ArtificialStackFrames", "()Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "WakelockPlusApi", "Ljava/lang/String;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Ljava/lang/String;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "WakelockPlusApiCodec", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "WakelockPlusApiCompanion", "Lio/reactivex/Scheduler;", "ToggleMessage", "D", "Ljava/text/SimpleDateFormat;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Z", "Ljava/lang/Integer;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FundsAcquisitionFlowPresenter extends QuantityAcquisitionFlowPresenter {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallback = 0;
    private static int _BOUNDARY = 1;
    private static int _CREATION = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Integer WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SimpleDateFormat WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public double Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private OrderProductValidation ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private String WakelockPlusApiCompanion;
    private final IReporter WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IView FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = i7 | i6;
        int i9 = (~i8) | (~(i7 | i4));
        int i10 = (~((~i4) | i7 | (~i6))) | (~(i | i6));
        int i11 = i + i6 + i3 + ((-540997959) * i5) + (162607451 * i2);
        int i12 = i11 * i11;
        int i13 = ((-612843245) * i) + 1723858944 + (1667710703 * i6) + (i9 * (-1007206674)) + (1007206674 * i8) + ((-1007206674) * i10) + ((-1620049920) * i3) + ((-672137216) * i5) + (483393536 * i2) + (377683968 * i12);
        int i14 = (i * 228155117) + 240245784 + (i6 * 228155665) + (i9 * 274) + (i8 * (-274)) + (i10 * 274) + (i3 * 228155391) + (i5 * (-329950905)) + (i2 * (-2026639707)) + (i12 * 159186944);
        switch (i13 + (i14 * i14 * (-1451425792))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i15 = 2 % 2;
                int i16 = _CREATION + 73;
                ArtificialStackFrames = i16 % 128;
                int i17 = i16 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(obj, "");
                boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
                int i18 = _CREATION + 59;
                ArtificialStackFrames = i18 % 128;
                int i19 = i18 % 2;
                return Boolean.valueOf(zBooleanValue);
            case 10:
                return WakelockPlusApiCompanion(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundsAcquisitionFlowPresenter(AcquisitionFlowContract.IView iView, OrderProductValidation orderProductValidation, String str, String str2, AcquisitionFlowContract.IInteractor iInteractor, Scheduler scheduler, Scheduler scheduler2, String str3, int i, double d, SimpleDateFormat simpleDateFormat, IReporter iReporter, AnalyticsCache analyticsCache) {
        boolean z;
        super(iView, str, i, str2, orderProductValidation, iInteractor, d, analyticsCache);
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(analyticsCache, "");
        this.FlutterError = iView;
        this.ColorUtilsCompanion = orderProductValidation;
        this.ColorUtils = str;
        this.IsEnabledMessage = str2;
        this.IsEnabledMessageCompanion = iInteractor;
        this.ToggleMessage = scheduler;
        this.ToggleMessageCompanion = scheduler2;
        this.WakelockPlusApiCompanion = str3;
        this.Messages_gKt = d;
        this.WakelockPlusApi = simpleDateFormat;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iReporter;
        if (ArtificialStackFrames().getValidations().getAcquisitionTypeEnum() == AcquisitionType.QUANTITY_FUNDS) {
            int i2 = ArtificialStackFrames + 93;
            _CREATION = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            z = true;
        } else {
            z = false;
        }
        FlutterError(z);
        this.WakelockPlusApiCompanioncodec2 = new CompositeDisposable();
        int i4 = _CREATION + 97;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void IsEnabledMessageCompanion() throws ParseException {
        int i = 2 % 2;
        int i2 = _CREATION + 87;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.IsEnabledMessageCompanion();
        String str = this.WakelockPlusApiCompanion;
        if (str == null) {
            this.WakelockPlusApiCompanion = ArtificialStackFrames().getValidations().getSchedulerDate();
            int i4 = _CREATION + 79;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 29 / 0;
                return;
            }
            return;
        }
        Date date = this.WakelockPlusApi.parse(str);
        Object obj = null;
        if (!date.after(Calendar.getInstance().getTime())) {
            this.WakelockPlusApiCompanion = null;
            return;
        }
        int i6 = ArtificialStackFrames + 13;
        _CREATION = i6 % 128;
        if (i6 % 2 != 0) {
            this.WakelockPlusApiCompanion = this.WakelockPlusApi.format(date);
        } else {
            this.WakelockPlusApiCompanion = this.WakelockPlusApi.format(date);
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            ArtificialStackFrames().getValidations().getDigitalAccountMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String digitalAccountMessage = ArtificialStackFrames().getValidations().getDigitalAccountMessage();
        if (digitalAccountMessage == null) {
            _CREATION().IsEnabledMessage(ArtificialStackFrames(), this.Messages_gKt, "Valor da aplicação", (float[]) null);
            return;
        }
        _CREATION().ColorUtils(digitalAccountMessage);
        int i3 = _CREATION + 67;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtils(boolean p0, double p1, ValuePickerListener p2) {
        boolean z;
        int i = 2 % 2;
        int i2 = _CREATION + 43;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p2, "");
            ICustomTabsServiceDefault();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p2, "");
        if (ICustomTabsServiceDefault()) {
            super.ColorUtils(p0, p1, p2);
            return;
        }
        Double minimalInitialInvestment = ArtificialStackFrames().getValidations().getMinimalInitialInvestment();
        boolean z2 = p1 < (minimalInitialInvestment != null ? minimalInitialInvestment.doubleValue() : 0.0d);
        MaximalPosition maximalPosition = ArtificialStackFrames().getValidations().getMaximalPosition();
        if (maximalPosition != null && p1 > maximalPosition.getInvestmentAvailable()) {
            z = true;
        } else {
            int i3 = ArtificialStackFrames + 21;
            _CREATION = i3 % 128;
            int i4 = i3 % 2;
            z = false;
        }
        MaximalPosition maximalPosition2 = ArtificialStackFrames().getValidations().getMaximalPosition();
        String msgPosition = maximalPosition2 != null ? maximalPosition2.getMsgPosition() : null;
        if (msgPosition == null) {
            msgPosition = "";
        }
        if (p1 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            if (z2) {
                ValuePickerListener.DefaultImpls.FlutterError$default(p2, "Valor menor que aplicação mínima", false, 2, null);
                return;
            }
            if (z) {
                ValuePickerListener.DefaultImpls.FlutterError$default(p2, msgPosition, false, 2, null);
                return;
            }
            if (!z2 && !(!p0)) {
                int i5 = ArtificialStackFrames + 13;
                _CREATION = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
                if (!z) {
                    p2.ColorUtils();
                    return;
                }
            }
        }
        ValuePickerListener.DefaultImpls.FlutterError$default(p2, "", false, 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r4 = br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(java.lang.Double.valueOf(r4));
        r5 = new java.util.ArrayList();
        r5.add("Valor da Aplicação");
        r5.add(r4);
        _CREATION().IsEnabledMessage(new br.com.xp.productoperations.acquisition.domain.model.FooterInfo(kotlin.collections.CollectionsKt.listOf(r5)), 3, r3.WakelockPlusApiCompanion, "Resumo da aplicação");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (ICustomTabsServiceDefault() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        if (ICustomTabsServiceDefault() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        super.FlutterError(r4);
        r4 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames + 109;
        br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r4 % 128;
        r4 = r4 % 2;
     */
    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(double r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1c
            r3.IsEnabledMessage(r4)
            boolean r1 = r3.ICustomTabsServiceDefault()
            r2 = 96
            int r2 = r2 / 0
            if (r1 == 0) goto L32
            goto L25
        L1c:
            r3.IsEnabledMessage(r4)
            boolean r1 = r3.ICustomTabsServiceDefault()
            if (r1 == 0) goto L32
        L25:
            super.FlutterError(r4)
            int r4 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r4 = r4 + 109
            int r5 = r4 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r5
            int r4 = r4 % r0
            return
        L32:
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            java.lang.String r4 = br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r4)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r5 = (java.util.List) r5
            java.lang.String r0 = "Valor da Aplicação"
            r5.add(r0)
            r5.add(r4)
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r4 = r3._CREATION()
            br.com.xp.productoperations.acquisition.domain.model.FooterInfo r0 = new br.com.xp.productoperations.acquisition.domain.model.FooterInfo
            java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r5)
            r0.<init>(r5)
            java.lang.String r5 = r3.WakelockPlusApiCompanion
            r1 = 3
            java.lang.String r2 = "Resumo da aplicação"
            r4.IsEnabledMessage(r0, r1, r5, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.FlutterError(double):void");
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 115;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ICustomTabsServiceDefault();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (!ICustomTabsServiceDefault()) {
            FlutterError(p0);
            Messages_gKt(true);
            return;
        }
        List<ModalityValidation> modality = ArtificialStackFrames().getValidations().getModality();
        if (modality == null || modality.isEmpty()) {
            super.ColorUtils(p0);
            return;
        }
        int i3 = ArtificialStackFrames + 97;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        FlutterError(p0);
        AcquisitionFlowContract.IView iView_CREATION = _CREATION();
        List<ModalityValidation> modality2 = ArtificialStackFrames().getValidations().getModality();
        Intrinsics.checkNotNull(modality2);
        iView_CREATION.IsEnabledMessage(modality2);
    }

    private final void Messages_gKt(boolean p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Validations validations = ArtificialStackFrames().getValidations();
        List<TermItem> terms = validations.getTerms();
        if (terms == null || terms.isEmpty()) {
            Object[] objArr = {this, validations, Boolean.valueOf(p0)};
            ColorUtils(-462037374, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 462037380, objArr);
            int i4 = ArtificialStackFrames + 89;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        int i6 = _CREATION + 37;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 == 0) {
            FlutterError(validations.getTerms(), p0);
            return;
        }
        FlutterError(validations.getTerms(), p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 7;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Integer.valueOf(p0);
        super.IsEnabledMessage(true);
        int i4 = _CREATION + 73;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Boolean boolIsFip;
        FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter = (FundsAcquisitionFlowPresenter) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        AcquisitionFlowContract.IView iView_CREATION = fundsAcquisitionFlowPresenter._CREATION();
        InvestmentSummary investmentSummary = new InvestmentSummary(fundsAcquisitionFlowPresenter.ICustomTabsCallback());
        AcquisitionFlowContract.IInteractor iInteractorWakelockPlusApiCodec = fundsAcquisitionFlowPresenter.WakelockPlusApiCodec();
        FundsOrderRequest fundsOrder = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getFundsOrder();
        if (fundsOrder != null) {
            boolIsFip = fundsOrder.isFip();
            int i2 = ArtificialStackFrames + 103;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
        } else {
            int i4 = ArtificialStackFrames + 25;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            boolIsFip = null;
        }
        AcquisitionFlowContract.IView.DefaultImpls.inflateApplicationSummaryFragment$default(iView_CREATION, investmentSummary, zBooleanValue, "Resumo da aplicação", null, iInteractorWakelockPlusApiCodec.IsEnabledMessageCompanion(boolIsFip), 8, null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(java.util.List<br.com.xp.productoperations.acquisition.domain.model.TermItem> r11, boolean r12) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            int r1 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames = r2
            int r1 = r1 % r0
        L12:
            boolean r1 = r11.hasNext()
            r2 = 1
            if (r1 == 0) goto L31
            java.lang.Object r1 = r11.next()
            r3 = r1
            br.com.xp.productoperations.acquisition.domain.model.TermItem r3 = (br.com.xp.productoperations.acquisition.domain.model.TermItem) r3
            boolean r3 = r3.getChecked()
            r3 = r3 ^ r2
            if (r3 == 0) goto L12
            int r11 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r11 = r11 + 51
            int r3 = r11 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r3
            int r11 = r11 % r0
            goto L32
        L31:
            r1 = 0
        L32:
            br.com.xp.productoperations.acquisition.domain.model.TermItem r1 = (br.com.xp.productoperations.acquisition.domain.model.TermItem) r1
            r11 = 0
            if (r1 == 0) goto L96
            int r12 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r12 = r12 + 113
            int r2 = r12 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r2
            int r12 = r12 % r0
            if (r12 != 0) goto L50
            java.lang.String r12 = r1.getUri()
            boolean r12 = br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r12)
            r2 = 42
            int r2 = r2 / r11
            if (r12 == 0) goto L7b
            goto L5a
        L50:
            java.lang.String r11 = r1.getUri()
            boolean r11 = br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r11)
            if (r11 == 0) goto L7b
        L5a:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r11 = r10._CREATION()
            java.lang.String r12 = r1.getUri()
            if (r12 != 0) goto L66
            java.lang.String r12 = ""
        L66:
            java.lang.String r2 = r1.getKey()
            java.lang.String r1 = r1.getTitle()
            r11.IsEnabledMessageCompanion(r12, r2, r1)
            int r11 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r11 = r11 + 29
            int r12 = r11 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r12
            int r11 = r11 % r0
            goto L8e
        L7b:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r11 = r10._CREATION()
            java.lang.String r12 = r1.getPdf()
            java.lang.String r0 = r1.getKey()
            java.lang.String r1 = r1.getTitle()
            r11.ColorUtils(r12, r0, r1)
        L8e:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r11 = r10._CREATION()
            r11.IsEnabledMessageCompanion()
            return
        L96:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r11] = r10
            r9[r2] = r12
            int r6 = com.google.crypto.tink.jwt.JwtHmacParameters.Builder.ColorUtils()
            int r5 = com.google.crypto.tink.jwt.JwtHmacParameters.Builder.ColorUtils()
            int r7 = com.google.crypto.tink.jwt.JwtHmacParameters.Builder.ColorUtils()
            int r4 = com.google.crypto.tink.jwt.JwtHmacParameters.Builder.ColorUtils()
            r3 = -358761144(0xffffffffea9dbd48, float:-9.53476E25)
            r8 = 358761154(0x156242c2, float:4.5693E-26)
            ColorUtils(r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.FlutterError(java.util.List, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessage(java.lang.Object[] r14) {
        /*
            r0 = 0
            r1 = r14[r0]
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter r1 = (br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter) r1
            r2 = 1
            r3 = r14[r2]
            br.com.xp.productoperations.acquisition.domain.model.Validations r3 = (br.com.xp.productoperations.acquisition.domain.model.Validations) r3
            r4 = 2
            r14 = r14[r4]
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            int r5 = r4 % r4
            int r5 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r5 = r5 + 5
            int r6 = r5 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r6
            int r5 = r5 % r4
            java.lang.Boolean r5 = r3.getContractOfAdherence()
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            r6 = 0
            if (r5 == 0) goto L53
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r14 = r1._CREATION()
            java.lang.Integer r0 = r3.getCode()
            if (r0 == 0) goto L44
            int r2 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION
            int r2 = r2 + 23
            int r3 = r2 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames = r3
            int r2 = r2 % r4
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L46
        L44:
            java.lang.String r0 = ""
        L46:
            java.lang.String r2 = "Termo de adesão e ciência de risco"
            r14.ColorUtils(r0, r2)
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r14 = r1._CREATION()
            r14.IsEnabledMessageCompanion()
            return r6
        L53:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            java.lang.Object[] r13 = new java.lang.Object[r4]
            r13[r0] = r1
            r13[r2] = r14
            int r10 = com.google.crypto.tink.jwt.JwtHmacParameters.Builder.ColorUtils()
            int r9 = com.google.crypto.tink.jwt.JwtHmacParameters.Builder.ColorUtils()
            int r11 = com.google.crypto.tink.jwt.JwtHmacParameters.Builder.ColorUtils()
            int r8 = com.google.crypto.tink.jwt.JwtHmacParameters.Builder.ColorUtils()
            r7 = -358761144(0xffffffffea9dbd48, float:-9.53476E25)
            r12 = 358761154(0x156242c2, float:4.5693E-26)
            ColorUtils(r7, r8, r9, r10, r11, r12, r13)
            int r14 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION
            int r14 = r14 + 113
            int r0 = r14 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames = r0
            int r14 = r14 % r4
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ToggleMessage(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r1 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        r3 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames + 1;
        br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        if ((r3 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        if (r1.isEmpty() == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        _CREATION().ColorUtilsCompanion("SuitabilityFragment");
        r1 = _CREATION();
        r2 = ArtificialStackFrames().getValidations().getModality();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r2);
        r1.IsEnabledMessage(r2);
        r1 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION + 25;
        br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
    
        r1.isEmpty();
        r0 = null;
        r0.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
    
        ICustomTabsServiceStub();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
    
        ICustomTabsServiceStub();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
    
        if (ICustomTabsServiceDefault() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if ((!ICustomTabsServiceDefault()) != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        r1 = ArtificialStackFrames().getValidations().getModality();
     */
    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ToggleMessageCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 == 0) goto L1a
            boolean r1 = r4.ICustomTabsServiceDefault()
            r3 = 11
            int r3 = r3 / 0
            if (r1 == 0) goto L77
            goto L21
        L1a:
            boolean r1 = r4.ICustomTabsServiceDefault()
            r1 = r1 ^ r2
            if (r1 == r2) goto L77
        L21:
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r1 = r4.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.model.Validations r1 = r1.getValidations()
            java.util.List r1 = r1.getModality()
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L73
            int r3 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r3 = r3 + r2
            int r2 = r3 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r2
            int r3 = r3 % r0
            if (r3 == 0) goto L6b
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L42
            goto L73
        L42:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r1 = r4._CREATION()
            java.lang.String r2 = "SuitabilityFragment"
            r1.ColorUtilsCompanion(r2)
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r1 = r4._CREATION()
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r2 = r4.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.model.Validations r2 = r2.getValidations()
            java.util.List r2 = r2.getModality()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r1.IsEnabledMessage(r2)
            int r1 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames = r2
            int r1 = r1 % r0
            return
        L6b:
            r1.isEmpty()
            r0 = 0
            r0.hashCode()
            throw r0
        L73:
            r4.ICustomTabsServiceStub()
            return
        L77:
            r4.ICustomTabsServiceStub()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ToggleMessageCompanion():void");
    }

    private final void ICustomTabsServiceStub() {
        int i = 2 % 2;
        int i2 = _CREATION + 123;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt(true);
        } else {
            Messages_gKt(false);
        }
        _CREATION().ColorUtilsCompanion("SuitabilityFragment");
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        Boolean boolIsFip;
        int i = 2 % 2;
        this.ArtificialStackFrames = true;
        List<List<String>> listICustomTabsCallback = ICustomTabsCallback();
        AcquisitionFlowContract.IView iView_CREATION = _CREATION();
        InvestmentSummary investmentSummary = new InvestmentSummary(listICustomTabsCallback);
        AcquisitionFlowContract.IInteractor iInteractorWakelockPlusApiCodec = WakelockPlusApiCodec();
        FundsOrderRequest fundsOrder = ArtificialStackFrames().getFundsOrder();
        if (fundsOrder != null) {
            int i2 = _CREATION + 15;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            boolIsFip = fundsOrder.isFip();
        } else {
            boolIsFip = null;
        }
        AcquisitionFlowContract.IView.DefaultImpls.inflateApplicationSummaryFragment$default(iView_CREATION, investmentSummary, false, "Resumo da aplicação", null, iInteractorWakelockPlusApiCodec.IsEnabledMessageCompanion(boolIsFip), 10, null);
        int i4 = _CREATION + 123;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String strICustomTabsCallbackStub;
        SuitabilityAcceptRequest suitabilityAcceptRequest;
        String str;
        String strToggleMessage;
        FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter = (FundsAcquisitionFlowPresenter) objArr[0];
        ArrayList arrayList = (ArrayList) objArr[1];
        int i = 2 % 2;
        String str2 = "";
        Intrinsics.checkNotNullParameter(arrayList, "");
        Object obj = null;
        if (fundsAcquisitionFlowPresenter.ICustomTabsService_Parcel()) {
            int i2 = _CREATION + 25;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            strICustomTabsCallbackStub = fundsAcquisitionFlowPresenter.ICustomTabsCallbackStub();
        } else {
            strICustomTabsCallbackStub = null;
        }
        FundsOrderRequest fundsOrder = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getFundsOrder();
        if (fundsOrder != null) {
            fundsOrder.setValue(Double.valueOf(fundsAcquisitionFlowPresenter.ICustomTabsCallbackStubProxy()));
        }
        FundsOrderRequest fundsOrder2 = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getFundsOrder();
        if (fundsOrder2 != null) {
            int i4 = _CREATION;
            int i5 = i4 + 47;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            if (strICustomTabsCallbackStub != null) {
                int i7 = i4 + 81;
                ArtificialStackFrames = i7 % 128;
                int i8 = i7 % 2;
                strToggleMessage = KotlinExtensionsKt.ToggleMessage(strICustomTabsCallbackStub);
            } else {
                strToggleMessage = null;
            }
            fundsOrder2.setScheduleDate(strToggleMessage);
        }
        FundsOrderRequest fundsOrder3 = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getFundsOrder();
        if (fundsOrder3 != null) {
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((Key) it.next()).getId());
            }
            fundsOrder3.setSignatureKeys(arrayList3);
        }
        FundsOrderRequest fundsOrder4 = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getFundsOrder();
        if (fundsOrder4 != null) {
            int i9 = _CREATION + 119;
            ArtificialStackFrames = i9 % 128;
            int i10 = i9 % 2;
            fundsOrder4.setOrderTrackId(fundsAcquisitionFlowPresenter.ArtificialStackFrames().getOrderTrackId());
        }
        FundsOrderRequest fundsOrder5 = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getFundsOrder();
        if (fundsOrder5 != null) {
            int i11 = _CREATION + 17;
            ArtificialStackFrames = i11 % 128;
            if (i11 % 2 != 0) {
                fundsOrder5.setModality(fundsAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0);
                obj.hashCode();
                throw null;
            }
            fundsOrder5.setModality(fundsAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        FundsOrderRequest fundsOrder6 = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getFundsOrder();
        if (fundsOrder6 != null) {
            int i12 = _CREATION + 69;
            ArtificialStackFrames = i12 % 128;
            int i13 = i12 % 2;
            fundsOrder6.setQuantity(Integer.valueOf(fundsAcquisitionFlowPresenter._BOUNDARY()));
        }
        FundsOrderRequest fundsOrder7 = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getFundsOrder();
        if (fundsOrder7 != null) {
            fundsOrder7.setNewQuantity(Integer.valueOf(fundsAcquisitionFlowPresenter._BOUNDARY()));
        }
        if (fundsAcquisitionFlowPresenter.ICustomTabsService().length() > 0) {
            String type = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getValidations().getType();
            if (type == null) {
                int i14 = _CREATION + 63;
                ArtificialStackFrames = i14 % 128;
                int i15 = i14 % 2;
                str = "";
            } else {
                str = type;
            }
            String strICustomTabsService = fundsAcquisitionFlowPresenter.ICustomTabsService();
            ArrayList arrayList4 = arrayList;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                int i16 = _CREATION + 31;
                ArtificialStackFrames = i16 % 128;
                if (i16 % 2 != 0) {
                    arrayList5.add(((Key) it2.next()).getId());
                    obj.hashCode();
                    throw null;
                }
                arrayList5.add(((Key) it2.next()).getId());
            }
            suitabilityAcceptRequest = new SuitabilityAcceptRequest(str, strICustomTabsService, null, arrayList5, 4, null);
        } else {
            suitabilityAcceptRequest = null;
        }
        if (fundsAcquisitionFlowPresenter.ArtificialStackFrames) {
            Integer code = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getValidations().getCode();
            if (code != null) {
                int i17 = ArtificialStackFrames + 17;
                _CREATION = i17 % 128;
                int i18 = i17 % 2;
                String string = code.toString();
                if (string != null) {
                    str2 = string;
                }
            }
        } else {
            str2 = null;
        }
        AcquisitionFlowContract.IView iView_CREATION = fundsAcquisitionFlowPresenter._CREATION();
        FundsOrderRequest fundsOrder8 = fundsAcquisitionFlowPresenter.ArtificialStackFrames().getFundsOrder();
        Intrinsics.checkNotNull(fundsOrder8);
        iView_CREATION.ColorUtilsCompanion(fundsOrder8, str2, suitabilityAcceptRequest, fundsAcquisitionFlowPresenter.ICustomTabsService_Parcel());
        return null;
    }

    private static final void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 81;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest r3, br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter r4, br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest r5, java.lang.String r6, boolean r7, java.lang.Boolean r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r1 = 62
            int r1 = r1 / 0
            if (r3 == 0) goto L42
            goto L25
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            if (r3 == 0) goto L42
        L25:
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L42
            int r8 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION
            int r8 = r8 + 55
            int r1 = r8 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames = r1
            int r8 = r8 % r0
            if (r8 == 0) goto L3e
            r4.IsEnabledMessage(r3, r5, r6, r7)
            r3 = 13
            int r3 = r3 / 0
            goto L5d
        L3e:
            r4.IsEnabledMessage(r3, r5, r6, r7)
            goto L5d
        L42:
            if (r6 == 0) goto L51
            r4.ColorUtils(r5, r6, r7)
            int r3 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r3 = r3 + 85
            int r4 = r3 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r4
            int r3 = r3 % r0
            goto L5d
        L51:
            r4.ColorUtilsCompanion(r5, r7)
            int r3 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r3 = r3 + 3
            int r4 = r3 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r4
            int r3 = r3 % r0
        L5d:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r4 = r4 + 49
            int r5 = r4 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L6b
            return r3
        L6b:
            r3 = 0
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ColorUtilsCompanion(br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest, br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest, java.lang.String, boolean, java.lang.Boolean):kotlin.Unit");
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 123;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = _CREATION + 17;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 59 / 0;
        }
    }

    private static final Unit IsEnabledMessage(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = _CREATION + 37;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        IReporter iReporter = fundsAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = _CREATION + 67;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(final FundsOrderRequest p0, final String p1, final SuitabilityAcceptRequest p2, final boolean p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Boolean> singleSubscribeOn = WakelockPlusApiCodec().ColorUtils().observeOn(this.ToggleMessage).subscribeOn(this.ToggleMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda29
            private static int Messages_gKt = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = Messages_gKt + 109;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$XuZ_9hipJCqYBuwnjEmbScYNU6M = FundsAcquisitionFlowPresenter.$r8$lambda$XuZ_9hipJCqYBuwnjEmbScYNU6M(p2, this, p0, p1, p3, (Boolean) obj);
                int i5 = Messages_gKt + 65;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$XuZ_9hipJCqYBuwnjEmbScYNU6M;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda30
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.m259$r8$lambda$9VCeotkvZk5qp401By_pbcBUhg(function1, obj);
                if (i4 == 0) {
                    int i5 = 91 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$iVVZzhrFspI7kOuQv4YyXyRm_Hc = FundsAcquisitionFlowPresenter.$r8$lambda$iVVZzhrFspI7kOuQv4YyXyRm_Hc(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = FlutterError + 91;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$iVVZzhrFspI7kOuQv4YyXyRm_Hc;
                }
                throw null;
            }
        };
        Disposable disposableSubscribe = singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.m267$r8$lambda$t9MY6cSfRduyprtBBMNOxljbTw(function12, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.WakelockPlusApiCompanioncodec2);
        int i2 = _CREATION + 59;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtils(final FundsOrderRequest p0, String p1, final boolean p2) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanioncodec2;
        Flowable<Pair<Integer, AcceptTerm>> flowableSubscribeOn = WakelockPlusApiCodec().ColorUtilsCompanion(p1, new SignatureKeys(p0.getSignatureKeys())).observeOn(this.ToggleMessage).subscribeOn(this.ToggleMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM261$r8$lambda$aRZiZawPQn8QuKe9PqnbiKiaso = FundsAcquisitionFlowPresenter.m261$r8$lambda$aRZiZawPQn8QuKe9PqnbiKiaso(this.IsEnabledMessageCompanion, (Subscription) obj);
                int i5 = FlutterError + 61;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitM261$r8$lambda$aRZiZawPQn8QuKe9PqnbiKiaso;
            }
        };
        Flowable<Pair<Integer, AcceptTerm>> flowableDoOnSubscribe = flowableSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    FundsAcquisitionFlowPresenter.m262$r8$lambda$agW75JsVdP5D9gDAMsBGOvB5k(function1, obj);
                    throw null;
                }
                FundsAcquisitionFlowPresenter.m262$r8$lambda$agW75JsVdP5D9gDAMsBGOvB5k(function1, obj);
                int i4 = ColorUtilsCompanion + 111;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda22
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM257$r8$lambda$nCUz_Srfy93o0LWoukYbIJ49U = FundsAcquisitionFlowPresenter.m257$r8$lambda$nCUz_Srfy93o0LWoukYbIJ49U(this.IsEnabledMessage, (Pair) obj);
                int i5 = IsEnabledMessageCompanion + 81;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 99 / 0;
                }
                return unitM257$r8$lambda$nCUz_Srfy93o0LWoukYbIJ49U;
            }
        };
        Flowable<Pair<Integer, AcceptTerm>> flowableDoOnError = flowableDoOnSubscribe.doOnNext(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda24
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.$r8$lambda$Ieboj0MU5lZQFQON1NOdSN8lhPI(function12, obj);
                int i5 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        }).doOnError(ICustomTabsCallbackDefault());
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda25
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FundsAcquisitionFlowPresenter.m260$r8$lambda$YTmHmXjS941Q0UgxSMzxxmH4UE(this.ColorUtils, p0, p2, (Pair) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitM260$r8$lambda$YTmHmXjS941Q0UgxSMzxxmH4UE = FundsAcquisitionFlowPresenter.m260$r8$lambda$YTmHmXjS941Q0UgxSMzxxmH4UE(this.ColorUtils, p0, p2, (Pair) obj);
                int i4 = IsEnabledMessageCompanion + 19;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitM260$r8$lambda$YTmHmXjS941Q0UgxSMzxxmH4UE;
            }
        };
        Consumer<? super Pair<Integer, AcceptTerm>> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda26
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.m265$r8$lambda$g9T2ihn9CyZDYzn070GCql_CU0(function13, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda27
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$Nz9PE1_Pbq4rUVnWDF7T96ET2_A = FundsAcquisitionFlowPresenter.$r8$lambda$Nz9PE1_Pbq4rUVnWDF7T96ET2_A(this.IsEnabledMessage, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 91;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 54 / 0;
                }
                return unit$r8$lambda$Nz9PE1_Pbq4rUVnWDF7T96ET2_A;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda28
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.$r8$lambda$HxdEYSm8L3Sb35KQxt_9yuHpEj4(function14, obj);
                int i5 = ColorUtilsCompanion + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ArtificialStackFrames + 75;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = _CREATION + 31;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        fundsAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = _CREATION + 123;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 19;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 42 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ArtificialStackFrames + 99;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _CREATION + 67;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        fundsAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 29;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 7;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 49 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ArtificialStackFrames + 29;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 95;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _CREATION + 113;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter = (FundsAcquisitionFlowPresenter) objArr[0];
        FundsOrderRequest fundsOrderRequest = (FundsOrderRequest) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        Pair pair = (Pair) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
        if (KotlinExtensionsKt.IsEnabledMessage(((Number) pair.getFirst()).intValue())) {
            fundsAcquisitionFlowPresenter.ColorUtilsCompanion(fundsOrderRequest, null, null, zBooleanValue);
        } else if (KotlinExtensionsKt.IsEnabledMessageCompanion(((Number) pair.getFirst()).intValue())) {
            fundsAcquisitionFlowPresenter._CREATION().ToggleMessageCompanion();
            fundsAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        } else {
            fundsAcquisitionFlowPresenter._CREATION().Messages_gKt();
            fundsAcquisitionFlowPresenter._CREATION().hideLoadingNow();
            int i2 = ArtificialStackFrames + 13;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i4 = _CREATION + 105;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter = (FundsAcquisitionFlowPresenter) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 35;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
            IReporter iReporter = fundsAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        IReporter iReporter2 = fundsAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        int i3 = 23 / 0;
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage(SuitabilityAcceptRequest p0, final FundsOrderRequest p1, final String p2, final boolean p3) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanioncodec2;
        Flowable<Integer> flowableSubscribeOn = WakelockPlusApiCodec().ColorUtils(p0).observeOn(this.ToggleMessage).subscribeOn(this.ToggleMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$8tKYGtTLRzHOXIF_nT9ivSwuTnU = FundsAcquisitionFlowPresenter.$r8$lambda$8tKYGtTLRzHOXIF_nT9ivSwuTnU(this.FlutterError, (Subscription) obj);
                int i5 = ColorUtilsCompanion + 53;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 92 / 0;
                }
                return unit$r8$lambda$8tKYGtTLRzHOXIF_nT9ivSwuTnU;
            }
        };
        Flowable<Integer> flowableDoOnSubscribe = flowableSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.$r8$lambda$K8xTc2pTF7KV5uzyoFLaXxkstss(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter = this.FlutterError;
                Integer num = (Integer) obj;
                if (i4 == 0) {
                    return FundsAcquisitionFlowPresenter.m264$r8$lambda$fNTeKk298WjFq7hXzeGWJNyJAM(fundsAcquisitionFlowPresenter, num);
                }
                FundsAcquisitionFlowPresenter.m264$r8$lambda$fNTeKk298WjFq7hXzeGWJNyJAM(fundsAcquisitionFlowPresenter, num);
                throw null;
            }
        };
        Flowable<Integer> flowableDoOnError = flowableDoOnSubscribe.doOnNext(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 31;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.m258$r8$lambda$986iSF3GhfEX69LwIF9GzmShUQ(function12, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).doOnError(ICustomTabsCallbackDefault());
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 47;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    return FundsAcquisitionFlowPresenter.$r8$lambda$RKTPUwKSkblZ5f5AvCAjfcxNPe4(fundsAcquisitionFlowPresenter, p1, p2, p3, (Integer) obj);
                }
                Unit unit$r8$lambda$RKTPUwKSkblZ5f5AvCAjfcxNPe4 = FundsAcquisitionFlowPresenter.$r8$lambda$RKTPUwKSkblZ5f5AvCAjfcxNPe4(fundsAcquisitionFlowPresenter, p1, p2, p3, (Integer) obj);
                int i5 = 3 / 0;
                return unit$r8$lambda$RKTPUwKSkblZ5f5AvCAjfcxNPe4;
            }
        };
        Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.$r8$lambda$2kfKzVAPE2D0kHgenmCEhFKvO7w(function13, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$0C_LzL4eW9R7jUv2R0A4hecjzFc = FundsAcquisitionFlowPresenter.$r8$lambda$0C_LzL4eW9R7jUv2R0A4hecjzFc(this.FlutterError, (Throwable) obj);
                int i5 = IsEnabledMessage + 15;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$0C_LzL4eW9R7jUv2R0A4hecjzFc;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 65;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.m263$r8$lambda$cLmgkFPcqZ51ZcRf2okr8NLvic(function14, obj);
                int i5 = ColorUtilsCompanion + 71;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ArtificialStackFrames + 43;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 125;
        ArtificialStackFrames = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ArtificialStackFrames + 107;
        _CREATION = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 34 / 0;
        }
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = _CREATION + 125;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
            fundsAcquisitionFlowPresenter._CREATION().showLoading();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        fundsAcquisitionFlowPresenter._CREATION().showLoading();
        int i3 = 3 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApi(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        fundsAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 21;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 63;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 57;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 119;
        ArtificialStackFrames = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = _CREATION + 121;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 121;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 125;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit FlutterError(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = _CREATION + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        IReporter iReporter = fundsAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = _CREATION + 21;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter = (FundsAcquisitionFlowPresenter) objArr[0];
        FundsOrderRequest fundsOrderRequest = (FundsOrderRequest) objArr[1];
        String str = (String) objArr[2];
        boolean zBooleanValue = ((Boolean) objArr[3]).booleanValue();
        Integer num = (Integer) objArr[4];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 93;
        _CREATION = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
            Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
            Intrinsics.checkNotNull(num);
            KotlinExtensionsKt.IsEnabledMessage(num.intValue());
            throw null;
        }
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
        Intrinsics.checkNotNull(num);
        if (KotlinExtensionsKt.IsEnabledMessage(num.intValue())) {
            int i3 = ArtificialStackFrames + 123;
            _CREATION = i3 % 128;
            if (i3 % 2 == 0) {
                fundsAcquisitionFlowPresenter.ColorUtilsCompanion(fundsOrderRequest, str, null, zBooleanValue);
                throw null;
            }
            fundsAcquisitionFlowPresenter.ColorUtilsCompanion(fundsOrderRequest, str, null, zBooleanValue);
        } else if (KotlinExtensionsKt.IsEnabledMessageCompanion(num.intValue())) {
            int i4 = ArtificialStackFrames + 73;
            _CREATION = i4 % 128;
            if (i4 % 2 == 0) {
                fundsAcquisitionFlowPresenter._CREATION().ToggleMessageCompanion();
                fundsAcquisitionFlowPresenter._CREATION().hideLoadingNow();
                obj.hashCode();
                throw null;
            }
            fundsAcquisitionFlowPresenter._CREATION().ToggleMessageCompanion();
            fundsAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        } else {
            fundsAcquisitionFlowPresenter._CREATION().ArtificialStackFrames();
            fundsAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        }
        return Unit.INSTANCE;
    }

    private final void ColorUtilsCompanion(final FundsOrderRequest p0, final boolean p1) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanioncodec2;
        Single<Pair<Boolean, Customer>> singleIsEnabledMessageCompanion = WakelockPlusApiCodec().IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                boolean z$r8$lambda$drbtpaW0OL4F29cuYJWpwVvPdus = FundsAcquisitionFlowPresenter.$r8$lambda$drbtpaW0OL4F29cuYJWpwVvPdus((Pair) obj);
                if (i4 == 0) {
                    Boolean.valueOf(z$r8$lambda$drbtpaW0OL4F29cuYJWpwVvPdus);
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(z$r8$lambda$drbtpaW0OL4F29cuYJWpwVvPdus);
                int i5 = FlutterError + 105;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolValueOf;
                }
                throw null;
            }
        };
        Single<Pair<Boolean, Customer>> single = singleIsEnabledMessageCompanion.filter(new Predicate() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return FundsAcquisitionFlowPresenter.$r8$lambda$GbBhO18vh7fdXlLw6lwVGyMSJeU(function12, obj);
                }
                FundsAcquisitionFlowPresenter.$r8$lambda$GbBhO18vh7fdXlLw6lwVGyMSJeU(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).toSingle();
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    FundsAcquisitionFlowPresenter.$r8$lambda$dBhY4em1IgB1oO9kQTqphefHN4U(this.IsEnabledMessageCompanion, p0, (Pair) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSource$r8$lambda$dBhY4em1IgB1oO9kQTqphefHN4U = FundsAcquisitionFlowPresenter.$r8$lambda$dBhY4em1IgB1oO9kQTqphefHN4U(this.IsEnabledMessageCompanion, p0, (Pair) obj);
                int i4 = ColorUtils + 87;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleSource$r8$lambda$dBhY4em1IgB1oO9kQTqphefHN4U;
            }
        };
        Single singleSubscribeOn = single.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda16
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 31;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function13 = function12;
                if (i4 != 0) {
                    return FundsAcquisitionFlowPresenter.m269$r8$lambda$zvVKi4yGEpFFVVUGEzf9Stkss0(function13, obj);
                }
                FundsAcquisitionFlowPresenter.m269$r8$lambda$zvVKi4yGEpFFVVUGEzf9Stkss0(function13, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).observeOn(this.ToggleMessage).subscribeOn(this.ToggleMessageCompanion);
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda17
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM268$r8$lambda$vRuHVXt9Ovzzk6PRHR62ICpi8 = FundsAcquisitionFlowPresenter.m268$r8$lambda$vRuHVXt9Ovzzk6PRHR62ICpi8(this.ColorUtilsCompanion, (Disposable) obj);
                int i5 = FlutterError + 29;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 94 / 0;
                }
                return unitM268$r8$lambda$vRuHVXt9Ovzzk6PRHR62ICpi8;
            }
        };
        Single singleDoOnError = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda18
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.$r8$lambda$4tcsxz3mumsjIss70Pbxc5wTKko(function13, obj);
                int i5 = ColorUtils + 105;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda19
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    FundsAcquisitionFlowPresenter.$r8$lambda$OrlSeq77jlnMqONBP42F_6gB7X4(this.FlutterError);
                    int i4 = 3 / 0;
                } else {
                    FundsAcquisitionFlowPresenter.$r8$lambda$OrlSeq77jlnMqONBP42F_6gB7X4(this.FlutterError);
                }
                int i5 = IsEnabledMessageCompanion + 17;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doOnError(ICustomTabsCallbackDefault());
        final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda20
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$MJetRqfgOF_pbrStMGDbWWLLOJQ = FundsAcquisitionFlowPresenter.$r8$lambda$MJetRqfgOF_pbrStMGDbWWLLOJQ(this.FlutterError, p0, p1, (Pair) obj);
                int i5 = ColorUtils + 1;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit$r8$lambda$MJetRqfgOF_pbrStMGDbWWLLOJQ;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda21
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    FundsAcquisitionFlowPresenter.$r8$lambda$9ofS2UEwaWeJV1TghxmhnzDsXAE(function14, obj);
                    int i4 = 48 / 0;
                } else {
                    FundsAcquisitionFlowPresenter.$r8$lambda$9ofS2UEwaWeJV1TghxmhnzDsXAE(function14, obj);
                }
                int i5 = IsEnabledMessage + 39;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda23
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter = this.ColorUtils;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return FundsAcquisitionFlowPresenter.$r8$lambda$3CGr7Iv2hUmEfazYNuXBNI00xIo(fundsAcquisitionFlowPresenter, th);
                }
                FundsAcquisitionFlowPresenter.$r8$lambda$3CGr7Iv2hUmEfazYNuXBNI00xIo(fundsAcquisitionFlowPresenter, th);
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter$$ExternalSyntheticLambda13
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FundsAcquisitionFlowPresenter.m266$r8$lambda$hbglAh7sQmG0MKgCbBFYH2nz1A(function15, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = ArtificialStackFrames + 81;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Pair pair = (Pair) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 47;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int i4 = _CREATION + 85;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(zBooleanValue);
        }
        throw null;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 1;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = ArtificialStackFrames + 101;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    private static final SingleSource ColorUtils(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, FundsOrderRequest fundsOrderRequest, Pair pair) {
        int i = 2 % 2;
        int i2 = _CREATION + 37;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Single<Pair<Integer, BaseOrderResponse>> singleIsEnabledMessageCompanion = fundsAcquisitionFlowPresenter.WakelockPlusApiCodec().IsEnabledMessageCompanion(fundsOrderRequest, (Customer) pair.getSecond(), fundsAcquisitionFlowPresenter.CoroutineDebuggingKt());
        int i4 = ArtificialStackFrames + 79;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return singleIsEnabledMessageCompanion;
    }

    private static final Unit FlutterError(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 105;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
            fundsAcquisitionFlowPresenter._CREATION().showLoading();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        fundsAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 59;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 29;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter = (FundsAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = _CREATION + 35;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        fundsAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        int i4 = ArtificialStackFrames + 111;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final Unit ColorUtils(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, FundsOrderRequest fundsOrderRequest, boolean z, Pair pair) {
        String id;
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
        if (((Boolean) KotlinExtensionsKt.ColorUtilsCompanion(1904921356, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1904921350, new Object[]{Integer.valueOf(((Number) pair.getFirst()).intValue())})).booleanValue()) {
            int i2 = ArtificialStackFrames + 63;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            FundsOrderRequest fundsOrderRequest2 = fundsOrderRequest;
            OrderResponse data = ((BaseOrderResponse) pair.getSecond()).getData();
            if (data == null || (id = data.getId()) == null) {
                int i4 = _CREATION + 29;
                ArtificialStackFrames = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 / 2;
                }
            } else {
                str = id;
            }
            fundsAcquisitionFlowPresenter.IsEnabledMessage(fundsOrderRequest2, z, str);
            int i6 = _CREATION + 47;
            ArtificialStackFrames = i6 % 128;
            int i7 = i6 % 2;
        } else if (KotlinExtensionsKt.IsEnabledMessageCompanion(((Number) pair.getFirst()).intValue())) {
            Intrinsics.checkNotNull(pair);
            fundsAcquisitionFlowPresenter.FlutterError((Pair<Integer, BaseOrderResponse>) pair);
        } else {
            Intrinsics.checkNotNull(pair);
            fundsAcquisitionFlowPresenter.IsEnabledMessage((Pair<Integer, BaseOrderResponse>) pair);
        }
        return Unit.INSTANCE;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 69;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 5;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter = (FundsAcquisitionFlowPresenter) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsAcquisitionFlowPresenter, "");
        IReporter iReporter = fundsAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        AcquisitionFlowContract.IView.DefaultImpls.showCreateOrderError$default(fundsAcquisitionFlowPresenter._CREATION(), null, 1, null);
        Unit unit = Unit.INSTANCE;
        int i4 = _CREATION + 65;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ec  */
    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(br.com.xp.productoperations.acquisition.domain.model.OrderRequest r10, boolean r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.IsEnabledMessage(br.com.xp.productoperations.acquisition.domain.model.OrderRequest, boolean, java.lang.String):void");
    }

    private final void FlutterError(Pair<Integer, BaseOrderResponse> p0) {
        int i = 2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(new FundsCreateOrderException("Not Authorized - Digital Signature Error", p0.getFirst().intValue()));
        _CREATION().ToggleMessageCompanion();
        int i2 = ArtificialStackFrames + 89;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(kotlin.Pair<java.lang.Integer, br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse> r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.mobile.commons.reporter.IReporter r1 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1
            java.lang.Object r2 = r7.getSecond()
            br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse r2 = (br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse) r2
            br.com.xp.base.ResponseStatus r2 = r2.getResponseStatus()
            java.lang.String r3 = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde"
            if (r2 == 0) goto L22
            int r4 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r4 = r4 + 121
            int r5 = r4 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r5
            int r4 = r4 % r0
            java.lang.String r2 = r2.getMessage()
            if (r2 != 0) goto L23
        L22:
            r2 = r3
        L23:
            java.lang.Object r4 = r7.getFirst()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            br.com.xp.productoperations.acquisition.domain.exception.FundsCreateOrderException r5 = new br.com.xp.productoperations.acquisition.domain.exception.FundsCreateOrderException
            r5.<init>(r2, r4)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            r1.FlutterError(r5)
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r1 = r6._CREATION()
            java.lang.Object r7 = r7.getSecond()
            br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse r7 = (br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse) r7
            br.com.xp.base.ResponseStatus r7 = r7.getResponseStatus()
            if (r7 == 0) goto L58
            int r2 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames
            int r2 = r2 + 125
            int r4 = r2 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION = r4
            int r2 = r2 % r0
            java.lang.String r7 = r7.getMessage()
            if (r7 != 0) goto L57
            goto L58
        L57:
            r3 = r7
        L58:
            r1.WakelockPlusApiCompanion(r3)
            int r7 = br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter._CREATION
            int r7 = r7 + 115
            int r1 = r7 % 128
            br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.ArtificialStackFrames = r1
            int r7 = r7 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.funds.FundsAcquisitionFlowPresenter.IsEnabledMessage(kotlin.Pair):void");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/funds/FundsAcquisitionFlowPresenter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        boolean zAreEqual = Intrinsics.areEqual(p0, "assetAgreementSigned");
        Boolean bool = Boolean.TRUE;
        if (zAreEqual) {
            int i2 = ArtificialStackFrames + 49;
            _CREATION = i2 % 128;
            if (i2 % 2 == 0) {
                FundsOrderRequest fundsOrder = ArtificialStackFrames().getFundsOrder();
                Intrinsics.checkNotNull(fundsOrder);
                fundsOrder.setAssetAgreementSigned(bool);
                int i3 = 14 / 0;
            } else {
                FundsOrderRequest fundsOrder2 = ArtificialStackFrames().getFundsOrder();
                Intrinsics.checkNotNull(fundsOrder2);
                fundsOrder2.setAssetAgreementSigned(bool);
            }
        } else if (Intrinsics.areEqual(p0, "generalAgreementSigned")) {
            int i4 = ArtificialStackFrames + 43;
            _CREATION = i4 % 128;
            if (i4 % 2 == 0) {
                FundsOrderRequest fundsOrder3 = ArtificialStackFrames().getFundsOrder();
                Intrinsics.checkNotNull(fundsOrder3);
                fundsOrder3.setGeneralAgreementSigned(bool);
                throw null;
            }
            FundsOrderRequest fundsOrder4 = ArtificialStackFrames().getFundsOrder();
            Intrinsics.checkNotNull(fundsOrder4);
            fundsOrder4.setGeneralAgreementSigned(bool);
        }
        int i5 = ArtificialStackFrames + 103;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        for (TermItem termItem : ArtificialStackFrames().getValidations().getTerms()) {
            if (Intrinsics.areEqual(termItem.getKey(), p0)) {
                int i7 = _CREATION + 49;
                ArtificialStackFrames = i7 % 128;
                int i8 = i7 % 2;
                termItem.setChecked(true);
                if (i8 != 0) {
                    IsEnabledMessageCompanion(false);
                    return;
                } else {
                    IsEnabledMessageCompanion(false);
                    return;
                }
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final AcquisitionFlowContract.IView _CREATION() {
        int i = 2 % 2;
        int i2 = _CREATION + 119;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowContract.IView iView = this.FlutterError;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return iView;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final OrderProductValidation ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 125;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        OrderProductValidation orderProductValidation = this.ColorUtilsCompanion;
        int i4 = i2 + 113;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
        return orderProductValidation;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final String WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        String str = this.ColorUtils;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        return str;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final AcquisitionFlowContract.IInteractor WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = _CREATION + 99;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final String WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = _CREATION + 7;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final void IsEnabledMessage(ArrayList<Key> p0) {
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        ColorUtils(1313563639, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), iColorUtils, JwtHmacParameters.Builder.ColorUtils(), -1313563639, new Object[]{this, p0});
    }

    private static final Unit ColorUtils(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, FundsOrderRequest fundsOrderRequest, String str, boolean z, Integer num) {
        Object[] objArr = {fundsAcquisitionFlowPresenter, fundsOrderRequest, str, Boolean.valueOf(z), num};
        return (Unit) ColorUtils(-1826941888, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1826941893, objArr);
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        ColorUtils(1737078558, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), iColorUtils, JwtHmacParameters.Builder.ColorUtils(), -1737078556, new Object[]{function1, obj});
    }

    private final void FlutterError(Validations p0, boolean p1) {
        Object[] objArr = {this, p0, Boolean.valueOf(p1)};
        ColorUtils(-462037374, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 462037380, objArr);
    }

    private static final Unit ColorUtils(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Throwable th) {
        Object[] objArr = {fundsAcquisitionFlowPresenter, th};
        return (Unit) ColorUtils(-864454616, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 864454619, objArr);
    }

    private static final void ColorUtilsCompanion(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter) {
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        ColorUtils(231066655, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), iColorUtils, JwtHmacParameters.Builder.ColorUtils(), -231066648, new Object[]{fundsAcquisitionFlowPresenter});
    }

    private static final boolean ColorUtils(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return ((Boolean) ColorUtils(-1428854323, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1428854332, objArr)).booleanValue();
    }

    private static final boolean ColorUtilsCompanion(Pair pair) {
        Object[] objArr = {pair};
        return ((Boolean) ColorUtils(-1568194374, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1568194378, objArr)).booleanValue();
    }

    private final void ColorUtils(boolean p0) {
        Object[] objArr = {this, Boolean.valueOf(p0)};
        ColorUtils(-358761144, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 358761154, objArr);
    }

    private static final Unit IsEnabledMessageCompanion(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Throwable th) {
        Object[] objArr = {fundsAcquisitionFlowPresenter, th};
        return (Unit) ColorUtils(-580703811, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 580703819, objArr);
    }

    private static final Unit FlutterError(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, FundsOrderRequest fundsOrderRequest, boolean z, Pair pair) {
        Object[] objArr = {fundsAcquisitionFlowPresenter, fundsOrderRequest, Boolean.valueOf(z), pair};
        return (Unit) ColorUtils(-2009836548, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 2009836549, objArr);
    }

    static {
        int i = ICustomTabsCallback + 117;
        _BOUNDARY = i % 128;
        if (i % 2 == 0) {
            int i2 = 2 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$zvVKi-4yGEpFFVVUGEzf9Stkss0, reason: not valid java name */
    public static /* synthetic */ SingleSource m269$r8$lambda$zvVKi4yGEpFFVVUGEzf9Stkss0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 1;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = _CREATION + 85;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApi;
    }

    /* JADX INFO: renamed from: $r8$lambda$vRuHVXt9Ovzzk6PRHR62ICpi--8, reason: not valid java name */
    public static /* synthetic */ Unit m268$r8$lambda$vRuHVXt9Ovzzk6PRHR62ICpi8(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = _CREATION + 121;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(fundsAcquisitionFlowPresenter);
            throw null;
        }
        Unit unitFlutterError = FlutterError(fundsAcquisitionFlowPresenter);
        int i3 = _CREATION + 31;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$t9MY6cSfRduyprtBBMNO-xljbTw, reason: not valid java name */
    public static /* synthetic */ void m267$r8$lambda$t9MY6cSfRduyprtBBMNOxljbTw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 87;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = _CREATION + 27;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$iVVZzhrFspI7kOuQv4YyXyRm_Hc(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = _CREATION + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(fundsAcquisitionFlowPresenter, th);
        int i4 = _CREATION + 113;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    /* JADX INFO: renamed from: $r8$lambda$hbglAh7sQmG-0MKgCbBFYH2nz1A, reason: not valid java name */
    public static /* synthetic */ void m266$r8$lambda$hbglAh7sQmG0MKgCbBFYH2nz1A(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 31;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = _CREATION + 111;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$g9T2i-hn9CyZDYzn070GCql_CU0, reason: not valid java name */
    public static /* synthetic */ void m265$r8$lambda$g9T2ihn9CyZDYzn070GCql_CU0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 101;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = _CREATION + 117;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$f-NTeKk298WjFq7hXzeGWJNyJAM, reason: not valid java name */
    public static /* synthetic */ Unit m264$r8$lambda$fNTeKk298WjFq7hXzeGWJNyJAM(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Integer num) {
        int i = 2 % 2;
        int i2 = _CREATION + 57;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(fundsAcquisitionFlowPresenter);
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ boolean $r8$lambda$drbtpaW0OL4F29cuYJWpwVvPdus(Pair pair) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 77;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        boolean zBooleanValue = ((Boolean) ColorUtils(-1568194374, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), iColorUtils, JwtHmacParameters.Builder.ColorUtils(), 1568194378, new Object[]{pair})).booleanValue();
        int i4 = _CREATION + 19;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
        return zBooleanValue;
    }

    public static /* synthetic */ SingleSource $r8$lambda$dBhY4em1IgB1oO9kQTqphefHN4U(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, FundsOrderRequest fundsOrderRequest, Pair pair) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 7;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(fundsAcquisitionFlowPresenter, fundsOrderRequest, pair);
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        int i5 = ArtificialStackFrames + 93;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$cLm-gkFPcqZ51ZcRf2okr8NLvic, reason: not valid java name */
    public static /* synthetic */ void m263$r8$lambda$cLmgkFPcqZ51ZcRf2okr8NLvic(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 117;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        int i4 = ArtificialStackFrames + 71;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$agW75JsVdP5-D9gDAMsB-GOvB5k, reason: not valid java name */
    public static /* synthetic */ void m262$r8$lambda$agW75JsVdP5D9gDAMsBGOvB5k(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = _CREATION + 75;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$aRZiZawPQn8-QuKe9PqnbiKiaso, reason: not valid java name */
    public static /* synthetic */ Unit m261$r8$lambda$aRZiZawPQn8QuKe9PqnbiKiaso(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Subscription subscription) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 95;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(fundsAcquisitionFlowPresenter);
        int i4 = _CREATION + 121;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$YTmHmXj-S941Q0UgxSMzxxmH4UE, reason: not valid java name */
    public static /* synthetic */ Unit m260$r8$lambda$YTmHmXjS941Q0UgxSMzxxmH4UE(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, FundsOrderRequest fundsOrderRequest, boolean z, Pair pair) {
        int i = 2 % 2;
        int i2 = _CREATION + 109;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {fundsAcquisitionFlowPresenter, fundsOrderRequest, Boolean.valueOf(z), pair};
        Unit unit = (Unit) ColorUtils(-2009836548, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 2009836549, objArr);
        int i4 = _CREATION + 57;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$XuZ_9hipJCqYBuwnjEmbScYNU6M(SuitabilityAcceptRequest suitabilityAcceptRequest, FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, FundsOrderRequest fundsOrderRequest, String str, boolean z, Boolean bool) {
        int i = 2 % 2;
        int i2 = _CREATION + 37;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(suitabilityAcceptRequest, fundsAcquisitionFlowPresenter, fundsOrderRequest, str, z, bool);
        int i4 = _CREATION + 27;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$RKTPUwKSkblZ5f5AvCAjfcxNPe4(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, FundsOrderRequest fundsOrderRequest, String str, boolean z, Integer num) {
        int i = 2 % 2;
        int i2 = _CREATION + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {fundsAcquisitionFlowPresenter, fundsOrderRequest, str, Boolean.valueOf(z), num};
        Unit unit = (Unit) ColorUtils(-1826941888, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1826941893, objArr);
        int i4 = _CREATION + 21;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void $r8$lambda$OrlSeq77jlnMqONBP42F_6gB7X4(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 47;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        ColorUtils(231066655, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), iColorUtils, JwtHmacParameters.Builder.ColorUtils(), -231066648, new Object[]{fundsAcquisitionFlowPresenter});
        int i4 = _CREATION + 39;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$Nz9PE1_Pbq4rUVnWDF7T96ET2_A(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        Unit unit = (Unit) ColorUtils(-580703811, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), iColorUtils, JwtHmacParameters.Builder.ColorUtils(), 580703819, new Object[]{fundsAcquisitionFlowPresenter, th});
        int i4 = ArtificialStackFrames + 117;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$MJetRqfgOF_pbrStMGDbWWLLOJQ(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, FundsOrderRequest fundsOrderRequest, boolean z, Pair pair) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 47;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(fundsAcquisitionFlowPresenter, fundsOrderRequest, z, pair);
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ void $r8$lambda$K8xTc2pTF7KV5uzyoFLaXxkstss(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 3;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        ColorUtils(1737078558, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), iColorUtils, JwtHmacParameters.Builder.ColorUtils(), -1737078556, new Object[]{function1, obj});
        int i4 = ArtificialStackFrames + 117;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$Ieboj0MU5lZQFQON1NOdSN8lhPI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 17;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = _CREATION + 41;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$HxdEYSm8L3Sb35KQxt_9yuHpEj4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 7;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = _CREATION + 13;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean $r8$lambda$GbBhO18vh7fdXlLw6lwVGyMSJeU(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 99;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        boolean zBooleanValue = ((Boolean) ColorUtils(-1428854323, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), iColorUtils, JwtHmacParameters.Builder.ColorUtils(), 1428854332, new Object[]{function1, obj})).booleanValue();
        int i4 = ArtificialStackFrames + 99;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ void $r8$lambda$9ofS2UEwaWeJV1TghxmhnzDsXAE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 3;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$9VCeotkvZk5qp-401By_pbcBUhg, reason: not valid java name */
    public static /* synthetic */ void m259$r8$lambda$9VCeotkvZk5qp401By_pbcBUhg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 77;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec(function1, obj);
        int i4 = _CREATION + 31;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$986iSF3GhfEX69L-wIF9GzmShUQ, reason: not valid java name */
    public static /* synthetic */ void m258$r8$lambda$986iSF3GhfEX69LwIF9GzmShUQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 93;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        int i5 = _CREATION + 109;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$8tKYGtTLRzHOXIF_nT9ivSwuTnU(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Subscription subscription) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(fundsAcquisitionFlowPresenter);
        int i4 = _CREATION + 73;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void $r8$lambda$4tcsxz3mumsjIss70Pbxc5wTKko(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _CREATION + 53;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        int i5 = ArtificialStackFrames + 85;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$3CGr7Iv2hUmEfazYNuXBNI00xIo(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = _CREATION + 73;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iColorUtils2 = JwtHmacParameters.Builder.ColorUtils();
        Unit unit = (Unit) ColorUtils(-864454616, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), iColorUtils2, JwtHmacParameters.Builder.ColorUtils(), 864454619, new Object[]{fundsAcquisitionFlowPresenter, th});
        int i3 = ArtificialStackFrames + 27;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ void $r8$lambda$2kfKzVAPE2D0kHgenmCEhFKvO7w(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 85;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = _CREATION + 15;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$0C_LzL4eW9R7jUv2R0A4hecjzFc(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = _CREATION + 89;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(fundsAcquisitionFlowPresenter, th);
        }
        FlutterError(fundsAcquisitionFlowPresenter, th);
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$--nCUz_Srfy93o0LWoukYbIJ49U, reason: not valid java name */
    public static /* synthetic */ Unit m257$r8$lambda$nCUz_Srfy93o0LWoukYbIJ49U(FundsAcquisitionFlowPresenter fundsAcquisitionFlowPresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 21;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(fundsAcquisitionFlowPresenter);
        int i4 = _CREATION + 37;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }
}
