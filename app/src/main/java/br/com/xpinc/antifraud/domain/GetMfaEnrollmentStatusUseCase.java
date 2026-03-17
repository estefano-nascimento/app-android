package br.com.xpinc.antifraud.domain;

import br.com.xpinc.antifraud.AntifraudFlow;
import br.com.xpinc.antifraud.AntifraudStatusResult;
import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.antifraud.UserMfaStatus;
import br.com.xpinc.antifraud.common.UseCase;
import br.com.xpinc.antifraud.common.flags.FeatureManager;
import br.com.xpinc.antifraud.common.log.AntifraudEvent;
import br.com.xpinc.antifraud.common.log.LOGGER;
import br.com.xpinc.antifraud.controller.OTPController;
import br.com.xpinc.antifraud.controller.model.GetMfaEnrollmentStatusInputData;
import br.com.xpinc.antifraud.data.AntifraudRepository;
import br.com.xpinc.antifraud.data.models.AntifraudAnalysisData;
import br.com.xpinc.antifraud.data.models.SSEData;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationAction;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus;
import br.com.xpinc.antifraud.ui.OtpDialogPresenter;
import br.com.xpinc.mobile.facialbiometrics.configuration.Event;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractor;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import io.ktor.client.request.BuildersKt$post$$inlined$request$5;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.schedulers.Schedulers;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B/\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0002J\u0016\u0010\u001c\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0002J\u0016\u0010\u001d\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0002J\u0016\u0010\u001e\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0002J\u0016\u0010\u001f\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0002J\u0016\u0010 \u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0002J\u001e\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0002J\u0014\u0010$\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bJ\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0003H\u0002J\u0012\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*H\u0002J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0003H\u0002J\u0010\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020/H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lbr/com/xpinc/antifraud/domain/GetMfaEnrollmentStatusUseCase;", "Lbr/com/xpinc/antifraud/common/UseCase;", "Lbr/com/xpinc/antifraud/controller/model/GetMfaEnrollmentStatusInputData;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/UserMfaStatus;", "repository", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "otpController", "Lbr/com/xpinc/antifraud/controller/OTPController;", "otpDialogPresenter", "Lbr/com/xpinc/antifraud/ui/OtpDialogPresenter;", "sdkInstance", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "featureManager", "Lbr/com/xpinc/antifraud/common/flags/FeatureManager;", "<init>", "(Lbr/com/xpinc/antifraud/data/AntifraudRepository;Lbr/com/xpinc/antifraud/controller/OTPController;Lbr/com/xpinc/antifraud/ui/OtpDialogPresenter;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;Lbr/com/xpinc/antifraud/common/flags/FeatureManager;)V", "productAggregateId", "", "inputData", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "invoke", "param", "onUserRegistered", "", "emitter", "Lio/reactivex/SingleEmitter;", "onUserPending", "onUserDisaproved", "onUserNotEligible", "onUserDenied", "onUserInactive", "onNothingToDo", "status", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "verifyUserElegibilityOnAntifraud", "startAnalysisProcess", "Lbr/com/xpinc/antifraud/AntifraudStatusResult;", "sendAnalysisData", "Lio/reactivex/Completable;", "postMfa", "", "handleOtp", "Lbr/com/xpinc/antifraud/Otp;", "logResponse", "data", "Lbr/com/xpinc/antifraud/data/models/SSEData;", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetMfaEnrollmentStatusUseCase implements UseCase<GetMfaEnrollmentStatusInputData, Single<UserMfaStatus>> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final OtpDialogPresenter ColorUtils;
    private final OTPController ColorUtilsCompanion;
    private GetMfaEnrollmentStatusInputData FlutterError;
    private final FeatureManager IsEnabledMessage;
    private final CompositeDisposable IsEnabledMessageCompanion;
    private final AntifraudRepository ToggleMessage;
    private final FacialBiometricsSDK ToggleMessageCompanion;
    private final String WakelockPlusApi;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = (~(i7 | i6)) | (~(i7 | i)) | (~(i6 | i));
        int i9 = (~(i3 | i)) | i6;
        int i10 = (~(i | i3 | i6)) | (~(i7 | (~i6) | (~i)));
        int i11 = i3 + i6 + i4 + (862446602 * i2) + (395103901 * i5);
        int i12 = i11 * i11;
        int i13 = (((-1892237052) * i3) - 438566912) + ((-683246085) * i6) + (i8 * 402996989) + ((-805993978) * i9) + (402996989 * i10) + ((-1489240064) * i4) + ((-128450560) * i2) + ((-674496512) * i5) + ((-1108934656) * i12);
        int i14 = (i3 * 1384179468) + 550727958 + (i6 * 1384180977) + (i8 * 503) + (i9 * (-1006)) + (i10 * 503) + (i4 * 1384179971) + (i2 * 1640285726) + (i5 * 120803543) + (i12 * 2025127936);
        switch (i13 + (i14 * i14 * (-275709952))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return ToggleMessage(objArr);
            case 9:
                return Messages_gKt(objArr);
            case 10:
                return ArtificialStackFrames(objArr);
            case 11:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 12:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i15 = 2 % 2;
                int i16 = WakelockPlusApiCompanion + 61;
                Messages_gKt = i16 % 128;
                int i17 = i16 % 2;
                Intrinsics.checkNotNullParameter(function1, "");
                function1.invoke(obj);
                int i18 = Messages_gKt + 35;
                WakelockPlusApiCompanion = i18 % 128;
                int i19 = i18 % 2;
                return null;
            case 13:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 14:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 15:
                AntifraudEvent antifraudEvent = (AntifraudEvent) objArr[0];
                int i20 = 2 % 2;
                int i21 = Messages_gKt + 73;
                WakelockPlusApiCompanion = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(antifraudEvent, "");
                antifraudEvent.ColorUtilsCompanion("Usuário está desaprovado a MFA");
                Unit unit = Unit.INSTANCE;
                int i23 = Messages_gKt + 51;
                WakelockPlusApiCompanion = i23 % 128;
                int i24 = i23 % 2;
                return unit;
            case 16:
                return WakelockPlusApiCodec(objArr);
            case 17:
                return ICustomTabsCallback(objArr);
            case 18:
                return ICustomTabsCallbackDefault(objArr);
            case 19:
                return _CREATION(objArr);
            case 20:
                return _BOUNDARY(objArr);
            case 21:
                return CoroutineDebuggingKt(objArr);
            case 22:
                AntifraudEvent antifraudEvent2 = (AntifraudEvent) objArr[0];
                int i25 = 2 % 2;
                int i26 = Messages_gKt + 23;
                WakelockPlusApiCompanion = i26 % 128;
                int i27 = i26 % 2;
                Unit unitICustomTabsCallbackStub = ICustomTabsCallbackStub(antifraudEvent2);
                int i28 = WakelockPlusApiCompanion + 103;
                Messages_gKt = i28 % 128;
                int i29 = i28 % 2;
                return unitICustomTabsCallbackStub;
            case 23:
                return ICustomTabsCallbackStub(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public GetMfaEnrollmentStatusUseCase(AntifraudRepository antifraudRepository, OTPController oTPController, OtpDialogPresenter otpDialogPresenter, FacialBiometricsSDK facialBiometricsSDK, FeatureManager featureManager) {
        Intrinsics.checkNotNullParameter(antifraudRepository, "");
        Intrinsics.checkNotNullParameter(oTPController, "");
        Intrinsics.checkNotNullParameter(otpDialogPresenter, "");
        Intrinsics.checkNotNullParameter(facialBiometricsSDK, "");
        Intrinsics.checkNotNullParameter(featureManager, "");
        this.ToggleMessage = antifraudRepository;
        this.ColorUtilsCompanion = oTPController;
        this.ColorUtils = otpDialogPresenter;
        this.ToggleMessageCompanion = facialBiometricsSDK;
        this.IsEnabledMessage = featureManager;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        this.WakelockPlusApi = string;
        this.IsEnabledMessageCompanion = new CompositeDisposable();
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1335164161, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1335164162, new Object[]{sSEData});
        int i4 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.antifraud.common.UseCase
    public final /* synthetic */ Single<UserMfaStatus> IsEnabledMessageCompanion(GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Single<UserMfaStatus> singleColorUtilsCompanion = ColorUtilsCompanion(getMfaEnrollmentStatusInputData);
        int i4 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    private static final void ColorUtils(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, SingleEmitter singleEmitter, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
        if (!(!(facialBiometricsResult instanceof FacialBiometricsResult.UserStatus.Active))) {
            int i2 = Messages_gKt + 123;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            WakelockPlusApiCompanion((SingleEmitter<UserMfaStatus>) singleEmitter);
            return;
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.UserStatus.Pending) {
            int i4 = WakelockPlusApiCompanion + 89;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessageCompanion((SingleEmitter<UserMfaStatus>) singleEmitter);
            return;
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.UserStatus.Disapproved) {
            ColorUtils((SingleEmitter<UserMfaStatus>) singleEmitter);
            return;
        }
        if (!(facialBiometricsResult instanceof FacialBiometricsResult.UserNotEligible)) {
            int i6 = WakelockPlusApiCompanion + 111;
            int i7 = i6 % 128;
            Messages_gKt = i7;
            int i8 = i6 % 2;
            if (!(facialBiometricsResult instanceof FacialBiometricsResult.UserStatus.NotEligible)) {
                int i9 = i7 + 43;
                WakelockPlusApiCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    boolean z = facialBiometricsResult instanceof FacialBiometricsResult.UserStatus.Denied;
                    throw null;
                }
                if (facialBiometricsResult instanceof FacialBiometricsResult.UserStatus.Denied) {
                    ColorUtilsCompanion((SingleEmitter<UserMfaStatus>) singleEmitter);
                    return;
                }
                if (facialBiometricsResult instanceof FacialBiometricsResult.UserStatus.Inactive) {
                    int i10 = i7 + 75;
                    WakelockPlusApiCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    getMfaEnrollmentStatusUseCase.IsEnabledMessage((SingleEmitter<UserMfaStatus>) singleEmitter);
                    return;
                }
                IsEnabledMessageCompanion(facialBiometricsResult, (SingleEmitter<UserMfaStatus>) singleEmitter);
                int i12 = WakelockPlusApiCompanion + 43;
                Messages_gKt = i12 % 128;
                int i13 = i12 % 2;
                return;
            }
        }
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1884727122, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1884727115, new Object[]{singleEmitter});
    }

    private static final void IsEnabledMessageCompanion(final GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        getMfaEnrollmentStatusUseCase.ToggleMessageCompanion.FlutterError(new FacialBiometricsInteractor.Listener() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsInteractor.Listener
            public final void IsEnabledMessageCompanion(FacialBiometricsResult facialBiometricsResult) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                GetMfaEnrollmentStatusUseCase.FlutterError(this.IsEnabledMessage, singleEmitter, facialBiometricsResult);
                int i5 = ColorUtils + 85;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        FacialBiometricsSDK facialBiometricsSDK = getMfaEnrollmentStatusUseCase.ToggleMessageCompanion;
        FacialBiometricsSDK.ToggleMessage();
        FacialBiometricsSDK facialBiometricsSDK2 = getMfaEnrollmentStatusUseCase.ToggleMessageCompanion;
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError3 = BuildersKt$post$$inlined$request$5.FlutterError();
        Function1 function1 = (Function1) FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 279057986, iFlutterError, new Object[0], iFlutterError2, iFlutterError3, -279057982);
        GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData = getMfaEnrollmentStatusUseCase.FlutterError;
        if (getMfaEnrollmentStatusInputData == null) {
            int i2 = WakelockPlusApiCompanion + 3;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 21;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            getMfaEnrollmentStatusInputData = null;
        }
        function1.invoke(new Event.GetUserStatus(String.valueOf(getMfaEnrollmentStatusInputData.getMfaProductId())));
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        Messages_gKt = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 77 / 0;
        }
        return null;
    }

    private Single<UserMfaStatus> ColorUtilsCompanion(GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusInputData, "");
        if (this.IsEnabledMessage.IsEnabledMessage()) {
            this.FlutterError = getMfaEnrollmentStatusInputData;
            Single singleObserveOn = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda50
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter singleEmitter) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 57;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    GetMfaEnrollmentStatusUseCase.ColorUtilsCompanion(this.IsEnabledMessageCompanion, singleEmitter);
                    int i7 = ColorUtilsCompanion + 59;
                    FlutterError = i7 % 128;
                    if (i7 % 2 != 0) {
                        int i8 = 44 / 0;
                    }
                }
            }).subscribeOn(Schedulers.ColorUtilsCompanion()).observeOn(AndroidSchedulers.ColorUtilsCompanion());
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda51
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 75;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitFlutterError = GetMfaEnrollmentStatusUseCase.FlutterError(this.IsEnabledMessage);
                    if (i6 != 0) {
                        int i7 = 48 / 0;
                    }
                    return unitFlutterError;
                }
            };
            Single<UserMfaStatus> singleDoAfterSuccess = singleObserveOn.doAfterSuccess(new Consumer() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda52
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 29;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    GetMfaEnrollmentStatusUseCase.ToggleMessageCompanion(function1, obj);
                    if (i6 != 0) {
                        throw null;
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleDoAfterSuccess, "");
            return singleDoAfterSuccess;
        }
        Single<UserMfaStatus> singleJust = Single.just(UserMfaStatus.GENERIC_ERROR.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i4 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleJust;
    }

    private static final Unit ColorUtils(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
        FacialBiometricsSDK facialBiometricsSDK = getMfaEnrollmentStatusUseCase.ToggleMessageCompanion;
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError3 = BuildersKt$post$$inlined$request$5.FlutterError();
        ((Function1) FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 279057986, iFlutterError, new Object[0], iFlutterError2, iFlutterError3, -279057982)).invoke(Event.Finish.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 101;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit CoroutineDebuggingKt(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.ColorUtilsCompanion("Usuário já possui cadastro");
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Usuário já possui cadastro");
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanion + 101;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static void WakelockPlusApiCompanion(SingleEmitter<UserMfaStatus> singleEmitter) {
        int i = 2 % 2;
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda35
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                ColorUtilsCompanion = i3 % 128;
                AntifraudEvent antifraudEvent = (AntifraudEvent) obj;
                if (i3 % 2 != 0) {
                    return GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanionExternalSyntheticLambda1(antifraudEvent);
                }
                GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanionExternalSyntheticLambda1(antifraudEvent);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        singleEmitter.onSuccess(UserMfaStatus.ACTIVE.INSTANCE);
        int i2 = Messages_gKt + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit _BOUNDARY(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.ColorUtilsCompanion("Usuário possui cadastro com status pendente");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Usuário possui cadastro com status pendente");
        int i3 = 78 / 0;
        return Unit.INSTANCE;
    }

    private static void IsEnabledMessageCompanion(SingleEmitter<UserMfaStatus> singleEmitter) {
        int i = 2 % 2;
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda49
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 41;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1861675177, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1861675180, new Object[]{(AntifraudEvent) obj});
                int i5 = IsEnabledMessageCompanion + 63;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 87 / 0;
                }
                return unit;
            }
        });
        singleEmitter.onSuccess(UserMfaStatus.PENDING.INSTANCE);
        int i2 = WakelockPlusApiCompanion + 83;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 43 / 0;
        }
    }

    private static void ColorUtils(SingleEmitter<UserMfaStatus> singleEmitter) {
        int i = 2 % 2;
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda44
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i3 % 128;
                AntifraudEvent antifraudEvent = (AntifraudEvent) obj;
                if (i3 % 2 == 0) {
                    GetMfaEnrollmentStatusUseCase.IsEnabledMessage(antifraudEvent);
                    throw null;
                }
                Unit unitIsEnabledMessage = GetMfaEnrollmentStatusUseCase.IsEnabledMessage(antifraudEvent);
                int i4 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        });
        singleEmitter.onSuccess(UserMfaStatus.DISAPPROVED.INSTANCE);
        int i2 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallback(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.ColorUtilsCompanion("Usuário não é elegível a MFA");
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Usuário não é elegível a MFA");
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        int i = 2 % 2;
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda46
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                IsEnabledMessage = i3 % 128;
                AntifraudEvent antifraudEvent = (AntifraudEvent) obj;
                if (i3 % 2 != 0) {
                    return GetMfaEnrollmentStatusUseCase.IsEnabledMessageCompanion(antifraudEvent);
                }
                GetMfaEnrollmentStatusUseCase.IsEnabledMessageCompanion(antifraudEvent);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        singleEmitter.onSuccess(UserMfaStatus.NOT_ELIGIBLE.INSTANCE);
        int i2 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 35 / 0;
        }
        return null;
    }

    private static final Unit WakelockPlusApiCodec(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Usuário não é permitido ao MFA");
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 61;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return unit;
    }

    private static void ColorUtilsCompanion(SingleEmitter<UserMfaStatus> singleEmitter) {
        int i = 2 % 2;
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda53
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                ColorUtilsCompanion = i3 % 128;
                AntifraudEvent antifraudEvent = (AntifraudEvent) obj;
                Object[] objArr = new Object[1];
                if (i3 % 2 == 0) {
                    objArr[0] = antifraudEvent;
                    throw null;
                }
                objArr[0] = antifraudEvent;
                Unit unit = (Unit) GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 921354559, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -921354550, objArr);
                int i4 = ColorUtilsCompanion + 89;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        });
        singleEmitter.onSuccess(UserMfaStatus.DENIED.INSTANCE);
        int i2 = WakelockPlusApiCompanion + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Unit unit;
        AntifraudEvent antifraudEvent = (AntifraudEvent) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.ColorUtilsCompanion("Usuário está elegível mas não possui cadastro");
            unit = Unit.INSTANCE;
            int i3 = 36 / 0;
        } else {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.ColorUtilsCompanion("Usuário está elegível mas não possui cadastro");
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessage(SingleEmitter<UserMfaStatus> singleEmitter) {
        int i = 2 % 2;
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda34
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessage = GetMfaEnrollmentStatusUseCase.ToggleMessage((AntifraudEvent) obj);
                int i5 = ColorUtils + 57;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitToggleMessage;
            }
        });
        WakelockPlusApi(singleEmitter);
        int i2 = WakelockPlusApiCompanion + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(FacialBiometricsResult facialBiometricsResult, AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        StringBuilder sb = new StringBuilder("Erro no processo - ");
        sb.append(facialBiometricsResult);
        antifraudEvent.ColorUtilsCompanion(sb.toString());
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void IsEnabledMessageCompanion(final FacialBiometricsResult facialBiometricsResult, SingleEmitter<UserMfaStatus> singleEmitter) {
        int i = 2 % 2;
        LOGGER.INSTANCE.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsResult facialBiometricsResult2 = facialBiometricsResult;
                AntifraudEvent antifraudEvent = (AntifraudEvent) obj;
                if (i4 == 0) {
                    return GetMfaEnrollmentStatusUseCase.IsEnabledMessage(facialBiometricsResult2, antifraudEvent);
                }
                GetMfaEnrollmentStatusUseCase.IsEnabledMessage(facialBiometricsResult2, antifraudEvent);
                throw null;
            }
        });
        singleEmitter.onSuccess(UserMfaStatus.GENERIC_ERROR.INSTANCE);
        int i2 = WakelockPlusApiCompanion + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ICustomTabsCallback_Parcel(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.ColorUtilsCompanion("Iniciando análise no motor Antifraude");
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Iniciando análise no motor Antifraude");
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 99;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static final Unit ICustomTabsCallbackStub(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Analysis succeeded - User is elegible");
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsServiceDefault(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.ColorUtilsCompanion("Analysis failed - Biometry capture is pending");
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Analysis failed - Biometry capture is pending");
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 13;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static final Unit ICustomTabsService(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.ColorUtilsCompanion("Analysis failed - Biometry capture was denied");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Analysis failed - Biometry capture was denied");
        int i3 = 37 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit ICustomTabsServiceStubProxy(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(antifraudEvent, "");
            antifraudEvent.ColorUtilsCompanion("Analysis failed - Unknown error");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Analysis failed - Unknown error");
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void IPostMessageService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        AntifraudStatusResult antifraudStatusResult = (AntifraudStatusResult) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        int i2 = antifraudStatusResult == null ? -1 : WhenMappings.$EnumSwitchMapping$0[antifraudStatusResult.ordinal()];
        if (i2 != 1) {
            int i3 = WakelockPlusApiCompanion + 83;
            int i4 = i3 % 128;
            Messages_gKt = i4;
            int i5 = i3 % 2;
            if (i2 != 2) {
                int i6 = i4 + 29;
                WakelockPlusApiCompanion = i6 % 128;
                int i7 = i6 % 2;
                if (i2 != 3) {
                    LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda45
                        private static int ColorUtils = 1;
                        private static int IsEnabledMessage;

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i8 = 2 % 2;
                            int i9 = IsEnabledMessage + 13;
                            ColorUtils = i9 % 128;
                            AntifraudEvent antifraudEvent = (AntifraudEvent) obj;
                            if (i9 % 2 != 0) {
                                return GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanionExternalSyntheticLambda0(antifraudEvent);
                            }
                            GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanionExternalSyntheticLambda0(antifraudEvent);
                            throw null;
                        }
                    });
                    singleEmitter.onSuccess(UserMfaStatus.GENERIC_ERROR.INSTANCE);
                    int i8 = Messages_gKt + 15;
                    WakelockPlusApiCompanion = i8 % 128;
                    if (i8 % 2 != 0) {
                        int i9 = 5 % 4;
                    }
                } else {
                    LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda43
                        private static int ColorUtilsCompanion = 0;
                        private static int IsEnabledMessageCompanion = 1;

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i10 = 2 % 2;
                            int i11 = ColorUtilsCompanion + 23;
                            IsEnabledMessageCompanion = i11 % 128;
                            AntifraudEvent antifraudEvent = (AntifraudEvent) obj;
                            if (i11 % 2 != 0) {
                                return GetMfaEnrollmentStatusUseCase.ColorUtils(antifraudEvent);
                            }
                            GetMfaEnrollmentStatusUseCase.ColorUtils(antifraudEvent);
                            throw null;
                        }
                    });
                    singleEmitter.onSuccess(UserMfaStatus.DENIED.INSTANCE);
                }
            } else {
                LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda42
                    private static int FlutterError = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i10 = 2 % 2;
                        int i11 = IsEnabledMessageCompanion + 23;
                        FlutterError = i11 % 128;
                        Object obj2 = null;
                        AntifraudEvent antifraudEvent = (AntifraudEvent) obj;
                        if (i11 % 2 != 0) {
                            GetMfaEnrollmentStatusUseCase.Messages_gKt(antifraudEvent);
                            obj2.hashCode();
                            throw null;
                        }
                        Unit unitMessages_gKt = GetMfaEnrollmentStatusUseCase.Messages_gKt(antifraudEvent);
                        int i12 = IsEnabledMessageCompanion + 37;
                        FlutterError = i12 % 128;
                        if (i12 % 2 == 0) {
                            return unitMessages_gKt;
                        }
                        throw null;
                    }
                });
                singleEmitter.onSuccess(UserMfaStatus.PENDING.INSTANCE);
            }
        } else {
            LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda41
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i10 = 2 % 2;
                    int i11 = IsEnabledMessageCompanion + 83;
                    IsEnabledMessage = i11 % 128;
                    int i12 = i11 % 2;
                    Unit unit = (Unit) GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1858292570, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1858292592, new Object[]{(AntifraudEvent) obj});
                    int i13 = IsEnabledMessageCompanion + 27;
                    IsEnabledMessage = i13 % 128;
                    if (i13 % 2 != 0) {
                        return unit;
                    }
                    throw null;
                }
            });
            singleEmitter.onSuccess(UserMfaStatus.INACTIVE.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(Throwable th, AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        String message = th.getMessage();
        StringBuilder sb = new StringBuilder("Analysis failed - Exception occurred ");
        sb.append(message);
        antifraudEvent.ColorUtilsCompanion(sb.toString());
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(SingleEmitter singleEmitter, final Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda47
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessage = GetMfaEnrollmentStatusUseCase.IsEnabledMessage(th, (AntifraudEvent) obj);
                    int i4 = 90 / 0;
                } else {
                    unitIsEnabledMessage = GetMfaEnrollmentStatusUseCase.IsEnabledMessage(th, (AntifraudEvent) obj);
                }
                int i5 = IsEnabledMessageCompanion + 97;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 68 / 0;
                }
                return unitIsEnabledMessage;
            }
        });
        singleEmitter.onSuccess(UserMfaStatus.GENERIC_ERROR.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 79;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void WakelockPlusApi(final SingleEmitter<UserMfaStatus> singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda36
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitArtificialStackFrames = GetMfaEnrollmentStatusUseCase.ArtificialStackFrames((AntifraudEvent) obj);
                int i5 = ColorUtils + 5;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitArtificialStackFrames;
            }
        });
        Single<AntifraudStatusResult> singleSubscribeOn = ColorUtilsCompanion().observeOn(AndroidSchedulers.ColorUtilsCompanion()).subscribeOn(Schedulers.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda37
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = GetMfaEnrollmentStatusUseCase.ColorUtilsCompanion(singleEmitter, (AntifraudStatusResult) obj);
                int i5 = IsEnabledMessage + 113;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super AntifraudStatusResult> consumer = new Consumer() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda38
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                GetMfaEnrollmentStatusUseCase.FlutterError(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda39
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = GetMfaEnrollmentStatusUseCase.ColorUtils(singleEmitter, (Throwable) obj);
                int i5 = FlutterError + 67;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        };
        Disposable disposableSubscribe = singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda40
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                GetMfaEnrollmentStatusUseCase.ArtificialStackFrames(function12, obj);
                int i5 = FlutterError + 21;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.IsEnabledMessageCompanion);
        int i2 = WakelockPlusApiCompanion + 63;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallbackStubProxy(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Iniciando análise para registro de face");
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 18 / 0;
        }
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return Boolean.valueOf(zBooleanValue);
    }

    private static final boolean WakelockPlusApiCompanioncodec2(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        if (sSEData.getAction() != null) {
            return true;
        }
        int i4 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private static final boolean ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean WakelockPlusApiCompanionExternalSyntheticLambda1(SSEData sSEData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        Integer action = sSEData.getAction();
        int value = AntifraudOperationAction.HEALTH_CHECK.INSTANCE.getValue();
        if (action == null) {
            return false;
        }
        int i2 = WakelockPlusApiCompanion + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iIntValue = action.intValue();
        if (i3 == 0) {
            int i4 = 57 / 0;
            if (iIntValue != value) {
                return false;
            }
        } else if (iIntValue != value) {
            return false;
        }
        int i5 = WakelockPlusApiCompanion + 13;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    private static final Publisher FlutterError(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, SSEData sSEData) {
        Flowable flowable;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
            Intrinsics.checkNotNullParameter(sSEData, "");
            flowable = IsEnabledMessage(getMfaEnrollmentStatusUseCase).toFlowable();
            int i3 = 67 / 0;
        } else {
            Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
            Intrinsics.checkNotNullParameter(sSEData, "");
            flowable = IsEnabledMessage(getMfaEnrollmentStatusUseCase).toFlowable();
        }
        int i4 = Messages_gKt + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return flowable;
        }
        throw null;
    }

    private static final Publisher ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 40 / 0;
        }
        return publisher;
    }

    private static final boolean ArtificialStackFrames(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        Integer action = sSEData.getAction();
        int value = AntifraudOperationAction.OTP.INSTANCE.getValue();
        if (action != null) {
            int i4 = Messages_gKt + 23;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                action.intValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (action.intValue() == value) {
                int i5 = Messages_gKt + 21;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
        }
        int i7 = WakelockPlusApiCompanion + 95;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    private static final boolean ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCompanion + 99;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final Publisher ColorUtilsCompanion(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, SSEData sSEData) {
        Completable completableColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
            Intrinsics.checkNotNullParameter(sSEData, "");
            completableColorUtilsCompanion = getMfaEnrollmentStatusUseCase.ColorUtilsCompanion(true);
        } else {
            Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
            Intrinsics.checkNotNullParameter(sSEData, "");
            completableColorUtilsCompanion = getMfaEnrollmentStatusUseCase.ColorUtilsCompanion(true);
        }
        return completableColorUtilsCompanion.toFlowable();
    }

    private static final Publisher ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Publisher) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i3 = 78 / 0;
        return publisher;
    }

    private static final boolean ICustomTabsCallbackDefault(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(sSEData, "");
            sSEData.getAction();
            AntifraudOperationAction.NOTIFY_MANUAL_ANALYSIS.INSTANCE.getValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(sSEData, "");
        Integer action = sSEData.getAction();
        int value = AntifraudOperationAction.NOTIFY_MANUAL_ANALYSIS.INSTANCE.getValue();
        if (action == null || action.intValue() != value) {
            return false;
        }
        int i3 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i3 % 128;
        return i3 % 2 != 0;
    }

    private static final boolean IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 69 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final SSEData ICustomTabsCallback(SSEData sSEData) {
        SSEData sSEDataCopy$default;
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(sSEData, "");
            sSEDataCopy$default = SSEData.copy$default(sSEData, null, 0, null, null, null, null, 114, null);
        } else {
            Intrinsics.checkNotNullParameter(sSEData, "");
            sSEDataCopy$default = SSEData.copy$default(sSEData, null, 0, null, null, null, null, 59, null);
        }
        int i3 = WakelockPlusApiCompanion + 115;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return sSEDataCopy$default;
    }

    private static final SSEData ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SSEData sSEData = (SSEData) function1.invoke(obj);
        int i4 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sSEData;
    }

    private static final boolean CoroutineDebuggingKt(SSEData sSEData) {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        if (sSEData.getAction() == null) {
            int i4 = Messages_gKt + 69;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            z = false;
        }
        int i6 = WakelockPlusApiCompanion + 103;
        Messages_gKt = i6 % 128;
        if (i6 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
        return zBooleanValue;
    }

    private static final boolean ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCompanion + 75;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return zBooleanValue;
    }

    private static final boolean _BOUNDARY(SSEData sSEData) {
        boolean z;
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        if (sSEData.getStatus() == AntifraudOperationStatus.APPROVED.getValue()) {
            int i4 = WakelockPlusApiCompanion + 115;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            z = false;
        }
        int i6 = WakelockPlusApiCompanion + 83;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object CoroutineDebuggingKt(java.lang.Object[] r4) {
        /*
            r0 = 0
            r4 = r4[r0]
            br.com.xpinc.antifraud.data.models.SSEData r4 = (br.com.xpinc.antifraud.data.models.SSEData) r4
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanion
            int r2 = r2 + 111
            int r3 = r2 % 128
            br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase.Messages_gKt = r3
            int r2 = r2 % r1
            java.lang.String r3 = ""
            if (r2 != 0) goto L28
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int r4 = r4.getStatus()
            br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus r2 = br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus.DENIED
            int r2 = r2.getValue()
            r3 = 10
            int r3 = r3 / r0
            if (r4 != r2) goto L41
            goto L37
        L28:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int r4 = r4.getStatus()
            br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus r2 = br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus.DENIED
            int r2 = r2.getValue()
            if (r4 != r2) goto L41
        L37:
            int r4 = br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanion
            int r4 = r4 + 61
            int r0 = r4 % 128
            br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase.Messages_gKt = r0
            int r4 = r4 % r1
            r0 = 1
        L41:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase.CoroutineDebuggingKt(java.lang.Object[]):java.lang.Object");
    }

    private static final boolean IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = Messages_gKt + 121;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStub(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i2 % 128;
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
        int i3 = WakelockPlusApiCompanion + 59;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return Boolean.valueOf(zBooleanValue);
        }
        throw null;
    }

    private static final boolean ICustomTabsService(SSEData sSEData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        if (sSEData.getStatus() == AntifraudOperationStatus.ERROR.getValue()) {
            int i2 = WakelockPlusApiCompanion + 99;
            Messages_gKt = i2 % 128;
            return i2 % 2 != 0;
        }
        int i3 = Messages_gKt + 99;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    private static final boolean ICustomTabsServiceDefault(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(sSEData, "");
            sSEData.getAction();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(sSEData, "");
        boolean z = sSEData.getAction() == null;
        int i3 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return z;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return Boolean.valueOf(((Boolean) function1.invoke(obj)).booleanValue());
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ((Boolean) function1.invoke(obj)).booleanValue();
        throw null;
    }

    private final Single<AntifraudStatusResult> ColorUtilsCompanion() {
        int i = 2 % 2;
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = GetMfaEnrollmentStatusUseCase.ColorUtilsCompanion((AntifraudEvent) obj);
                int i5 = IsEnabledMessageCompanion + 9;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        AntifraudRepository antifraudRepository = this.ToggleMessage;
        String str = this.WakelockPlusApi;
        GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData = this.FlutterError;
        if (getMfaEnrollmentStatusInputData == null) {
            int i2 = Messages_gKt + 115;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            getMfaEnrollmentStatusInputData = null;
        }
        Flowable flowableDistinctUntilChanged = AntifraudRepository.DefaultImpls.ColorUtilsCompanion(antifraudRepository, str, String.valueOf(getMfaEnrollmentStatusInputData.getMfaProductId())).distinctUntilChanged();
        final GetMfaEnrollmentStatusUseCase$startAnalysisProcess$sseData$1 getMfaEnrollmentStatusUseCase$startAnalysisProcess$sseData$1 = new GetMfaEnrollmentStatusUseCase$startAnalysisProcess$sseData$1(this);
        Flowable flowableShare = flowableDistinctUntilChanged.doOnNext(new Consumer() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 39;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -132235296, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 132235300, new Object[]{getMfaEnrollmentStatusUseCase$startAnalysisProcess$sseData$1, obj});
                int i7 = ColorUtils + 17;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    throw null;
                }
            }
        }).share();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda25
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Boolean boolValueOf = Boolean.valueOf(GetMfaEnrollmentStatusUseCase.ColorUtils((SSEData) obj));
                int i7 = ColorUtilsCompanion + 41;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    return boolValueOf;
                }
                throw null;
            }
        };
        Flowable flowableFilter = flowableShare.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda26
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                boolean zWakelockPlusApiCompanion;
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    zWakelockPlusApiCompanion = GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanion(function1, obj);
                    int i6 = 89 / 0;
                } else {
                    zWakelockPlusApiCompanion = GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanion(function1, obj);
                }
                int i7 = IsEnabledMessage + 9;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 21 / 0;
                }
                return zWakelockPlusApiCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFilter, "");
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda27
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 87;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                boolean zIsEnabledMessage = GetMfaEnrollmentStatusUseCase.IsEnabledMessage((SSEData) obj);
                if (i6 != 0) {
                    Boolean.valueOf(zIsEnabledMessage);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(zIsEnabledMessage);
                int i7 = IsEnabledMessage + 13;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return boolValueOf;
            }
        };
        Flowable flowableFilter2 = flowableFilter.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda28
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 13;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    GetMfaEnrollmentStatusUseCase.ICustomTabsCallbackDefault(function12, obj);
                    throw null;
                }
                boolean zICustomTabsCallbackDefault = GetMfaEnrollmentStatusUseCase.ICustomTabsCallbackDefault(function12, obj);
                int i6 = ColorUtilsCompanion + 79;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return zICustomTabsCallbackDefault;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda29
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 93;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                Publisher publisherColorUtils = GetMfaEnrollmentStatusUseCase.ColorUtils(this.IsEnabledMessageCompanion, (SSEData) obj);
                int i7 = FlutterError + 13;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 79 / 0;
                }
                return publisherColorUtils;
            }
        };
        Flowable flowableFlatMap = flowableFilter2.flatMap(new Function() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda30
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Publisher publisher = (Publisher) GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -262664537, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 262664542, new Object[]{function13, obj});
                int i7 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return publisher;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMap, "");
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda31
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 65;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Boolean boolValueOf = Boolean.valueOf(GetMfaEnrollmentStatusUseCase.ColorUtilsCompanion((SSEData) obj));
                int i7 = FlutterError + 79;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return boolValueOf;
            }
        };
        Flowable flowableFilter3 = flowableFilter.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda32
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 109;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                boolean z_CREATION = GetMfaEnrollmentStatusUseCase._CREATION(function14, obj);
                if (i6 != 0) {
                    int i7 = 34 / 0;
                }
                return z_CREATION;
            }
        });
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 23;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                Publisher publisherIsEnabledMessage = GetMfaEnrollmentStatusUseCase.IsEnabledMessage(this.FlutterError, (SSEData) obj);
                int i7 = ColorUtils + 125;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return publisherIsEnabledMessage;
                }
                throw null;
            }
        };
        Flowable flowableFlatMap2 = flowableFilter3.flatMap(new Function() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 117;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Publisher publisher = (Publisher) GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -906151060, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 906151076, new Object[]{function15, obj});
                int i7 = ColorUtils + 39;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    return publisher;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMap2, "");
        final Function1 function16 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 67;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                boolean zIsEnabledMessageCompanion = GetMfaEnrollmentStatusUseCase.IsEnabledMessageCompanion((SSEData) obj);
                if (i6 == 0) {
                    Boolean.valueOf(zIsEnabledMessageCompanion);
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(zIsEnabledMessageCompanion);
                int i7 = ColorUtilsCompanion + 95;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    return boolValueOf;
                }
                throw null;
            }
        };
        Flowable flowableFilter4 = flowableFilter.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 21;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Function1 function17 = function16;
                if (i6 == 0) {
                    return GetMfaEnrollmentStatusUseCase.ColorUtils(function17, obj);
                }
                GetMfaEnrollmentStatusUseCase.ColorUtils(function17, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function17 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 19;
                ColorUtils = i5 % 128;
                Object obj2 = null;
                SSEData sSEData = (SSEData) obj;
                if (i5 % 2 != 0) {
                    GetMfaEnrollmentStatusUseCase.Messages_gKt(sSEData);
                    throw null;
                }
                SSEData sSEDataMessages_gKt = GetMfaEnrollmentStatusUseCase.Messages_gKt(sSEData);
                int i6 = IsEnabledMessageCompanion + 37;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return sSEDataMessages_gKt;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Flowable map = flowableFilter4.map(new Function() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 69;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                SSEData sSEDataIsEnabledMessage = GetMfaEnrollmentStatusUseCase.IsEnabledMessage(function17, obj);
                int i7 = ColorUtilsCompanion + 9;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return sSEDataIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        final Function1 function18 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 91;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Boolean boolValueOf = Boolean.valueOf(GetMfaEnrollmentStatusUseCase.ToggleMessage((SSEData) obj));
                int i7 = ColorUtilsCompanion + 55;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    return boolValueOf;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowableFilter5 = flowableShare.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                boolean zBooleanValue;
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 101;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    zBooleanValue = ((Boolean) GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 51911474, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -51911460, new Object[]{function18, obj})).booleanValue();
                    int i6 = 60 / 0;
                } else {
                    zBooleanValue = ((Boolean) GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 51911474, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -51911460, new Object[]{function18, obj})).booleanValue();
                }
                int i7 = IsEnabledMessageCompanion + 77;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return zBooleanValue;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFilter5, "");
        final Function1 function19 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 99;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Boolean boolValueOf = Boolean.valueOf(GetMfaEnrollmentStatusUseCase.ToggleMessageCompanion((SSEData) obj));
                int i7 = IsEnabledMessage + 51;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return boolValueOf;
            }
        };
        Flowable flowableFilter6 = flowableFilter5.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 31;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                boolean zMessages_gKt = GetMfaEnrollmentStatusUseCase.Messages_gKt(function19, obj);
                if (i6 == 0) {
                    int i7 = 67 / 0;
                }
                return zMessages_gKt;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFilter6, "");
        final Function1 function110 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                boolean zWakelockPlusApiCompanion = GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanion((SSEData) obj);
                if (i6 == 0) {
                    Boolean.valueOf(zWakelockPlusApiCompanion);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(zWakelockPlusApiCompanion);
                int i7 = IsEnabledMessageCompanion + 7;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 32 / 0;
                }
                return boolValueOf;
            }
        };
        Flowable flowableFilter7 = flowableFilter5.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda17
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 47;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanionExternalSyntheticLambda1(function110, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                boolean zWakelockPlusApiCompanionExternalSyntheticLambda1 = GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanionExternalSyntheticLambda1(function110, obj);
                int i6 = IsEnabledMessageCompanion + 83;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return zWakelockPlusApiCompanionExternalSyntheticLambda1;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFilter7, "");
        final Function1 function111 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 83;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Boolean boolValueOf = Boolean.valueOf(GetMfaEnrollmentStatusUseCase.WakelockPlusApi((SSEData) obj));
                if (i6 != 0) {
                    int i7 = 5 / 0;
                }
                return boolValueOf;
            }
        };
        Flowable flowableFilter8 = flowableFilter5.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda19
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                boolean zWakelockPlusApiCompanioncodec2;
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 67;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    zWakelockPlusApiCompanioncodec2 = GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanioncodec2(function111, obj);
                    int i6 = 54 / 0;
                } else {
                    zWakelockPlusApiCompanioncodec2 = GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanioncodec2(function111, obj);
                }
                int i7 = FlutterError + 67;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return zWakelockPlusApiCompanioncodec2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFilter8, "");
        Flowable flowableMerge = Flowable.merge(flowableFlatMap, flowableFlatMap2, map);
        Intrinsics.checkNotNullExpressionValue(flowableMerge, "");
        Flowable flowableMergeWith = flowableMerge.mergeWith(flowableFilter6).mergeWith(flowableFilter7).mergeWith(flowableFilter8);
        final Function1 function112 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda20
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 89;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                boolean zFlutterError = GetMfaEnrollmentStatusUseCase.FlutterError((SSEData) obj);
                if (i6 == 0) {
                    return Boolean.valueOf(zFlutterError);
                }
                Boolean.valueOf(zFlutterError);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFirstOrError = flowableMergeWith.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda21
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 1;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                boolean zWakelockPlusApiCodec = GetMfaEnrollmentStatusUseCase.WakelockPlusApiCodec(function112, obj);
                int i7 = IsEnabledMessage + 3;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return zWakelockPlusApiCodec;
            }
        }).firstOrError();
        final Function1 function113 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda23
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 39;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                AntifraudStatusResult antifraudStatusResultWakelockPlusApiCodec = GetMfaEnrollmentStatusUseCase.WakelockPlusApiCodec((SSEData) obj);
                int i7 = ColorUtils + 109;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return antifraudStatusResultWakelockPlusApiCodec;
            }
        };
        Single<AntifraudStatusResult> map2 = singleFirstOrError.map(new Function() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 35;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                AntifraudStatusResult antifraudStatusResultWakelockPlusApi = GetMfaEnrollmentStatusUseCase.WakelockPlusApi(function113, obj);
                int i7 = ColorUtilsCompanion + 29;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 16 / 0;
                }
                return antifraudStatusResultWakelockPlusApi;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "");
        int i4 = WakelockPlusApiCompanion + 43;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return map2;
    }

    private static final AntifraudStatusResult ICustomTabsCallback_Parcel(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(sSEData, "");
            AntifraudStatusResult.Companion companion = AntifraudStatusResult.INSTANCE;
            AntifraudStatusResult.Companion.IsEnabledMessageCompanion(sSEData.getStatus());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(sSEData, "");
        AntifraudStatusResult.Companion companion2 = AntifraudStatusResult.INSTANCE;
        AntifraudStatusResult antifraudStatusResultIsEnabledMessageCompanion = AntifraudStatusResult.Companion.IsEnabledMessageCompanion(sSEData.getStatus());
        int i3 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return antifraudStatusResultIsEnabledMessageCompanion;
    }

    private static final AntifraudStatusResult IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (AntifraudStatusResult) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static /* synthetic */ Completable IsEnabledMessage(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtilsCompanion = getMfaEnrollmentStatusUseCase.ColorUtilsCompanion(false);
        int i4 = WakelockPlusApiCompanion + 37;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return completableColorUtilsCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AntifraudEvent antifraudEvent = (AntifraudEvent) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        antifraudEvent.ColorUtilsCompanion("Enviando dados para análise");
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final Completable ColorUtilsCompanion(final boolean z) {
        int i = 2 % 2;
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessageCompanion = GetMfaEnrollmentStatusUseCase.ToggleMessageCompanion((AntifraudEvent) obj);
                int i5 = ColorUtils + 87;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitToggleMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Single<Otp> singleIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda22
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSource = (CompletableSource) GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 20929644, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -20929625, new Object[]{this.IsEnabledMessage, Boolean.valueOf(z), (Otp) obj});
                int i5 = FlutterError + 59;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return completableSource;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Completable completableFlatMapCompletable = singleIsEnabledMessageCompanion.flatMapCompletable(new Function() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda33
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceWakelockPlusApiCompanionExternalSyntheticLambda0 = GetMfaEnrollmentStatusUseCase.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                int i5 = IsEnabledMessage + 105;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceWakelockPlusApiCompanionExternalSyntheticLambda0;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = Messages_gKt + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return completableFlatMapCompletable;
    }

    private static final CompletableSource ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (CompletableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i3 = 7 / 0;
        return completableSource;
    }

    private static final CompletableSource ColorUtils(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, boolean z, Otp otp) {
        int iColorUtils;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
        Intrinsics.checkNotNullParameter(otp, "");
        Integer numValueOf = Integer.valueOf(AntifraudFlow.IsEnabledMessageCompanion.ColorUtils());
        GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData = null;
        if (z) {
            int i2 = Messages_gKt + 121;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                getMfaEnrollmentStatusInputData.hashCode();
                throw null;
            }
            numValueOf = null;
        }
        if (numValueOf != null) {
            int i3 = Messages_gKt + 9;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                numValueOf.intValue();
                getMfaEnrollmentStatusInputData.hashCode();
                throw null;
            }
            iColorUtils = numValueOf.intValue();
        } else {
            iColorUtils = AntifraudFlow.ColorUtils.ColorUtils();
        }
        int i4 = iColorUtils;
        GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData2 = getMfaEnrollmentStatusUseCase.FlutterError;
        if (getMfaEnrollmentStatusInputData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            getMfaEnrollmentStatusInputData2 = null;
        }
        int mfaProductId = getMfaEnrollmentStatusInputData2.getMfaProductId();
        String str = getMfaEnrollmentStatusUseCase.WakelockPlusApi;
        GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData3 = getMfaEnrollmentStatusUseCase.FlutterError;
        if (getMfaEnrollmentStatusInputData3 == null) {
            int i5 = Messages_gKt + 25;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 31 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            getMfaEnrollmentStatusInputData = getMfaEnrollmentStatusInputData3;
        }
        return AntifraudRepository.DefaultImpls.FlutterError(getMfaEnrollmentStatusUseCase.ToggleMessage, new AntifraudAnalysisData(i4, mfaProductId, str, 1, getMfaEnrollmentStatusInputData.getFingerprintSessionId(), "", otp.ColorUtils()));
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase = (GetMfaEnrollmentStatusUseCase) objArr[0];
        Otp otp = (Otp) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
            Intrinsics.checkNotNullParameter(otp, "");
            getMfaEnrollmentStatusUseCase.ColorUtils.ColorUtils().invoke(otp);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
        Intrinsics.checkNotNullParameter(otp, "");
        getMfaEnrollmentStatusUseCase.ColorUtils.ColorUtils().invoke(otp);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private final Single<Otp> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Single<Otp> singleColorUtilsCompanion = this.IsEnabledMessage.ToggleMessageCompanion() ? this.ColorUtilsCompanion.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda48
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 19;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return (Unit) GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1499379620, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1499379620, new Object[]{this.ColorUtils, (Otp) obj});
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }) : this.ColorUtilsCompanion.FlutterError();
        int i4 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return singleColorUtilsCompanion;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final SSEData sSEData = (SSEData) objArr[0];
        int i = 2 % 2;
        AntifraudOperationStatus.Companion companion = AntifraudOperationStatus.INSTANCE;
        final String string = AntifraudOperationStatus.Companion.ColorUtils(sSEData.getStatus()).toString();
        AntifraudOperationAction.Companion companion2 = AntifraudOperationAction.INSTANCE;
        final String strIsEnabledMessageCompanion = AntifraudOperationAction.Companion.IsEnabledMessageCompanion(sSEData.getAction());
        LOGGER.INSTANCE.ColorUtils(new Function1() { // from class: br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) GetMfaEnrollmentStatusUseCase.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 863273605, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -863273599, new Object[]{strIsEnabledMessageCompanion, sSEData, string, (AntifraudEvent) obj});
                int i4 = FlutterError + 27;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        });
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        String str = (String) objArr[0];
        SSEData sSEData = (SSEData) objArr[1];
        String str2 = (String) objArr[2];
        AntifraudEvent antifraudEvent = (AntifraudEvent) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        String antifraudId = sSEData.getAntifraudId();
        String customerMessage = sSEData.getCustomerMessage();
        StringBuilder sb = new StringBuilder("Received data from SSE: Action=");
        sb.append(str);
        sb.append(" AntifraudId=");
        sb.append(antifraudId);
        sb.append(" Status=");
        sb.append(str2);
        sb.append(" CustomerMessage=");
        sb.append(customerMessage);
        antifraudEvent.ColorUtilsCompanion(sb.toString());
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase = (GetMfaEnrollmentStatusUseCase) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        Otp otp = (Otp) objArr[2];
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(getMfaEnrollmentStatusUseCase, zBooleanValue, otp);
        int i4 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
        return completableSourceColorUtils;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherICustomTabsServiceStub = ICustomTabsServiceStub(function1, obj);
        int i4 = Messages_gKt + 119;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publisherICustomTabsServiceStub;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean zIEngagementSignalsCallback = IEngagementSignalsCallback(function1, obj);
        int i4 = WakelockPlusApiCompanion + 113;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return Boolean.valueOf(zIEngagementSignalsCallback);
        }
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        AntifraudEvent antifraudEvent = (AntifraudEvent) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCodec(antifraudEvent);
            throw null;
        }
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(antifraudEvent);
        int i3 = Messages_gKt + 43;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCodec;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        SSEData sSEData = (SSEData) objArr[1];
        String str2 = (String) objArr[2];
        AntifraudEvent antifraudEvent = (AntifraudEvent) objArr[3];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -735029390, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 735029407, new Object[]{str, sSEData, str2, antifraudEvent});
        int i4 = WakelockPlusApiCompanion + 11;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherICustomTabsService = ICustomTabsService(function1, obj);
        int i4 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
        return publisherICustomTabsService;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceDefault(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AntifraudEvent antifraudEvent = (AntifraudEvent) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return _BOUNDARY(antifraudEvent);
        }
        _BOUNDARY(antifraudEvent);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase = (GetMfaEnrollmentStatusUseCase) objArr[0];
        Otp otp = (Otp) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -360054373, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 360054381, new Object[]{getMfaEnrollmentStatusUseCase, otp});
        int i4 = Messages_gKt + 73;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IPostMessageService(Function1 function1, Object obj) {
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1234524436, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1234524424, new Object[]{function1, obj});
    }

    private static final Unit IsEnabledMessage(SingleEmitter singleEmitter, AntifraudStatusResult antifraudStatusResult) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -468102947, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 468102967, new Object[]{singleEmitter, antifraudStatusResult});
    }

    private static final boolean IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        return ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1752347588, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1752347601, new Object[]{function1, obj})).booleanValue();
    }

    private static final boolean IPostMessageServiceDefault(Function1 function1, Object obj) {
        return ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1613745253, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1613745230, new Object[]{function1, obj})).booleanValue();
    }

    private static final boolean _CREATION(SSEData sSEData) {
        return ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 860531123, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -860531102, new Object[]{sSEData})).booleanValue();
    }

    private static final boolean ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        return ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1598720889, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1598720907, new Object[]{function1, obj})).booleanValue();
    }

    private static final Unit _CREATION(AntifraudEvent antifraudEvent) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 288999406, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -288999404, new Object[]{antifraudEvent});
    }

    private static void FlutterError(SingleEmitter<UserMfaStatus> singleEmitter) {
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1884727122, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1884727115, new Object[]{singleEmitter});
    }

    private static final Unit ICustomTabsCallbackDefault(AntifraudEvent antifraudEvent) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1512485196, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1512485207, new Object[]{antifraudEvent});
    }

    private static final Unit WakelockPlusApiCompanioncodec2(AntifraudEvent antifraudEvent) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -935631866, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 935631881, new Object[]{antifraudEvent});
    }

    private static final Unit ColorUtils(String str, SSEData sSEData, String str2, AntifraudEvent antifraudEvent) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -735029390, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 735029407, new Object[]{str, sSEData, str2, antifraudEvent});
    }

    private static void WakelockPlusApiCompanionExternalSyntheticLambda0(SSEData sSEData) {
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1335164161, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1335164162, new Object[]{sSEData});
    }

    private static final void _BOUNDARY(Function1 function1, Object obj) {
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 2026069058, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -2026069048, new Object[]{function1, obj});
    }

    private static final Unit ColorUtilsCompanion(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, Otp otp) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -360054373, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 360054381, new Object[]{getMfaEnrollmentStatusUseCase, otp});
    }

    public static /* synthetic */ Unit ArtificialStackFrames(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(antifraudEvent);
        int i4 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ boolean _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsCallbackStub = ICustomTabsCallbackStub(function1, obj);
        int i4 = Messages_gKt + 121;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zICustomTabsCallbackStub;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda1(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(antifraudEvent);
        int i4 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitCoroutineDebuggingKt;
    }

    public static /* synthetic */ void FlutterError(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, SingleEmitter singleEmitter, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(getMfaEnrollmentStatusUseCase, singleEmitter, facialBiometricsResult);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda0(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsServiceStubProxy(antifraudEvent);
        }
        ICustomTabsServiceStubProxy(antifraudEvent);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AntifraudStatusResult WakelockPlusApiCodec(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ICustomTabsCallback_Parcel(sSEData);
        }
        ICustomTabsCallback_Parcel(sSEData);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean ToggleMessageCompanion(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z_BOUNDARY = _BOUNDARY(sSEData);
        if (i3 != 0) {
            int i4 = 65 / 0;
        }
        return z_BOUNDARY;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 288999406, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -288999404, new Object[]{antifraudEvent});
        int i4 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ boolean WakelockPlusApi(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsService = ICustomTabsService(sSEData);
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        int i5 = Messages_gKt + 79;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return zICustomTabsService;
    }

    public static /* synthetic */ Unit Messages_gKt(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ICustomTabsServiceDefault(antifraudEvent);
            obj.hashCode();
            throw null;
        }
        Unit unitICustomTabsServiceDefault = ICustomTabsServiceDefault(antifraudEvent);
        int i3 = WakelockPlusApiCompanion + 37;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unitICustomTabsServiceDefault;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Throwable th, AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(th, antifraudEvent);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit WakelockPlusApi(AntifraudEvent antifraudEvent) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1861675177, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1861675180, new Object[]{antifraudEvent});
    }

    public static /* synthetic */ SSEData Messages_gKt(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SSEData sSEDataICustomTabsCallback = ICustomTabsCallback(sSEData);
        int i4 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return sSEDataICustomTabsCallback;
    }

    public static /* synthetic */ boolean ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(function1, obj);
        int i4 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ Unit ColorUtils(SingleEmitter singleEmitter, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(singleEmitter, th);
        int i4 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ToggleMessage(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        Messages_gKt = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = antifraudEvent;
            obj.hashCode();
            throw null;
        }
        objArr[0] = antifraudEvent;
        Unit unit = (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1512485196, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1512485207, objArr);
        int i3 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(AntifraudEvent antifraudEvent) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 921354559, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -921354550, new Object[]{antifraudEvent});
    }

    public static /* synthetic */ Unit FlutterError(String str, SSEData sSEData, String str2, AntifraudEvent antifraudEvent) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 863273605, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -863273599, new Object[]{str, sSEData, str2, antifraudEvent});
    }

    public static /* synthetic */ boolean WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1752347588, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1752347601, objArr)).booleanValue();
            obj2.hashCode();
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        boolean zBooleanValue = ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1752347588, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1752347601, objArr)).booleanValue();
        int i3 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return zBooleanValue;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FacialBiometricsResult facialBiometricsResult, AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(facialBiometricsResult, antifraudEvent);
        int i4 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1613745253, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1613745230, new Object[]{function1, obj})).booleanValue();
        int i4 = Messages_gKt + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanion(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 860531123, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -860531102, new Object[]{sSEData})).booleanValue();
        }
        ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 860531123, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -860531102, new Object[]{sSEData})).booleanValue();
        throw null;
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageService_Parcel(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(AntifraudEvent antifraudEvent) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1858292570, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1858292592, new Object[]{antifraudEvent});
    }

    public static /* synthetic */ CompletableSource WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceICustomTabsCallback = ICustomTabsCallback(function1, obj);
        int i4 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceICustomTabsCallback;
    }

    public static /* synthetic */ Unit IsEnabledMessage(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, Otp otp) {
        return (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1499379620, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1499379620, new Object[]{getMfaEnrollmentStatusUseCase, otp});
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(antifraudEvent);
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return unitICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IEngagementSignalsCallbackStub(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        boolean zIEngagementSignalsCallbackStub = IEngagementSignalsCallbackStub(function1, obj);
        int i3 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 96 / 0;
        }
        return zIEngagementSignalsCallbackStub;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1598720889, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1598720907, new Object[]{function1, obj})).booleanValue();
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        boolean zBooleanValue = ((Boolean) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1598720889, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1598720907, new Object[]{function1, obj})).booleanValue();
        int i3 = WakelockPlusApiCompanion + 75;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SingleEmitter singleEmitter, AntifraudStatusResult antifraudStatusResult) {
        Unit unit;
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            unit = (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -468102947, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 468102967, new Object[]{singleEmitter, antifraudStatusResult});
            int i3 = 9 / 0;
        } else {
            unit = (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -468102947, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 468102967, new Object[]{singleEmitter, antifraudStatusResult});
        }
        int i4 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ AntifraudStatusResult WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudStatusResult antifraudStatusResultIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel(function1, obj);
        int i4 = Messages_gKt + 111;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudStatusResultIEngagementSignalsCallback_Parcel;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            ICustomTabsServiceStubProxy(function1, obj);
            obj2.hashCode();
            throw null;
        }
        boolean zICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy(function1, obj);
        int i3 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return zICustomTabsServiceStubProxy;
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(getMfaEnrollmentStatusUseCase, singleEmitter);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ boolean ToggleMessage(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean zCoroutineDebuggingKt = CoroutineDebuggingKt(sSEData);
        int i4 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return zCoroutineDebuggingKt;
        }
        throw null;
    }

    public static /* synthetic */ boolean FlutterError(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ICustomTabsServiceDefault(sSEData);
        }
        ICustomTabsServiceDefault(sSEData);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(getMfaEnrollmentStatusUseCase);
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
        int i5 = Messages_gKt + 25;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ boolean ColorUtils(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanioncodec2(sSEData);
            throw null;
        }
        boolean zWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(sSEData);
        int i3 = Messages_gKt + 33;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return zWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zArtificialStackFrames = ArtificialStackFrames(sSEData);
        int i4 = Messages_gKt + 125;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return zArtificialStackFrames;
        }
        throw null;
    }

    public static /* synthetic */ Publisher ToggleMessage(Function1 function1, Object obj) {
        return (Publisher) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -906151060, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 906151076, new Object[]{function1, obj});
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 2026069058, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -2026069048, objArr);
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 2026069058, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -2026069048, objArr);
        int i3 = WakelockPlusApiCompanion + 107;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessage(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherColorUtilsCompanion = ColorUtilsCompanion(getMfaEnrollmentStatusUseCase, sSEData);
        int i4 = WakelockPlusApiCompanion + 95;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return publisherColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(antifraudEvent);
        int i4 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsCallback;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1234524436, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1234524424, new Object[]{function1, obj});
        int i4 = WakelockPlusApiCompanion + 39;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsCallbackDefault = ICustomTabsCallbackDefault(sSEData);
        int i4 = WakelockPlusApiCompanion + 35;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
        return zICustomTabsCallbackDefault;
    }

    public static /* synthetic */ SSEData IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SSEData sSEDataICustomTabsService_Parcel = ICustomTabsService_Parcel(function1, obj);
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return sSEDataICustomTabsService_Parcel;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessage(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, boolean z, Otp otp) {
        return (CompletableSource) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 20929644, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -20929625, new Object[]{getMfaEnrollmentStatusUseCase, Boolean.valueOf(z), otp});
    }

    public static /* synthetic */ boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault(function1, obj);
        int i4 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return zIEngagementSignalsCallbackDefault;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher ColorUtils(GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherFlutterError = FlutterError(getMfaEnrollmentStatusUseCase, sSEData);
        int i4 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publisherFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsService(antifraudEvent);
            throw null;
        }
        Unit unitICustomTabsService = ICustomTabsService(antifraudEvent);
        int i3 = Messages_gKt + 125;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 81 / 0;
        }
        return unitICustomTabsService;
    }

    public static /* synthetic */ boolean IsEnabledMessage(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda1(sSEData);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda1(sSEData);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[AntifraudStatusResult.values().length];
            try {
                iArr[AntifraudStatusResult.IsEnabledMessage.ordinal()] = 1;
                int i = ColorUtilsCompanion + 29;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AntifraudStatusResult.FlutterError.ordinal()] = 2;
                int i4 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AntifraudStatusResult.IsEnabledMessageCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i7 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(Function1 function1, Object obj) {
        return (Publisher) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -262664537, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 262664542, new Object[]{function1, obj});
    }

    public static /* synthetic */ Unit IsEnabledMessage(AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -935631866, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 935631881, new Object[]{antifraudEvent});
        int i4 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
