package br.com.xpinc.antifraud.domain;

import android.app.Activity;
import android.content.Context;
import br.com.xpinc.antifraud.AntifraudFlow;
import br.com.xpinc.antifraud.AntifraudStatusResult;
import br.com.xpinc.antifraud.MFABehavior;
import br.com.xpinc.antifraud.MFAFailStatus;
import br.com.xpinc.antifraud.MFAResultStatus;
import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.antifraud.common.TimeUtils;
import br.com.xpinc.antifraud.common.UseCase;
import br.com.xpinc.antifraud.common.flags.FeatureManager;
import br.com.xpinc.antifraud.controller.OTPController;
import br.com.xpinc.antifraud.controller.model.AntifraudMFAEnrollmentInputData;
import br.com.xpinc.antifraud.data.AntifraudRepository;
import br.com.xpinc.antifraud.data.models.AntifraudAnalysisData;
import br.com.xpinc.antifraud.data.models.SSEData;
import br.com.xpinc.antifraud.domain.models.AntifraudMFAEnrollmentResponse;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationAction;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAction;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsProcessor;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import com.google.crypto.tink.jwt.JwtHmacParameters;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.UUID;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B?\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001b\u001a\u00020\u0002H\u0096\u0002J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0003H\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001fH\u0002J\u0014\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$J\u0016\u0010%\u001a\u00020&2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0002J\u0014\u0010'\u001a\u00020&2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$J\u0016\u0010(\u001a\u00020&2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0002J\u0016\u0010)\u001a\u00020&2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0002J\u0016\u0010*\u001a\u00020&2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0002J\u0014\u0010+\u001a\u00020&2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$J\u001e\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020.2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0002J\u0016\u0010/\u001a\u00020&2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0002J\u000e\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0003H\u0002J\u0012\u00102\u001a\u0002032\b\b\u0002\u00104\u001a\u00020\u001fH\u0002J\u0018\u00105\u001a\b\u0012\u0004\u0012\u0002060\u00032\b\b\u0002\u00104\u001a\u00020\u001fH\u0002J\u0010\u00107\u001a\u00020&2\u0006\u00108\u001a\u00020\u0018H\u0002J\u0010\u00109\u001a\u00020&2\u0006\u0010:\u001a\u00020;H\u0002J\u0015\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0002H\u0001¢\u0006\u0002\b?R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lbr/com/xpinc/antifraud/domain/MFAEnrollmentUseCase;", "Lbr/com/xpinc/antifraud/common/UseCase;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudMFAEnrollmentInputData;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudMFAEnrollmentResponse;", "repository", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "otpController", "Lbr/com/xpinc/antifraud/controller/OTPController;", "context", "Landroid/content/Context;", "sdkInstance", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "timeUtils", "Lbr/com/xpinc/antifraud/common/TimeUtils;", "featureManager", "Lbr/com/xpinc/antifraud/common/flags/FeatureManager;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "<init>", "(Lbr/com/xpinc/antifraud/data/AntifraudRepository;Lbr/com/xpinc/antifraud/controller/OTPController;Landroid/content/Context;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;Lbr/com/xpinc/antifraud/common/TimeUtils;Lbr/com/xpinc/antifraud/common/flags/FeatureManager;Lio/reactivex/disposables/CompositeDisposable;)V", "bioCallback", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;", "productAggregateId", "", "inputData", "invoke", "param", "startMFARegistration", "Lbr/com/xpinc/antifraud/MFAResultStatus;", "shouldShowMFA", "", "checkIfScreenWasShown", "createFacialBiometricsEventListenerWithEmitter", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;", "emitter", "Lio/reactivex/SingleEmitter;", "onStartAnalysisProcessToRegisterFacialBiometrics", "", "onBiometrySuccess", "onUserRegistered", "onUserPending", "onUserNotEligible", "onUserDenied", "onNothingToDo", "result", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "onUserCancelled", "startAnalysisProcess", "Lbr/com/xpinc/antifraud/AntifraudStatusResult;", "sendAnalysisData", "Lio/reactivex/Completable;", "postMfa", "handleOtp", "Lbr/com/xpinc/antifraud/Otp;", "startFacialBiometricRegistrationFlow", "antifraudId", "showBiometryStatusScreen", "flow", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsFlow;", "getCurrentProduct", "", "data", "getCurrentProduct$antifraud_release", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MFAEnrollmentUseCase implements UseCase<AntifraudMFAEnrollmentInputData, Single<AntifraudMFAEnrollmentResponse>> {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final FeatureManager ColorUtils;
    private final Context ColorUtilsCompanion;
    private AntifraudMFAEnrollmentInputData FlutterError;
    private final CompositeDisposable IsEnabledMessage;
    private FacialBiometricsCallback IsEnabledMessageCompanion;
    private String Messages_gKt;
    private final OTPController ToggleMessage;
    private final TimeUtils ToggleMessageCompanion;
    private final AntifraudRepository WakelockPlusApi;
    private final FacialBiometricsSDK WakelockPlusApiCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | (~(i6 | i2)) | (~(i3 | i2));
        int i10 = ~i3;
        int i11 = (~(i10 | i2)) | i6;
        int i12 = (~(i2 | i6 | i3)) | (~(i8 | i10));
        int i13 = i6 + i3 + i4 + ((-373584967) * i5) + ((-1711780345) * i);
        int i14 = i13 * i13;
        int i15 = (i6 * 1075882953) + 1902575616 + (1075882953 * i3) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i4) + ((-375259136) * i5) + ((-1109524480) * i) + (585564160 * i14);
        int i16 = ((i6 * 235012993) - 778813113) + (i3 * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i4 * 235013625) + (i5 * 915899377) + (i * (-1709701169)) + (i14 * 1974403072);
        switch (i15 + (i16 * i16 * (-848756736))) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                return ToggleMessageCompanion(objArr);
            case 10:
                return Messages_gKt(objArr);
            case 11:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 12:
                return WakelockPlusApiCodec(objArr);
            case 13:
                MFAEnrollmentUseCase mFAEnrollmentUseCase = (MFAEnrollmentUseCase) objArr[0];
                SSEData sSEData = (SSEData) objArr[1];
                int i17 = 2 % 2;
                int i18 = WakelockPlusApiCompanioncodec2 + 61;
                ArtificialStackFrames = i18 % 128;
                int i19 = i18 % 2;
                Publisher publisherIsEnabledMessage = IsEnabledMessage(mFAEnrollmentUseCase, sSEData);
                int i20 = WakelockPlusApiCompanioncodec2 + 33;
                ArtificialStackFrames = i20 % 128;
                int i21 = i20 % 2;
                return publisherIsEnabledMessage;
            case 14:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 15:
                return ArtificialStackFrames(objArr);
            case 16:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 17:
                return _BOUNDARY(objArr);
            case 18:
                return ICustomTabsCallbackDefault(objArr);
            case 19:
                return ICustomTabsCallback(objArr);
            case 20:
                return CoroutineDebuggingKt(objArr);
            case 21:
                MFAEnrollmentUseCase mFAEnrollmentUseCase2 = (MFAEnrollmentUseCase) objArr[0];
                Object obj = objArr[1];
                int i22 = 2 % 2;
                int i23 = WakelockPlusApiCompanioncodec2 + 59;
                ArtificialStackFrames = i23 % 128;
                int i24 = i23 % 2;
                Single<AntifraudMFAEnrollmentResponse> singleColorUtils = mFAEnrollmentUseCase2.ColorUtils((AntifraudMFAEnrollmentInputData) obj);
                int i25 = ArtificialStackFrames + 95;
                WakelockPlusApiCompanioncodec2 = i25 % 128;
                int i26 = i25 % 2;
                return singleColorUtils;
            default:
                SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
                int i27 = 2 % 2;
                FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
                FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][onUserNotEligible]");
                singleEmitter.onSuccess(new MFAResultStatus.FAILED(MFAFailStatus.IsEnabledMessageCompanion));
                int i28 = WakelockPlusApiCompanioncodec2 + 1;
                ArtificialStackFrames = i28 % 128;
                int i29 = i28 % 2;
                return null;
        }
    }

    public MFAEnrollmentUseCase(AntifraudRepository antifraudRepository, OTPController oTPController, Context context, FacialBiometricsSDK facialBiometricsSDK, TimeUtils timeUtils, FeatureManager featureManager, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(antifraudRepository, "");
        Intrinsics.checkNotNullParameter(oTPController, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(facialBiometricsSDK, "");
        Intrinsics.checkNotNullParameter(timeUtils, "");
        Intrinsics.checkNotNullParameter(featureManager, "");
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        this.WakelockPlusApi = antifraudRepository;
        this.ToggleMessage = oTPController;
        this.ColorUtilsCompanion = context;
        this.WakelockPlusApiCompanion = facialBiometricsSDK;
        this.ToggleMessageCompanion = timeUtils;
        this.ColorUtils = featureManager;
        this.IsEnabledMessage = compositeDisposable;
    }

    public static final /* synthetic */ void ColorUtils(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 454411777, JwtHmacParameters.Builder.ColorUtils(), new Object[]{singleEmitter}, JwtHmacParameters.Builder.ColorUtils(), -454411777);
        int i4 = WakelockPlusApiCompanioncodec2 + 107;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(MFAEnrollmentUseCase mFAEnrollmentUseCase, FacialBiometricsResult facialBiometricsResult, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        mFAEnrollmentUseCase.IsEnabledMessageCompanion(facialBiometricsResult, (SingleEmitter<MFAResultStatus>) singleEmitter);
        if (i3 != 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void FlutterError(MFAEnrollmentUseCase mFAEnrollmentUseCase, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 589920767, JwtHmacParameters.Builder.ColorUtils(), new Object[]{mFAEnrollmentUseCase, singleEmitter}, JwtHmacParameters.Builder.ColorUtils(), -589920747);
        int i4 = WakelockPlusApiCompanioncodec2 + 21;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void FlutterError(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 43;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi((SingleEmitter<MFAResultStatus>) singleEmitter);
        int i4 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessage(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion((SingleEmitter<MFAResultStatus>) singleEmitter);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 87;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(MFAEnrollmentUseCase mFAEnrollmentUseCase, FacialBiometricsCallback facialBiometricsCallback) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        mFAEnrollmentUseCase.IsEnabledMessageCompanion = facialBiometricsCallback;
        if (i4 == 0) {
            int i5 = 58 / 0;
        }
        int i6 = i3 + 73;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        int i7 = i6 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec((SingleEmitter<MFAResultStatus>) singleEmitter);
        int i4 = ArtificialStackFrames + 97;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final AntifraudMFAEnrollmentResponse FlutterError(MFAResultStatus mFAResultStatus) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mFAResultStatus, "");
        AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponse = new AntifraudMFAEnrollmentResponse(mFAResultStatus);
        int i2 = WakelockPlusApiCompanioncodec2 + 17;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 10 / 0;
        }
        return antifraudMFAEnrollmentResponse;
    }

    private static final AntifraudMFAEnrollmentResponse ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (AntifraudMFAEnrollmentResponse) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private Single<AntifraudMFAEnrollmentResponse> ColorUtils(AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData) {
        Single<AntifraudMFAEnrollmentResponse> singleJust;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudMFAEnrollmentInputData, "");
        if (this.ColorUtils.Messages_gKt()) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][invoke] Começando fluxo de Enrollment");
            this.FlutterError = antifraudMFAEnrollmentInputData;
            AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData2 = null;
            if (antifraudMFAEnrollmentInputData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                antifraudMFAEnrollmentInputData = null;
            }
            AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData3 = this.FlutterError;
            if (antifraudMFAEnrollmentInputData3 == null) {
                int i2 = WakelockPlusApiCompanioncodec2 + 55;
                ArtificialStackFrames = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                antifraudMFAEnrollmentInputData2 = antifraudMFAEnrollmentInputData3;
            }
            antifraudMFAEnrollmentInputData.setMfaProductId(ColorUtilsCompanion(antifraudMFAEnrollmentInputData2));
            this.Messages_gKt = UUID.randomUUID().toString();
            Single single = (Single) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -883274738, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this}, JwtHmacParameters.Builder.ColorUtils(), 883274743);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda31
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponse;
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 81;
                    IsEnabledMessage = i5 % 128;
                    MFAResultStatus mFAResultStatus = (MFAResultStatus) obj;
                    Object[] objArr = new Object[1];
                    if (i5 % 2 == 0) {
                        objArr[0] = mFAResultStatus;
                        antifraudMFAEnrollmentResponse = (AntifraudMFAEnrollmentResponse) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 989593800, JwtHmacParameters.Builder.ColorUtils(), objArr, JwtHmacParameters.Builder.ColorUtils(), -989593789);
                        int i6 = 91 / 0;
                    } else {
                        objArr[0] = mFAResultStatus;
                        antifraudMFAEnrollmentResponse = (AntifraudMFAEnrollmentResponse) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 989593800, JwtHmacParameters.Builder.ColorUtils(), objArr, JwtHmacParameters.Builder.ColorUtils(), -989593789);
                    }
                    int i7 = IsEnabledMessage + 1;
                    FlutterError = i7 % 128;
                    if (i7 % 2 == 0) {
                        return antifraudMFAEnrollmentResponse;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            singleJust = single.map(new Function() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda32
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 63;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 == 0) {
                        MFAEnrollmentUseCase.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponseWakelockPlusApiCompanionExternalSyntheticLambda0 = MFAEnrollmentUseCase.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                    int i6 = ColorUtils + 107;
                    FlutterError = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 7 / 0;
                    }
                    return antifraudMFAEnrollmentResponseWakelockPlusApiCompanionExternalSyntheticLambda0;
                }
            });
            Intrinsics.checkNotNull(singleJust);
        } else {
            FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][invoke] Fluxo de cadastro não está habilitado");
            singleJust = Single.just(new AntifraudMFAEnrollmentResponse(new MFAResultStatus.FAILED(MFAFailStatus.FlutterError)));
            Intrinsics.checkNotNull(singleJust);
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 5;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return singleJust;
    }

    private static final void IsEnabledMessageCompanion(MFAEnrollmentUseCase mFAEnrollmentUseCase, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mFAEnrollmentUseCase, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][startMFARegistration] Inicializando FacialBiometricSDK");
        FacialBiometricsSDK facialBiometricsSDKColorUtils = mFAEnrollmentUseCase.WakelockPlusApiCompanion.ColorUtils(mFAEnrollmentUseCase.WakelockPlusApiCompanionExternalSyntheticLambda1((SingleEmitter<MFAResultStatus>) singleEmitter));
        Context context = mFAEnrollmentUseCase.ColorUtilsCompanion;
        Intrinsics.checkNotNull(context, "");
        Activity activity = (Activity) context;
        FacialBiometricsAction.Signup signup = FacialBiometricsAction.Signup.INSTANCE;
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData = mFAEnrollmentUseCase.FlutterError;
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData2 = null;
        if (antifraudMFAEnrollmentInputData == null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 61;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 47 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            antifraudMFAEnrollmentInputData = null;
        }
        int mfaProductId = antifraudMFAEnrollmentInputData.getMfaProductId();
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData3 = mFAEnrollmentUseCase.FlutterError;
        if (antifraudMFAEnrollmentInputData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanioncodec2 + 107;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            antifraudMFAEnrollmentInputData3 = null;
        }
        boolean showMFAStatusScreen = antifraudMFAEnrollmentInputData3.getShowMFAStatusScreen();
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData4 = mFAEnrollmentUseCase.FlutterError;
        if (antifraudMFAEnrollmentInputData4 == null) {
            int i6 = ArtificialStackFrames + 123;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudMFAEnrollmentInputData4 = null;
        }
        antifraudMFAEnrollmentInputData4.getShowMFALoadingScreen();
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData5 = mFAEnrollmentUseCase.FlutterError;
        if (antifraudMFAEnrollmentInputData5 == null) {
            int i7 = ArtificialStackFrames + 7;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            if (i7 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i8 = 98 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            antifraudMFAEnrollmentInputData2 = antifraudMFAEnrollmentInputData5;
        }
        FacialBiometricsSDK.FlutterError(facialBiometricsSDKColorUtils, activity, signup, String.valueOf(mfaProductId), showMFAStatusScreen, null, antifraudMFAEnrollmentInputData2.isLoggedIn(), 32);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final MFAEnrollmentUseCase mFAEnrollmentUseCase = (MFAEnrollmentUseCase) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            mFAEnrollmentUseCase.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (mFAEnrollmentUseCase.IsEnabledMessageCompanion()) {
            mFAEnrollmentUseCase.WakelockPlusApi.FlutterError();
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda34
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter singleEmitter) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 51;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
                        MFAEnrollmentUseCase.ColorUtilsCompanion(this.ColorUtils, singleEmitter);
                        throw null;
                    }
                    MFAEnrollmentUseCase.ColorUtilsCompanion(this.ColorUtils, singleEmitter);
                    int i5 = FlutterError + 101;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            Intrinsics.checkNotNull(singleCreate);
            return singleCreate;
        }
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][startMFARegistration] MFA não foi exibida pelo número de tentativas excedidas.");
        Single singleJust = Single.just(new MFAResultStatus.FAILED(MFAFailStatus.ColorUtils));
        Intrinsics.checkNotNull(singleJust);
        int i3 = WakelockPlusApiCompanioncodec2 + 117;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return singleJust;
    }

    private final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        boolean z = true;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData = this.FlutterError;
        if (antifraudMFAEnrollmentInputData == null) {
            int i5 = i3 + 65;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudMFAEnrollmentInputData = null;
        }
        if (antifraudMFAEnrollmentInputData.getBehavior() != MFABehavior.IsEnabledMessage && !FlutterError()) {
            int i7 = ArtificialStackFrames + 45;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            int i8 = i7 % 2;
            z = false;
        }
        int i9 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i9 % 128;
        if (i9 % 2 != 0) {
            return z;
        }
        throw null;
    }

    private final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Long lIsEnabledMessageCompanion = this.WakelockPlusApi.IsEnabledMessageCompanion();
        if (lIsEnabledMessageCompanion != null) {
            if (TimeUtils.IsEnabledMessageCompanion(TimeUtils.IsEnabledMessageCompanion(), TimeUtils.IsEnabledMessageCompanion(lIsEnabledMessageCompanion.longValue()))) {
                int i4 = WakelockPlusApiCompanioncodec2 + 111;
                ArtificialStackFrames = i4 % 128;
                if (i4 % 2 == 0) {
                    this.WakelockPlusApi.IsEnabledMessage();
                    this.ColorUtils.ColorUtils();
                    throw null;
                }
                if (this.WakelockPlusApi.IsEnabledMessage() >= this.ColorUtils.ColorUtils()) {
                    return false;
                }
            } else {
                this.WakelockPlusApi.ColorUtilsCompanion(TimeUtils.IsEnabledMessageCompanion().getTimeInMillis());
                this.WakelockPlusApi.ColorUtilsCompanion();
            }
        } else {
            this.WakelockPlusApi.ColorUtilsCompanion(TimeUtils.IsEnabledMessageCompanion().getTimeInMillis());
            this.WakelockPlusApi.ColorUtilsCompanion();
            int i5 = WakelockPlusApiCompanioncodec2 + 25;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
        }
        return true;
    }

    private FacialBiometricsProcessor WakelockPlusApiCompanionExternalSyntheticLambda1(final SingleEmitter<MFAResultStatus> singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        FacialBiometricsProcessor facialBiometricsProcessor = new FacialBiometricsProcessor() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$createFacialBiometricsEventListenerWithEmitter$1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsProcessor
            public final void IsEnabledMessageCompanion(FacialBiometricsResult p0, FacialBiometricsCallback p1) {
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                MFAEnrollmentUseCase.IsEnabledMessageCompanion(this.IsEnabledMessage, p1);
                FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
                String simpleName = Reflection.getOrCreateKotlinClass(p0.getClass()).getSimpleName();
                StringBuilder sb = new StringBuilder("[MFAEnrollmentUseCase][processor] result: ");
                sb.append(simpleName);
                FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
                if (p0 instanceof FacialBiometricsResult.UserStatus.Inactive) {
                    int i3 = FlutterError + 93;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        MFAEnrollmentUseCase.FlutterError(this.IsEnabledMessage, singleEmitter);
                        return;
                    } else {
                        MFAEnrollmentUseCase.FlutterError(this.IsEnabledMessage, singleEmitter);
                        int i4 = 70 / 0;
                        return;
                    }
                }
                if (p0 instanceof FacialBiometricsResult.UserStatus.Active) {
                    int i5 = IsEnabledMessageCompanion + 5;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        MFAEnrollmentUseCase.IsEnabledMessageCompanion((SingleEmitter) singleEmitter);
                        return;
                    } else {
                        MFAEnrollmentUseCase.IsEnabledMessageCompanion((SingleEmitter) singleEmitter);
                        throw null;
                    }
                }
                if (p0 instanceof FacialBiometricsResult.UserStatus.Pending) {
                    MFAEnrollmentUseCase.IsEnabledMessage(singleEmitter);
                    return;
                }
                if ((p0 instanceof FacialBiometricsResult.UserNotEligible) || (p0 instanceof FacialBiometricsResult.UserStatus.Disapproved) || (p0 instanceof FacialBiometricsResult.UserStatus.NotEligible)) {
                    MFAEnrollmentUseCase.ColorUtils(singleEmitter);
                    return;
                }
                int i6 = IsEnabledMessageCompanion + 111;
                int i7 = i6 % 128;
                FlutterError = i7;
                if (i6 % 2 != 0) {
                    boolean z = p0 instanceof FacialBiometricsResult.UserStatus.Denied;
                    throw null;
                }
                if (p0 instanceof FacialBiometricsResult.UserStatus.Denied) {
                    MFAEnrollmentUseCase.Messages_gKt(singleEmitter);
                    return;
                }
                if (p0 instanceof FacialBiometricsResult.BiometrySuccess) {
                    int i8 = i7 + 81;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    this.IsEnabledMessage.ColorUtilsCompanion(singleEmitter);
                    return;
                }
                if (!(p0 instanceof FacialBiometricsResult.UserCancelled.Signup) && !(p0 instanceof FacialBiometricsResult.UserCancelled.RecognitionDetails)) {
                    int i10 = i7 + 89;
                    IsEnabledMessageCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    if (!(p0 instanceof FacialBiometricsResult.UserCancelled.Biometry) && !(p0 instanceof FacialBiometricsResult.UserCancelled.Generic)) {
                        MFAEnrollmentUseCase.ColorUtilsCompanion(this.IsEnabledMessage, p0, singleEmitter);
                        return;
                    }
                }
                MFAEnrollmentUseCase.FlutterError(singleEmitter);
            }
        };
        int i2 = ArtificialStackFrames + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return facialBiometricsProcessor;
    }

    private static final void ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 117;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessage(SingleEmitter singleEmitter, AntifraudStatusResult antifraudStatusResult) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[MFAEnrollmentUseCase][onStartAnalysisProcessToRegisterFacialBiometrics] ");
        sb.append(antifraudStatusResult);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        if (antifraudStatusResult == null) {
            int i3 = WakelockPlusApiCompanioncodec2 + 117;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[antifraudStatusResult.ordinal()];
        }
        if (i != 1) {
            int i5 = WakelockPlusApiCompanioncodec2 + 17;
            int i6 = i5 % 128;
            ArtificialStackFrames = i6;
            if (i5 % 2 != 0 ? i == 2 : i == 3) {
                singleEmitter.onSuccess(new MFAResultStatus.FAILED(MFAFailStatus.IsEnabledMessage));
            } else {
                int i7 = i6 + 85;
                WakelockPlusApiCompanioncodec2 = i7 % 128;
                int i8 = i7 % 2;
                if (i != 3) {
                    singleEmitter.onSuccess(new MFAResultStatus.FAILED(MFAFailStatus.ColorUtilsCompanion));
                } else {
                    singleEmitter.onSuccess(new MFAResultStatus.FAILED(MFAFailStatus.ToggleMessage));
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(MFAEnrollmentUseCase mFAEnrollmentUseCase, SingleEmitter singleEmitter, Throwable th) {
        FacialBiometricsCallback facialBiometricsCallback;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mFAEnrollmentUseCase, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[MFAEnrollmentUseCase][onStartAnalysisProcessToRegisterFacialBiometrics] error: ");
        sb.append(th);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        if ((th instanceof TimeoutException) && (facialBiometricsCallback = mFAEnrollmentUseCase.IsEnabledMessageCompanion) != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 47;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            facialBiometricsCallback.FlutterError();
        }
        singleEmitter.onSuccess(new MFAResultStatus.FAILED(MFAFailStatus.ColorUtilsCompanion));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 99;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object CoroutineDebuggingKt(java.lang.Object[] r13) {
        /*
            r0 = 0
            r1 = r13[r0]
            br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase r1 = (br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase) r1
            r2 = 1
            r13 = r13[r2]
            io.reactivex.SingleEmitter r13 = (io.reactivex.SingleEmitter) r13
            r3 = 2
            int r4 = r3 % r3
            int r4 = br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.ArtificialStackFrames
            int r4 = r4 + 57
            int r5 = r4 % 128
            br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.WakelockPlusApiCompanioncodec2 = r5
            int r4 = r4 % r3
            r5 = 0
            java.lang.String r6 = ""
            if (r4 == 0) goto L23
            br.com.xpinc.antifraud.controller.model.AntifraudMFAEnrollmentInputData r4 = r1.FlutterError
            r7 = 60
            int r7 = r7 / r0
            if (r4 != 0) goto L2b
            goto L27
        L23:
            br.com.xpinc.antifraud.controller.model.AntifraudMFAEnrollmentInputData r4 = r1.FlutterError
            if (r4 != 0) goto L2b
        L27:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r4 = r5
        L2b:
            br.com.xpinc.antifraud.MFABehavior r0 = r4.getBehavior()
            br.com.xpinc.antifraud.MFABehavior r4 = br.com.xpinc.antifraud.MFABehavior.ColorUtilsCompanion
            if (r0 != r4) goto L6a
            int r0 = br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.ArtificialStackFrames
            int r0 = r0 + 7
            int r4 = r0 % 128
            br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.WakelockPlusApiCompanioncodec2 = r4
            int r0 = r0 % r3
            br.com.xpinc.antifraud.common.flags.FeatureManager r0 = r1.ColorUtils
            boolean r0 = r0.WakelockPlusApi()
            if (r0 == 0) goto L6a
            br.com.xpinc.antifraud.common.flags.FeatureManager r0 = r1.ColorUtils
            long r8 = r0.ColorUtilsCompanion()
            io.reactivex.Single r7 = r1.ColorUtils()
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MILLISECONDS
            io.reactivex.Scheduler r11 = io.reactivex.schedulers.Schedulers.IsEnabledMessageCompanion()
            java.util.concurrent.TimeoutException r0 = new java.util.concurrent.TimeoutException
            r0.<init>()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            io.reactivex.Single r0 = io.reactivex.Single.error(r0)
            r12 = r0
            io.reactivex.SingleSource r12 = (io.reactivex.SingleSource) r12
            io.reactivex.Single r0 = r7.timeout(r8, r10, r11, r12)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L7a
        L6a:
            io.reactivex.Single r0 = r1.ColorUtils()
            int r4 = br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.WakelockPlusApiCompanioncodec2
            int r4 = r4 + r2
            int r2 = r4 % 128
            br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.ArtificialStackFrames = r2
            int r4 = r4 % r3
            if (r4 != 0) goto L7a
            r2 = 5
            int r2 = r2 % r2
        L7a:
            io.reactivex.Scheduler r2 = io.reactivex.schedulers.Schedulers.ColorUtilsCompanion()
            io.reactivex.Single r0 = r0.subscribeOn(r2)
            br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda25 r2 = new br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda25
            r2.<init>()
            br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda26 r3 = new br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda26
            r3.<init>()
            br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda27 r2 = new br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda27
            r2.<init>()
            br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda28 r13 = new br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda28
            r13.<init>()
            io.reactivex.disposables.Disposable r13 = r0.subscribe(r3, r13)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r6)
            io.reactivex.disposables.CompositeDisposable r0 = r1.IsEnabledMessage
            io.reactivex.rxkotlin.DisposableKt.addTo(r13, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.CoroutineDebuggingKt(java.lang.Object[]):java.lang.Object");
    }

    public final void ColorUtilsCompanion(SingleEmitter<MFAResultStatus> singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][onBiometrySuccess]");
        singleEmitter.onSuccess(new MFAResultStatus.FAILED(MFAFailStatus.ToggleMessage));
        FacialBiometricsCallback facialBiometricsCallback = this.IsEnabledMessageCompanion;
        if (facialBiometricsCallback != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 47;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            facialBiometricsCallback.FlutterError();
        }
        int i4 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static void WakelockPlusApiCodec(SingleEmitter<MFAResultStatus> singleEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 9;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][onUserRegistered]");
        singleEmitter.onSuccess(MFAResultStatus.SUCCESS.INSTANCE);
        int i4 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void ToggleMessageCompanion(SingleEmitter<MFAResultStatus> singleEmitter) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][onUserPending]");
        singleEmitter.onSuccess(new MFAResultStatus.FAILED(MFAFailStatus.ToggleMessage));
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public static void Messages_gKt(SingleEmitter<MFAResultStatus> singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][onUserDenied]");
        singleEmitter.onSuccess(new MFAResultStatus.FAILED(MFAFailStatus.IsEnabledMessage));
        int i2 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 64 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(FacialBiometricsResult facialBiometricsResult, SingleEmitter<MFAResultStatus> singleEmitter) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[MFAEnrollmentUseCase][onNothingToDo] result: ");
        sb.append(facialBiometricsResult);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -709650076, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this, FacialBiometricsFlow.Error.INSTANCE}, JwtHmacParameters.Builder.ColorUtils(), 709650080);
        singleEmitter.onSuccess(new MFAResultStatus.FAILED(MFAFailStatus.ColorUtilsCompanion));
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
    }

    private static void WakelockPlusApi(SingleEmitter<MFAResultStatus> singleEmitter) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][onUserCancelled]");
        singleEmitter.onSuccess(new MFAResultStatus.FAILED(MFAFailStatus.WakelockPlusApiCompanion));
        int i2 = ArtificialStackFrames + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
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

    private static final Unit ICustomTabsServiceDefault(SSEData sSEData) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[MFAEnrollmentUseCase][logResponse]");
        sb.append(sSEData);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        Unit unit = Unit.INSTANCE;
        int i2 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final boolean ArtificialStackFrames(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(sSEData, "");
            sSEData.getAction();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(sSEData, "");
        if (sSEData.getAction() != null) {
            return true;
        }
        int i3 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    private static final boolean ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            ((Boolean) function1.invoke(obj)).booleanValue();
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = WakelockPlusApiCompanioncodec2 + 51;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final boolean ICustomTabsServiceStub(Function1 function1, Object obj) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 32 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return zBooleanValue;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean WakelockPlusApiCodec(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        Integer action = sSEData.getAction();
        boolean z = action != null && action.intValue() == AntifraudOperationAction.HEALTH_CHECK.INSTANCE.getValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 39;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Publisher IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return publisher;
    }

    private static final Publisher IsEnabledMessage(MFAEnrollmentUseCase mFAEnrollmentUseCase, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mFAEnrollmentUseCase, "");
        Intrinsics.checkNotNullParameter(sSEData, "");
        Flowable flowable = IsEnabledMessageCompanion(mFAEnrollmentUseCase).toFlowable();
        int i4 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return flowable;
        }
        throw null;
    }

    private static final boolean IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 57;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        boolean z = false;
        SSEData sSEData = (SSEData) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        Integer action = sSEData.getAction();
        int value = AntifraudOperationAction.OTP.INSTANCE.getValue();
        if (action != null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 19;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            if (action.intValue() == value) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    private static final Publisher FlutterError(MFAEnrollmentUseCase mFAEnrollmentUseCase, SSEData sSEData) {
        Completable completableIsEnabledMessage;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 85;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(mFAEnrollmentUseCase, "");
            Intrinsics.checkNotNullParameter(sSEData, "");
            completableIsEnabledMessage = mFAEnrollmentUseCase.IsEnabledMessage(false);
        } else {
            Intrinsics.checkNotNullParameter(mFAEnrollmentUseCase, "");
            Intrinsics.checkNotNullParameter(sSEData, "");
            completableIsEnabledMessage = mFAEnrollmentUseCase.IsEnabledMessage(true);
        }
        return completableIsEnabledMessage.toFlowable();
    }

    private static final Publisher ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Publisher) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i3 = 86 / 0;
        return publisher;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean CoroutineDebuggingKt(br.com.xpinc.antifraud.data.models.SSEData r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.Integer r4 = r4.getAction()
            br.com.xpinc.antifraud.domain.models.AntifraudOperationAction$NOTIFY_MANUAL_ANALYSIS r1 = br.com.xpinc.antifraud.domain.models.AntifraudOperationAction.NOTIFY_MANUAL_ANALYSIS.INSTANCE
            int r1 = r1.getValue()
            if (r4 == 0) goto L2f
            int r2 = br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.ArtificialStackFrames
            int r2 = r2 + 121
            int r3 = r2 % 128
            br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.WakelockPlusApiCompanioncodec2 = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L27
            int r4 = r4.intValue()
            if (r4 != r1) goto L2f
            r4 = 1
            goto L30
        L27:
            r4.intValue()
            r4 = 0
            r4.hashCode()
            throw r4
        L2f:
            r4 = 0
        L30:
            int r1 = br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.ArtificialStackFrames = r2
            int r1 = r1 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase.CoroutineDebuggingKt(br.com.xpinc.antifraud.data.models.SSEData):boolean");
    }

    private static final boolean IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 35;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final SSEData ICustomTabsCallbackDefault(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        SSEData sSEDataCopy$default = SSEData.copy$default(sSEData, null, 0, null, null, null, null, 59, null);
        int i4 = ArtificialStackFrames + 5;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return sSEDataCopy$default;
    }

    private static final SSEData IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SSEData sSEData = (SSEData) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 109;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 12 / 0;
        }
        return sSEData;
    }

    private static final boolean ICustomTabsCallback(SSEData sSEData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        if (sSEData.getAction() == null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 91;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private static final boolean IPostMessageService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        ArtificialStackFrames = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            ((Boolean) function1.invoke(obj)).booleanValue();
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return zBooleanValue;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            ((Boolean) function1.invoke(obj)).booleanValue();
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return Boolean.valueOf(zBooleanValue);
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        boolean z = false;
        SSEData sSEData = (SSEData) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        if (sSEData.getStatus() == AntifraudOperationStatus.APPROVED.getValue()) {
            int i2 = WakelockPlusApiCompanioncodec2;
            int i3 = i2 + 35;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 105;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            z = true;
        } else {
            int i7 = ArtificialStackFrames + 65;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            int i8 = i7 % 2;
        }
        return Boolean.valueOf(z);
    }

    private static final void IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 85;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 85;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit Messages_gKt(MFAEnrollmentUseCase mFAEnrollmentUseCase, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mFAEnrollmentUseCase, "");
        mFAEnrollmentUseCase.IsEnabledMessageCompanion(sSEData.getAntifraudId());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 59;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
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

    private static final boolean _CREATION(SSEData sSEData) {
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        if (sSEData.getStatus() == AntifraudOperationStatus.DENIED.getValue()) {
            int i2 = ArtificialStackFrames + 73;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        int i4 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return z;
    }

    private static final Unit ColorUtils(MFAEnrollmentUseCase mFAEnrollmentUseCase) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mFAEnrollmentUseCase, "");
        FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -709650076, JwtHmacParameters.Builder.ColorUtils(), new Object[]{mFAEnrollmentUseCase, FacialBiometricsFlow.Denied.INSTANCE}, JwtHmacParameters.Builder.ColorUtils(), 709650080);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 77;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IPostMessageServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
    }

    private static final boolean ICustomTabsCallbackStub(SSEData sSEData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        if (sSEData.getStatus() != AntifraudOperationStatus.ERROR.getValue()) {
            return false;
        }
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 19;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 125;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    private static final boolean IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 96 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean ICustomTabsCallbackStubProxy(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(sSEData, "");
            int i3 = 34 / 0;
            if (sSEData.getAction() != null) {
                return false;
            }
        } else {
            Intrinsics.checkNotNullParameter(sSEData, "");
            if (sSEData.getAction() != null) {
                return false;
            }
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 13;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    private static final boolean ITrustedWebActivityCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 43;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
        return zBooleanValue;
    }

    private final Single<AntifraudStatusResult> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        ArtificialStackFrames = i2 % 128;
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData = null;
        if (i2 % 2 != 0) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][startAnalysisProcess]");
            AntifraudRepository antifraudRepository = this.WakelockPlusApi;
            String str = this.Messages_gKt;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                str = null;
            }
            AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData2 = this.FlutterError;
            if (antifraudMFAEnrollmentInputData2 == null) {
                int i3 = WakelockPlusApiCompanioncodec2 + 119;
                ArtificialStackFrames = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                antifraudMFAEnrollmentInputData2 = null;
            }
            int mfaProductId = antifraudMFAEnrollmentInputData2.getMfaProductId();
            AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData3 = this.FlutterError;
            if (antifraudMFAEnrollmentInputData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                antifraudMFAEnrollmentInputData = antifraudMFAEnrollmentInputData3;
            }
            Flowable<SSEData> flowableDistinctUntilChanged = antifraudRepository.ColorUtils(str, String.valueOf(mfaProductId), antifraudMFAEnrollmentInputData.isLoggedIn()).distinctUntilChanged();
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 49;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitIsEnabledMessageCompanion = MFAEnrollmentUseCase.IsEnabledMessageCompanion((SSEData) obj);
                    if (i7 != 0) {
                        int i8 = 2 / 0;
                    }
                    return unitIsEnabledMessageCompanion;
                }
            };
            Flowable<SSEData> flowableShare = flowableDistinctUntilChanged.doOnNext(new Consumer() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda2
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 107;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 != 0) {
                        MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1544034124, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), 1544034143);
                    } else {
                        MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1544034124, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), 1544034143);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                }
            }).share();
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda14
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 33;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    Boolean boolValueOf = Boolean.valueOf(((Boolean) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1154386855, JwtHmacParameters.Builder.ColorUtils(), new Object[]{(SSEData) obj}, JwtHmacParameters.Builder.ColorUtils(), 1154386873)).booleanValue());
                    int i8 = IsEnabledMessage + 49;
                    ColorUtils = i8 % 128;
                    if (i8 % 2 != 0) {
                        return boolValueOf;
                    }
                    throw null;
                }
            };
            Flowable<SSEData> flowableFilter = flowableShare.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda17
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 65;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 != 0) {
                        ((Boolean) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1975672179, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function12, obj}, JwtHmacParameters.Builder.ColorUtils(), 1975672195)).booleanValue();
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    boolean zBooleanValue = ((Boolean) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1975672179, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function12, obj}, JwtHmacParameters.Builder.ColorUtils(), 1975672195)).booleanValue();
                    int i7 = IsEnabledMessage + 57;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return zBooleanValue;
                }
            });
            Intrinsics.checkNotNullExpressionValue(flowableFilter, "");
            final Function1 function13 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda18
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 85;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    Object obj2 = null;
                    boolean zToggleMessage = MFAEnrollmentUseCase.ToggleMessage((SSEData) obj);
                    if (i7 != 0) {
                        Boolean.valueOf(zToggleMessage);
                        throw null;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zToggleMessage);
                    int i8 = IsEnabledMessageCompanion + 95;
                    FlutterError = i8 % 128;
                    if (i8 % 2 == 0) {
                        return boolValueOf;
                    }
                    obj2.hashCode();
                    throw null;
                }
            };
            Flowable<SSEData> flowableFilter2 = flowableFilter.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda19
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtilsCompanion + 17;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    boolean zWakelockPlusApiCompanion = MFAEnrollmentUseCase.WakelockPlusApiCompanion(function13, obj);
                    int i8 = IsEnabledMessage + 101;
                    ColorUtilsCompanion = i8 % 128;
                    if (i8 % 2 == 0) {
                        return zWakelockPlusApiCompanion;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            final Function1 function14 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda20
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 21;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    Publisher publisher = (Publisher) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1268592032, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (SSEData) obj}, JwtHmacParameters.Builder.ColorUtils(), 1268592045);
                    int i8 = ColorUtils + 21;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    return publisher;
                }
            };
            Publisher publisherFlatMap = flowableFilter2.flatMap(new Function() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda21
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 123;
                    FlutterError = i6 % 128;
                    if (i6 % 2 == 0) {
                        MFAEnrollmentUseCase.ToggleMessage(function14, obj);
                        throw null;
                    }
                    Publisher publisherToggleMessage = MFAEnrollmentUseCase.ToggleMessage(function14, obj);
                    int i7 = FlutterError + 13;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    return publisherToggleMessage;
                }
            });
            Intrinsics.checkNotNullExpressionValue(publisherFlatMap, "");
            final Function1 function15 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda23
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 101;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    boolean zColorUtilsCompanion = MFAEnrollmentUseCase.ColorUtilsCompanion((SSEData) obj);
                    if (i7 == 0) {
                        return Boolean.valueOf(zColorUtilsCompanion);
                    }
                    Boolean.valueOf(zColorUtilsCompanion);
                    throw null;
                }
            };
            Flowable<SSEData> flowableFilter3 = flowableFilter.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda24
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 103;
                    FlutterError = i6 % 128;
                    Object obj2 = null;
                    if (i6 % 2 != 0) {
                        MFAEnrollmentUseCase._CREATION(function15, obj);
                        throw null;
                    }
                    boolean z_CREATION = MFAEnrollmentUseCase._CREATION(function15, obj);
                    int i7 = ColorUtils + 71;
                    FlutterError = i7 % 128;
                    if (i7 % 2 == 0) {
                        return z_CREATION;
                    }
                    obj2.hashCode();
                    throw null;
                }
            });
            final Function1 function16 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda11
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 41;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        return (Publisher) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 643708379, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this.FlutterError, (SSEData) obj}, JwtHmacParameters.Builder.ColorUtils(), -643708373);
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            Publisher publisherFlatMap2 = flowableFilter3.flatMap(new Function() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda22
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 113;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    Function1 function17 = function16;
                    if (i7 != 0) {
                        return MFAEnrollmentUseCase.ColorUtilsCompanion(function17, obj);
                    }
                    MFAEnrollmentUseCase.ColorUtilsCompanion(function17, obj);
                    throw null;
                }
            });
            Intrinsics.checkNotNullExpressionValue(publisherFlatMap2, "");
            final Function1 function17 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda33
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = FlutterError + 75;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    Boolean boolValueOf = Boolean.valueOf(MFAEnrollmentUseCase.WakelockPlusApi((SSEData) obj));
                    int i8 = ColorUtils + 69;
                    FlutterError = i8 % 128;
                    if (i8 % 2 != 0) {
                        int i9 = 94 / 0;
                    }
                    return boolValueOf;
                }
            };
            Flowable<SSEData> flowableFilter4 = flowableFilter.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda36
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 49;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    boolean zICustomTabsCallback = MFAEnrollmentUseCase.ICustomTabsCallback(function17, obj);
                    int i8 = ColorUtilsCompanion + 69;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return zICustomTabsCallback;
                }
            });
            final Function1 function18 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda37
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtilsCompanion + 91;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    SSEData sSEDataColorUtils = MFAEnrollmentUseCase.ColorUtils((SSEData) obj);
                    int i8 = IsEnabledMessageCompanion + 103;
                    ColorUtilsCompanion = i8 % 128;
                    if (i8 % 2 == 0) {
                        return sSEDataColorUtils;
                    }
                    throw null;
                }
            };
            Publisher map = flowableFilter4.map(new Function() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda38
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = FlutterError + 115;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    SSEData sSEDataWakelockPlusApi = MFAEnrollmentUseCase.WakelockPlusApi(function18, obj);
                    int i8 = FlutterError + 51;
                    ColorUtilsCompanion = i8 % 128;
                    if (i8 % 2 == 0) {
                        return sSEDataWakelockPlusApi;
                    }
                    throw null;
                }
            });
            Intrinsics.checkNotNullExpressionValue(map, "");
            final Function1 function19 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda39
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Boolean boolValueOf;
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 119;
                    ColorUtils = i6 % 128;
                    SSEData sSEData = (SSEData) obj;
                    Object[] objArr = new Object[1];
                    if (i6 % 2 == 0) {
                        objArr[0] = sSEData;
                        boolValueOf = Boolean.valueOf(((Boolean) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1694068733, JwtHmacParameters.Builder.ColorUtils(), objArr, JwtHmacParameters.Builder.ColorUtils(), 1694068748)).booleanValue());
                        int i7 = 21 / 0;
                    } else {
                        objArr[0] = sSEData;
                        boolValueOf = Boolean.valueOf(((Boolean) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1694068733, JwtHmacParameters.Builder.ColorUtils(), objArr, JwtHmacParameters.Builder.ColorUtils(), 1694068748)).booleanValue());
                    }
                    int i8 = ColorUtils + 69;
                    IsEnabledMessageCompanion = i8 % 128;
                    if (i8 % 2 != 0) {
                        int i9 = 26 / 0;
                    }
                    return boolValueOf;
                }
            };
            Flowable<SSEData> flowableFilter5 = flowableShare.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda40
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = FlutterError + 119;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    boolean zWakelockPlusApiCodec = MFAEnrollmentUseCase.WakelockPlusApiCodec(function19, obj);
                    int i8 = IsEnabledMessageCompanion + 15;
                    FlutterError = i8 % 128;
                    if (i8 % 2 != 0) {
                        return zWakelockPlusApiCodec;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            Intrinsics.checkNotNullExpressionValue(flowableFilter5, "");
            final Function1 function110 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda41
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 59;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    Boolean boolValueOf = Boolean.valueOf(MFAEnrollmentUseCase.WakelockPlusApiCompanioncodec2((SSEData) obj));
                    int i8 = FlutterError + 111;
                    ColorUtils = i8 % 128;
                    if (i8 % 2 == 0) {
                        return boolValueOf;
                    }
                    throw null;
                }
            };
            Flowable<SSEData> flowableFilter6 = flowableFilter5.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 39;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    boolean zWakelockPlusApiCompanionExternalSyntheticLambda1 = MFAEnrollmentUseCase.WakelockPlusApiCompanionExternalSyntheticLambda1(function110, obj);
                    int i8 = IsEnabledMessageCompanion + 29;
                    ColorUtilsCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return zWakelockPlusApiCompanionExternalSyntheticLambda1;
                }
            });
            final Function1 function111 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda3
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 105;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitColorUtils = MFAEnrollmentUseCase.ColorUtils(this.FlutterError, (SSEData) obj);
                    int i8 = IsEnabledMessage + 53;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return unitColorUtils;
                }
            };
            Flowable<SSEData> flowableDoOnNext = flowableFilter6.doOnNext(new Consumer() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda4
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 13;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1101899913, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function111, obj}, JwtHmacParameters.Builder.ColorUtils(), -1101899904);
                    int i8 = IsEnabledMessage + 95;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                }
            });
            Intrinsics.checkNotNullExpressionValue(flowableDoOnNext, "");
            final Function1 function112 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda5
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtilsCompanion + 83;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    Object obj2 = null;
                    boolean zWakelockPlusApiCompanionExternalSyntheticLambda1 = MFAEnrollmentUseCase.WakelockPlusApiCompanionExternalSyntheticLambda1((SSEData) obj);
                    if (i7 != 0) {
                        Boolean.valueOf(zWakelockPlusApiCompanionExternalSyntheticLambda1);
                        obj2.hashCode();
                        throw null;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zWakelockPlusApiCompanionExternalSyntheticLambda1);
                    int i8 = FlutterError + 33;
                    ColorUtilsCompanion = i8 % 128;
                    if (i8 % 2 != 0) {
                        return boolValueOf;
                    }
                    throw null;
                }
            };
            Flowable<SSEData> flowableFilter7 = flowableFilter5.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda6
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 33;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    boolean zCoroutineDebuggingKt = MFAEnrollmentUseCase.CoroutineDebuggingKt(function112, obj);
                    int i8 = IsEnabledMessage + 35;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return zCoroutineDebuggingKt;
                }
            });
            final Function1 function113 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda7
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 41;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 != 0) {
                        return (Unit) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -138843696, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this.FlutterError}, JwtHmacParameters.Builder.ColorUtils(), 138843713);
                    }
                    throw null;
                }
            };
            Flowable<SSEData> flowableDoOnNext2 = flowableFilter7.doOnNext(new Consumer() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda8
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 69;
                    IsEnabledMessageCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        MFAEnrollmentUseCase.Messages_gKt(function113, obj);
                        int i7 = 2 / 0;
                    } else {
                        MFAEnrollmentUseCase.Messages_gKt(function113, obj);
                    }
                    int i8 = ColorUtils + 23;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                }
            });
            Intrinsics.checkNotNullExpressionValue(flowableDoOnNext2, "");
            final Function1 function114 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda9
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = FlutterError + 37;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    boolean zMessages_gKt = MFAEnrollmentUseCase.Messages_gKt((SSEData) obj);
                    if (i7 == 0) {
                        Boolean.valueOf(zMessages_gKt);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zMessages_gKt);
                    int i8 = FlutterError + 45;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    return boolValueOf;
                }
            };
            Flowable<SSEData> flowableFilter8 = flowableFilter5.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda10
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtilsCompanion + 19;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 == 0) {
                        MFAEnrollmentUseCase.ArtificialStackFrames(function114, obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    boolean zArtificialStackFrames = MFAEnrollmentUseCase.ArtificialStackFrames(function114, obj);
                    int i7 = ColorUtilsCompanion + 55;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    return zArtificialStackFrames;
                }
            });
            Intrinsics.checkNotNullExpressionValue(flowableFilter8, "");
            Flowable flowableMerge = Flowable.merge(publisherFlatMap, publisherFlatMap2, map);
            Intrinsics.checkNotNullExpressionValue(flowableMerge, "");
            Flowable flowableMergeWith = flowableMerge.mergeWith(flowableDoOnNext).mergeWith(flowableDoOnNext2).mergeWith(flowableFilter8);
            final Function1 function115 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda12
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 83;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Boolean boolValueOf = Boolean.valueOf(MFAEnrollmentUseCase.IsEnabledMessage((SSEData) obj));
                    int i8 = ColorUtilsCompanion + 83;
                    IsEnabledMessage = i8 % 128;
                    if (i8 % 2 != 0) {
                        return boolValueOf;
                    }
                    throw null;
                }
            };
            Single singleFirstOrError = flowableMergeWith.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda13
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 111;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    boolean zFlutterError = MFAEnrollmentUseCase.FlutterError(function115, obj);
                    int i8 = ColorUtils + 115;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    return zFlutterError;
                }
            }).firstOrError();
            final Function1 function116 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda15
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtilsCompanion + 9;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    AntifraudStatusResult antifraudStatusResultToggleMessageCompanion = MFAEnrollmentUseCase.ToggleMessageCompanion((SSEData) obj);
                    if (i7 == 0) {
                        int i8 = 30 / 0;
                    }
                    int i9 = ColorUtils + 73;
                    ColorUtilsCompanion = i9 % 128;
                    if (i9 % 2 == 0) {
                        return antifraudStatusResultToggleMessageCompanion;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            Single<AntifraudStatusResult> map2 = singleFirstOrError.map(new Function() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda16
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = FlutterError + 73;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 == 0) {
                        MFAEnrollmentUseCase.ColorUtils(function116, obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    AntifraudStatusResult antifraudStatusResultColorUtils = MFAEnrollmentUseCase.ColorUtils(function116, obj);
                    int i7 = IsEnabledMessage + 51;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    return antifraudStatusResultColorUtils;
                }
            });
            Intrinsics.checkNotNullExpressionValue(map2, "");
            return map2;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][startAnalysisProcess]");
        antifraudMFAEnrollmentInputData.hashCode();
        throw null;
    }

    private static final AntifraudStatusResult IPostMessageService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AntifraudStatusResult antifraudStatusResult = (AntifraudStatusResult) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 89;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return antifraudStatusResult;
        }
        throw null;
    }

    private static final AntifraudStatusResult ICustomTabsCallback_Parcel(SSEData sSEData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        int status = sSEData.getStatus();
        StringBuilder sb = new StringBuilder("[MFAEnrollmentUseCase][startAnalysisProcess][map] status: ");
        sb.append(status);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        AntifraudStatusResult.Companion companion = AntifraudStatusResult.INSTANCE;
        AntifraudStatusResult antifraudStatusResultIsEnabledMessageCompanion = AntifraudStatusResult.Companion.IsEnabledMessageCompanion(sSEData.getStatus());
        int i2 = ArtificialStackFrames + 33;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudStatusResultIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Completable IsEnabledMessageCompanion(MFAEnrollmentUseCase mFAEnrollmentUseCase) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        ArtificialStackFrames = i2 % 128;
        return mFAEnrollmentUseCase.IsEnabledMessage(i2 % 2 == 0);
    }

    private static final CompletableSource ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 117;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return completableSource;
    }

    private final Completable IsEnabledMessage(final boolean z) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[MFAEnrollmentUseCase][sendAnalysisData] postMfa: ");
        sb.append(z);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        Single<Otp> singleFlutterError = FlutterError(z);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda29
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    obj2.hashCode();
                    throw null;
                }
                CompletableSource completableSource = (CompletableSource) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -635139084, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this.ColorUtilsCompanion, Boolean.valueOf(z), (Otp) obj}, JwtHmacParameters.Builder.ColorUtils(), 635139092);
                int i4 = IsEnabledMessageCompanion + 123;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return completableSource;
                }
                throw null;
            }
        };
        Completable completableFlatMapCompletable = singleFlutterError.flatMapCompletable(new Function() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda30
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (CompletableSource) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1187425850, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), 1187425860);
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 85;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return completableFlatMapCompletable;
    }

    private static final CompletableSource ColorUtils(MFAEnrollmentUseCase mFAEnrollmentUseCase, boolean z, Otp otp) {
        String str;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mFAEnrollmentUseCase, "");
        Intrinsics.checkNotNullParameter(otp, "");
        Integer numValueOf = Integer.valueOf(AntifraudFlow.IsEnabledMessageCompanion.ColorUtils());
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData = null;
        if (z) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : AntifraudFlow.ColorUtils.ColorUtils();
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData2 = mFAEnrollmentUseCase.FlutterError;
        if (antifraudMFAEnrollmentInputData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudMFAEnrollmentInputData2 = null;
        }
        int mfaProductId = antifraudMFAEnrollmentInputData2.getMfaProductId();
        String str2 = mFAEnrollmentUseCase.Messages_gKt;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            str = null;
        } else {
            str = str2;
        }
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData3 = mFAEnrollmentUseCase.FlutterError;
        if (antifraudMFAEnrollmentInputData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ArtificialStackFrames + 109;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            antifraudMFAEnrollmentInputData3 = null;
        }
        AntifraudAnalysisData antifraudAnalysisData = new AntifraudAnalysisData(iIntValue, mfaProductId, str, 1, antifraudMFAEnrollmentInputData3.getFingerprintSessionId(), "", otp.ColorUtils());
        AntifraudRepository antifraudRepository = mFAEnrollmentUseCase.WakelockPlusApi;
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData4 = mFAEnrollmentUseCase.FlutterError;
        if (antifraudMFAEnrollmentInputData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            antifraudMFAEnrollmentInputData = antifraudMFAEnrollmentInputData4;
        }
        return antifraudRepository.ColorUtils(antifraudAnalysisData, antifraudMFAEnrollmentInputData.isLoggedIn());
    }

    private static final Unit ColorUtils(MFAEnrollmentUseCase mFAEnrollmentUseCase, Otp otp) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mFAEnrollmentUseCase, "");
        Intrinsics.checkNotNullParameter(otp, "");
        FacialBiometricsCallback facialBiometricsCallback = mFAEnrollmentUseCase.IsEnabledMessageCompanion;
        if (facialBiometricsCallback != null) {
            facialBiometricsCallback.ColorUtilsCompanion(new OtpToken(otp.ColorUtilsCompanion(), otp.ColorUtils()));
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return unit;
    }

    private final Single<Otp> FlutterError(boolean z) {
        Single<Otp> singleFlutterError;
        int i = 2 % 2;
        if (!z) {
            singleFlutterError = Single.just(new Otp(0L, ""));
            Intrinsics.checkNotNull(singleFlutterError);
        } else if (this.ColorUtils.ToggleMessageCompanion()) {
            singleFlutterError = this.ToggleMessage.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase$$ExternalSyntheticLambda35
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 35;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit = (Unit) MFAEnrollmentUseCase.FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -442398965, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this.ColorUtils, (Otp) obj}, JwtHmacParameters.Builder.ColorUtils(), 442398968);
                    int i5 = IsEnabledMessageCompanion + 61;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return unit;
                }
            });
            int i2 = ArtificialStackFrames + 11;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
        } else {
            singleFlutterError = this.ToggleMessage.FlutterError();
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 69;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return singleFlutterError;
    }

    private final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][startFacialBiometricRegistrationFlow]");
        FacialBiometricsCallback facialBiometricsCallback = this.IsEnabledMessageCompanion;
        Object obj = null;
        if (facialBiometricsCallback != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 109;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            String str2 = this.Messages_gKt;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                str2 = null;
            }
            facialBiometricsCallback.FlutterError(new FacialBiometricsFlow.Signup(str, str2));
        }
        int i4 = ArtificialStackFrames + 119;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        MFAEnrollmentUseCase mFAEnrollmentUseCase = (MFAEnrollmentUseCase) objArr[0];
        FacialBiometricsFlow facialBiometricsFlow = (FacialBiometricsFlow) objArr[1];
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String simpleName = Reflection.getOrCreateKotlinClass(facialBiometricsFlow.getClass()).getSimpleName();
        StringBuilder sb = new StringBuilder("[MFAEnrollmentUseCase][showBiometryStatusScreen] flow: ");
        sb.append(simpleName);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData = mFAEnrollmentUseCase.FlutterError;
        if (antifraudMFAEnrollmentInputData == null) {
            int i2 = ArtificialStackFrames + 125;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            antifraudMFAEnrollmentInputData = null;
        }
        if (!(true ^ antifraudMFAEnrollmentInputData.getShowMFAStatusScreen())) {
            FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][showBiometryStatusScreen] Começando fluxo");
            FacialBiometricsCallback facialBiometricsCallback = mFAEnrollmentUseCase.IsEnabledMessageCompanion;
            if (facialBiometricsCallback != null) {
                facialBiometricsCallback.FlutterError(facialBiometricsFlow);
            }
        } else {
            FacialBiometricsSDK facialBiometricsSDK3 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[MFAEnrollmentUseCase][showBiometryStatusScreen] Finalizando fluxo");
            FacialBiometricsCallback facialBiometricsCallback2 = mFAEnrollmentUseCase.IsEnabledMessageCompanion;
            if (facialBiometricsCallback2 != null) {
                int i3 = ArtificialStackFrames + 75;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                if (i3 % 2 != 0) {
                    facialBiometricsCallback2.FlutterError();
                    int i4 = 9 / 0;
                } else {
                    facialBiometricsCallback2.FlutterError();
                }
            }
        }
        return null;
    }

    private static int ColorUtilsCompanion(AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData) {
        int mfaProductId;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudMFAEnrollmentInputData, "");
        if (antifraudMFAEnrollmentInputData.isLoggedIn()) {
            int i2 = WakelockPlusApiCompanioncodec2 + 91;
            ArtificialStackFrames = i2 % 128;
            mfaProductId = i2 % 2 == 0 ? 127 : 22;
        } else {
            mfaProductId = Intrinsics.areEqual(antifraudMFAEnrollmentInputData.getShouldChangeMfaProductId(), Boolean.FALSE) ? antifraudMFAEnrollmentInputData.getMfaProductId() : 55;
        }
        int i3 = ArtificialStackFrames + 65;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return mfaProductId;
        }
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 17;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback_Parcel(function1, obj);
        int i4 = ArtificialStackFrames + 19;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        SSEData sSEData = (SSEData) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 19;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        boolean zArtificialStackFrames = ArtificialStackFrames(sSEData);
        int i4 = WakelockPlusApiCompanioncodec2 + 7;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return Boolean.valueOf(zArtificialStackFrames);
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        MFAEnrollmentUseCase mFAEnrollmentUseCase = (MFAEnrollmentUseCase) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(mFAEnrollmentUseCase);
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        return unitColorUtils;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(ICustomTabsService_Parcel(function1, obj));
        }
        ICustomTabsService_Parcel(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        SSEData sSEData = (SSEData) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsCallback = ICustomTabsCallback(sSEData);
        int i4 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return Boolean.valueOf(zICustomTabsCallback);
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        MFAResultStatus mFAResultStatus = (MFAResultStatus) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponseFlutterError = FlutterError(mFAResultStatus);
        int i4 = WakelockPlusApiCompanioncodec2 + 97;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return antifraudMFAEnrollmentResponseFlutterError;
        }
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceICustomTabsCallbackStub = ICustomTabsCallbackStub(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSourceICustomTabsCallbackStub;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStub(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 93;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        MFAEnrollmentUseCase mFAEnrollmentUseCase = (MFAEnrollmentUseCase) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        Otp otp = (Otp) objArr[2];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(mFAEnrollmentUseCase, zBooleanValue, otp);
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        return completableSourceColorUtils;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        MFAEnrollmentUseCase mFAEnrollmentUseCase = (MFAEnrollmentUseCase) objArr[0];
        SSEData sSEData = (SSEData) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherFlutterError = FlutterError(mFAEnrollmentUseCase, sSEData);
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        return publisherFlutterError;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        MFAEnrollmentUseCase mFAEnrollmentUseCase = (MFAEnrollmentUseCase) objArr[0];
        Otp otp = (Otp) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(mFAEnrollmentUseCase, otp);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(mFAEnrollmentUseCase, otp);
        int i3 = ArtificialStackFrames + 33;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [io.reactivex.Single<br.com.xpinc.antifraud.domain.models.AntifraudMFAEnrollmentResponse>, java.lang.Object] */
    @Override // br.com.xpinc.antifraud.common.UseCase
    public final /* synthetic */ Single<AntifraudMFAEnrollmentResponse> IsEnabledMessageCompanion(AntifraudMFAEnrollmentInputData antifraudMFAEnrollmentInputData) {
        ?? FlutterError = FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -2005855011, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this, antifraudMFAEnrollmentInputData}, JwtHmacParameters.Builder.ColorUtils(), 2005855032);
        return FlutterError;
    }

    private final Single<MFAResultStatus> ColorUtilsCompanion() {
        return (Single) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -883274738, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this}, JwtHmacParameters.Builder.ColorUtils(), 883274743);
    }

    private static final boolean ITrustedWebActivityCallback(Function1 function1, Object obj) {
        return ((Boolean) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -146186524, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), 146186525)).booleanValue();
    }

    private static final boolean IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        return ((Boolean) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1338891840, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), -1338891838)).booleanValue();
    }

    private static final boolean _BOUNDARY(SSEData sSEData) {
        return ((Boolean) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1833067861, JwtHmacParameters.Builder.ColorUtils(), new Object[]{sSEData}, JwtHmacParameters.Builder.ColorUtils(), -1833067854)).booleanValue();
    }

    private static final boolean WakelockPlusApiCompanionExternalSyntheticLambda0(SSEData sSEData) {
        return ((Boolean) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -269568433, JwtHmacParameters.Builder.ColorUtils(), new Object[]{sSEData}, JwtHmacParameters.Builder.ColorUtils(), 269568447)).booleanValue();
    }

    private final void IsEnabledMessageCompanion(FacialBiometricsFlow facialBiometricsFlow) {
        FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -709650076, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this, facialBiometricsFlow}, JwtHmacParameters.Builder.ColorUtils(), 709650080);
    }

    private static void WakelockPlusApiCompanion(SingleEmitter<MFAResultStatus> singleEmitter) {
        FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 454411777, JwtHmacParameters.Builder.ColorUtils(), new Object[]{singleEmitter}, JwtHmacParameters.Builder.ColorUtils(), -454411777);
    }

    private static final void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 539111295, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), -539111283);
    }

    private final void ToggleMessage(SingleEmitter<MFAResultStatus> singleEmitter) {
        FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 589920767, JwtHmacParameters.Builder.ColorUtils(), new Object[]{this, singleEmitter}, JwtHmacParameters.Builder.ColorUtils(), -589920747);
    }

    public static /* synthetic */ void ColorUtilsCompanion(MFAEnrollmentUseCase mFAEnrollmentUseCase, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(mFAEnrollmentUseCase, singleEmitter);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 87;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
    }

    public static /* synthetic */ boolean CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -146186524, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), 146186525)).booleanValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 7;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return zBooleanValue;
        }
        throw null;
    }

    public static /* synthetic */ CompletableSource ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        return (CompletableSource) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1187425850, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), 1187425860);
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanioncodec2(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ((Boolean) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1833067861, JwtHmacParameters.Builder.ColorUtils(), new Object[]{sSEData}, JwtHmacParameters.Builder.ColorUtils(), -1833067854)).booleanValue();
            throw null;
        }
        boolean zBooleanValue = ((Boolean) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1833067861, JwtHmacParameters.Builder.ColorUtils(), new Object[]{sSEData}, JwtHmacParameters.Builder.ColorUtils(), -1833067854)).booleanValue();
        int i3 = WakelockPlusApiCompanioncodec2 + 39;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 4 / 0;
        }
        return zBooleanValue;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(MFAEnrollmentUseCase mFAEnrollmentUseCase, Otp otp) {
        return (Unit) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -442398965, JwtHmacParameters.Builder.ColorUtils(), new Object[]{mFAEnrollmentUseCase, otp}, JwtHmacParameters.Builder.ColorUtils(), 442398968);
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanionExternalSyntheticLambda1(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        boolean z_CREATION = _CREATION(sSEData);
        int i4 = WakelockPlusApiCompanioncodec2 + 7;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return z_CREATION;
    }

    public static /* synthetic */ boolean ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            IEngagementSignalsCallback_Parcel(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        boolean zIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel(function1, obj);
        int i3 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return zIEngagementSignalsCallback_Parcel;
    }

    public static /* synthetic */ boolean _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            IEngagementSignalsCallback(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        boolean zIEngagementSignalsCallback = IEngagementSignalsCallback(function1, obj);
        int i3 = ArtificialStackFrames + 81;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return zIEngagementSignalsCallback;
    }

    public static /* synthetic */ boolean ToggleMessage(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCodec(sSEData);
        }
        WakelockPlusApiCodec(sSEData);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(SingleEmitter singleEmitter, AntifraudStatusResult antifraudStatusResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(singleEmitter, antifraudStatusResult);
        int i4 = WakelockPlusApiCompanioncodec2 + 73;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ boolean WakelockPlusApi(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zCoroutineDebuggingKt = CoroutineDebuggingKt(sSEData);
        int i4 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return zCoroutineDebuggingKt;
    }

    public static /* synthetic */ boolean Messages_gKt(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsCallbackStub(sSEData);
        }
        ICustomTabsCallbackStub(sSEData);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AntifraudMFAEnrollmentResponse WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponseICustomTabsService = ICustomTabsService(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 61;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return antifraudMFAEnrollmentResponseICustomTabsService;
        }
        throw null;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1338891840, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), -1338891838)).booleanValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ boolean WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zIPostMessageService = IPostMessageService(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 109;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return zIPostMessageService;
    }

    public static /* synthetic */ boolean ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 89;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return IPostMessageServiceStubProxy(function1, obj);
        }
        IPostMessageServiceStubProxy(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault(function1, obj);
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        int i5 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return publisherIEngagementSignalsCallbackDefault;
    }

    public static /* synthetic */ AntifraudStatusResult ToggleMessageCompanion(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        AntifraudStatusResult antifraudStatusResultICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(sSEData);
        int i4 = WakelockPlusApiCompanioncodec2 + 53;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return antifraudStatusResultICustomTabsCallback_Parcel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(MFAEnrollmentUseCase mFAEnrollmentUseCase, SSEData sSEData) {
        return (Publisher) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 643708379, JwtHmacParameters.Builder.ColorUtils(), new Object[]{mFAEnrollmentUseCase, sSEData}, JwtHmacParameters.Builder.ColorUtils(), -643708373);
    }

    public static /* synthetic */ Unit ColorUtils(MFAEnrollmentUseCase mFAEnrollmentUseCase, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(mFAEnrollmentUseCase, sSEData);
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return unitMessages_gKt;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 85;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceStub(function1, obj);
        int i4 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStubProxy(function1, obj);
        int i4 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SSEData WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SSEData sSEDataIPostMessageServiceDefault = IPostMessageServiceDefault(function1, obj);
        int i4 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return sSEDataIPostMessageServiceDefault;
    }

    public static /* synthetic */ boolean IsEnabledMessage(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(sSEData);
        int i4 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return zICustomTabsCallbackStubProxy;
        }
        throw null;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsServiceStub(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        boolean zICustomTabsServiceStub = ICustomTabsServiceStub(function1, obj);
        int i3 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return zICustomTabsServiceStub;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessageCompanion(MFAEnrollmentUseCase mFAEnrollmentUseCase, boolean z, Otp otp) {
        return (CompletableSource) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -635139084, JwtHmacParameters.Builder.ColorUtils(), new Object[]{mFAEnrollmentUseCase, Boolean.valueOf(z), otp}, JwtHmacParameters.Builder.ColorUtils(), 635139092);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(MFAEnrollmentUseCase mFAEnrollmentUseCase, SingleEmitter singleEmitter, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(mFAEnrollmentUseCase, singleEmitter, th);
        int i4 = ArtificialStackFrames + 95;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ SSEData ColorUtils(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SSEData sSEDataICustomTabsCallbackDefault = ICustomTabsCallbackDefault(sSEData);
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 1;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 58 / 0;
        }
        return sSEDataICustomTabsCallbackDefault;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 539111295, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), -539111283);
        } else {
            FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 539111295, JwtHmacParameters.Builder.ColorUtils(), new Object[]{function1, obj}, JwtHmacParameters.Builder.ColorUtils(), -539111283);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 89;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsServiceDefault = ICustomTabsServiceDefault(sSEData);
        int i4 = ArtificialStackFrames + 95;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
        return unitICustomTabsServiceDefault;
    }

    public static /* synthetic */ AntifraudStatusResult ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        AntifraudStatusResult antifraudStatusResultIPostMessageService_Parcel = IPostMessageService_Parcel(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 59;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return antifraudStatusResultIPostMessageService_Parcel;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 43;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return ((Boolean) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -269568433, JwtHmacParameters.Builder.ColorUtils(), new Object[]{sSEData}, JwtHmacParameters.Builder.ColorUtils(), 269568447)).booleanValue();
        }
        ((Boolean) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -269568433, JwtHmacParameters.Builder.ColorUtils(), new Object[]{sSEData}, JwtHmacParameters.Builder.ColorUtils(), 269568447)).booleanValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AntifraudMFAEnrollmentResponse ColorUtils(MFAResultStatus mFAResultStatus) {
        return (AntifraudMFAEnrollmentResponse) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 989593800, JwtHmacParameters.Builder.ColorUtils(), new Object[]{mFAResultStatus}, JwtHmacParameters.Builder.ColorUtils(), -989593789);
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(MFAEnrollmentUseCase mFAEnrollmentUseCase, SSEData sSEData) {
        return (Publisher) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -1268592032, JwtHmacParameters.Builder.ColorUtils(), new Object[]{mFAEnrollmentUseCase, sSEData}, JwtHmacParameters.Builder.ColorUtils(), 1268592045);
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy(function1, obj);
        if (i3 == 0) {
            int i4 = 39 / 0;
        }
        return publisherICustomTabsServiceStubProxy;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[AntifraudStatusResult.values().length];
            try {
                iArr[AntifraudStatusResult.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AntifraudStatusResult.IsEnabledMessageCompanion.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AntifraudStatusResult.FlutterError.ordinal()] = 3;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 49 / 0;
            }
        }
    }

    public static /* synthetic */ boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zITrustedWebActivityCallbackDefault = ITrustedWebActivityCallbackDefault(function1, obj);
        int i4 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return zITrustedWebActivityCallbackDefault;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(MFAEnrollmentUseCase mFAEnrollmentUseCase) {
        return (Unit) FlutterError(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), -138843696, JwtHmacParameters.Builder.ColorUtils(), new Object[]{mFAEnrollmentUseCase}, JwtHmacParameters.Builder.ColorUtils(), 138843713);
    }
}
