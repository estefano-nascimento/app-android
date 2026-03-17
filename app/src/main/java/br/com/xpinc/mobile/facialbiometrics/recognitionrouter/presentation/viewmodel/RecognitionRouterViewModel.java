package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.LiveDataReactiveStreams;
import androidx.view.MediatorLiveData;
import androidx.view.ViewModel;
import androidx.view.ViewModelProvider;
import androidx.view.viewmodel.CreationExtras;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.FeatureManager;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow;
import br.com.xpinc.mobile.facialbiometrics.network.RequestResult;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.UserStatusResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.VerifyResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractor;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.InitializeDetailsVO;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterAnalytics;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.model.RecognitionRouterViewModelEvent;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel;
import br.com.xpinc.mobile.facialbiometrics.shared.BaseViewModel;
import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsUserStatusEnum;
import br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003IJKBE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J5\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0018\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\"\u0010#J!\u0010 \u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020$2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b \u0010%J\r\u0010&\u001a\u00020\u0011¢\u0006\u0004\b&\u0010\u0013J\r\u0010'\u001a\u00020\u0011¢\u0006\u0004\b'\u0010\u0013R\u0016\u0010\"\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010-R\u0014\u0010\u0018\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00100R\u0014\u0010(\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010/R\u0016\u00102\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00101R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u000204038\u0007¢\u0006\f\n\u0004\b&\u00105\u001a\u0004\b6\u00107R \u0010&\u001a\b\u0012\u0004\u0012\u000209088\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010:\u001a\u0004\b,\u0010;R \u00106\u001a\b\u0012\u0004\u0012\u00020=0<8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010>\u001a\u0004\b2\u0010?R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020@038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\b(\u00107R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u001c8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0018\u0010A\u001a\u0004\b\"\u0010BR&\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u00110C8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010E\u001a\u0004\b\u0018\u0010FR\u001e\u0010*\u001a\u0004\u0018\u00010\u00168\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b6\u0010G\u001a\u0004\b\u001d\u0010H"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/BaseViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractor;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "p1", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "p2", "", "p3", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;", "p4", "p5", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalytics;", "p6", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractor;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;ZLbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;ZLbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalytics;)V", "", "WakelockPlusApiCompanioncodec2", "()V", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/VerifyResponse;", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/VerifyResponse;)V", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;)V", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)V", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserStatusReasonEnum;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserStatusReasonEnum;Ljava/lang/String;)V", "ToggleMessage", "Messages_gKt", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractor;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "ArtificialStackFrames", "Z", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalytics;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessageCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/MediatorLiveData;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "Landroidx/lifecycle/MediatorLiveData;", "()Landroidx/lifecycle/MediatorLiveData;", "Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowOtpDialog;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$VerifyState$VerifyResult;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "()Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$UiEvents;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Ljava/lang/String;", "()Ljava/lang/String;", "Factory", "UiEvents", "VerifyState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RecognitionRouterViewModel extends BaseViewModel {
    private static int ICustomTabsCallbackDefault = 1;
    private static int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private InitializeDetailsVO WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RecognitionRouterAnalytics WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AppSchedulers IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FeatureManager FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MediatorLiveData<FacialBiometricsResult> ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SingleLiveEvent<RecognitionRouterViewModelEvent> Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Function1<UiEvents, Unit> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final RecognitionRouterInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final UserFlow IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final LiveData<RecognitionRouterViewModelEvent.ShowOtpDialog> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final SingleLiveEvent<VerifyState.VerifyResult> WakelockPlusApiCodec;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        Object objIsEnabledMessage;
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = ~i2;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = (~(i2 | i)) | (~(i7 | i9));
        int i12 = ~(i9 | i6 | i);
        int i13 = i6 + i + i5 + ((-194346734) * i3) + (9035316 * i4);
        int i14 = i13 * i13;
        int i15 = (((-787818500) * i6) - 443744256) + ((-1492047866) * i) + (352114683 * i10) + (i11 * (-352114683)) + ((-352114683) * i12) + ((-1139933184) * i5) + (1190920192 * i3) + (1456996352 * i4) + ((-1774911488) * i14);
        int i16 = (i6 * 1174986172) + 1294669563 + (i * 1174986598) + (i10 * (-213)) + (i11 * 213) + (i12 * 213) + (i5 * 1174986385) + (i3 * (-1060063438)) + (i4 * 107475828) + (i14 * 168099840);
        switch (i15 + (i16 * i16 * 40566784)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            case 9:
                return ToggleMessage(objArr);
            case 10:
                RecognitionRouterInteractor recognitionRouterInteractor = (RecognitionRouterInteractor) objArr[0];
                int i17 = 2 % 2;
                int i18 = WakelockPlusApiCodec + 97;
                ICustomTabsCallbackDefault = i18 % 128;
                int i19 = i18 % 2;
                objIsEnabledMessage = IsEnabledMessage(recognitionRouterInteractor);
                int i20 = WakelockPlusApiCodec + 109;
                ICustomTabsCallbackDefault = i20 % 128;
                int i21 = i20 % 2;
                break;
            case 11:
                return ArtificialStackFrames(objArr);
            case 12:
                return WakelockPlusApiCodec(objArr);
            case 13:
                int i22 = 2 % 2;
                int i23 = WakelockPlusApiCodec + 57;
                ICustomTabsCallbackDefault = i23 % 128;
                int i24 = i23 % 2;
                objIsEnabledMessage = WakelockPlusApiCompanionExternalSyntheticLambda0();
                int i25 = ICustomTabsCallbackDefault + 85;
                WakelockPlusApiCodec = i25 % 128;
                int i26 = i25 % 2;
                break;
            case 14:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            default:
                return FlutterError(objArr);
        }
        return objIsEnabledMessage;
    }

    public RecognitionRouterViewModel(RecognitionRouterInteractor recognitionRouterInteractor, UserFlow userFlow, AppSchedulers appSchedulers, boolean z, FeatureManager featureManager, boolean z2, RecognitionRouterAnalytics recognitionRouterAnalytics) {
        Intrinsics.checkNotNullParameter(userFlow, "");
        Intrinsics.checkNotNullParameter(appSchedulers, "");
        this.ColorUtilsCompanion = recognitionRouterInteractor;
        this.IsEnabledMessage = userFlow;
        this.IsEnabledMessageCompanion = appSchedulers;
        this.ColorUtils = z;
        this.FlutterError = featureManager;
        this.WakelockPlusApiCompanion = z2;
        this.WakelockPlusApi = recognitionRouterAnalytics;
        this.Messages_gKt = new SingleLiveEvent<>();
        MediatorLiveData<FacialBiometricsResult> mediatorLiveData = new MediatorLiveData<>();
        this.ToggleMessage = mediatorLiveData;
        this.WakelockPlusApiCodec = new SingleLiveEvent<>();
        final PublishSubject publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        Observable observableShare = publishSubjectIsEnabledMessage.distinctUntilChanged().share();
        Observable observableOfType = observableShare.ofType(UiEvents.ShowOtpDialog.class);
        Observable observableOfType2 = observableShare.ofType(UiEvents.ValidateBiometricCapture.class);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 35;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                RecognitionRouterViewModel recognitionRouterViewModel = this.IsEnabledMessage;
                RecognitionRouterViewModel.UiEvents.ValidateBiometricCapture validateBiometricCapture = (RecognitionRouterViewModel.UiEvents.ValidateBiometricCapture) obj;
                if (i3 == 0) {
                    return RecognitionRouterViewModel.IsEnabledMessageCompanion(recognitionRouterViewModel, validateBiometricCapture);
                }
                Unit unitIsEnabledMessageCompanion = RecognitionRouterViewModel.IsEnabledMessageCompanion(recognitionRouterViewModel, validateBiometricCapture);
                int i4 = 12 / 0;
                return unitIsEnabledMessageCompanion;
            }
        };
        Observable observableDoOnNext = observableOfType2.doOnNext(new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 121;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                RecognitionRouterViewModel.ColorUtils(-916866885, new Object[]{function1, obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 916866899);
                int i4 = IsEnabledMessage + 79;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda14
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                boolean zIsEnabledMessage = RecognitionRouterViewModel.IsEnabledMessage((RecognitionRouterViewModel.UiEvents.ValidateBiometricCapture) obj);
                if (i3 == 0) {
                    return Boolean.valueOf(zIsEnabledMessage);
                }
                int i4 = 83 / 0;
                return Boolean.valueOf(zIsEnabledMessage);
            }
        };
        Observable observableFilter = observableDoOnNext.filter(new Predicate() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 57;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                boolean zToggleMessageCompanion = RecognitionRouterViewModel.ToggleMessageCompanion(function12, obj);
                int i4 = IsEnabledMessage + 87;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return zToggleMessageCompanion;
                }
                throw null;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 69;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                FacialBiometricsResult.BiometrySuccess biometrySuccessColorUtilsCompanion = RecognitionRouterViewModel.ColorUtilsCompanion((RecognitionRouterViewModel.UiEvents.ValidateBiometricCapture) obj);
                if (i3 == 0) {
                    int i4 = 68 / 0;
                }
                int i5 = FlutterError + 125;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return biometrySuccessColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowable = observableFilter.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 79;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                FacialBiometricsResult.BiometrySuccess biometrySuccessColorUtilsCompanion = RecognitionRouterViewModel.ColorUtilsCompanion(function13, obj);
                int i4 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return biometrySuccessColorUtilsCompanion;
                }
                throw null;
            }
        }).toFlowable(BackpressureStrategy.BUFFER);
        Intrinsics.checkNotNullExpressionValue(flowable, "");
        mediatorLiveData.addSource(LiveDataReactiveStreams.fromPublisher(flowable), new RecognitionRouterViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda18
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtils + 77;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                RecognitionRouterViewModel recognitionRouterViewModel = this.IsEnabledMessageCompanion;
                FacialBiometricsResult.BiometrySuccess biometrySuccess = (FacialBiometricsResult.BiometrySuccess) obj;
                if (i3 == 0) {
                    return RecognitionRouterViewModel.ColorUtils(recognitionRouterViewModel, biometrySuccess);
                }
                RecognitionRouterViewModel.ColorUtils(recognitionRouterViewModel, biometrySuccess);
                throw null;
            }
        }));
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda19
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtils + 5;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                RecognitionRouterViewModelEvent.ShowOtpDialog showOtpDialog = (RecognitionRouterViewModelEvent.ShowOtpDialog) RecognitionRouterViewModel.ColorUtils(94752982, new Object[]{(RecognitionRouterViewModel.UiEvents.ShowOtpDialog) obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -94752970);
                int i4 = ColorUtils + 51;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return showOtpDialog;
                }
                throw null;
            }
        };
        Flowable flowable2 = observableOfType.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                RecognitionRouterViewModelEvent.ShowOtpDialog showOtpDialogWakelockPlusApi = RecognitionRouterViewModel.WakelockPlusApi(function14, obj);
                int i4 = IsEnabledMessage + 93;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return showOtpDialogWakelockPlusApi;
                }
                throw null;
            }
        }).toFlowable(BackpressureStrategy.BUFFER);
        Intrinsics.checkNotNullExpressionValue(flowable2, "");
        this.ToggleMessageCompanion = LiveDataReactiveStreams.fromPublisher(flowable2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtils + 13;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Unit unitIsEnabledMessage = RecognitionRouterViewModel.IsEnabledMessage(publishSubjectIsEnabledMessage, (RecognitionRouterViewModel.UiEvents) obj);
                int i4 = IsEnabledMessage + 31;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        };
        ColorUtils(14527470, new Object[]{this}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -14527467);
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0017R\u0016\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0016\u0010$\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractor;", "p1", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "p2", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "p3", "p4", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;", "p5", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalytics;", "p6", "<init>", "(ZLbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractor;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;ZLbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalytics;)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "Z", "FlutterError", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractor;", "ColorUtils", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;", "ToggleMessage", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalytics;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Factory implements ViewModelProvider.Factory {
        private static int Messages_gKt = 0;
        private static int WakelockPlusApi = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final AppSchedulers IsEnabledMessageCompanion;
        private final boolean ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final RecognitionRouterInteractor ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final RecognitionRouterAnalytics Messages_gKt;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final FeatureManager ToggleMessage;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final boolean FlutterError;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final UserFlow IsEnabledMessage;

        public Factory(boolean z, RecognitionRouterInteractor recognitionRouterInteractor, UserFlow userFlow, AppSchedulers appSchedulers, boolean z2, FeatureManager featureManager, RecognitionRouterAnalytics recognitionRouterAnalytics) {
            Intrinsics.checkNotNullParameter(userFlow, "");
            Intrinsics.checkNotNullParameter(appSchedulers, "");
            this.ColorUtilsCompanion = z;
            this.ColorUtils = recognitionRouterInteractor;
            this.IsEnabledMessage = userFlow;
            this.IsEnabledMessageCompanion = appSchedulers;
            this.FlutterError = z2;
            this.ToggleMessage = featureManager;
            this.Messages_gKt = recognitionRouterAnalytics;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterViewModel][Factory] Criando VM");
            RecognitionRouterViewModel recognitionRouterViewModel = new RecognitionRouterViewModel(this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError, this.ToggleMessage, this.ColorUtilsCompanion, this.Messages_gKt);
            int i2 = WakelockPlusApi + 9;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            return recognitionRouterViewModel;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 13;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }
            ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) objArr[0];
        UiEvents.ValidateBiometricCapture validateBiometricCapture = (UiEvents.ValidateBiometricCapture) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 51;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
            recognitionRouterViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = validateBiometricCapture.FlutterError();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
        recognitionRouterViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = validateBiometricCapture.FlutterError();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 49;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 97;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final boolean IsEnabledMessageCompanion(UiEvents.ValidateBiometricCapture validateBiometricCapture) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(validateBiometricCapture, "");
            return validateBiometricCapture.ColorUtils();
        }
        Intrinsics.checkNotNullParameter(validateBiometricCapture, "");
        validateBiometricCapture.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 19;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = 7 / 0;
        return zBooleanValue;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 77;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        FacialBiometricsResult.BiometrySuccess biometrySuccess = (FacialBiometricsResult.BiometrySuccess) function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 119;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return biometrySuccess;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final FacialBiometricsResult.BiometrySuccess FlutterError(UiEvents.ValidateBiometricCapture validateBiometricCapture) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(validateBiometricCapture, "");
        FacialBiometricsResult.BiometrySuccess biometrySuccess = new FacialBiometricsResult.BiometrySuccess(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, validateBiometricCapture.FlutterError(), 1, null);
        int i2 = WakelockPlusApiCodec + 79;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return biometrySuccess;
    }

    private static final Unit ColorUtilsCompanion(RecognitionRouterViewModel recognitionRouterViewModel, FacialBiometricsResult.BiometrySuccess biometrySuccess) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 119;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
            recognitionRouterViewModel.ToggleMessage.setValue(biometrySuccess);
            unit = Unit.INSTANCE;
            int i3 = 73 / 0;
        } else {
            Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
            recognitionRouterViewModel.ToggleMessage.setValue(biometrySuccess);
            unit = Unit.INSTANCE;
        }
        int i4 = ICustomTabsCallbackDefault + 35;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final RecognitionRouterViewModelEvent.ShowOtpDialog ColorUtilsCompanion(UiEvents.ShowOtpDialog showOtpDialog) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(showOtpDialog, "");
        RecognitionRouterViewModelEvent.ShowOtpDialog showOtpDialog2 = new RecognitionRouterViewModelEvent.ShowOtpDialog(showOtpDialog.FlutterError());
        int i2 = ICustomTabsCallbackDefault + 91;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return showOtpDialog2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RecognitionRouterViewModelEvent.ShowOtpDialog showOtpDialog = (RecognitionRouterViewModelEvent.ShowOtpDialog) function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 57;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return showOtpDialog;
    }

    private static final Unit ColorUtilsCompanion(PublishSubject publishSubject, UiEvents uiEvents) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 111;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(uiEvents, "");
        publishSubject.onNext(uiEvents);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackDefault + 37;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) objArr[0];
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        boolean z = recognitionRouterViewModel.WakelockPlusApiCompanion;
        StringBuilder sb = new StringBuilder("[RecognitionRouterViewModel][initFlow] isLegacyFlow: ");
        sb.append(z);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        Object obj = null;
        if (!(!recognitionRouterViewModel.IsEnabledMessage.getSignup())) {
            int i2 = WakelockPlusApiCodec + 37;
            ICustomTabsCallbackDefault = i2 % 128;
            int i3 = i2 % 2;
            recognitionRouterViewModel.WakelockPlusApiCodec();
            int i4 = ICustomTabsCallbackDefault + 31;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        }
        recognitionRouterViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
        return null;
    }

    private static final RecognitionRouterInteractor ColorUtils(RecognitionRouterViewModel recognitionRouterViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 93;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
        RecognitionRouterInteractor recognitionRouterInteractor = recognitionRouterViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(recognitionRouterInteractor);
        int i4 = WakelockPlusApiCodec + 51;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return recognitionRouterInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable_BOUNDARY = _BOUNDARY();
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                RecognitionRouterInteractor recognitionRouterInteractor;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 75;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    recognitionRouterInteractor = (RecognitionRouterInteractor) RecognitionRouterViewModel.ColorUtils(-1288409185, new Object[]{this.ColorUtilsCompanion}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 1288409192);
                    int i4 = 44 / 0;
                } else {
                    recognitionRouterInteractor = (RecognitionRouterInteractor) RecognitionRouterViewModel.ColorUtils(-1288409185, new Object[]{this.ColorUtilsCompanion}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 1288409192);
                }
                int i5 = FlutterError + 37;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return recognitionRouterInteractor;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 117;
                ColorUtils = i3 % 128;
                RecognitionRouterInteractor recognitionRouterInteractor = (RecognitionRouterInteractor) obj;
                if (i3 % 2 == 0) {
                    RecognitionRouterViewModel.IsEnabledMessageCompanion(recognitionRouterInteractor);
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessageCompanion = RecognitionRouterViewModel.IsEnabledMessageCompanion(recognitionRouterInteractor);
                int i4 = ColorUtils + 113;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        };
        Single singleObserveOn = singleFromCallable.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = RecognitionRouterViewModel.ColorUtils(function1, obj);
                if (i4 == 0) {
                    int i5 = 92 / 0;
                }
                return singleSourceColorUtils;
            }
        }).subscribeOn(this.IsEnabledMessageCompanion.ColorUtilsCompanion()).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        ColorUtilsCompanion(compositeDisposable_BOUNDARY, SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = FlutterError + 31;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    unit = (Unit) RecognitionRouterViewModel.ColorUtils(2067040692, new Object[]{this.IsEnabledMessageCompanion, (Throwable) obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -2067040691);
                    int i4 = 85 / 0;
                } else {
                    unit = (Unit) RecognitionRouterViewModel.ColorUtils(2067040692, new Object[]{this.IsEnabledMessageCompanion, (Throwable) obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -2067040691);
                }
                int i5 = FlutterError + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 85 / 0;
                }
                return unit;
            }
        }, new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                RecognitionRouterViewModel recognitionRouterViewModel = this.IsEnabledMessage;
                RequestResult requestResult = (RequestResult) obj;
                if (i4 == 0) {
                    return RecognitionRouterViewModel.IsEnabledMessageCompanion(recognitionRouterViewModel, requestResult);
                }
                RecognitionRouterViewModel.IsEnabledMessageCompanion(recognitionRouterViewModel, requestResult);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCodec + 107;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final SingleSource FlutterError(RecognitionRouterInteractor recognitionRouterInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 101;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(recognitionRouterInteractor, "");
            return recognitionRouterInteractor.IsEnabledMessageCompanion();
        }
        Intrinsics.checkNotNullParameter(recognitionRouterInteractor, "");
        recognitionRouterInteractor.IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 18 / 0;
        return singleSource;
    }

    private static final Unit ColorUtils(RecognitionRouterViewModel recognitionRouterViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        recognitionRouterViewModel.ToggleMessage.setValue(new FacialBiometricsResult.DataError.UserStatus(th.getMessage()));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCodec + 115;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit ColorUtils(RecognitionRouterViewModel recognitionRouterViewModel, RequestResult requestResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 41;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
        if (requestResult instanceof RequestResult.Success) {
            RequestResult.Success success = (RequestResult.Success) requestResult;
            if (WhenMappings.$EnumSwitchMapping$0[((UserStatusResponse) success.ColorUtils()).getStatus().ordinal()] == 1) {
                recognitionRouterViewModel.Messages_gKt.setValue(RecognitionRouterViewModelEvent.OpenBiometrySignup.INSTANCE);
            } else {
                recognitionRouterViewModel.IsEnabledMessageCompanion(((UserStatusResponse) success.ColorUtils()).getStatus());
            }
        } else {
            if (!(requestResult instanceof RequestResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = WakelockPlusApiCodec + 83;
            ICustomTabsCallbackDefault = i4 % 128;
            int i5 = i4 % 2;
            recognitionRouterViewModel.ToggleMessage.setValue(((RequestResult.Error) requestResult).IsEnabledMessageCompanion());
        }
        return Unit.INSTANCE;
    }

    private static final RecognitionRouterInteractor ToggleMessageCompanion(RecognitionRouterViewModel recognitionRouterViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 117;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
            Intrinsics.checkNotNull(recognitionRouterViewModel.ColorUtilsCompanion);
            throw null;
        }
        Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
        RecognitionRouterInteractor recognitionRouterInteractor = recognitionRouterViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(recognitionRouterInteractor);
        return recognitionRouterInteractor;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable_BOUNDARY = _BOUNDARY();
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda25
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RecognitionRouterInteractor recognitionRouterInteractorIsEnabledMessageCompanion = RecognitionRouterViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                if (i4 != 0) {
                    int i5 = 21 / 0;
                }
                return recognitionRouterInteractorIsEnabledMessageCompanion;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda26
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i3 % 128;
                RecognitionRouterInteractor recognitionRouterInteractor = (RecognitionRouterInteractor) obj;
                Object[] objArr = new Object[1];
                if (i3 % 2 != 0) {
                    objArr[0] = recognitionRouterInteractor;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                objArr[0] = recognitionRouterInteractor;
                SingleSource singleSource = (SingleSource) RecognitionRouterViewModel.ColorUtils(1811214420, objArr, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -1811214410);
                int i4 = IsEnabledMessage + 87;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleSource;
            }
        };
        Single singleObserveOn = singleFromCallable.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda27
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                SingleSource singleSourceToggleMessage;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    singleSourceToggleMessage = RecognitionRouterViewModel.ToggleMessage(function1, obj);
                    int i4 = 37 / 0;
                } else {
                    singleSourceToggleMessage = RecognitionRouterViewModel.ToggleMessage(function1, obj);
                }
                int i5 = ColorUtilsCompanion + 45;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceToggleMessage;
            }
        }).subscribeOn(this.IsEnabledMessageCompanion.ColorUtilsCompanion()).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        ColorUtilsCompanion(compositeDisposable_BOUNDARY, SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda28
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RecognitionRouterViewModel recognitionRouterViewModel = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return RecognitionRouterViewModel.ColorUtilsCompanion(recognitionRouterViewModel, th);
                }
                RecognitionRouterViewModel.ColorUtilsCompanion(recognitionRouterViewModel, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda29
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    RecognitionRouterViewModel.IsEnabledMessage(this.IsEnabledMessage, (RequestResult) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = RecognitionRouterViewModel.IsEnabledMessage(this.IsEnabledMessage, (RequestResult) obj);
                int i4 = IsEnabledMessageCompanion + 103;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ICustomTabsCallbackDefault + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final SingleSource IsEnabledMessage(RecognitionRouterInteractor recognitionRouterInteractor) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 111;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterInteractor, "");
        Single<RequestResult<InitializeDetailsVO>> singleColorUtilsCompanion = recognitionRouterInteractor.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCodec + 81;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    private static final SingleSource WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 5;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final Unit FlutterError(RecognitionRouterViewModel recognitionRouterViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        recognitionRouterViewModel.ToggleMessage.setValue(new FacialBiometricsResult.DataError.Validate(th.getMessage()));
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsCallbackDefault + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel r3, br.com.xpinc.mobile.facialbiometrics.network.RequestResult r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel.WakelockPlusApiCodec
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel.ICustomTabsCallbackDefault = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r1 = r4 instanceof br.com.xpinc.mobile.facialbiometrics.network.RequestResult.Success
            r2 = 24
            int r2 = r2 / 0
            if (r1 == 0) goto L38
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r1 = r4 instanceof br.com.xpinc.mobile.facialbiometrics.network.RequestResult.Success
            if (r1 == 0) goto L38
        L23:
            br.com.xpinc.mobile.facialbiometrics.network.RequestResult$Success r4 = (br.com.xpinc.mobile.facialbiometrics.network.RequestResult.Success) r4
            java.lang.Object r4 = r4.ColorUtils()
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.InitializeDetailsVO r4 = (br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.InitializeDetailsVO) r4
            r3.FlutterError(r4)
            int r3 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel.ICustomTabsCallbackDefault
            int r3 = r3 + 107
            int r4 = r3 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel.WakelockPlusApiCodec = r4
            int r3 = r3 % r0
            goto L47
        L38:
            boolean r0 = r4 instanceof br.com.xpinc.mobile.facialbiometrics.network.RequestResult.Error
            if (r0 == 0) goto L4a
            androidx.lifecycle.MediatorLiveData<br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult> r3 = r3.ToggleMessage
            br.com.xpinc.mobile.facialbiometrics.network.RequestResult$Error r4 = (br.com.xpinc.mobile.facialbiometrics.network.RequestResult.Error) r4
            br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult r4 = r4.IsEnabledMessageCompanion()
            r3.setValue(r4)
        L47:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L4a:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel.FlutterError(br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel, br.com.xpinc.mobile.facialbiometrics.network.RequestResult):kotlin.Unit");
    }

    private static final RecognitionRouterInteractor ToggleMessage(RecognitionRouterViewModel recognitionRouterViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 3;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
            Intrinsics.checkNotNull(recognitionRouterViewModel.ColorUtilsCompanion);
            throw null;
        }
        Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
        RecognitionRouterInteractor recognitionRouterInteractor = recognitionRouterViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(recognitionRouterInteractor);
        int i3 = WakelockPlusApiCodec + 111;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            return recognitionRouterInteractor;
        }
        throw null;
    }

    public final void ColorUtils(final String p0, final String p1, final String p2, final long p3, final String p4) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p4, "");
        CompositeDisposable compositeDisposable_BOUNDARY = _BOUNDARY();
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                FlutterError = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    RecognitionRouterViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion);
                    obj.hashCode();
                    throw null;
                }
                RecognitionRouterInteractor recognitionRouterInteractorIsEnabledMessage = RecognitionRouterViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion);
                int i4 = ColorUtils + 123;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return recognitionRouterInteractorIsEnabledMessage;
                }
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda2
            private static int Messages_gKt = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = Messages_gKt + 67;
                ToggleMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return RecognitionRouterViewModel.ColorUtilsCompanion(p0, p1, p2, p3, p4, (RecognitionRouterInteractor) obj);
                }
                RecognitionRouterViewModel.ColorUtilsCompanion(p0, p1, p2, p3, p4, (RecognitionRouterInteractor) obj);
                throw null;
            }
        };
        Single singleObserveOn = singleFromCallable.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = RecognitionRouterViewModel.FlutterError(function1, obj);
                int i5 = ColorUtils + 71;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceFlutterError;
                }
                throw null;
            }
        }).subscribeOn(this.IsEnabledMessageCompanion.ColorUtilsCompanion()).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        ColorUtilsCompanion(compositeDisposable_BOUNDARY, SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RecognitionRouterViewModel recognitionRouterViewModel = this.IsEnabledMessage;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return RecognitionRouterViewModel.IsEnabledMessageCompanion(recognitionRouterViewModel, th);
                }
                Unit unitIsEnabledMessageCompanion = RecognitionRouterViewModel.IsEnabledMessageCompanion(recognitionRouterViewModel, th);
                int i5 = 0 / 0;
                return unitIsEnabledMessageCompanion;
            }
        }, new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) RecognitionRouterViewModel.ColorUtils(-1118468834, new Object[]{this.ColorUtilsCompanion, (RequestResult) obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 1118468834);
                int i5 = IsEnabledMessageCompanion + 65;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = ICustomTabsCallbackDefault + 113;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final SingleSource CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(String str, String str2, String str3, long j, String str4, RecognitionRouterInteractor recognitionRouterInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 97;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(recognitionRouterInteractor, "");
        Single<RequestResult<VerifyResponse>> singleFlutterError = recognitionRouterInteractor.FlutterError(str, str2, str3, j, str4);
        int i4 = ICustomTabsCallbackDefault + 103;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return singleFlutterError;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        recognitionRouterViewModel.ToggleMessage.setValue(new FacialBiometricsResult.BiometryException(null, th.getMessage(), 1, null));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCodec + 7;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit Messages_gKt(RecognitionRouterViewModel recognitionRouterViewModel, RequestResult requestResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 59;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
        if (!(requestResult instanceof RequestResult.Success)) {
            recognitionRouterViewModel.ToggleMessage.setValue(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
        } else {
            FeatureManager featureManager = recognitionRouterViewModel.FlutterError;
            if (featureManager == null || !featureManager.ColorUtils()) {
                recognitionRouterViewModel.ToggleMessage.setValue(new FacialBiometricsResult.BiometrySuccess(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, ((VerifyResponse) ((RequestResult.Success) requestResult).ColorUtils()).getTransactionId(), 1, null));
            } else {
                int i4 = WakelockPlusApiCodec + 37;
                ICustomTabsCallbackDefault = i4 % 128;
                if (i4 % 2 == 0) {
                    ColorUtils(1432776597, new Object[]{recognitionRouterViewModel, (VerifyResponse) ((RequestResult.Success) requestResult).ColorUtils()}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -1432776591);
                    int i5 = 21 / 0;
                } else {
                    ColorUtils(1432776597, new Object[]{recognitionRouterViewModel, (VerifyResponse) ((RequestResult.Success) requestResult).ColorUtils()}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -1432776591);
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) objArr[0];
        VerifyResponse verifyResponse = (VerifyResponse) objArr[1];
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[RecognitionRouterViewModel][handleVerifyResponse] response: ");
        sb.append(verifyResponse);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        Object obj = null;
        if (verifyResponse.getWasProcessed()) {
            FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterViewModel][handleVerifyResponse] VerifyResult");
            recognitionRouterViewModel.WakelockPlusApiCodec.setValue(new VerifyState.VerifyResult(verifyResponse.getScanResultBlob(), verifyResponse.getSuccess(), verifyResponse.getWasProcessed(), verifyResponse.getTransactionId()));
            int i2 = ICustomTabsCallbackDefault + 73;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 == 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        }
        recognitionRouterViewModel.ToggleMessage.setValue(new FacialBiometricsResult.DataError.NotProcessed(verifyResponse.getTransactionId()));
        return null;
    }

    private final void FlutterError(InitializeDetailsVO p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 59;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterViewModel][initializeV3SDK] ShowTakePictureV3");
        this.WakelockPlusApiCompanioncodec2 = p0;
        this.Messages_gKt.setValue(RecognitionRouterViewModelEvent.OpenBiometryCheck.INSTANCE);
        int i4 = WakelockPlusApiCodec + 37;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(FacialBiometricsUserStatusEnum p0) {
        RecognitionRouterViewModelEvent.Finish finish;
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[RecognitionRouterViewModel][finishWithStatus] userStatus: ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        boolean z = true;
        if (p0 != FacialBiometricsUserStatusEnum.INACTIVE && (!this.ColorUtils)) {
            int i2 = WakelockPlusApiCodec + 71;
            ICustomTabsCallbackDefault = i2 % 128;
            if (i2 % 2 != 0) {
                z = false;
            }
        }
        SingleLiveEvent<RecognitionRouterViewModelEvent> singleLiveEvent = this.Messages_gKt;
        if (z) {
            FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterViewModel][finishWithStatus] ShowStatus");
            finish = new RecognitionRouterViewModelEvent.ShowStatus(p0);
        } else {
            FacialBiometricsSDK facialBiometricsSDK3 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterViewModel][finishWithStatus] Finish");
            finish = new RecognitionRouterViewModelEvent.Finish(p0);
        }
        singleLiveEvent.setValue(finish);
        int i3 = WakelockPlusApiCodec + 71;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 89;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        if (!(true ^ recognitionRouterViewModel.IsEnabledMessage.getSignup())) {
            int i4 = ICustomTabsCallbackDefault + 71;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 != 0) {
                recognitionRouterViewModel.IsEnabledMessageCompanion(UserStatusReasonEnum.DEVICE_FAILURES_BY_FACETEC_SDK, str);
                obj.hashCode();
                throw null;
            }
            recognitionRouterViewModel.IsEnabledMessageCompanion(UserStatusReasonEnum.DEVICE_FAILURES_BY_FACETEC_SDK, str);
        }
        return null;
    }

    private final void IsEnabledMessageCompanion(final UserStatusReasonEnum p0, final String p1) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable_BOUNDARY = _BOUNDARY();
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RecognitionRouterInteractor recognitionRouterInteractorFlutterError = RecognitionRouterViewModel.FlutterError(this.IsEnabledMessage);
                int i5 = ColorUtilsCompanion + 31;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return recognitionRouterInteractorFlutterError;
                }
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceFlutterError = RecognitionRouterViewModel.FlutterError(p0, p1, (RecognitionRouterInteractor) obj);
                int i5 = ColorUtils + 123;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return completableSourceFlutterError;
                }
                throw null;
            }
        };
        Completable completableObserveOn = singleFromCallable.flatMapCompletable(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceIsEnabledMessageCompanion = RecognitionRouterViewModel.IsEnabledMessageCompanion(function1, obj);
                if (i4 == 0) {
                    int i5 = 89 / 0;
                }
                return completableSourceIsEnabledMessageCompanion;
            }
        }).subscribeOn(this.IsEnabledMessageCompanion.ColorUtilsCompanion()).observeOn(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(completableObserveOn, "");
        ColorUtilsCompanion(compositeDisposable_BOUNDARY, DisposableKt.addTo(SubscribersKt.subscribeBy(completableObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda23
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = RecognitionRouterViewModel.ColorUtils((Throwable) obj);
                int i5 = FlutterError + 35;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }, (Function0<Unit>) new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel$$ExternalSyntheticLambda24
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) RecognitionRouterViewModel.ColorUtils(1264580476, new Object[0], DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -1264580463);
                int i5 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }), _BOUNDARY()));
        int i2 = WakelockPlusApiCodec + 75;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final RecognitionRouterInteractor WakelockPlusApiCompanion(RecognitionRouterViewModel recognitionRouterViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 73;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
            RecognitionRouterInteractor recognitionRouterInteractor = recognitionRouterViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(recognitionRouterInteractor);
            return recognitionRouterInteractor;
        }
        Intrinsics.checkNotNullParameter(recognitionRouterViewModel, "");
        RecognitionRouterInteractor recognitionRouterInteractor2 = recognitionRouterViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(recognitionRouterInteractor2);
        int i3 = 17 / 0;
        return recognitionRouterInteractor2;
    }

    private static final CompletableSource WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 27;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 109;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return completableSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final CompletableSource IsEnabledMessage(UserStatusReasonEnum userStatusReasonEnum, String str, RecognitionRouterInteractor recognitionRouterInteractor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(userStatusReasonEnum, "");
        Intrinsics.checkNotNullParameter(recognitionRouterInteractor, "");
        Completable completableIsEnabledMessageCompanion = recognitionRouterInteractor.IsEnabledMessageCompanion(new UserActivity(userStatusReasonEnum.name(), str));
        int i2 = WakelockPlusApiCodec + 89;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return completableIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 67;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(th, "");
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 59;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 27;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void ToggleMessage() {
        int i = 2 % 2;
        RecognitionRouterAnalytics recognitionRouterAnalytics = this.WakelockPlusApi;
        if (recognitionRouterAnalytics != null) {
            int i2 = WakelockPlusApiCodec + 97;
            ICustomTabsCallbackDefault = i2 % 128;
            int i3 = i2 % 2;
            recognitionRouterAnalytics.FlutterError();
            int i4 = ICustomTabsCallbackDefault + 109;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 49;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        RecognitionRouterAnalytics recognitionRouterAnalytics = this.WakelockPlusApi;
        if (recognitionRouterAnalytics != null) {
            int i4 = i3 + 101;
            ICustomTabsCallbackDefault = i4 % 128;
            int i5 = i4 % 2;
            recognitionRouterAnalytics.IsEnabledMessage();
        }
        int i6 = ICustomTabsCallbackDefault + 67;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$UiEvents;", "", "<init>", "()V", "ShowOtpDialog", "ValidateBiometricCapture", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$UiEvents$ShowOtpDialog;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$UiEvents$ValidateBiometricCapture;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class UiEvents {

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$UiEvents$ShowOtpDialog;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$UiEvents;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "FlutterError", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ShowOtpDialog extends UiEvents {
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final OtpToken ColorUtils;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowOtpDialog(OtpToken otpToken) {
                super(null);
                Intrinsics.checkNotNullParameter(otpToken, "");
                this.ColorUtils = otpToken;
            }

            public final String toString() {
                int i = 2 % 2;
                OtpToken otpToken = this.ColorUtils;
                StringBuilder sb = new StringBuilder("ShowOtpDialog(ColorUtils=");
                sb.append(otpToken);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 53;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = FlutterError + 95;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.ColorUtils.hashCode();
                int i4 = FlutterError + 5;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final OtpToken FlutterError() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 85;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return this.ColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 71;
                int i3 = i2 % 128;
                FlutterError = i3;
                if (i2 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof ShowOtpDialog)) {
                    int i4 = i3 + 21;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                if (!Intrinsics.areEqual(this.ColorUtils, ((ShowOtpDialog) p0).ColorUtils)) {
                    int i6 = FlutterError + 75;
                    int i7 = i6 % 128;
                    IsEnabledMessageCompanion = i7;
                    z = i6 % 2 != 0;
                    int i8 = i7 + 115;
                    FlutterError = i8 % 128;
                    if (i8 % 2 == 0) {
                        int i9 = 13 / 0;
                    }
                }
                return z;
            }
        }

        private UiEvents() {
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0014\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$UiEvents$ValidateBiometricCapture;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$UiEvents;", "", "p0", "", "p1", "<init>", "(ZLjava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Z", "ColorUtils", "()Z", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ValidateBiometricCapture extends UiEvents {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final String ColorUtilsCompanion;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final boolean FlutterError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ValidateBiometricCapture(boolean z, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "");
                this.FlutterError = z;
                this.ColorUtilsCompanion = str;
            }

            public final String toString() {
                int i = 2 % 2;
                boolean z = this.FlutterError;
                String str = this.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder("ValidateBiometricCapture(FlutterError=");
                sb.append(z);
                sb.append(", ColorUtilsCompanion=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                throw null;
            }

            public final boolean ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 97;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                boolean z = this.FlutterError;
                int i5 = i2 + 73;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return z;
                }
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 61;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iM = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
                return i3 == 0 ? (iM - 14) >> this.ColorUtilsCompanion.hashCode() : (iM * 31) + this.ColorUtilsCompanion.hashCode();
            }

            public final String FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 5;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                String str = this.ColorUtilsCompanion;
                int i5 = i3 + 123;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return str;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 57;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                if (i2 % 2 == 0) {
                    throw null;
                }
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof ValidateBiometricCapture)) {
                    return false;
                }
                ValidateBiometricCapture validateBiometricCapture = (ValidateBiometricCapture) p0;
                if (this.FlutterError != validateBiometricCapture.FlutterError) {
                    int i4 = i3 + 79;
                    IsEnabledMessage = i4 % 128;
                    return i4 % 2 != 0;
                }
                if (Intrinsics.areEqual(this.ColorUtilsCompanion, validateBiometricCapture.ColorUtilsCompanion)) {
                    return true;
                }
                int i5 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
        }

        public /* synthetic */ UiEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$VerifyState;", "", "<init>", "()V", "VerifyResult", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$VerifyState$VerifyResult;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class VerifyState {
        private VerifyState() {
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0012\u0010\u001aR\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0015\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$VerifyState$VerifyResult;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$VerifyState;", "", "p0", "", "p1", "p2", "p3", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "FlutterError", "IsEnabledMessage", "Ljava/lang/Boolean;", "ColorUtilsCompanion", "()Ljava/lang/Boolean;", "Z", "()Z", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class VerifyResult extends VerifyState {
            private static int ColorUtilsCompanion = 0;
            private static int WakelockPlusApi = 1;
            private final String ColorUtils;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final boolean IsEnabledMessageCompanion;
            private final Boolean IsEnabledMessage;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final String FlutterError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public VerifyResult(String str, Boolean bool, boolean z, String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str2, "");
                this.ColorUtils = str;
                this.IsEnabledMessage = bool;
                this.IsEnabledMessageCompanion = z;
                this.FlutterError = str2;
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.ColorUtils;
                Boolean bool = this.IsEnabledMessage;
                boolean z = this.IsEnabledMessageCompanion;
                String str2 = this.FlutterError;
                StringBuilder sb = new StringBuilder("VerifyResult(ColorUtils=");
                sb.append(str);
                sb.append(", IsEnabledMessage=");
                sb.append(bool);
                sb.append(", IsEnabledMessageCompanion=");
                sb.append(z);
                sb.append(", FlutterError=");
                sb.append(str2);
                sb.append(")");
                String string = sb.toString();
                int i2 = WakelockPlusApi + 125;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 75;
                WakelockPlusApi = i2 % 128;
                int i3 = i2 % 2;
                String str = this.ColorUtils;
                int iHashCode2 = 0;
                if (str == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                    int i4 = WakelockPlusApi + 41;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 4 / 2;
                    }
                }
                Boolean bool = this.IsEnabledMessage;
                if (bool != null) {
                    int i6 = WakelockPlusApi + 53;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    iHashCode2 = bool.hashCode();
                    int i8 = WakelockPlusApi + 5;
                    ColorUtilsCompanion = i8 % 128;
                    int i9 = i8 % 2;
                }
                int iM = (((((iHashCode * 31) + iHashCode2) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion)) * 31) + this.FlutterError.hashCode();
                int i10 = ColorUtilsCompanion + 27;
                WakelockPlusApi = i10 % 128;
                int i11 = i10 % 2;
                return iM;
            }

            public final boolean ColorUtils() {
                int i = 2 % 2;
                int i2 = WakelockPlusApi + 13;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                int i4 = i2 % 2;
                boolean z = this.IsEnabledMessageCompanion;
                int i5 = i3 + 113;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 != 0) {
                    return z;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final String IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 1;
                WakelockPlusApi = i2 % 128;
                if (i2 % 2 != 0) {
                    return this.FlutterError;
                }
                throw null;
            }

            public final Boolean ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 27;
                WakelockPlusApi = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                Boolean bool = this.IsEnabledMessage;
                int i4 = i2 + 45;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 14 / 0;
                }
                return bool;
            }

            public final String FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 27;
                int i3 = i2 % 128;
                WakelockPlusApi = i3;
                int i4 = i2 % 2;
                String str = this.ColorUtils;
                int i5 = i3 + 69;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return str;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = WakelockPlusApi + 61;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof VerifyResult)) {
                    return false;
                }
                VerifyResult verifyResult = (VerifyResult) p0;
                if (!Intrinsics.areEqual(this.ColorUtils, verifyResult.ColorUtils)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.IsEnabledMessage, verifyResult.IsEnabledMessage)) {
                    int i4 = WakelockPlusApi + 79;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                if (this.IsEnabledMessageCompanion == verifyResult.IsEnabledMessageCompanion) {
                    return !(Intrinsics.areEqual(this.FlutterError, verifyResult.FlutterError) ^ true);
                }
                int i6 = WakelockPlusApi + 29;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
        }

        public /* synthetic */ VerifyState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 7;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApiCodec + 113;
        ICustomTabsCallbackDefault = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        UiEvents.ShowOtpDialog showOtpDialog = (UiEvents.ShowOtpDialog) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 57;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        RecognitionRouterViewModelEvent.ShowOtpDialog showOtpDialogColorUtilsCompanion = ColorUtilsCompanion(showOtpDialog);
        int i4 = WakelockPlusApiCodec + 45;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return showOtpDialogColorUtilsCompanion;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 59;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        LiveData<RecognitionRouterViewModelEvent.ShowOtpDialog> liveData = recognitionRouterViewModel.ToggleMessageCompanion;
        int i5 = i3 + 79;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return liveData;
        }
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 9;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        RecognitionRouterInteractor recognitionRouterInteractorColorUtils = ColorUtils(recognitionRouterViewModel);
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        int i5 = ICustomTabsCallbackDefault + 123;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 13 / 0;
        }
        return recognitionRouterInteractorColorUtils;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(recognitionRouterViewModel, th);
        int i4 = WakelockPlusApiCodec + 107;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) objArr[0];
        RequestResult requestResult = (RequestResult) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 63;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(recognitionRouterViewModel, requestResult);
        }
        Messages_gKt(recognitionRouterViewModel, requestResult);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(String p0) {
        ColorUtils(-1894940223, new Object[]{this, p0}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 1894940227);
    }

    public final SingleLiveEvent<VerifyState.VerifyResult> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 19;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCodec;
        }
        throw null;
    }

    public final LiveData<RecognitionRouterViewModelEvent.ShowOtpDialog> WakelockPlusApi() {
        return (LiveData) ColorUtils(-1207130758, new Object[]{this}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 1207130766);
    }

    public final SingleLiveEvent<RecognitionRouterViewModelEvent> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 81;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<RecognitionRouterViewModelEvent> singleLiveEvent = this.Messages_gKt;
        int i5 = i2 + 51;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }

    public final Function1<UiEvents, Unit> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 67;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        Function1<UiEvents, Unit> function1 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i3 + 83;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 65;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 85;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final InitializeDetailsVO ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault;
        int i3 = i2 + 121;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        InitializeDetailsVO initializeDetailsVO = this.WakelockPlusApiCompanioncodec2;
        int i4 = i2 + 65;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return initializeDetailsVO;
    }

    public final MediatorLiveData<FacialBiometricsResult> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 121;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        MediatorLiveData<FacialBiometricsResult> mediatorLiveData = this.ToggleMessage;
        int i5 = i3 + 33;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return mediatorLiveData;
        }
        throw null;
    }

    private static final Unit ToggleMessageCompanion(RecognitionRouterViewModel recognitionRouterViewModel, Throwable th) {
        return (Unit) ColorUtils(1923758273, new Object[]{recognitionRouterViewModel, th}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -1923758264);
    }

    private final void WakelockPlusApiCompanioncodec2() {
        ColorUtils(14527470, new Object[]{this}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -14527467);
    }

    private final void ColorUtils(VerifyResponse p0) {
        ColorUtils(1432776597, new Object[]{this, p0}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -1432776591);
    }

    private static final RecognitionRouterViewModelEvent.ShowOtpDialog ArtificialStackFrames(Function1 function1, Object obj) {
        return (RecognitionRouterViewModelEvent.ShowOtpDialog) ColorUtils(824393372, new Object[]{function1, obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -824393367);
    }

    private static final FacialBiometricsResult.BiometrySuccess WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        return (FacialBiometricsResult.BiometrySuccess) ColorUtils(-745052286, new Object[]{function1, obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 745052288);
    }

    private static final Unit FlutterError(RecognitionRouterViewModel recognitionRouterViewModel, UiEvents.ValidateBiometricCapture validateBiometricCapture) {
        return (Unit) ColorUtils(-616144453, new Object[]{recognitionRouterViewModel, validateBiometricCapture}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 616144464);
    }

    public static /* synthetic */ RecognitionRouterViewModelEvent.ShowOtpDialog IsEnabledMessage(UiEvents.ShowOtpDialog showOtpDialog) {
        return (RecognitionRouterViewModelEvent.ShowOtpDialog) ColorUtils(94752982, new Object[]{showOtpDialog}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -94752970);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion() {
        return (Unit) ColorUtils(1264580476, new Object[0], DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -1264580463);
    }

    public static /* synthetic */ RecognitionRouterInteractor FlutterError(RecognitionRouterViewModel recognitionRouterViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 3;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        RecognitionRouterInteractor recognitionRouterInteractorWakelockPlusApiCompanion = WakelockPlusApiCompanion(recognitionRouterViewModel);
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
        return recognitionRouterInteractorWakelockPlusApiCompanion;
    }

    public static /* synthetic */ RecognitionRouterViewModelEvent.ShowOtpDialog WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 69;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        RecognitionRouterViewModelEvent.ShowOtpDialog showOtpDialog = (RecognitionRouterViewModelEvent.ShowOtpDialog) ColorUtils(824393372, new Object[]{function1, obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -824393367);
        int i3 = ICustomTabsCallbackDefault + 109;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return showOtpDialog;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RecognitionRouterViewModel recognitionRouterViewModel, UiEvents.ValidateBiometricCapture validateBiometricCapture) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 77;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(-616144453, new Object[]{recognitionRouterViewModel, validateBiometricCapture}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 616144464);
        int i4 = WakelockPlusApiCodec + 61;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ SingleSource ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 39;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanioncodec2(function1, obj);
        }
        WakelockPlusApiCompanioncodec2(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 121;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanion(function1, obj);
        }
        WakelockPlusApiCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ FacialBiometricsResult.BiometrySuccess ColorUtilsCompanion(Function1 function1, Object obj) {
        FacialBiometricsResult.BiometrySuccess biometrySuccess;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 71;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            biometrySuccess = (FacialBiometricsResult.BiometrySuccess) ColorUtils(-745052286, new Object[]{function1, obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 745052288);
            int i3 = 36 / 0;
        } else {
            biometrySuccess = (FacialBiometricsResult.BiometrySuccess) ColorUtils(-745052286, new Object[]{function1, obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 745052288);
        }
        int i4 = WakelockPlusApiCodec + 23;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return biometrySuccess;
    }

    public static /* synthetic */ RecognitionRouterInteractor ColorUtilsCompanion(RecognitionRouterViewModel recognitionRouterViewModel) {
        return (RecognitionRouterInteractor) ColorUtils(-1288409185, new Object[]{recognitionRouterViewModel}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 1288409192);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RecognitionRouterViewModel recognitionRouterViewModel, RequestResult requestResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 43;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(recognitionRouterViewModel, requestResult);
        }
        ColorUtils(recognitionRouterViewModel, requestResult);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(RecognitionRouterInteractor recognitionRouterInteractor) {
        return (SingleSource) ColorUtils(1811214420, new Object[]{recognitionRouterInteractor}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -1811214410);
    }

    public static /* synthetic */ RecognitionRouterInteractor IsEnabledMessageCompanion(RecognitionRouterViewModel recognitionRouterViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 111;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        RecognitionRouterInteractor recognitionRouterInteractorToggleMessageCompanion = ToggleMessageCompanion(recognitionRouterViewModel);
        int i4 = WakelockPlusApiCodec + 31;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
        return recognitionRouterInteractorToggleMessageCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(String str, String str2, String str3, long j, String str4, RecognitionRouterInteractor recognitionRouterInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 57;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, str3, j, str4, recognitionRouterInteractor);
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 109;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
            throw null;
        }
        SingleSource singleSourceWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i3 = WakelockPlusApiCodec + 39;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 19;
        ICustomTabsCallbackDefault = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            CoroutineDebuggingKt(function1, obj);
            throw null;
        }
        SingleSource singleSourceCoroutineDebuggingKt = CoroutineDebuggingKt(function1, obj);
        int i3 = ICustomTabsCallbackDefault + 39;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSourceCoroutineDebuggingKt;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(RecognitionRouterInteractor recognitionRouterInteractor) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 9;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(recognitionRouterInteractor);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceFlutterError = FlutterError(recognitionRouterInteractor);
        int i3 = ICustomTabsCallbackDefault + 51;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ CompletableSource FlutterError(UserStatusReasonEnum userStatusReasonEnum, String str, RecognitionRouterInteractor recognitionRouterInteractor) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 101;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceIsEnabledMessage = IsEnabledMessage(userStatusReasonEnum, str, recognitionRouterInteractor);
        int i4 = WakelockPlusApiCodec + 51;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSourceIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RecognitionRouterViewModel recognitionRouterViewModel, Throwable th) {
        return (Unit) ColorUtils(2067040692, new Object[]{recognitionRouterViewModel, th}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -2067040691);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RecognitionRouterViewModel recognitionRouterViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 97;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) ColorUtils(1923758273, new Object[]{recognitionRouterViewModel, th}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -1923758264);
        }
        Object[] objArr = {recognitionRouterViewModel, th};
        int i3 = 18 / 0;
        return (Unit) ColorUtils(1923758273, objArr, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), -1923758264);
    }

    public static /* synthetic */ RecognitionRouterInteractor IsEnabledMessage(RecognitionRouterViewModel recognitionRouterViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 109;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessage(recognitionRouterViewModel);
            throw null;
        }
        RecognitionRouterInteractor recognitionRouterInteractorToggleMessage = ToggleMessage(recognitionRouterViewModel);
        int i3 = WakelockPlusApiCodec + 77;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            return recognitionRouterInteractorToggleMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(PublishSubject publishSubject, UiEvents uiEvents) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 33;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(publishSubject, uiEvents);
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RecognitionRouterViewModel recognitionRouterViewModel, RequestResult requestResult) {
        return (Unit) ColorUtils(-1118468834, new Object[]{recognitionRouterViewModel, requestResult}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 1118468834);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RecognitionRouterViewModel recognitionRouterViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(recognitionRouterViewModel, th);
        int i4 = ICustomTabsCallbackDefault + 55;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 61;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(th);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(th);
        int i3 = ICustomTabsCallbackDefault + 33;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RecognitionRouterViewModel recognitionRouterViewModel, RequestResult requestResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(recognitionRouterViewModel, requestResult);
        int i4 = ICustomTabsCallbackDefault + 81;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 115;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        int i4 = WakelockPlusApiCodec + 63;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSourceWakelockPlusApiCodec;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(RecognitionRouterViewModel recognitionRouterViewModel, FacialBiometricsResult.BiometrySuccess biometrySuccess) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 29;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(recognitionRouterViewModel, biometrySuccess);
        }
        ColorUtilsCompanion(recognitionRouterViewModel, biometrySuccess);
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[FacialBiometricsUserStatusEnum.values().length];
            try {
                iArr[FacialBiometricsUserStatusEnum.INACTIVE.ordinal()] = 1;
                int i = FlutterError + 89;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 5;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }

    public static /* synthetic */ boolean IsEnabledMessage(UiEvents.ValidateBiometricCapture validateBiometricCapture) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 29;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(validateBiometricCapture);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(validateBiometricCapture);
        int i3 = WakelockPlusApiCodec + 35;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return zIsEnabledMessageCompanion;
    }

    public static /* synthetic */ FacialBiometricsResult.BiometrySuccess ColorUtilsCompanion(UiEvents.ValidateBiometricCapture validateBiometricCapture) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 75;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsResult.BiometrySuccess biometrySuccessFlutterError = FlutterError(validateBiometricCapture);
        int i4 = WakelockPlusApiCodec + 87;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return biometrySuccessFlutterError;
    }
}
