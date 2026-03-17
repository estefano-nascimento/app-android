package br.com.xpinc.antifraud.domain;

import android.app.Activity;
import android.content.Context;
import br.com.xpinc.antifraud.AntifraudFlow;
import br.com.xpinc.antifraud.AntifraudObservabilityManager;
import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.antifraud.common.UseCase;
import br.com.xpinc.antifraud.common.flags.FeatureManager;
import br.com.xpinc.antifraud.controller.OTPController;
import br.com.xpinc.antifraud.controller.model.AntifraudAnalysisInputData;
import br.com.xpinc.antifraud.data.AntifraudRepository;
import br.com.xpinc.antifraud.data.models.AntifraudAnalysisData;
import br.com.xpinc.antifraud.data.models.AntifraudObservabilityData;
import br.com.xpinc.antifraud.data.models.DeviceInfoData;
import br.com.xpinc.antifraud.data.models.SSEData;
import br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationAction;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus;
import br.com.xpinc.antifraud.domain.models.AntifraudProductAction;
import br.com.xpinc.antifraud.ui.OtpDialogPresenter;
import br.com.xpinc.antifraud.util.DeviceInfoHelper;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAction;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsProcessor;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import com.google.android.gms.internal.location.zzct;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001*\u0018\u0000 G2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001GBO\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010!\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010%\u001a\u00020$H\u0002J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010%\u001a\u00020$H\u0002J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010%\u001a\u00020$H\u0002J\u001f\u0010)\u001a\u00020**\b\u0012\u0004\u0012\u00020$0+2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0002\u0010,J*\u0010-\u001a\u00020.*\b\u0012\u0004\u0012\u00020$0+2\u0006\u0010/\u001a\u0002002\u0006\u0010%\u001a\u00020$2\u0006\u00101\u001a\u000202H\u0002J*\u00103\u001a\u00020.*\b\u0012\u0004\u0012\u00020$0+2\u0006\u0010/\u001a\u0002042\u0006\u0010%\u001a\u00020$2\u0006\u00101\u001a\u000202H\u0002J*\u00105\u001a\u00020.*\b\u0012\u0004\u0012\u00020$0+2\u0006\u0010/\u001a\u0002062\u0006\u0010%\u001a\u00020$2\u0006\u00101\u001a\u000202H\u0002J\u0012\u00107\u001a\u0004\u0018\u00010\u001d2\u0006\u0010/\u001a\u000206H\u0002J\"\u00108\u001a\u00020.*\b\u0012\u0004\u0012\u00020$0+2\u0006\u00101\u001a\u0002022\u0006\u0010%\u001a\u00020$H\u0002J*\u00109\u001a\u00020.*\b\u0012\u0004\u0012\u00020$0+2\u0006\u0010/\u001a\u0002002\u0006\u0010%\u001a\u00020$2\u0006\u00101\u001a\u000202H\u0002J\"\u0010:\u001a\u00020.*\b\u0012\u0004\u0012\u00020$0+2\u0006\u0010/\u001a\u00020;2\u0006\u0010%\u001a\u00020$H\u0002J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010%\u001a\u00020$H\u0002J\u0012\u0010=\u001a\u00020.2\b\b\u0002\u0010>\u001a\u00020\u001dH\u0002J&\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020\u001d2\b\b\u0002\u0010B\u001a\u00020\u001d2\b\b\u0002\u0010C\u001a\u00020DH\u0002J\u000e\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u0003H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lbr/com/xpinc/antifraud/domain/AntifraudAnalysisUseCase;", "Lbr/com/xpinc/antifraud/common/UseCase;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudAnalysisResponse;", "repository", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "sdkInstance", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "context", "Landroid/content/Context;", "featureManager", "Lbr/com/xpinc/antifraud/common/flags/FeatureManager;", "otpController", "Lbr/com/xpinc/antifraud/controller/OTPController;", "otpDialogPresenter", "Lbr/com/xpinc/antifraud/ui/OtpDialogPresenter;", "disposeBag", "Lio/reactivex/disposables/CompositeDisposable;", "antifraudObservabilityManager", "Lbr/com/xpinc/antifraud/AntifraudObservabilityManager;", "deviceInfoHelper", "Lbr/com/xpinc/antifraud/util/DeviceInfoHelper;", "<init>", "(Lbr/com/xpinc/antifraud/data/AntifraudRepository;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;Landroid/content/Context;Lbr/com/xpinc/antifraud/common/flags/FeatureManager;Lbr/com/xpinc/antifraud/controller/OTPController;Lbr/com/xpinc/antifraud/ui/OtpDialogPresenter;Lio/reactivex/disposables/CompositeDisposable;Lbr/com/xpinc/antifraud/AntifraudObservabilityManager;Lbr/com/xpinc/antifraud/util/DeviceInfoHelper;)V", "parameters", "currentFlow", "", "currentTransactionId", "", "manager", "Lbr/com/xpinc/antifraud/domain/AntifraudAnalysisManager;", "invoke", "param", "handleResponse", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/SSEData;", "data", "handleAction", "handleAndSendOtp", "handleAndStartFacialBiometrics", "createFacialBiometricsEventsListener", "br/com/xpinc/antifraud/domain/AntifraudAnalysisUseCase$createFacialBiometricsEventsListener$1", "Lio/reactivex/FlowableEmitter;", "(Lio/reactivex/FlowableEmitter;Lbr/com/xpinc/antifraud/data/models/SSEData;)Lbr/com/xpinc/antifraud/domain/AntifraudAnalysisUseCase$createFacialBiometricsEventsListener$1;", "onUnknownBiometryError", "", "result", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "callbackInteractor", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;", "onBiometryException", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometryException;", "onChallengeError", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$ChallengeError;", "extractTransactionIdFromResult", "onUserRegistered", "onUserCancelled", "onBiometrySuccess", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometrySuccess;", "handleNotifyManualAnalysis", "sendPostMfa", "transactionId", "sendAnalysisData", "Lio/reactivex/Completable;", "otp", "facialBiometricsId", "flow", "Lbr/com/xpinc/antifraud/AntifraudFlow;", "handleOtp", "Lbr/com/xpinc/antifraud/Otp;", "Companion", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudAnalysisUseCase implements UseCase<AntifraudAnalysisInputData, Single<AntifraudAnalysisResponse>> {
    private static final int ColorUtilsCompanion;
    private static int CoroutineDebuggingKt = 1;
    private static final int FlutterError;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 0;
    private static int ICustomTabsCallbackStub = 1;
    private static final String IsEnabledMessage;
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private AntifraudAnalysisInputData ArtificialStackFrames;
    private final AntifraudObservabilityManager ColorUtils;
    private String Messages_gKt;
    private final CompositeDisposable ToggleMessage;
    private final Context ToggleMessageCompanion;
    private final DeviceInfoHelper WakelockPlusApi;
    private final FeatureManager WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private final OTPController WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final OtpDialogPresenter WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final AntifraudAnalysisManager WakelockPlusApiCompanioncodec2;
    private final AntifraudRepository _BOUNDARY;
    private final FacialBiometricsSDK _CREATION;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = i8 | i2;
        int i10 = (~(i7 | i8)) | (~(i7 | i2)) | (~i9);
        int i11 = ~i2;
        int i12 = (~(i4 | i11 | i3)) | (~(i7 | i11 | i8)) | (~(i9 | i3));
        int i13 = ~(i8 | i11 | i3);
        int i14 = i2 + i3 + i + ((-973178360) * i6) + (1542423572 * i5);
        int i15 = i14 * i14;
        int i16 = (((-1657973228) * i2) - 1073741824) + ((-187520530) * i3) + ((-735226349) * i10) + (i12 * 735226349) + (735226349 * i13) + ((-922746880) * i) + (1207959552 * i6) + ((-1275068416) * i5) + (196542464 * i15);
        int i17 = (i2 * (-490823948)) + 944362368 + (i3 * (-490821954)) + (i10 * (-997)) + (i12 * 997) + (i13 * 997) + (i * (-490822951)) + (i6 * 2145288392) + (i5 * 779328756) + (i15 * (-1138819072));
        switch (i16 + (i17 * i17 * 1440284672)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                final AntifraudAnalysisUseCase antifraudAnalysisUseCase = (AntifraudAnalysisUseCase) objArr[0];
                int i18 = 2 % 2;
                int i19 = ICustomTabsCallback + 57;
                CoroutineDebuggingKt = i19 % 128;
                int i20 = i19 % 2;
                if (!antifraudAnalysisUseCase.WakelockPlusApiCodec.ToggleMessageCompanion()) {
                    return antifraudAnalysisUseCase.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                }
                Single<Otp> singleColorUtilsCompanion = antifraudAnalysisUseCase.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda0
                    private static int ColorUtilsCompanion = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i21 = 2 % 2;
                        int i22 = IsEnabledMessageCompanion + 95;
                        ColorUtilsCompanion = i22 % 128;
                        int i23 = i22 % 2;
                        Unit unitFlutterError = AntifraudAnalysisUseCase.FlutterError(this.ColorUtils, (Otp) obj);
                        int i24 = IsEnabledMessageCompanion + 61;
                        ColorUtilsCompanion = i24 % 128;
                        if (i24 % 2 != 0) {
                            int i25 = 62 / 0;
                        }
                        return unitFlutterError;
                    }
                });
                int i21 = CoroutineDebuggingKt + 7;
                ICustomTabsCallback = i21 % 128;
                int i22 = i21 % 2;
                return singleColorUtilsCompanion;
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return Messages_gKt(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    public AntifraudAnalysisUseCase(AntifraudRepository antifraudRepository, FacialBiometricsSDK facialBiometricsSDK, Context context, FeatureManager featureManager, OTPController oTPController, OtpDialogPresenter otpDialogPresenter, CompositeDisposable compositeDisposable, AntifraudObservabilityManager antifraudObservabilityManager, DeviceInfoHelper deviceInfoHelper) {
        Intrinsics.checkNotNullParameter(antifraudRepository, "");
        Intrinsics.checkNotNullParameter(facialBiometricsSDK, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(featureManager, "");
        Intrinsics.checkNotNullParameter(oTPController, "");
        Intrinsics.checkNotNullParameter(otpDialogPresenter, "");
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        Intrinsics.checkNotNullParameter(antifraudObservabilityManager, "");
        Intrinsics.checkNotNullParameter(deviceInfoHelper, "");
        this._BOUNDARY = antifraudRepository;
        this._CREATION = facialBiometricsSDK;
        this.ToggleMessageCompanion = context;
        this.WakelockPlusApiCodec = featureManager;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = oTPController;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = otpDialogPresenter;
        this.ToggleMessage = compositeDisposable;
        this.ColorUtils = antifraudObservabilityManager;
        this.WakelockPlusApi = deviceInfoHelper;
        this.Messages_gKt = "";
        this.WakelockPlusApiCompanioncodec2 = new AntifraudAnalysisManager(antifraudRepository, featureManager);
    }

    public static final /* synthetic */ void ColorUtilsCompanion(AntifraudAnalysisUseCase antifraudAnalysisUseCase, FlowableEmitter flowableEmitter, FacialBiometricsCallback facialBiometricsCallback, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 81;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        antifraudAnalysisUseCase.IsEnabledMessageCompanion((FlowableEmitter<SSEData>) flowableEmitter, facialBiometricsCallback, sSEData);
        int i4 = CoroutineDebuggingKt + 17;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(AntifraudAnalysisUseCase antifraudAnalysisUseCase, FlowableEmitter flowableEmitter, FacialBiometricsResult.BiometrySuccess biometrySuccess, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 109;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        antifraudAnalysisUseCase.FlutterError((FlowableEmitter<SSEData>) flowableEmitter, biometrySuccess, sSEData);
        int i4 = ICustomTabsCallback + 31;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ AntifraudAnalysisManager FlutterError(AntifraudAnalysisUseCase antifraudAnalysisUseCase) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 23;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        AntifraudAnalysisManager antifraudAnalysisManager = antifraudAnalysisUseCase.WakelockPlusApiCompanioncodec2;
        int i5 = i3 + 103;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return antifraudAnalysisManager;
    }

    public static final /* synthetic */ void FlutterError(AntifraudAnalysisUseCase antifraudAnalysisUseCase, FlowableEmitter flowableEmitter, FacialBiometricsResult facialBiometricsResult, SSEData sSEData, FacialBiometricsCallback facialBiometricsCallback) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 83;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        antifraudAnalysisUseCase.ColorUtils((FlowableEmitter<SSEData>) flowableEmitter, facialBiometricsResult, sSEData, facialBiometricsCallback);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessage(AntifraudAnalysisUseCase antifraudAnalysisUseCase, FlowableEmitter flowableEmitter, SSEData sSEData, FacialBiometricsCallback facialBiometricsCallback) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 3;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzct.ColorUtils();
        ColorUtilsCompanion(zzct.ColorUtils(), 497396337, -497396331, iColorUtils, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{antifraudAnalysisUseCase, flowableEmitter, sSEData, facialBiometricsCallback});
        int i4 = CoroutineDebuggingKt + 111;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessage(AntifraudAnalysisUseCase antifraudAnalysisUseCase, FlowableEmitter flowableEmitter, FacialBiometricsResult.BiometryException biometryException, SSEData sSEData, FacialBiometricsCallback facialBiometricsCallback) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 83;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        antifraudAnalysisUseCase.ColorUtilsCompanion((FlowableEmitter<SSEData>) flowableEmitter, biometryException, sSEData, facialBiometricsCallback);
        int i4 = CoroutineDebuggingKt + 23;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        AntifraudAnalysisUseCase antifraudAnalysisUseCase = (AntifraudAnalysisUseCase) objArr[0];
        FlowableEmitter flowableEmitter = (FlowableEmitter) objArr[1];
        FacialBiometricsResult.ChallengeError challengeError = (FacialBiometricsResult.ChallengeError) objArr[2];
        SSEData sSEData = (SSEData) objArr[3];
        FacialBiometricsCallback facialBiometricsCallback = (FacialBiometricsCallback) objArr[4];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 115;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzct.ColorUtils();
        ColorUtilsCompanion(zzct.ColorUtils(), 1343365089, -1343365081, iColorUtils, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{antifraudAnalysisUseCase, flowableEmitter, challengeError, sSEData, facialBiometricsCallback});
        int i4 = ICustomTabsCallback + 21;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.antifraud.common.UseCase
    public final /* bridge */ /* synthetic */ Single<AntifraudAnalysisResponse> IsEnabledMessageCompanion(AntifraudAnalysisInputData antifraudAnalysisInputData) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 81;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Single<AntifraudAnalysisResponse> singleIsEnabledMessageCompanion2 = IsEnabledMessageCompanion2(antifraudAnalysisInputData);
        int i4 = ICustomTabsCallback + 35;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 67;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i3 = CoroutineDebuggingKt + 93;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 42 / 0;
        }
        return publisher;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AntifraudAnalysisUseCase antifraudAnalysisUseCase = (AntifraudAnalysisUseCase) objArr[0];
        SSEData sSEData = (SSEData) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisUseCase, "");
        Intrinsics.checkNotNullParameter(sSEData, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = antifraudAnalysisUseCase.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][logResponse]");
        sb.append(sSEData);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        AntifraudObservabilityManager antifraudObservabilityManager = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData = antifraudAnalysisUseCase.ArtificialStackFrames;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = null;
        if (antifraudAnalysisInputData == null) {
            int i2 = CoroutineDebuggingKt + 57;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ICustomTabsCallback + 123;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
            antifraudAnalysisInputData3 = null;
        }
        int productId = antifraudAnalysisInputData3.getProductId();
        String strIsEnabledMessageCompanion2 = antifraudAnalysisUseCase.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        AntifraudOperationStatus.Companion companion = AntifraudOperationStatus.INSTANCE;
        String strName = AntifraudOperationStatus.Companion.ColorUtils(sSEData.getStatus()).name();
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(strIsEnabledMessageCompanion2);
        sb2.append("] Retorno do sse: ");
        sb2.append(strName);
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, productId, sb2.toString(), null, false, null, false, null, null, null, null, 3960);
        AntifraudObservabilityManager antifraudObservabilityManager2 = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData4 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            antifraudAnalysisInputData2 = antifraudAnalysisInputData4;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData2.isLoggedIn());
        Flowable<SSEData> flowableColorUtilsCompanion = antifraudAnalysisUseCase.ColorUtilsCompanion(sSEData);
        int i6 = ICustomTabsCallback + 9;
        CoroutineDebuggingKt = i6 % 128;
        int i7 = i6 % 2;
        return flowableColorUtilsCompanion;
    }

    private static final boolean Messages_gKt(Function1 function1, Object obj) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 121;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 0 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = ICustomTabsCallback + 109;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean ToggleMessage(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 47;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        boolean z = sSEData.getAction() == null;
        int i4 = ICustomTabsCallback + 15;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return z;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    private Single<AntifraudAnalysisResponse> IsEnabledMessageCompanion2(AntifraudAnalysisInputData antifraudAnalysisInputData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisInputData, "");
        final String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault()).format(new Date());
        this.ArtificialStackFrames = antifraudAnalysisInputData;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[AntifraudAnalysisUseCase][invoke] Começando fluxo de análise");
        AntifraudObservabilityManager antifraudObservabilityManager = this.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData2 == null) {
            int i2 = ICustomTabsCallback + 23;
            CoroutineDebuggingKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData2 = null;
        }
        String productAggregateId = antifraudAnalysisInputData2.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            int i4 = CoroutineDebuggingKt + 3;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData3 = null;
        }
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, antifraudAnalysisInputData3.getProductId(), "Abrindo conexão com o SSE", null, false, null, false, null, null, null, null, 3960);
        AntifraudObservabilityManager antifraudObservabilityManager2 = this.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData4 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData4 == null) {
            int i6 = ICustomTabsCallback + 85;
            CoroutineDebuggingKt = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData4 = null;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData4.isLoggedIn());
        AntifraudAnalysisManager antifraudAnalysisManager = this.WakelockPlusApiCompanioncodec2;
        AntifraudAnalysisInputData antifraudAnalysisInputData5 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData5 = null;
        }
        Flowable<SSEData> flowableDistinctUntilChanged = antifraudAnalysisManager.IsEnabledMessage(antifraudAnalysisInputData5).distinctUntilChanged();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 47;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    AntifraudAnalysisUseCase.FlutterError(this.ColorUtils, (SSEData) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Publisher publisherFlutterError = AntifraudAnalysisUseCase.FlutterError(this.ColorUtils, (SSEData) obj);
                int i9 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                return publisherFlutterError;
            }
        };
        Flowable<R> flowableFlatMap = flowableDistinctUntilChanged.flatMap(new Function() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i7 = 2 % 2;
                int i8 = FlutterError + 11;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                Function1 function12 = function1;
                if (i9 == 0) {
                    return AntifraudAnalysisUseCase.ColorUtilsCompanion(function12, obj);
                }
                AntifraudAnalysisUseCase.ColorUtilsCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 125;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                int iColorUtils = zzct.ColorUtils();
                Boolean boolValueOf = Boolean.valueOf(((Boolean) AntifraudAnalysisUseCase.ColorUtilsCompanion(zzct.ColorUtils(), 1783932135, -1783932126, iColorUtils, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{(SSEData) obj})).booleanValue());
                int i10 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    return boolValueOf;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFirstOrError = flowableFlatMap.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i7 = 2 % 2;
                int i8 = FlutterError + 75;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                Function1 function13 = function12;
                if (i9 == 0) {
                    return AntifraudAnalysisUseCase.FlutterError(function13, obj);
                }
                AntifraudAnalysisUseCase.FlutterError(function13, obj);
                throw null;
            }
        }).firstOrError();
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda12
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = FlutterError + 113;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    AntifraudAnalysisUseCase.FlutterError(this.ColorUtilsCompanion, str, (SSEData) obj);
                    throw null;
                }
                AntifraudAnalysisResponse antifraudAnalysisResponseFlutterError = AntifraudAnalysisUseCase.FlutterError(this.ColorUtilsCompanion, str, (SSEData) obj);
                int i9 = IsEnabledMessageCompanion + 23;
                FlutterError = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 77 / 0;
                }
                return antifraudAnalysisResponseFlutterError;
            }
        };
        Single<AntifraudAnalysisResponse> map = singleFirstOrError.map(new Function() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 41;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                AntifraudAnalysisResponse antifraudAnalysisResponseColorUtils = AntifraudAnalysisUseCase.ColorUtils(function13, obj);
                int i10 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                return antifraudAnalysisResponseColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    private static final AntifraudAnalysisResponse ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 99;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AntifraudAnalysisResponse antifraudAnalysisResponse = (AntifraudAnalysisResponse) function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 107;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudAnalysisResponse;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final AntifraudAnalysisResponse ColorUtilsCompanion(AntifraudAnalysisUseCase antifraudAnalysisUseCase, String str, SSEData sSEData) {
        AntifraudProductAction antifraudProductAction;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisUseCase, "");
        Intrinsics.checkNotNullParameter(sSEData, "");
        AntifraudObservabilityManager antifraudObservabilityManager = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ICustomTabsCallback + 63;
            CoroutineDebuggingKt = i2 % 128;
            int i3 = i2 % 2;
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData2 == null) {
            int i4 = ICustomTabsCallback + 101;
            CoroutineDebuggingKt = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData2 = null;
        }
        int productId = antifraudAnalysisInputData2.getProductId();
        String strIsEnabledMessageCompanion = antifraudAnalysisUseCase.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] Método analyse finalizado");
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, productId, sb.toString(), null, false, antifraudAnalysisUseCase.Messages_gKt, true, str, antifraudAnalysisUseCase.ColorUtils.FlutterError(), Integer.valueOf(antifraudAnalysisUseCase.WakelockPlusApiCompanion), sSEData.getAction(), 56);
        AntifraudObservabilityManager antifraudObservabilityManager2 = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            int i5 = CoroutineDebuggingKt + 125;
            ICustomTabsCallback = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 23 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            antifraudAnalysisInputData3 = null;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData3.isLoggedIn());
        String antifraudId = sSEData.getAntifraudId();
        AntifraudOperationStatus.Companion companion = AntifraudOperationStatus.INSTANCE;
        AntifraudOperationStatus antifraudOperationStatusColorUtils = AntifraudOperationStatus.Companion.ColorUtils(sSEData.getStatus());
        String customerMessage = sSEData.getCustomerMessage();
        Integer productAction = sSEData.getProductAction();
        if (productAction != null) {
            int iIntValue = productAction.intValue();
            AntifraudProductAction.Companion companion2 = AntifraudProductAction.INSTANCE;
            AntifraudProductAction antifraudProductActionIsEnabledMessage = AntifraudProductAction.Companion.IsEnabledMessage(iIntValue);
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            String strIsEnabledMessageCompanion2 = antifraudAnalysisUseCase.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
            String strName = antifraudProductActionIsEnabledMessage != null ? antifraudProductActionIsEnabledMessage.name() : null;
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(strIsEnabledMessageCompanion2);
            sb2.append("] [AntifraudAnalysisUseCase][map] response: ");
            sb2.append(strName);
            FacialBiometricsSDK.ColorUtilsCompanion(sb2.toString());
            antifraudProductAction = antifraudProductActionIsEnabledMessage;
        } else {
            antifraudProductAction = null;
        }
        String stamp = sSEData.getStamp();
        AntifraudOperationAction.Companion companion3 = AntifraudOperationAction.INSTANCE;
        return new AntifraudAnalysisResponse(antifraudId, antifraudOperationStatusColorUtils, customerMessage, antifraudProductAction, stamp, AntifraudOperationAction.Companion.FlutterError(sSEData.getAction()));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final io.reactivex.Flowable<br.com.xpinc.antifraud.data.models.SSEData> ColorUtilsCompanion(br.com.xpinc.antifraud.data.models.SSEData r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.Integer r1 = r12.getAction()
            br.com.xpinc.antifraud.domain.models.AntifraudOperationAction$HEALTH_CHECK r2 = br.com.xpinc.antifraud.domain.models.AntifraudOperationAction.HEALTH_CHECK.INSTANCE
            int r2 = r2.getValue()
            r3 = 0
            if (r1 == 0) goto L26
            int r4 = br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase.CoroutineDebuggingKt
            int r4 = r4 + 23
            int r5 = r4 % 128
            br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase.ICustomTabsCallback = r5
            int r4 = r4 % r0
            int r1 = r1.intValue()
            if (r4 == 0) goto L24
            r4 = 7
            int r4 = r4 / r3
            if (r1 == r2) goto L39
            goto L26
        L24:
            if (r1 == r2) goto L39
        L26:
            java.lang.Integer r1 = r12.getAction()
            br.com.xpinc.antifraud.domain.models.AntifraudOperationAction$V2_STARTER r2 = br.com.xpinc.antifraud.domain.models.AntifraudOperationAction.V2_STARTER.INSTANCE
            int r2 = r2.getValue()
            if (r1 == 0) goto L73
            int r1 = r1.intValue()
            if (r1 == r2) goto L39
            goto L73
        L39:
            r12 = 5
            java.lang.Object[] r10 = new java.lang.Object[r12]
            r10[r3] = r11
            r12 = 1
            r1 = 0
            r10[r12] = r1
            r10[r0] = r1
            r12 = 3
            r10[r12] = r1
            r12 = 7
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r0 = 4
            r10[r0] = r12
            int r7 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r4 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r9 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r8 = com.google.android.gms.internal.location.zzct.ColorUtils()
            r5 = -178191192(0xfffffffff56104a8, float:-2.8524444E32)
            r6 = 178191193(0xa9efb59, float:1.5309393E-32)
            java.lang.Object r12 = ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            io.reactivex.Completable r12 = (io.reactivex.Completable) r12
            io.reactivex.Flowable r12 = r12.toFlowable()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)
            goto L84
        L73:
            int r1 = br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase.FlutterError
            r11.WakelockPlusApiCompanion = r1
            io.reactivex.Flowable r12 = r11.IsEnabledMessage(r12)
            int r1 = br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase.ICustomTabsCallback
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase.CoroutineDebuggingKt = r2
            int r1 = r1 % r0
        L84:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase.ColorUtilsCompanion(br.com.xpinc.antifraud.data.models.SSEData):io.reactivex.Flowable");
    }

    private final Flowable<SSEData> IsEnabledMessage(SSEData sSEData) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][handleAction] data: ");
        sb.append(sSEData);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        Integer action = sSEData.getAction();
        int value = AntifraudOperationAction.OTP.INSTANCE.getValue();
        if (action != null) {
            int i2 = ICustomTabsCallback + 41;
            CoroutineDebuggingKt = i2 % 128;
            int i3 = i2 % 2;
            if (action.intValue() == value) {
                return ColorUtilsCompanion();
            }
        }
        int value2 = AntifraudOperationAction.BIOMETRICS.INSTANCE.getValue();
        if (action != null && action.intValue() == value2) {
            int i4 = CoroutineDebuggingKt + 49;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            return FlutterError(sSEData);
        }
        int value3 = AntifraudOperationAction.NOTIFY_MANUAL_ANALYSIS.INSTANCE.getValue();
        if (action != null && action.intValue() == value3) {
            return ColorUtils(sSEData);
        }
        Flowable<SSEData> flowableJust = Flowable.just(sSEData);
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i6 = ICustomTabsCallback + 61;
        CoroutineDebuggingKt = i6 % 128;
        if (i6 % 2 != 0) {
            return flowableJust;
        }
        int i7 = 3 / 3;
        return flowableJust;
    }

    private final Flowable<SSEData> ColorUtilsCompanion() {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][handleAndSendOtp]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        int iColorUtils = zzct.ColorUtils();
        Single single = (Single) ColorUtilsCompanion(zzct.ColorUtils(), 558733538, -558733535, iColorUtils, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this});
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AntifraudAnalysisUseCase antifraudAnalysisUseCase = this.ColorUtilsCompanion;
                Otp otp = (Otp) obj;
                if (i4 == 0) {
                    return AntifraudAnalysisUseCase.ColorUtilsCompanion(antifraudAnalysisUseCase, otp);
                }
                CompletableSource completableSourceColorUtilsCompanion = AntifraudAnalysisUseCase.ColorUtilsCompanion(antifraudAnalysisUseCase, otp);
                int i5 = 65 / 0;
                return completableSourceColorUtilsCompanion;
            }
        };
        Flowable<SSEData> flowable = single.flatMapCompletable(new Function() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return AntifraudAnalysisUseCase.IsEnabledMessage(function12, obj);
                }
                AntifraudAnalysisUseCase.IsEnabledMessage(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).toFlowable();
        Intrinsics.checkNotNullExpressionValue(flowable, "");
        int i2 = CoroutineDebuggingKt + 1;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 54 / 0;
        }
        return flowable;
    }

    private static final CompletableSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 45;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 81;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
        return completableSource;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AntifraudAnalysisUseCase antifraudAnalysisUseCase = (AntifraudAnalysisUseCase) objArr[0];
        Otp otp = (Otp) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisUseCase, "");
        Intrinsics.checkNotNullParameter(otp, "");
        AntifraudObservabilityManager antifraudObservabilityManager = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData2 == null) {
            int i2 = CoroutineDebuggingKt + 9;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData2 = null;
        }
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, antifraudAnalysisInputData2.getProductId(), "Novo OTP coletado", null, false, null, false, null, null, null, null, 3960);
        AntifraudObservabilityManager antifraudObservabilityManager2 = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            int i4 = CoroutineDebuggingKt + 103;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData3 = null;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData3.isLoggedIn());
        return (Completable) ColorUtilsCompanion(zzct.ColorUtils(), -178191192, 178191193, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{antifraudAnalysisUseCase, otp.ColorUtils(), null, AntifraudFlow.ColorUtils, 2});
    }

    private final Flowable<SSEData> FlutterError(final SSEData sSEData) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][handleAndStartFacialBiometrics]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        AntifraudObservabilityManager antifraudObservabilityManager = this.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData = this.ArtificialStackFrames;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = null;
        if (antifraudAnalysisInputData == null) {
            int i2 = ICustomTabsCallback + 61;
            CoroutineDebuggingKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = CoroutineDebuggingKt + 87;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            int i6 = CoroutineDebuggingKt + 59;
            ICustomTabsCallback = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData3 = null;
        }
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, antifraudAnalysisInputData3.getProductId(), "Solicitação de biometria pelo motor", null, false, null, false, null, null, null, null, 3960);
        AntifraudObservabilityManager antifraudObservabilityManager2 = this.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData4 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData4 == null) {
            int i8 = ICustomTabsCallback + 99;
            CoroutineDebuggingKt = i8 % 128;
            if (i8 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                antifraudAnalysisInputData2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            antifraudAnalysisInputData2 = antifraudAnalysisInputData4;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData2.isLoggedIn());
        Flowable<SSEData> flowableCreate = Flowable.create(new FlowableOnSubscribe() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.FlowableOnSubscribe
            public final void subscribe(FlowableEmitter flowableEmitter) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                AntifraudAnalysisUseCase antifraudAnalysisUseCase = this.FlutterError;
                if (i11 == 0) {
                    AntifraudAnalysisUseCase.FlutterError(antifraudAnalysisUseCase, sSEData, flowableEmitter);
                } else {
                    AntifraudAnalysisUseCase.FlutterError(antifraudAnalysisUseCase, sSEData, flowableEmitter);
                    int i12 = 50 / 0;
                }
            }
        }, BackpressureStrategy.BUFFER);
        Intrinsics.checkNotNullExpressionValue(flowableCreate, "");
        return flowableCreate;
    }

    private static final void IsEnabledMessage(AntifraudAnalysisUseCase antifraudAnalysisUseCase, SSEData sSEData, FlowableEmitter flowableEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisUseCase, "");
        Intrinsics.checkNotNullParameter(sSEData, "");
        Intrinsics.checkNotNullParameter(flowableEmitter, "");
        FacialBiometricsSDK facialBiometricsSDKColorUtils = antifraudAnalysisUseCase._CREATION.ColorUtils(antifraudAnalysisUseCase.ColorUtilsCompanion((FlowableEmitter<SSEData>) flowableEmitter, sSEData));
        Context context = antifraudAnalysisUseCase.ToggleMessageCompanion;
        Intrinsics.checkNotNull(context, "");
        Activity activity = (Activity) context;
        FacialBiometricsAction.Verify verify = FacialBiometricsAction.Verify.INSTANCE;
        AntifraudAnalysisInputData antifraudAnalysisInputData = antifraudAnalysisUseCase.ArtificialStackFrames;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = null;
        if (antifraudAnalysisInputData == null) {
            int i2 = CoroutineDebuggingKt + 95;
            ICustomTabsCallback = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData = null;
        }
        int productId = antifraudAnalysisInputData.getProductId();
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData3 = null;
        }
        String productAggregateId = antifraudAnalysisInputData3.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData4 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData4 == null) {
            int i3 = ICustomTabsCallback + 1;
            CoroutineDebuggingKt = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            antifraudAnalysisInputData2 = antifraudAnalysisInputData4;
        }
        FacialBiometricsSDK.FlutterError(facialBiometricsSDKColorUtils, activity, verify, String.valueOf(productId), false, productAggregateId, antifraudAnalysisInputData2.isLoggedIn(), 24);
        int i4 = CoroutineDebuggingKt + 59;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$createFacialBiometricsEventsListener$1] */
    private final AntifraudAnalysisUseCase$createFacialBiometricsEventsListener$1 ColorUtilsCompanion(final FlowableEmitter<SSEData> flowableEmitter, final SSEData sSEData) {
        int i = 2 % 2;
        ?? r1 = new FacialBiometricsProcessor() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$createFacialBiometricsEventsListener$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
            @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsProcessor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void IsEnabledMessageCompanion(br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult r20, br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback r21) {
                /*
                    Method dump skipped, instruction units count: 281
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$createFacialBiometricsEventsListener$1.IsEnabledMessageCompanion(br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult, br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback):void");
            }
        };
        int i2 = ICustomTabsCallback + 19;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        AntifraudAnalysisUseCase antifraudAnalysisUseCase = (AntifraudAnalysisUseCase) objArr[0];
        FlowableEmitter flowableEmitter = (FlowableEmitter) objArr[1];
        SSEData sSEData = (SSEData) objArr[2];
        FacialBiometricsCallback facialBiometricsCallback = (FacialBiometricsCallback) objArr[3];
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = antifraudAnalysisUseCase.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][onUnknownBiometryError]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        AntifraudObservabilityManager antifraudObservabilityManager = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ICustomTabsCallback + 11;
            CoroutineDebuggingKt = i2 % 128;
            int i3 = i2 % 2;
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData2 = null;
        }
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, antifraudAnalysisInputData2.getProductId(), "Resposta negativa da biometria", "Unknown Biometry Error", false, null, false, null, null, null, null, 3952);
        AntifraudObservabilityManager antifraudObservabilityManager2 = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            int i4 = ICustomTabsCallback + 109;
            CoroutineDebuggingKt = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData3 = null;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData3.isLoggedIn());
        facialBiometricsCallback.FlutterError();
        IsEnabledMessage(antifraudAnalysisUseCase);
        flowableEmitter.onNext(sSEData);
        return null;
    }

    private final void ColorUtilsCompanion(FlowableEmitter<SSEData> flowableEmitter, FacialBiometricsResult.BiometryException biometryException, SSEData sSEData, FacialBiometricsCallback facialBiometricsCallback) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][onBiometryException]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        AntifraudObservabilityManager antifraudObservabilityManager = this.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData = this.ArtificialStackFrames;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = null;
        if (antifraudAnalysisInputData == null) {
            int i2 = CoroutineDebuggingKt + 35;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            int i4 = CoroutineDebuggingKt + 113;
            ICustomTabsCallback = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData3 = null;
        }
        int productId = antifraudAnalysisInputData3.getProductId();
        Integer code = biometryException.getCode();
        String cause = biometryException.getCause();
        StringBuilder sb2 = new StringBuilder("BiometryException. Code: ");
        sb2.append(code);
        sb2.append(" and Cause: ");
        sb2.append(cause);
        sb2.append(".");
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, productId, "Resposta negativa da biometria", sb2.toString(), false, null, false, null, null, null, null, 3920);
        AntifraudObservabilityManager antifraudObservabilityManager2 = this.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData4 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData4 == null) {
            int i5 = ICustomTabsCallback + 89;
            CoroutineDebuggingKt = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                antifraudAnalysisInputData2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            antifraudAnalysisInputData2 = antifraudAnalysisInputData4;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData2.isLoggedIn());
        facialBiometricsCallback.FlutterError();
        IsEnabledMessage(this);
        flowableEmitter.onNext(sSEData);
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        AntifraudAnalysisUseCase antifraudAnalysisUseCase = (AntifraudAnalysisUseCase) objArr[0];
        FlowableEmitter flowableEmitter = (FlowableEmitter) objArr[1];
        FacialBiometricsResult.ChallengeError challengeError = (FacialBiometricsResult.ChallengeError) objArr[2];
        SSEData sSEData = (SSEData) objArr[3];
        FacialBiometricsCallback facialBiometricsCallback = (FacialBiometricsCallback) objArr[4];
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = antifraudAnalysisUseCase.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][onChallengeError]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        AntifraudObservabilityManager antifraudObservabilityManager = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData == null) {
            int i2 = CoroutineDebuggingKt + 37;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData2 == null) {
            int i4 = CoroutineDebuggingKt + 117;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData2 = null;
        }
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, antifraudAnalysisInputData2.getProductId(), "Resposta negativa da biometria", "Challenge Error", false, null, false, null, null, null, null, 3952);
        AntifraudObservabilityManager antifraudObservabilityManager2 = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ICustomTabsCallback + 5;
            CoroutineDebuggingKt = i6 % 128;
            int i7 = i6 % 2;
            antifraudAnalysisInputData3 = null;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData3.isLoggedIn());
        facialBiometricsCallback.FlutterError();
        String strIsEnabledMessage = antifraudAnalysisUseCase.IsEnabledMessage(challengeError);
        if (strIsEnabledMessage == null) {
            int i8 = CoroutineDebuggingKt + 51;
            ICustomTabsCallback = i8 % 128;
            int i9 = i8 % 2;
            strIsEnabledMessage = "";
        }
        antifraudAnalysisUseCase.IsEnabledMessageCompanion(strIsEnabledMessage);
        flowableEmitter.onNext(sSEData);
        return null;
    }

    private final String IsEnabledMessage(FacialBiometricsResult.ChallengeError challengeError) {
        String transactionId;
        int i = 2 % 2;
        if (challengeError instanceof FacialBiometricsResult.ChallengeError.Failed) {
            int i2 = CoroutineDebuggingKt + 105;
            ICustomTabsCallback = i2 % 128;
            if (i2 % 2 != 0) {
                ((FacialBiometricsResult.ChallengeError.Failed) challengeError).getTransactionId();
                throw null;
            }
            transactionId = ((FacialBiometricsResult.ChallengeError.Failed) challengeError).getTransactionId();
        } else {
            if (!(challengeError instanceof FacialBiometricsResult.ChallengeError.Blocked)) {
                throw new NoWhenBranchMatchedException();
            }
            transactionId = ((FacialBiometricsResult.ChallengeError.Blocked) challengeError).getTransactionId();
            int i3 = CoroutineDebuggingKt + 61;
            ICustomTabsCallback = i3 % 128;
            int i4 = i3 % 2;
        }
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][extractTransactionIdFromResult] result: ");
        sb.append(challengeError);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        int i5 = CoroutineDebuggingKt + 37;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 == 0) {
            return transactionId;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion(FlowableEmitter<SSEData> flowableEmitter, FacialBiometricsCallback facialBiometricsCallback, SSEData sSEData) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][onUserRegistered]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        AntifraudAnalysisInputData antifraudAnalysisInputData = this.ArtificialStackFrames;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = null;
        if (antifraudAnalysisInputData == null) {
            int i2 = ICustomTabsCallback + 89;
            CoroutineDebuggingKt = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ICustomTabsCallback + 99;
            CoroutineDebuggingKt = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 3 % 2;
            }
        } else {
            antifraudAnalysisInputData2 = antifraudAnalysisInputData3;
        }
        facialBiometricsCallback.FlutterError(new FacialBiometricsFlow.Verify(productAggregateId, String.valueOf(antifraudAnalysisInputData2.getProductId())));
        flowableEmitter.onNext(sSEData);
    }

    private final void ColorUtils(FlowableEmitter<SSEData> flowableEmitter, FacialBiometricsResult facialBiometricsResult, SSEData sSEData, FacialBiometricsCallback facialBiometricsCallback) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][onUserCancelled]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        facialBiometricsCallback.FlutterError();
        AntifraudObservabilityManager antifraudObservabilityManager = this.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData = this.ArtificialStackFrames;
        String transactionId = null;
        if (antifraudAnalysisInputData == null) {
            int i2 = ICustomTabsCallback + 125;
            CoroutineDebuggingKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData2 = null;
        }
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, antifraudAnalysisInputData2.getProductId(), "Resposta negativa da biometria", "User Cancelled", false, null, false, null, null, null, null, 3952);
        AntifraudObservabilityManager antifraudObservabilityManager2 = this.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            int i4 = ICustomTabsCallback + 51;
            CoroutineDebuggingKt = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData3 = null;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData3.isLoggedIn());
        if (facialBiometricsResult instanceof FacialBiometricsResult.UserCancelled.Generic) {
            int i5 = CoroutineDebuggingKt + 113;
            ICustomTabsCallback = i5 % 128;
            if (i5 % 2 != 0) {
                ((FacialBiometricsResult.UserCancelled.Generic) facialBiometricsResult).getTransactionId();
                throw null;
            }
            transactionId = ((FacialBiometricsResult.UserCancelled.Generic) facialBiometricsResult).getTransactionId();
        }
        if (transactionId == null) {
            transactionId = IsEnabledMessage;
        }
        IsEnabledMessageCompanion(transactionId);
        flowableEmitter.onNext(sSEData);
    }

    private final void FlutterError(FlowableEmitter<SSEData> flowableEmitter, FacialBiometricsResult.BiometrySuccess biometrySuccess, SSEData sSEData) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][onBiometrySuccess]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        AntifraudObservabilityManager antifraudObservabilityManager = this.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData = this.ArtificialStackFrames;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = null;
        if (antifraudAnalysisInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = CoroutineDebuggingKt + 43;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            int i4 = ICustomTabsCallback + 7;
            CoroutineDebuggingKt = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 49 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            antifraudAnalysisInputData3 = null;
        }
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, antifraudAnalysisInputData3.getProductId(), "Resposta aprovada da biometria", null, false, null, false, null, null, null, null, 3960);
        AntifraudObservabilityManager antifraudObservabilityManager2 = this.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData4 = this.ArtificialStackFrames;
        if (antifraudAnalysisInputData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            antifraudAnalysisInputData2 = antifraudAnalysisInputData4;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData2.isLoggedIn());
        IsEnabledMessageCompanion(biometrySuccess.getTransactionId());
        flowableEmitter.onNext(sSEData);
        int i6 = ICustomTabsCallback + 105;
        CoroutineDebuggingKt = i6 % 128;
        int i7 = i6 % 2;
    }

    private final Flowable<SSEData> ColorUtils(SSEData sSEData) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][handleNotifyManualAnalysis]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        Flowable<SSEData> flowableJust = Flowable.just(SSEData.copy$default(sSEData, null, 0, null, null, Integer.valueOf(AntifraudOperationAction.NOTIFY_MANUAL_ANALYSIS.INSTANCE.getValue()), null, 43, null));
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i2 = ICustomTabsCallback + 1;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return flowableJust;
    }

    private static /* synthetic */ void IsEnabledMessage(AntifraudAnalysisUseCase antifraudAnalysisUseCase) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 31;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        antifraudAnalysisUseCase.IsEnabledMessageCompanion("");
        int i4 = ICustomTabsCallback + 57;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][sendPostMfa]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        this.Messages_gKt = str;
        Object[] objArr = {this, null, str, AntifraudFlow.ColorUtils, 1};
        Disposable disposableSubscribe = ((Completable) ColorUtilsCompanion(zzct.ColorUtils(), -178191192, 178191193, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr)).subscribeOn(Schedulers.ColorUtilsCompanion()).subscribe();
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.ToggleMessage);
        int i2 = ICustomTabsCallback + 95;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AntifraudAnalysisUseCase antifraudAnalysisUseCase = (AntifraudAnalysisUseCase) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        AntifraudFlow antifraudFlow = (AntifraudFlow) objArr[3];
        int iIntValue = ((Number) objArr[4]).intValue();
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 111;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        if ((iIntValue & 1) != 0) {
            int i5 = i2 + 39;
            CoroutineDebuggingKt = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 86 / 0;
            }
            str = "";
        }
        if ((iIntValue & 2) != 0) {
            int i7 = CoroutineDebuggingKt + 109;
            ICustomTabsCallback = i7 % 128;
            int i8 = i7 % 2;
            str2 = "";
        }
        if ((iIntValue & 4) != 0) {
            int i9 = ICustomTabsCallback + 13;
            CoroutineDebuggingKt = i9 % 128;
            if (i9 % 2 == 0) {
                AntifraudFlow antifraudFlow2 = AntifraudFlow.IsEnabledMessageCompanion;
                throw null;
            }
            antifraudFlow = AntifraudFlow.IsEnabledMessageCompanion;
        }
        Object[] objArr2 = {antifraudAnalysisUseCase, str, str2, antifraudFlow};
        return (Completable) ColorUtilsCompanion(zzct.ColorUtils(), 173239844, -173239839, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr2);
    }

    private static final Completable ColorUtilsCompanion(final AntifraudAnalysisUseCase antifraudAnalysisUseCase, final AntifraudFlow antifraudFlow, final String str, final String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisUseCase, "");
        Intrinsics.checkNotNullParameter(antifraudFlow, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessageCompanion = antifraudAnalysisUseCase.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("[");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("] [AntifraudAnalysisUseCase][sendAnalysisData]");
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        AntifraudObservabilityManager antifraudObservabilityManager = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData = antifraudAnalysisUseCase.ArtificialStackFrames;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = null;
        if (antifraudAnalysisInputData == null) {
            int i2 = CoroutineDebuggingKt + 35;
            ICustomTabsCallback = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                antifraudAnalysisInputData2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData = null;
        }
        String productAggregateId = antifraudAnalysisInputData.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            int i3 = ICustomTabsCallback + 47;
            CoroutineDebuggingKt = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData3 = null;
        }
        AntifraudObservabilityData antifraudObservabilityDataIsEnabledMessage = AntifraudObservabilityManager.DefaultImpls.IsEnabledMessage(antifraudObservabilityManager, productAggregateId, antifraudAnalysisInputData3.getProductId(), "Chamando rota de Analysis da BFF", null, false, null, false, null, null, null, null, 3960);
        AntifraudObservabilityManager antifraudObservabilityManager2 = antifraudAnalysisUseCase.ColorUtils;
        AntifraudAnalysisInputData antifraudAnalysisInputData4 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData4 == null) {
            int i4 = CoroutineDebuggingKt + 11;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            antifraudAnalysisInputData2 = antifraudAnalysisInputData4;
        }
        antifraudObservabilityManager2.ColorUtils(antifraudObservabilityDataIsEnabledMessage, antifraudAnalysisInputData2.isLoggedIn());
        return antifraudAnalysisUseCase.WakelockPlusApi.IsEnabledMessageCompanion().subscribeOn(Schedulers.ColorUtilsCompanion()).andThen(new CompletableSource() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // io.reactivex.CompletableSource
            public final void subscribe(CompletableObserver completableObserver) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 117;
                ToggleMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                AntifraudAnalysisUseCase.FlutterError(this.ColorUtilsCompanion, antifraudFlow, str, str2, completableObserver);
                int i9 = ToggleMessageCompanion + 61;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 46 / 0;
                }
            }
        });
    }

    private static final void FlutterError(AntifraudAnalysisUseCase antifraudAnalysisUseCase, AntifraudFlow antifraudFlow, String str, String str2) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 75;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisUseCase, "");
        Intrinsics.checkNotNullParameter(antifraudFlow, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        AntifraudAnalysisManager antifraudAnalysisManager = antifraudAnalysisUseCase.WakelockPlusApiCompanioncodec2;
        int iColorUtils = antifraudFlow.ColorUtils();
        AntifraudAnalysisInputData antifraudAnalysisInputData = antifraudAnalysisUseCase.ArtificialStackFrames;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = null;
        if (antifraudAnalysisInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData = null;
        }
        int productId = antifraudAnalysisInputData.getProductId();
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            int i4 = CoroutineDebuggingKt + 23;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData3 = null;
        }
        String productAggregateId = antifraudAnalysisInputData3.getProductAggregateId();
        AntifraudAnalysisInputData antifraudAnalysisInputData4 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData4 == null) {
            int i6 = ICustomTabsCallback + 77;
            CoroutineDebuggingKt = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i7 = 48 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            antifraudAnalysisInputData4 = null;
        }
        AntifraudAnalysisData antifraudAnalysisData = new AntifraudAnalysisData(iColorUtils, productId, productAggregateId, 1, antifraudAnalysisInputData4.getFingerprintSessionId(), str, str2);
        AntifraudAnalysisInputData antifraudAnalysisInputData5 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData5 == null) {
            int i8 = ICustomTabsCallback + 67;
            CoroutineDebuggingKt = i8 % 128;
            if (i8 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i9 = 59 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            antifraudAnalysisInputData2 = antifraudAnalysisInputData5;
        }
        Disposable disposableSubscribe = antifraudAnalysisManager.ColorUtils(antifraudAnalysisData, antifraudAnalysisInputData2.isLoggedIn()).subscribeOn(Schedulers.ColorUtilsCompanion()).subscribe();
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, antifraudAnalysisUseCase.ToggleMessage);
    }

    private static final void ColorUtils(final AntifraudAnalysisUseCase antifraudAnalysisUseCase, final AntifraudFlow antifraudFlow, final String str, final String str2, CompletableObserver completableObserver) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 15;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisUseCase, "");
        Intrinsics.checkNotNullParameter(antifraudFlow, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(completableObserver, "");
        DeviceInfoHelper deviceInfoHelper = antifraudAnalysisUseCase.WakelockPlusApi;
        AntifraudAnalysisInputData antifraudAnalysisInputData = antifraudAnalysisUseCase.ArtificialStackFrames;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = null;
        if (antifraudAnalysisInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData = null;
        }
        String userCode = antifraudAnalysisInputData.getUserCode();
        AntifraudAnalysisInputData antifraudAnalysisInputData3 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudAnalysisInputData3 = null;
        }
        int productId = antifraudAnalysisInputData3.getProductId();
        AntifraudAnalysisInputData antifraudAnalysisInputData4 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ICustomTabsCallback + 121;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
            antifraudAnalysisInputData4 = null;
        }
        DeviceInfoData deviceInfoDataColorUtils = deviceInfoHelper.ColorUtils(userCode, productId, antifraudAnalysisInputData4.getProductAggregateId());
        DeviceInfoHelper deviceInfoHelper2 = antifraudAnalysisUseCase.WakelockPlusApi;
        AntifraudAnalysisInputData antifraudAnalysisInputData5 = antifraudAnalysisUseCase.ArtificialStackFrames;
        if (antifraudAnalysisInputData5 == null) {
            int i6 = ICustomTabsCallback + 71;
            CoroutineDebuggingKt = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                antifraudAnalysisInputData2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            antifraudAnalysisInputData2 = antifraudAnalysisInputData5;
        }
        Disposable disposableSubscribe = deviceInfoHelper2.ColorUtils(deviceInfoDataColorUtils, antifraudAnalysisInputData2.isLoggedIn()).subscribeOn(Schedulers.ColorUtilsCompanion()).doFinally(new Action() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int WakelockPlusApi = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 77;
                WakelockPlusApi = i8 % 128;
                int i9 = i8 % 2;
                AntifraudAnalysisUseCase.ColorUtils(this.IsEnabledMessageCompanion, antifraudFlow, str, str2);
                int i10 = WakelockPlusApi + 123;
                IsEnabledMessage = i10 % 128;
                if (i10 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).subscribe();
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, antifraudAnalysisUseCase.ToggleMessage);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final AntifraudAnalysisUseCase antifraudAnalysisUseCase = (AntifraudAnalysisUseCase) objArr[0];
        String str = (String) objArr[1];
        final String str2 = (String) objArr[2];
        final AntifraudFlow antifraudFlow = (AntifraudFlow) objArr[3];
        int i = 2 % 2;
        Completable completable = (Completable) new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Completable completableIsEnabledMessageCompanion = AntifraudAnalysisUseCase.IsEnabledMessageCompanion(this.IsEnabledMessage, antifraudFlow, str2, (String) obj);
                int i5 = IsEnabledMessageCompanion + 41;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return completableIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }.invoke(str);
        int i2 = ICustomTabsCallback + 67;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            return completable;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(AntifraudAnalysisUseCase antifraudAnalysisUseCase, Otp otp) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 75;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisUseCase, "");
        Intrinsics.checkNotNullParameter(otp, "");
        antifraudAnalysisUseCase.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils().invoke(otp);
        Unit unit = Unit.INSTANCE;
        int i4 = CoroutineDebuggingKt + 19;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\t"}, d2 = {"Lbr/com/xpinc/antifraud/domain/AntifraudAnalysisUseCase$Companion;", "", "<init>", "()V", "", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion", "", "I", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        String string = new UUID(0L, 0L).toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        IsEnabledMessage = string;
        ColorUtilsCompanion = 2;
        FlutterError = 3;
        int i = ICustomTabsCallbackDefault + 113;
        ICustomTabsCallbackStub = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        SSEData sSEData = (SSEData) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 61;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            return Boolean.valueOf(ToggleMessage(sSEData));
        }
        ToggleMessage(sSEData);
        throw null;
    }

    private static /* synthetic */ Completable ColorUtils(AntifraudAnalysisUseCase antifraudAnalysisUseCase, String str, String str2, AntifraudFlow antifraudFlow, int i) {
        Object[] objArr = {antifraudAnalysisUseCase, str, str2, antifraudFlow, Integer.valueOf(i)};
        return (Completable) ColorUtilsCompanion(zzct.ColorUtils(), -178191192, 178191193, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr);
    }

    private final Completable IsEnabledMessageCompanion(String str, String str2, AntifraudFlow antifraudFlow) {
        Object[] objArr = {this, str, str2, antifraudFlow};
        return (Completable) ColorUtilsCompanion(zzct.ColorUtils(), 173239844, -173239839, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr);
    }

    private final void ColorUtilsCompanion(FlowableEmitter<SSEData> flowableEmitter, SSEData sSEData, FacialBiometricsCallback facialBiometricsCallback) {
        int iColorUtils = zzct.ColorUtils();
        ColorUtilsCompanion(zzct.ColorUtils(), 497396337, -497396331, iColorUtils, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this, flowableEmitter, sSEData, facialBiometricsCallback});
    }

    private final void ColorUtilsCompanion(FlowableEmitter<SSEData> flowableEmitter, FacialBiometricsResult.ChallengeError challengeError, SSEData sSEData, FacialBiometricsCallback facialBiometricsCallback) {
        int iColorUtils = zzct.ColorUtils();
        ColorUtilsCompanion(zzct.ColorUtils(), 1343365089, -1343365081, iColorUtils, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{this, flowableEmitter, challengeError, sSEData, facialBiometricsCallback});
    }

    private static final Publisher ToggleMessageCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (Publisher) ColorUtilsCompanion(zzct.ColorUtils(), 921997966, -921997966, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr);
    }

    private static final Publisher ColorUtilsCompanion(AntifraudAnalysisUseCase antifraudAnalysisUseCase, SSEData sSEData) {
        Object[] objArr = {antifraudAnalysisUseCase, sSEData};
        return (Publisher) ColorUtilsCompanion(zzct.ColorUtils(), -1721571757, 1721571761, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr);
    }

    private final Single<Otp> IsEnabledMessageCompanion() {
        Object[] objArr = {this};
        return (Single) ColorUtilsCompanion(zzct.ColorUtils(), 558733538, -558733535, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr);
    }

    private static final CompletableSource IsEnabledMessage(AntifraudAnalysisUseCase antifraudAnalysisUseCase, Otp otp) {
        Object[] objArr = {antifraudAnalysisUseCase, otp};
        return (CompletableSource) ColorUtilsCompanion(zzct.ColorUtils(), -552996476, 552996478, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr);
    }

    public static final /* synthetic */ void FlutterError(AntifraudAnalysisUseCase antifraudAnalysisUseCase, FlowableEmitter flowableEmitter, FacialBiometricsResult.ChallengeError challengeError, SSEData sSEData, FacialBiometricsCallback facialBiometricsCallback) {
        int iColorUtils = zzct.ColorUtils();
        ColorUtilsCompanion(zzct.ColorUtils(), -1975649308, 1975649315, iColorUtils, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{antifraudAnalysisUseCase, flowableEmitter, challengeError, sSEData, facialBiometricsCallback});
    }

    public static /* synthetic */ AntifraudAnalysisResponse ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 87;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessage(function1, obj);
        }
        ToggleMessage(function1, obj);
        throw null;
    }

    public static /* synthetic */ void FlutterError(AntifraudAnalysisUseCase antifraudAnalysisUseCase, SSEData sSEData, FlowableEmitter flowableEmitter) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 7;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(antifraudAnalysisUseCase, sSEData, flowableEmitter);
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        int i5 = ICustomTabsCallback + 31;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 99;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ICustomTabsCallback + 75;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSourceIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 121;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        boolean zMessages_gKt = Messages_gKt(function1, obj);
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
        return zMessages_gKt;
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(Function1 function1, Object obj) {
        Publisher publisher;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 67;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = zzct.ColorUtils();
            publisher = (Publisher) ColorUtilsCompanion(zzct.ColorUtils(), 921997966, -921997966, iColorUtils, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj});
            int i3 = 57 / 0;
        } else {
            int iColorUtils2 = zzct.ColorUtils();
            publisher = (Publisher) ColorUtilsCompanion(zzct.ColorUtils(), 921997966, -921997966, iColorUtils2, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{function1, obj});
        }
        int i4 = ICustomTabsCallback + 27;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            return publisher;
        }
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(SSEData sSEData) {
        Object[] objArr = {sSEData};
        return ((Boolean) ColorUtilsCompanion(zzct.ColorUtils(), 1783932135, -1783932126, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr)).booleanValue();
    }

    public static /* synthetic */ CompletableSource ColorUtilsCompanion(AntifraudAnalysisUseCase antifraudAnalysisUseCase, Otp otp) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 61;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzct.ColorUtils();
        CompletableSource completableSource = (CompletableSource) ColorUtilsCompanion(zzct.ColorUtils(), -552996476, 552996478, iColorUtils, zzct.ColorUtils(), zzct.ColorUtils(), new Object[]{antifraudAnalysisUseCase, otp});
        int i4 = ICustomTabsCallback + 3;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSource;
        }
        throw null;
    }

    public static /* synthetic */ void FlutterError(AntifraudAnalysisUseCase antifraudAnalysisUseCase, AntifraudFlow antifraudFlow, String str, String str2, CompletableObserver completableObserver) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 35;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(antifraudAnalysisUseCase, antifraudFlow, str, str2, completableObserver);
        int i4 = CoroutineDebuggingKt + 85;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Publisher FlutterError(AntifraudAnalysisUseCase antifraudAnalysisUseCase, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 79;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {antifraudAnalysisUseCase, sSEData};
            return (Publisher) ColorUtilsCompanion(zzct.ColorUtils(), -1721571757, 1721571761, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr);
        }
        Object[] objArr2 = {antifraudAnalysisUseCase, sSEData};
        int i3 = 88 / 0;
        return (Publisher) ColorUtilsCompanion(zzct.ColorUtils(), -1721571757, 1721571761, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), objArr2);
    }

    public static /* synthetic */ AntifraudAnalysisResponse FlutterError(AntifraudAnalysisUseCase antifraudAnalysisUseCase, String str, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 81;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        AntifraudAnalysisResponse antifraudAnalysisResponseColorUtilsCompanion = ColorUtilsCompanion(antifraudAnalysisUseCase, str, sSEData);
        int i4 = ICustomTabsCallback + 123;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return antifraudAnalysisResponseColorUtilsCompanion;
    }

    public static /* synthetic */ Unit FlutterError(AntifraudAnalysisUseCase antifraudAnalysisUseCase, Otp otp) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 11;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(antifraudAnalysisUseCase, otp);
        int i4 = ICustomTabsCallback + 107;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void ColorUtils(AntifraudAnalysisUseCase antifraudAnalysisUseCase, AntifraudFlow antifraudFlow, String str, String str2) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 31;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(antifraudAnalysisUseCase, antifraudFlow, str, str2);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Completable IsEnabledMessageCompanion(AntifraudAnalysisUseCase antifraudAnalysisUseCase, AntifraudFlow antifraudFlow, String str, String str2) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 61;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtilsCompanion = ColorUtilsCompanion(antifraudAnalysisUseCase, antifraudFlow, str, str2);
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return completableColorUtilsCompanion;
    }
}
