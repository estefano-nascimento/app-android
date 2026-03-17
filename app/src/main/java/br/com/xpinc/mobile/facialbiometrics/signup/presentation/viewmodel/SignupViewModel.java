package br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.ViewModel;
import androidx.view.ViewModelProvider;
import androidx.view.viewmodel.CreationExtras;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsProcessor;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow;
import br.com.xpinc.mobile.facialbiometrics.network.RequestResult;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.InitializeDetailsVO;
import br.com.xpinc.mobile.facialbiometrics.shared.BaseViewModel;
import br.com.xpinc.mobile.facialbiometrics.shared.extensions.FaceTecSessionStatusExtensionsKt;
import br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricLogKt;
import br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum;
import br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegate;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignupViewModelState;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.model.SignUpResultVO;
import br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import com.facetec.sdk.FaceTecSessionResult;
import com.facetec.sdk.FaceTecSessionStatus;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0002]^BO\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010-\u001a\u00020.J\b\u0010/\u001a\u00020.H\u0002J\u001c\u00100\u001a\u00020.2\n\b\u0002\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u000204H\u0002J\u0018\u00105\u001a\u00020.2\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109J\u0010\u0010:\u001a\u00020.2\b\u0010;\u001a\u0004\u0018\u000102J\u0018\u0010<\u001a\u00020.2\u0006\u00103\u001a\u0002042\b\u0010=\u001a\u0004\u0018\u00010>J\u0010\u0010?\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u000102J\"\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u00020B2\b\u0010;\u001a\u0004\u0018\u0001022\u0006\u0010C\u001a\u000204H\u0002J\b\u0010D\u001a\u00020.H\u0017J\u0006\u0010E\u001a\u00020.J\u000e\u0010F\u001a\u00020.2\u0006\u0010C\u001a\u000204J\r\u0010G\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010HJ\r\u0010I\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010HJ\r\u0010J\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010HJ\r\u0010K\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010HJ\r\u0010L\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010HJ\r\u0010M\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010HJ\r\u0010N\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010HJ\r\u0010O\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010HJ\t\u0010P\u001a\u00020.H\u0096\u0001J\u0011\u0010Q\u001a\u00020.2\u0006\u0010C\u001a\u000204H\u0096\u0001J\u0019\u0010R\u001a\u00020.2\u0006\u0010S\u001a\u00020T2\u0006\u0010C\u001a\u000204H\u0096\u0001J;\u0010U\u001a\u00020.2\u0006\u0010V\u001a\u0002022\u0006\u0010W\u001a\u0002022\u0006\u0010X\u001a\u0002022\u0006\u0010Y\u001a\u0002022\u0006\u0010Z\u001a\u0002022\b\u00108\u001a\u0004\u0018\u000109H\u0096\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001d\u0010\u0018R!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b!\u0010\u0018R!\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b%\u0010\u0018R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000f\u0010[\u001a\b\u0012\u0004\u0012\u0002040\\X\u0096\u0005¨\u0006_"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/viewmodel/SignupViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/BaseViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegate;", "userFlow", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "processor", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;", "signUpAfterFacialBiometricCollectionDelegate", "analytics", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupAnalytics;", "userStatusAnalytics", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "interactor", "Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;", "appSchedulers", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "callback", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegate;Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupAnalytics;Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;)V", "signUpStateLiveData", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignupViewModelState;", "getSignUpStateLiveData", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "signUpStateLiveData$delegate", "Lkotlin/Lazy;", "viewFlipperLiveData", "", "getViewFlipperLiveData", "viewFlipperLiveData$delegate", "signUpResultSuccess", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Success;", "getSignUpResultSuccess", "signUpResultSuccess$delegate", "signUpResultFail", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Failure;", "getSignUpResultFail", "signUpResultFail$delegate", "initializeData", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "getInitializeData", "()Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "setInitializeData", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;)V", "initializeFaceTecSDK", "", "getSignupInitializeDate", "onSignupInitializeError", "message", "", "result", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "onSessionCompleted", "faceTecSessionResult", "Lcom/facetec/sdk/FaceTecSessionResult;", "faceTecFaceScanResultCallback", "Lcom/facetec/sdk/FaceTecFaceScanResultCallback;", "onUserCancelled", "statusDescription", "onSessionFailure", "faceTecSessionResultStatus", "Lcom/facetec/sdk/FaceTecSessionStatus;", "postInitializeSDKError", "postUserActivityAndSetResult", "userStatusReason", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserStatusReasonEnum;", "facialBiometricsResult", "onCleared", "finishFacialCallbacks", "onResult", "sendScreenView", "()Lkotlin/Unit;", "sendSelectContentContinueButton", "sendSelectContentOKPendingButton", "sendUserStatusScreenViewSuccess", "sendUserStatusScreenViewFailure", "sendDialogScreenView", "sendDialogConfirmButton", "sendDialogConfirmLaterButton", "clearDelegate", "postFacialResult", "postUserActivity", "userActivity", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "signupFlow", "faceScan", "auditTrailImage", "lowQualityAuditTrailImage", "antifraudId", "productAggregateId", "facialBiometricsResultLiveData", "Landroidx/lifecycle/LiveData;", "Factory", "Companion", "facialbiometrics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignupViewModel extends BaseViewModel implements SignUpAfterFacialBiometricCollectionDelegate {
    public static final Companion ColorUtils = new Companion(null);
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallbackDefault = 0;
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int _BOUNDARY = 1;
    private final Lazy ArtificialStackFrames;
    private final FacialBiometricsCallback ColorUtilsCompanion;
    private final SignupAnalytics FlutterError;
    private final AppSchedulers IsEnabledMessage;
    private InitializeDetailsVO IsEnabledMessageCompanion;
    private final Lazy Messages_gKt;
    private final SignupInteractor ToggleMessage;
    private final SignUpAfterFacialBiometricCollectionDelegate ToggleMessageCompanion;
    private final Lazy WakelockPlusApi;
    private final UserStatusAnalytics WakelockPlusApiCodec;
    private final FacialBiometricsProcessor WakelockPlusApiCompanion;
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final UserFlow WakelockPlusApiCompanionExternalSyntheticLambda1;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = (~(i2 | i3)) | i6;
        int i8 = (~((~i3) | i2)) | i6;
        int i9 = (~i6) | i2;
        int i10 = i6 + i2 + i4 + (440753341 * i5) + ((-634449194) * i);
        int i11 = i10 * i10;
        int i12 = ((-907101825) * i6) + 1075183616 + ((-1421434046) * i2) + (i7 * (-1603099839)) + ((-1603099839) * i8) + (1603099839 * i9) + (181665792 * i4) + (780402688 * i5) + ((-180879360) * i) + (353763328 * i11);
        int i13 = (i6 * 892202253) + 1676176333 + (i2 * 892200102) + (i7 * (-717)) + (i8 * (-717)) + (i9 * 717) + (i4 * 892200819) + (i5 * (-770690073)) + (i * 448958498) + (i11 * 1390542848);
        switch (i12 + (i13 * i13 * (-1042677760))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public SignupViewModel(UserFlow userFlow, FacialBiometricsProcessor facialBiometricsProcessor, SignUpAfterFacialBiometricCollectionDelegate signUpAfterFacialBiometricCollectionDelegate, SignupAnalytics signupAnalytics, UserStatusAnalytics userStatusAnalytics, SignupInteractor signupInteractor, AppSchedulers appSchedulers, FacialBiometricsCallback facialBiometricsCallback) {
        Intrinsics.checkNotNullParameter(userFlow, "");
        Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegate, "");
        Intrinsics.checkNotNullParameter(appSchedulers, "");
        Intrinsics.checkNotNullParameter(facialBiometricsCallback, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = userFlow;
        this.WakelockPlusApiCompanion = facialBiometricsProcessor;
        this.ToggleMessageCompanion = signUpAfterFacialBiometricCollectionDelegate;
        this.FlutterError = signupAnalytics;
        this.WakelockPlusApiCodec = userStatusAnalytics;
        this.ToggleMessage = signupInteractor;
        this.IsEnabledMessage = appSchedulers;
        this.ColorUtilsCompanion = facialBiometricsCallback;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 49;
                IsEnabledMessage = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    SignupViewModel.IsEnabledMessageCompanion();
                    obj.hashCode();
                    throw null;
                }
                SingleLiveEvent singleLiveEventIsEnabledMessageCompanion = SignupViewModel.IsEnabledMessageCompanion();
                int i3 = IsEnabledMessage + 91;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return singleLiveEventIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 35;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventFlutterError = SignupViewModel.FlutterError();
                int i4 = FlutterError + 109;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventFlutterError;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 35;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    int iColorUtilsCompanion = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                    int iColorUtilsCompanion2 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                    int iColorUtilsCompanion3 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int iColorUtilsCompanion4 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                int iColorUtilsCompanion5 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                int iColorUtilsCompanion6 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) SignupViewModel.ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1712056011, new Object[0], iColorUtilsCompanion4, iColorUtilsCompanion5, iColorUtilsCompanion6, -1712056010);
                int i3 = IsEnabledMessage + 65;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 8 / 0;
                }
                return singleLiveEvent;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 101;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    int iColorUtilsCompanion = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                    int iColorUtilsCompanion2 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                    int iColorUtilsCompanion3 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                    return (SingleLiveEvent) SignupViewModel.ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -615061367, new Object[0], iColorUtilsCompanion, iColorUtilsCompanion2, iColorUtilsCompanion3, 615061369);
                }
                int iColorUtilsCompanion4 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                int iColorUtilsCompanion5 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                int iColorUtilsCompanion6 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00028\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\"\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010$\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u0014\u0010(\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0014\u0010\u001f\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010)"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/viewmodel/SignupViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;", "p1", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegate;", "p2", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupAnalytics;", "p3", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "p4", "Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;", "p5", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "p6", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;", "p7", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegate;Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupAnalytics;Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Messages_gKt", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "ColorUtils", "FlutterError", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegate;", "ColorUtilsCompanion", "IsEnabledMessage", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupAnalytics;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Factory implements ViewModelProvider.Factory {
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final AppSchedulers ToggleMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final SignupInteractor WakelockPlusApi;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final FacialBiometricsProcessor IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final SignupAnalytics FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final FacialBiometricsCallback WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private final UserFlow ColorUtils;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private final UserStatusAnalytics IsEnabledMessage;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final SignUpAfterFacialBiometricCollectionDelegate ColorUtilsCompanion;

        public Factory(UserFlow userFlow, FacialBiometricsProcessor facialBiometricsProcessor, SignUpAfterFacialBiometricCollectionDelegate signUpAfterFacialBiometricCollectionDelegate, SignupAnalytics signupAnalytics, UserStatusAnalytics userStatusAnalytics, SignupInteractor signupInteractor, AppSchedulers appSchedulers, FacialBiometricsCallback facialBiometricsCallback) {
            Intrinsics.checkNotNullParameter(userFlow, "");
            Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegate, "");
            Intrinsics.checkNotNullParameter(appSchedulers, "");
            Intrinsics.checkNotNullParameter(facialBiometricsCallback, "");
            this.ColorUtils = userFlow;
            this.IsEnabledMessageCompanion = facialBiometricsProcessor;
            this.ColorUtilsCompanion = signUpAfterFacialBiometricCollectionDelegate;
            this.FlutterError = signupAnalytics;
            this.IsEnabledMessage = userStatusAnalytics;
            this.WakelockPlusApi = signupInteractor;
            this.ToggleMessageCompanion = appSchedulers;
            this.WakelockPlusApiCompanion = facialBiometricsCallback;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            FacialBiometricLogKt.ColorUtilsCompanion("[SignupViewModel] - Criando SignupViewModel");
            SignupViewModel signupViewModel = new SignupViewModel(this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessage, this.WakelockPlusApi, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion);
            int i2 = ToggleMessageCompanion + 113;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return signupViewModel;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 35;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            ViewModel viewModel$default$create = ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            int i4 = ToggleMessageCompanion + 113;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return viewModel$default$create;
        }
    }

    private static final SingleLiveEvent IEngagementSignalsCallback() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<SignupViewModelState> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<SignupViewModelState> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        int i4 = _BOUNDARY + 57;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
        return singleLiveEvent;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        SignupViewModel signupViewModel = (SignupViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) signupViewModel.ArtificialStackFrames.getValue();
        int i4 = _BOUNDARY + 121;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsServiceDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SignupViewModel signupViewModel = (SignupViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) signupViewModel.Messages_gKt.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<SignUpResultVO.Failure> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 123;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<SignUpResultVO.Failure> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApi.getValue();
        int i4 = _BOUNDARY + 97;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        UserFlow userFlow = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        StringBuilder sb = new StringBuilder("[SignupViewModel][goToBiometry] ");
        sb.append(userFlow);
        FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.getSignup()) {
            int i2 = _BOUNDARY + 49;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricLogKt.ColorUtilsCompanion("[SignupViewModel][goToBiometry] OpenV3Biometry");
            ICustomTabsCallback_Parcel();
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 57;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
    }

    private static final SignupInteractor ColorUtilsCompanion(SignupViewModel signupViewModel) {
        SignupInteractor signupInteractor;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(signupViewModel, "");
            signupInteractor = signupViewModel.ToggleMessage;
            Intrinsics.checkNotNull(signupInteractor);
            int i3 = 21 / 0;
        } else {
            Intrinsics.checkNotNullParameter(signupViewModel, "");
            signupInteractor = signupViewModel.ToggleMessage;
            Intrinsics.checkNotNull(signupInteractor);
        }
        int i4 = _BOUNDARY + 35;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return signupInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable_BOUNDARY = _BOUNDARY();
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SignupInteractor signupInteractor = (SignupInteractor) SignupViewModel.ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1612410146, new Object[]{this.ColorUtils}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1612410150);
                int i5 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return signupInteractor;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = SignupViewModel.FlutterError((SignupInteractor) obj);
                int i5 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 27 / 0;
                }
                return singleSourceFlutterError;
            }
        };
        Single singleObserveOn = singleFromCallable.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 71;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = SignupViewModel.ColorUtils(function1, obj);
                int i5 = IsEnabledMessageCompanion + 71;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).subscribeOn(this.IsEnabledMessage.ColorUtilsCompanion()).observeOn(this.IsEnabledMessage.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        ColorUtilsCompanion(compositeDisposable_BOUNDARY, SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessageCompanion = SignupViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                    int i4 = 3 / 0;
                } else {
                    unitIsEnabledMessageCompanion = SignupViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                }
                int i5 = IsEnabledMessageCompanion + 91;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = SignupViewModel.ColorUtils(this.IsEnabledMessage, (RequestResult) obj);
                int i5 = FlutterError + 3;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 9;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final SingleSource ColorUtilsCompanion(SignupInteractor signupInteractor) {
        Single<RequestResult<InitializeDetailsVO>> singleColorUtils;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(signupInteractor, "");
            singleColorUtils = signupInteractor.ColorUtils();
            int i3 = 70 / 0;
        } else {
            Intrinsics.checkNotNullParameter(signupInteractor, "");
            singleColorUtils = signupInteractor.ColorUtils();
        }
        int i4 = _BOUNDARY + 77;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 33;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 103;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return singleSource;
    }

    private static final Unit IsEnabledMessageCompanion(SignupViewModel signupViewModel, RequestResult requestResult) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(signupViewModel, "");
        if (requestResult instanceof RequestResult.Success) {
            signupViewModel.IsEnabledMessageCompanion = (InitializeDetailsVO) ((RequestResult.Success) requestResult).ColorUtils();
            signupViewModel.WakelockPlusApiCompanioncodec2().setValue(SignupViewModelState.FlutterError);
            i = WakelockPlusApiCompanioncodec2 + 103;
            _BOUNDARY = i % 128;
        } else {
            if (!(requestResult instanceof RequestResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = WakelockPlusApiCompanioncodec2 + 41;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
            ColorUtilsCompanion(signupViewModel, ((RequestResult.Error) requestResult).IsEnabledMessageCompanion());
            i = _BOUNDARY + 45;
            WakelockPlusApiCompanioncodec2 = i % 128;
        }
        int i5 = i % 2;
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(SignupViewModel signupViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signupViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        signupViewModel.ColorUtilsCompanion(th.getMessage(), FacialBiometricsResult.BiometryUnknownException.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = _BOUNDARY + 79;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ void ColorUtilsCompanion(SignupViewModel signupViewModel, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        signupViewModel.ColorUtilsCompanion((String) null, facialBiometricsResult);
        int i4 = WakelockPlusApiCompanioncodec2 + 89;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(String str, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(UserStatusReasonEnum.DEVICE_FAILURES_BY_FACIAL_BIOMETRICS_SDK, str, facialBiometricsResult);
            int i3 = _BOUNDARY + 69;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        IsEnabledMessage(UserStatusReasonEnum.DEVICE_FAILURES_BY_FACIAL_BIOMETRICS_SDK, str, facialBiometricsResult);
        throw null;
    }

    public final void FlutterError(FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(faceTecSessionResult, "");
        String faceScanBase64 = faceTecSessionResult.getFaceScanBase64();
        Intrinsics.checkNotNullExpressionValue(faceScanBase64, "");
        String str = faceTecSessionResult.getAuditTrailCompressedBase64()[0];
        Intrinsics.checkNotNullExpressionValue(str, "");
        String str2 = faceTecSessionResult.getLowQualityAuditTrailCompressedBase64()[0];
        Intrinsics.checkNotNullExpressionValue(str2, "");
        FlutterError(faceScanBase64, str, str2, this.WakelockPlusApiCompanionExternalSyntheticLambda1.getAntifraudId(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.getProductAggregateId(), faceTecFaceScanResultCallback);
        int i4 = WakelockPlusApiCompanioncodec2 + 29;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(UserStatusReasonEnum.CUSTOMER_ABANDONED_EXPERIENCE, str, FacialBiometricsResult.UserCancelled.Signup.INSTANCE);
        int i4 = _BOUNDARY + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        String string;
        SignupViewModel signupViewModel = (SignupViewModel) objArr[0];
        FacialBiometricsResult facialBiometricsResult = (FacialBiometricsResult) objArr[1];
        FaceTecSessionStatus faceTecSessionStatus = (FaceTecSessionStatus) objArr[2];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 93;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
        UserStatusReasonEnum userStatusReasonEnumColorUtils = FaceTecSessionStatusExtensionsKt.ColorUtils(faceTecSessionStatus);
        if (faceTecSessionStatus != null) {
            String strName = faceTecSessionStatus.name();
            StringBuilder sb = new StringBuilder("FaceTecSessionStatus: ");
            sb.append(strName);
            string = sb.toString();
            int i4 = _BOUNDARY + 9;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        } else {
            string = null;
        }
        signupViewModel.IsEnabledMessage(userStatusReasonEnumColorUtils, string, facialBiometricsResult);
        FacialBiometricsProcessor facialBiometricsProcessor = signupViewModel.WakelockPlusApiCompanion;
        if (facialBiometricsProcessor != null) {
            facialBiometricsProcessor.IsEnabledMessageCompanion(facialBiometricsResult, signupViewModel.ColorUtilsCompanion);
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SignupViewModel signupViewModel = (SignupViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            signupViewModel.IsEnabledMessage(UserStatusReasonEnum.DEVICE_FAILURES_BY_FACETEC_SDK, str, FacialBiometricsResult.FacetecInitializationException.INSTANCE);
            int i3 = WakelockPlusApiCompanioncodec2 + 29;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        signupViewModel.IsEnabledMessage(UserStatusReasonEnum.DEVICE_FAILURES_BY_FACETEC_SDK, str, FacialBiometricsResult.FacetecInitializationException.INSTANCE);
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(UserStatusReasonEnum userStatusReasonEnum, String str, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        this.ToggleMessageCompanion.FlutterError(new UserActivity(userStatusReasonEnum.name(), str), facialBiometricsResult);
        int i2 = _BOUNDARY + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.shared.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricLogKt.ColorUtilsCompanion("[SignupViewModel][onCleared]");
        this.ToggleMessageCompanion.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 39;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            this.ToggleMessageCompanion.ColorUtilsCompanion();
            return;
        }
        this.ToggleMessageCompanion.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00b2, code lost:
    
        if ((r0 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x00b4, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00b5, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00b6, code lost:
    
        r1.ToggleMessageCompanion().setValue(new br.com.xpinc.mobile.facialbiometrics.signup.presentation.model.SignUpResultVO.Failure(br.com.xpinc.mobile.facialbiometrics.R.string.WakelockPlusApiCompanionExternalSyntheticLambda0, br.com.xpinc.mobile.facialbiometrics.R.string.ToggleMessage, br.com.xpinc.mobile.facialbiometrics.R.drawable.ColorUtils));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00c8, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0047, code lost:
    
        if ((r4 instanceof br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult.BiometrySuccess) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0072, code lost:
    
        if ((r4 instanceof br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult.BiometrySuccess) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0074, code lost:
    
        ((br.com.xpinc.mobile.commons.livedata.SingleLiveEvent) ColorUtilsCompanion(br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1972509993, new java.lang.Object[]{r1}, br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), br.com.xp.carteira.di.DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1972509993)).setValue(new br.com.xpinc.mobile.facialbiometrics.signup.presentation.model.SignUpResultVO.Success(br.com.xpinc.mobile.facialbiometrics.R.string.WakelockPlusApiCodec, br.com.xpinc.mobile.facialbiometrics.R.string.ToggleMessageCompanion, br.com.xpinc.mobile.facialbiometrics.R.drawable.IsEnabledMessage, br.com.xpinc.mobile.facialbiometrics.R.string.WakelockPlusApiCompanionExternalSyntheticLambda1, br.com.xpinc.mobile.facialbiometrics.R.string.WakelockPlusApiCompanioncodec2));
        r0 = br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel._BOUNDARY + 33;
        br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel.WakelockPlusApiCompanioncodec2 = r0 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessage(java.lang.Object[] r22) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel.ToggleMessage(java.lang.Object[]):java.lang.Object");
    }

    public final Unit CoroutineDebuggingKt() {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SignupAnalytics signupAnalytics = this.FlutterError;
        if (signupAnalytics != null) {
            signupAnalytics.ColorUtils();
            unit = Unit.INSTANCE;
            int i3 = _BOUNDARY + 63;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            unit = null;
        }
        int i5 = _BOUNDARY + 69;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final Unit ICustomTabsCallback() {
        Unit unit;
        int i = 2 % 2;
        int i2 = _BOUNDARY;
        int i3 = i2 + 79;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        SignupAnalytics signupAnalytics = this.FlutterError;
        if (signupAnalytics != null) {
            signupAnalytics.Messages_gKt();
            unit = Unit.INSTANCE;
        } else {
            int i5 = i2 + 89;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            unit = null;
        }
        int i7 = _BOUNDARY + 17;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        if (i7 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final Unit ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        _BOUNDARY = i2 % 128;
        Unit unit = null;
        if (i2 % 2 == 0) {
            unit.hashCode();
            throw null;
        }
        SignupAnalytics signupAnalytics = this.FlutterError;
        if (signupAnalytics != null) {
            signupAnalytics.ToggleMessage();
            unit = Unit.INSTANCE;
        }
        int i3 = WakelockPlusApiCompanioncodec2 + 63;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 98 / 0;
        }
        return unit;
    }

    public final Unit ICustomTabsService() {
        int i = 2 % 2;
        UserStatusAnalytics userStatusAnalytics = this.WakelockPlusApiCodec;
        Unit unit = null;
        if (userStatusAnalytics != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 13;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            userStatusAnalytics.ToggleMessage();
            if (i3 == 0) {
                Unit unit2 = Unit.INSTANCE;
                unit.hashCode();
                throw null;
            }
            unit = Unit.INSTANCE;
        }
        int i4 = _BOUNDARY + 75;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final Unit ICustomTabsCallbackStub() {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        UserStatusAnalytics userStatusAnalytics = this.WakelockPlusApiCodec;
        if (userStatusAnalytics != null) {
            int i5 = i3 + 49;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            userStatusAnalytics.ColorUtilsCompanion();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        int i7 = _BOUNDARY + 79;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        if (i7 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        if ((r2 % 2) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        r0 = 4 % 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        r2 = r2 + 13;
        br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel._BOUNDARY = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1.ColorUtilsCompanion();
        r1 = kotlin.Unit.INSTANCE;
        r2 = br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel._BOUNDARY + 123;
        br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel.WakelockPlusApiCompanioncodec2 = r2 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Unit _CREATION() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel._BOUNDARY
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics r1 = r4.FlutterError
            r3 = 24
            int r3 = r3 / 0
            if (r1 == 0) goto L2f
            goto L1b
        L17:
            br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics r1 = r4.FlutterError
            if (r1 == 0) goto L2f
        L1b:
            r1.ColorUtilsCompanion()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            int r2 = br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel._BOUNDARY
            int r2 = r2 + 123
            int r3 = r2 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel.WakelockPlusApiCompanioncodec2 = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L37
            r0 = 4
            int r0 = r0 % 5
            goto L37
        L2f:
            int r2 = r2 + 13
            int r1 = r2 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel._BOUNDARY = r1
            int r2 = r2 % r0
            r1 = 0
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel._CREATION():kotlin.Unit");
    }

    public final Unit WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 49;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SignupAnalytics signupAnalytics = this.FlutterError;
        if (signupAnalytics == null) {
            return null;
        }
        signupAnalytics.IsEnabledMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 13;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        SignupViewModel signupViewModel = (SignupViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 51;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            SignupAnalytics signupAnalytics = signupViewModel.FlutterError;
            obj.hashCode();
            throw null;
        }
        SignupAnalytics signupAnalytics2 = signupViewModel.FlutterError;
        if (signupAnalytics2 != null) {
            signupAnalytics2.IsEnabledMessageCompanion();
            return Unit.INSTANCE;
        }
        int i4 = i3 + 97;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/viewmodel/SignupViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SignupViewModel signupViewModel = (SignupViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SignupInteractor signupInteractorColorUtilsCompanion = ColorUtilsCompanion(signupViewModel);
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        return signupInteractorColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsCallbackStubProxy();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEventICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy();
        int i3 = WakelockPlusApiCompanioncodec2 + 125;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventICustomTabsCallbackStubProxy;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsServiceDefault = ICustomTabsServiceDefault();
        int i4 = _BOUNDARY + 73;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsServiceDefault;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegate
    public final void FlutterError(String str, String str2, String str3, String str4, String str5, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.ToggleMessageCompanion.FlutterError(str, str2, str3, str4, str5, faceTecFaceScanResultCallback);
        int i4 = WakelockPlusApiCompanioncodec2 + 35;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public final Unit ArtificialStackFrames() {
        return (Unit) ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -2118117321, new Object[]{this}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 2118117329);
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegate
    public final void FlutterError(UserActivity userActivity, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(userActivity, "");
        Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
        if (i3 != 0) {
            this.ToggleMessageCompanion.FlutterError(userActivity, facialBiometricsResult);
            throw null;
        }
        this.ToggleMessageCompanion.FlutterError(userActivity, facialBiometricsResult);
        int i4 = _BOUNDARY + 105;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
    }

    public final void IsEnabledMessage(String str) {
        ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1290316296, new Object[]{this, str}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1290316293);
    }

    public final void IsEnabledMessageCompanion(FacialBiometricsResult facialBiometricsResult, FaceTecSessionStatus faceTecSessionStatus) {
        ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1667774812, new Object[]{this, facialBiometricsResult, faceTecSessionStatus}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1667774806);
    }

    public final void ColorUtils(FacialBiometricsResult facialBiometricsResult) {
        ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1898718062, new Object[]{this, facialBiometricsResult}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1898718057);
    }

    public final SingleLiveEvent<Integer> WakelockPlusApiCodec() {
        return (SingleLiveEvent) ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1634275249, new Object[]{this}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1634275256);
    }

    public final SingleLiveEvent<SignUpResultVO.Success> Messages_gKt() {
        return (SingleLiveEvent) ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1972509993, new Object[]{this}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1972509993);
    }

    public final InitializeDetailsVO WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 61;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        InitializeDetailsVO initializeDetailsVO = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 52 / 0;
        }
        return initializeDetailsVO;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegate
    public final LiveData<FacialBiometricsResult> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        LiveData<FacialBiometricsResult> liveDataIsEnabledMessage = this.ToggleMessageCompanion.IsEnabledMessage();
        int i4 = _BOUNDARY + 39;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return liveDataIsEnabledMessage;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegate
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessageCompanion.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 29;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ICustomTabsCallbackDefault + 27;
        CoroutineDebuggingKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanion() {
        int iColorUtilsCompanion = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
        int iColorUtilsCompanion3 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
        return (SingleLiveEvent) ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -615061367, new Object[0], iColorUtilsCompanion, iColorUtilsCompanion2, iColorUtilsCompanion3, 615061369);
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsServiceStubProxy();
        }
        ICustomTabsServiceStubProxy();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource FlutterError(SignupInteractor signupInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(signupInteractor);
        }
        ColorUtilsCompanion(signupInteractor);
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventIEngagementSignalsCallback = IEngagementSignalsCallback();
        int i4 = WakelockPlusApiCompanioncodec2 + 103;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return singleLiveEventIEngagementSignalsCallback;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        _BOUNDARY = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            FlutterError(function1, obj);
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 51;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSourceFlutterError;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SignupViewModel signupViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(signupViewModel, th);
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 47;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ SignupInteractor IsEnabledMessageCompanion(SignupViewModel signupViewModel) {
        return (SignupInteractor) ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1612410146, new Object[]{signupViewModel}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1612410150);
    }

    public static /* synthetic */ Unit ColorUtils(SignupViewModel signupViewModel, RequestResult requestResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(signupViewModel, requestResult);
        int i4 = _BOUNDARY + 1;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int iColorUtilsCompanion = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
        int iColorUtilsCompanion3 = DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion();
        return (SingleLiveEvent) ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1712056011, new Object[0], iColorUtilsCompanion, iColorUtilsCompanion2, iColorUtilsCompanion3, -1712056010);
    }
}
