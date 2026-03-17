package br.com.xpinc.antifraud.domain;

import android.app.Activity;
import android.content.Context;
import br.com.xpinc.antifraud.AntifraudFlow;
import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.antifraud.common.UseCase;
import br.com.xpinc.antifraud.common.flags.FeatureManager;
import br.com.xpinc.antifraud.common.log.AntifraudEvent;
import br.com.xpinc.antifraud.common.log.EventType;
import br.com.xpinc.antifraud.common.log.LOGGER;
import br.com.xpinc.antifraud.controller.OTPController;
import br.com.xpinc.antifraud.controller.model.AntifraudAnalysisInputData;
import br.com.xpinc.antifraud.data.AntifraudRepository;
import br.com.xpinc.antifraud.data.models.AntifraudAnalysisData;
import br.com.xpinc.antifraud.data.models.SSEData;
import br.com.xpinc.antifraud.domain.exception.AntifraudResponseListenerException;
import br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationAction;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAction;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsProcessor;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import com.google.android.gms.internal.location.zzct;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.schedulers.Schedulers;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001!\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B/\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001f\u001a\u00020\u0002H\u0096\u0002J\u001b\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040#H\u0002¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020&H\u0002J\u0016\u0010'\u001a\u00020&2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040#H\u0002J\u001c\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040#J\u001e\u0010+\u001a\u00020&2\u0006\u0010)\u001a\u00020,2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040#H\u0002J\u0016\u0010-\u001a\u00020&2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040#H\u0002J\u000e\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040/H\u0002J\u0016\u00100\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00103\u001a\u000202H\u0002J\u0016\u00104\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00103\u001a\u000202H\u0002J\u000e\u00105\u001a\u00020&2\u0006\u00106\u001a\u000207J&\u00108\u001a\u0002092\b\b\u0002\u0010:\u001a\u0002072\b\b\u0002\u0010;\u001a\u0002072\b\b\u0002\u0010<\u001a\u00020=H\u0002J\u000e\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u0003H\u0002J\u001a\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u0002072\b\b\u0002\u0010B\u001a\u00020CH\u0002J\u0015\u0010D\u001a\u00020E2\u0006\u00103\u001a\u00020\u0002H\u0001¢\u0006\u0002\bFR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0002X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lbr/com/xpinc/antifraud/domain/AntifraudFacialBiometricsRegistrationUseCase;", "Lbr/com/xpinc/antifraud/common/UseCase;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudAnalysisResponse;", "repository", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "otpController", "Lbr/com/xpinc/antifraud/controller/OTPController;", "sdkInstance", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "context", "Landroid/content/Context;", "featureManager", "Lbr/com/xpinc/antifraud/common/flags/FeatureManager;", "<init>", "(Lbr/com/xpinc/antifraud/data/AntifraudRepository;Lbr/com/xpinc/antifraud/controller/OTPController;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;Landroid/content/Context;Lbr/com/xpinc/antifraud/common/flags/FeatureManager;)V", "bioCallback", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;", "getBioCallback", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;", "setBioCallback", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsCallback;)V", "parameters", "getParameters", "()Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;", "setParameters", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "invoke", "param", "createFacialBiometricsEventListenerWithEmitter", "br/com/xpinc/antifraud/domain/AntifraudFacialBiometricsRegistrationUseCase$createFacialBiometricsEventListenerWithEmitter$1", "emitter", "Lio/reactivex/SingleEmitter;", "(Lio/reactivex/SingleEmitter;)Lbr/com/xpinc/antifraud/domain/AntifraudFacialBiometricsRegistrationUseCase$createFacialBiometricsEventListenerWithEmitter$1;", "onStartAnalysisProcessToRegisterFacialBiometrics", "", "onBiometrySuccess", "onUserAlreadyRegistered", "result", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;", "onNothingToDo", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "onUserCancelled", "startAnalysisProcess", "Lio/reactivex/Maybe;", "handleResponse", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/SSEData;", "data", "handleAction", "startFacialBiometricRegistrationFlow", "antifraudId", "", "sendAnalysisData", "Lio/reactivex/Completable;", "otp", "facialbiometricsId", "flow", "Lbr/com/xpinc/antifraud/AntifraudFlow;", "handleOtp", "Lbr/com/xpinc/antifraud/Otp;", "logEvent", "message", FlutterAEPCoreDataBridge.EVENT_TYPE_KEY, "Lbr/com/xpinc/antifraud/common/log/EventType;", "getCurrentProduct", "", "getCurrentProduct$antifraud_release", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudFacialBiometricsRegistrationUseCase implements UseCase<AntifraudAnalysisInputData, Single<AntifraudAnalysisResponse>> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public FacialBiometricsCallback ColorUtils;
    public AntifraudAnalysisInputData ColorUtilsCompanion;
    private final FeatureManager FlutterError;
    private final Context IsEnabledMessage;
    private final CompositeDisposable IsEnabledMessageCompanion;
    private final AntifraudRepository Messages_gKt;
    private final FacialBiometricsSDK ToggleMessage;
    private final OTPController WakelockPlusApi;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i3);
        int i9 = (~(i7 | i2)) | i8 | (~(i3 | i2));
        int i10 = (~(i7 | (~i2))) | i8;
        int i11 = (~(i2 | i6)) | (~((~i3) | i6));
        int i12 = i6 + i3 + i4 + (929125522 * i) + (1849324972 * i5);
        int i13 = i12 * i12;
        int i14 = (1419820811 * i6) + 1146290176 + ((-1462591364) * i3) + (i9 * 470851707) + (470851707 * i10) + ((-470851707) * i11) + ((-1933443072) * i4) + ((-291241984) * i) + (1012400128 * i5) + ((-1810169856) * i13);
        int i15 = ((i6 * (-2058557531)) - 518432259) + (i3 * (-2058559676)) + (i9 * (-715)) + (i10 * (-715)) + (i11 * 715) + (i4 * (-2058558961)) + (i * 548722830) + (i5 * 1549712660) + (i13 * (-2087387136));
        switch (i14 + (i15 * i15 * (-343605248))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return Messages_gKt(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            case 10:
                AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = (AntifraudFacialBiometricsRegistrationUseCase) objArr[0];
                final FacialBiometricsResult facialBiometricsResult = (FacialBiometricsResult) objArr[1];
                SingleEmitter singleEmitter = (SingleEmitter) objArr[2];
                int i16 = 2 % 2;
                LOGGER.INSTANCE.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda8
                    private static int IsEnabledMessage = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i17 = 2 % 2;
                        int i18 = IsEnabledMessage + 49;
                        IsEnabledMessageCompanion = i18 % 128;
                        int i19 = i18 % 2;
                        Unit unitIsEnabledMessage = AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage(facialBiometricsResult, (AntifraudEvent) obj);
                        int i20 = IsEnabledMessage + 17;
                        IsEnabledMessageCompanion = i20 % 128;
                        int i21 = i20 % 2;
                        return unitIsEnabledMessage;
                    }
                });
                antifraudFacialBiometricsRegistrationUseCase.FlutterError().FlutterError(FacialBiometricsFlow.Error.INSTANCE);
                singleEmitter.onError(new AntifraudResponseListenerException(new Throwable(facialBiometricsResult.toString())));
                antifraudFacialBiometricsRegistrationUseCase.IsEnabledMessageCompanion.ColorUtilsCompanion();
                int i17 = WakelockPlusApiCompanion + 95;
                ToggleMessageCompanion = i17 % 128;
                int i18 = i17 % 2;
                return null;
            case 11:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public AntifraudFacialBiometricsRegistrationUseCase(AntifraudRepository antifraudRepository, OTPController oTPController, FacialBiometricsSDK facialBiometricsSDK, Context context, FeatureManager featureManager) {
        Intrinsics.checkNotNullParameter(antifraudRepository, "");
        Intrinsics.checkNotNullParameter(oTPController, "");
        Intrinsics.checkNotNullParameter(facialBiometricsSDK, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(featureManager, "");
        this.Messages_gKt = antifraudRepository;
        this.WakelockPlusApi = oTPController;
        this.ToggleMessage = facialBiometricsSDK;
        this.IsEnabledMessage = context;
        this.FlutterError = featureManager;
        this.IsEnabledMessageCompanion = new CompositeDisposable();
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = (AntifraudFacialBiometricsRegistrationUseCase) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        antifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    public static final /* synthetic */ void IsEnabledMessage(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        antifraudFacialBiometricsRegistrationUseCase.FlutterError((SingleEmitter<AntifraudAnalysisResponse>) singleEmitter);
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        int i5 = ToggleMessageCompanion + 43;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = (AntifraudFacialBiometricsRegistrationUseCase) objArr[0];
        SingleEmitter<AntifraudAnalysisResponse> singleEmitter = (SingleEmitter) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        antifraudFacialBiometricsRegistrationUseCase.IsEnabledMessageCompanion(singleEmitter);
        int i4 = WakelockPlusApiCompanion + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = (AntifraudFacialBiometricsRegistrationUseCase) objArr[0];
        FacialBiometricsResult facialBiometricsResult = (FacialBiometricsResult) objArr[1];
        SingleEmitter singleEmitter = (SingleEmitter) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1223670718, new Object[]{antifraudFacialBiometricsRegistrationUseCase, facialBiometricsResult, singleEmitter}, zzct.ColorUtils(), zzct.ColorUtils(), -1223670708);
        int i4 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xpinc.antifraud.common.UseCase
    public final /* synthetic */ Single<AntifraudAnalysisResponse> IsEnabledMessageCompanion(AntifraudAnalysisInputData antifraudAnalysisInputData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        AntifraudAnalysisInputData antifraudAnalysisInputData2 = antifraudAnalysisInputData;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion2(antifraudAnalysisInputData2);
            obj.hashCode();
            throw null;
        }
        Single<AntifraudAnalysisResponse> singleIsEnabledMessageCompanion2 = IsEnabledMessageCompanion2(antifraudAnalysisInputData2);
        int i3 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return singleIsEnabledMessageCompanion2;
        }
        throw null;
    }

    private FacialBiometricsCallback FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 61;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FacialBiometricsCallback facialBiometricsCallback = this.ColorUtils;
        if (facialBiometricsCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 115;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return facialBiometricsCallback;
    }

    private AntifraudAnalysisInputData IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 117;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AntifraudAnalysisInputData antifraudAnalysisInputData = this.ColorUtilsCompanion;
        if (antifraudAnalysisInputData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 115;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antifraudAnalysisInputData;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    private Single<AntifraudAnalysisResponse> IsEnabledMessageCompanion2(AntifraudAnalysisInputData antifraudAnalysisInputData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisInputData, "");
        ColorUtils(AntifraudAnalysisInputData.copy$default(antifraudAnalysisInputData, IsEnabledMessage(antifraudAnalysisInputData), null, null, false, null, 30, null));
        Single<AntifraudAnalysisResponse> singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 105;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessageCompanion(this.FlutterError, singleEmitter);
                int i5 = ColorUtils + 49;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = ToggleMessageCompanion + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return singleCreate;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudFacialBiometricsRegistrationUseCase, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1073081561, new Object[]{"[AntifraudFacialBiometricsRegistrationUseCase] invoke"}, zzct.ColorUtils(), zzct.ColorUtils(), -1073081552);
        FacialBiometricsSDK facialBiometricsSDKColorUtils = antifraudFacialBiometricsRegistrationUseCase.ToggleMessage.ColorUtils(antifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage((SingleEmitter<AntifraudAnalysisResponse>) singleEmitter));
        Context context = antifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage;
        Intrinsics.checkNotNull(context, "");
        FacialBiometricsSDK.FlutterError(facialBiometricsSDKColorUtils, (Activity) context, FacialBiometricsAction.Signup.INSTANCE, String.valueOf(antifraudFacialBiometricsRegistrationUseCase.IsEnabledMessageCompanion().getProductId()), false, null, false, 120);
        int i4 = WakelockPlusApiCompanion + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$createFacialBiometricsEventListenerWithEmitter$1] */
    private final AntifraudFacialBiometricsRegistrationUseCase$createFacialBiometricsEventListenerWithEmitter$1 IsEnabledMessage(final SingleEmitter<AntifraudAnalysisResponse> singleEmitter) {
        int i = 2 % 2;
        ?? r1 = new FacialBiometricsProcessor() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$createFacialBiometricsEventListenerWithEmitter$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsProcessor
            public final void IsEnabledMessageCompanion(FacialBiometricsResult p0, FacialBiometricsCallback p1) {
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                StringBuilder sb = new StringBuilder("[AntifraudFacialBiometricsRegistrationUseCase][createFacialBiometricsEventListenerWithEmitter] ");
                sb.append(p0);
                AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1073081561, new Object[]{sb.toString()}, zzct.ColorUtils(), zzct.ColorUtils(), -1073081552);
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(p1);
                if (p0 instanceof FacialBiometricsResult.UserStatus.Inactive) {
                    AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), -1752448160, new Object[]{this.IsEnabledMessageCompanion}, zzct.ColorUtils(), zzct.ColorUtils(), 1752448160);
                    return;
                }
                if (p0 instanceof FacialBiometricsResult.BiometrySuccess) {
                    int i3 = IsEnabledMessage + 77;
                    FlutterError = i3 % 128;
                    if (i3 % 2 != 0) {
                        AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage(this.IsEnabledMessageCompanion, singleEmitter);
                        return;
                    } else {
                        AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage(this.IsEnabledMessageCompanion, singleEmitter);
                        int i4 = 35 / 0;
                        return;
                    }
                }
                if (p0 instanceof FacialBiometricsResult.UserStatus) {
                    this.IsEnabledMessageCompanion.IsEnabledMessage((FacialBiometricsResult.UserStatus) p0, singleEmitter);
                    return;
                }
                if (!(p0 instanceof FacialBiometricsResult.UserCancelled.Signup)) {
                    int i5 = FlutterError + 9;
                    int i6 = i5 % 128;
                    IsEnabledMessage = i6;
                    if (i5 % 2 != 0) {
                        boolean z = p0 instanceof FacialBiometricsResult.UserCancelled.RecognitionDetails;
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    if (!(p0 instanceof FacialBiometricsResult.UserCancelled.RecognitionDetails) && !(p0 instanceof FacialBiometricsResult.UserCancelled.Biometry) && !(p0 instanceof FacialBiometricsResult.UserCancelled.Generic)) {
                        int i7 = i6 + 97;
                        FlutterError = i7 % 128;
                        int i8 = i7 % 2;
                        AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1232117314, new Object[]{this.IsEnabledMessageCompanion, p0, singleEmitter}, zzct.ColorUtils(), zzct.ColorUtils(), -1232117303);
                        return;
                    }
                }
                AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), -864757026, new Object[]{this.IsEnabledMessageCompanion, singleEmitter}, zzct.ColorUtils(), zzct.ColorUtils(), 864757033);
            }
        };
        int i2 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = (AntifraudFacialBiometricsRegistrationUseCase) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudFacialBiometricsRegistrationUseCase, "");
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1073081561, new Object[]{"[AntifraudFacialBiometricsRegistrationUseCase] Sucesso na análise"}, zzct.ColorUtils(), zzct.ColorUtils(), -1073081552);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 41;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApiCompanion = i2 % 128;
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

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1073081561, new Object[]{"[AntifraudFacialBiometricsRegistrationUseCase][onStartAnalysisProcessToRegisterFacialBiometrics]"}, zzct.ColorUtils(), zzct.ColorUtils(), -1073081552);
        Maybe<AntifraudAnalysisResponse> maybeSubscribeOn = ColorUtilsCompanion().subscribeOn(Schedulers.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = AntifraudFacialBiometricsRegistrationUseCase.FlutterError(this.ColorUtils);
                if (i4 == 0) {
                    int i5 = 1 / 0;
                }
                return unitFlutterError;
            }
        };
        Consumer<? super AntifraudAnalysisResponse> consumer = new Consumer() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    AntifraudFacialBiometricsRegistrationUseCase.FlutterError(this.FlutterError, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = AntifraudFacialBiometricsRegistrationUseCase.FlutterError(this.FlutterError, (Throwable) obj);
                int i4 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        };
        Disposable disposableSubscribe = maybeSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AntifraudFacialBiometricsRegistrationUseCase.ColorUtils(function12, obj);
                int i5 = FlutterError + 99;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.IsEnabledMessageCompanion);
        int i2 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = (AntifraudFacialBiometricsRegistrationUseCase) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudFacialBiometricsRegistrationUseCase, "");
        String message = th.getMessage();
        StringBuilder sb = new StringBuilder("[AntifraudFacialBiometricsRegistrationUseCase] ");
        sb.append(message);
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 391668875, new Object[]{sb.toString(), EventType.FlutterError}, zzct.ColorUtils(), zzct.ColorUtils(), -391668874);
        antifraudFacialBiometricsRegistrationUseCase.FlutterError().FlutterError(FacialBiometricsFlow.Error.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 47 / 0;
        }
        return unit;
    }

    private final void FlutterError(SingleEmitter<AntifraudAnalysisResponse> singleEmitter) {
        int i = 2 % 2;
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1073081561, new Object[]{"[AntifraudFacialBiometricsRegistrationUseCase] Biometria cadastrada com sucesso"}, zzct.ColorUtils(), zzct.ColorUtils(), -1073081552);
        singleEmitter.onSuccess(new AntifraudAnalysisResponse("", AntifraudOperationStatus.APPROVED, null, null, null, null, 60, null));
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult.UserStatus r12, io.reactivex.SingleEmitter<br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse> r13) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage(br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult$UserStatus, io.reactivex.SingleEmitter):void");
    }

    private static final Unit ColorUtilsCompanion(FacialBiometricsResult facialBiometricsResult, AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        StringBuilder sb = new StringBuilder("[AntifraudFacialBiometricsRegistrationUseCase] Status não tratado: ");
        sb.append(facialBiometricsResult);
        antifraudEvent.ColorUtilsCompanion(sb.toString());
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private final void IsEnabledMessageCompanion(SingleEmitter<AntifraudAnalysisResponse> singleEmitter) {
        int i = 2 % 2;
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1073081561, new Object[]{"[AntifraudFacialBiometricsRegistrationUseCase] Usuário cancelou o processo de cadastro de biometria"}, zzct.ColorUtils(), zzct.ColorUtils(), -1073081552);
        singleEmitter.onSuccess(new AntifraudAnalysisResponse("", AntifraudOperationStatus.DENIED, null, null, null, null, 60, null));
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Publisher WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Publisher) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final Publisher ColorUtils(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudFacialBiometricsRegistrationUseCase, "");
        Intrinsics.checkNotNullParameter(sSEData, "");
        Flowable<SSEData> flowableFlutterError = antifraudFacialBiometricsRegistrationUseCase.FlutterError(sSEData);
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return flowableFlutterError;
        }
        throw null;
    }

    private static final boolean ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = 28 / 0;
        return zBooleanValue;
    }

    private static final boolean ToggleMessageCompanion(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(sSEData, "");
            sSEData.getAction();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(sSEData, "");
        if (sSEData.getAction() != null) {
            return false;
        }
        int i3 = WakelockPlusApiCompanion + 73;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    private final Maybe<AntifraudAnalysisResponse> ColorUtilsCompanion() {
        int i = 2 % 2;
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1073081561, new Object[]{"[AntifraudFacialBiometricsRegistrationUseCase] Iniciando análise para registro de face"}, zzct.ColorUtils(), zzct.ColorUtils(), -1073081552);
        Flowable flowableDistinctUntilChanged = AntifraudRepository.DefaultImpls.ColorUtilsCompanion(this.Messages_gKt, IsEnabledMessageCompanion().getProductAggregateId(), String.valueOf(IsEnabledMessageCompanion().getProductId())).distinctUntilChanged();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherFlutterError = AntifraudFacialBiometricsRegistrationUseCase.FlutterError(this.ColorUtilsCompanion, (SSEData) obj);
                int i5 = FlutterError + 101;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 3 / 0;
                }
                return publisherFlutterError;
            }
        };
        Flowable flowableFlatMap = flowableDistinctUntilChanged.flatMap(new Function() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    AntifraudFacialBiometricsRegistrationUseCase.ToggleMessage(function1, obj);
                    throw null;
                }
                Publisher publisherToggleMessage = AntifraudFacialBiometricsRegistrationUseCase.ToggleMessage(function1, obj);
                int i4 = ColorUtilsCompanion + 67;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return publisherToggleMessage;
                }
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(((Boolean) AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), -1827730774, new Object[]{(SSEData) obj}, zzct.ColorUtils(), zzct.ColorUtils(), 1827730777)).booleanValue());
                int i5 = ColorUtilsCompanion + 31;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 71 / 0;
                }
                return boolValueOf;
            }
        };
        Maybe maybeFirstElement = flowableFlatMap.filter(new Predicate() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                boolean zMessages_gKt = AntifraudFacialBiometricsRegistrationUseCase.Messages_gKt(function12, obj);
                int i5 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 62 / 0;
                }
                return zMessages_gKt;
            }
        }).firstElement();
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda12
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AntifraudAnalysisResponse antifraudAnalysisResponseColorUtils = AntifraudFacialBiometricsRegistrationUseCase.ColorUtils((SSEData) obj);
                int i5 = FlutterError + 29;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return antifraudAnalysisResponseColorUtils;
            }
        };
        Maybe<AntifraudAnalysisResponse> map = maybeFirstElement.map(new Function() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AntifraudAnalysisResponse antifraudAnalysisResponseIsEnabledMessageCompanion = AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessageCompanion(function13, obj);
                int i5 = IsEnabledMessage + 1;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return antifraudAnalysisResponseIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final AntifraudAnalysisResponse WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AntifraudAnalysisResponse antifraudAnalysisResponse = (AntifraudAnalysisResponse) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 111;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudAnalysisResponse;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final AntifraudAnalysisResponse IsEnabledMessage(SSEData sSEData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(sSEData, "");
        String antifraudId = sSEData.getAntifraudId();
        AntifraudOperationStatus.Companion companion = AntifraudOperationStatus.INSTANCE;
        AntifraudAnalysisResponse antifraudAnalysisResponse = new AntifraudAnalysisResponse(antifraudId, AntifraudOperationStatus.Companion.ColorUtils(sSEData.getStatus()), null, null, null, null, 60, null);
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 48 / 0;
        }
        return antifraudAnalysisResponse;
    }

    private final Flowable<SSEData> FlutterError(SSEData sSEData) {
        int i = 2 % 2;
        int status = sSEData.getStatus();
        String antifraudId = sSEData.getAntifraudId();
        Integer action = sSEData.getAction();
        StringBuilder sb = new StringBuilder("[AntifraudFacialBiometricsRegistrationUseCase] Retorno no SSE:\nStatus: ");
        sb.append(status);
        sb.append(" / AntifraudId: ");
        sb.append(antifraudId);
        sb.append(" / Action: ");
        sb.append(action);
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1073081561, new Object[]{sb.toString()}, zzct.ColorUtils(), zzct.ColorUtils(), -1073081552);
        Integer action2 = sSEData.getAction();
        int value = AntifraudOperationAction.HEALTH_CHECK.INSTANCE.getValue();
        if (action2 != null) {
            int i2 = WakelockPlusApiCompanion + 125;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                action2.intValue();
                throw null;
            }
            if (action2.intValue() == value) {
                Flowable<SSEData> flowable = ColorUtilsCompanion(this, null, null, null, 7).toFlowable();
                Intrinsics.checkNotNullExpressionValue(flowable, "");
                int i3 = ToggleMessageCompanion + 93;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                return flowable;
            }
        }
        return ColorUtilsCompanion(sSEData);
    }

    private static final CompletableSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSource;
    }

    private static final CompletableSource IsEnabledMessageCompanion(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, Otp otp) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudFacialBiometricsRegistrationUseCase, "");
        Intrinsics.checkNotNullParameter(otp, "");
        Completable completableColorUtilsCompanion = ColorUtilsCompanion(antifraudFacialBiometricsRegistrationUseCase, otp.ColorUtils(), null, AntifraudFlow.ColorUtils, 2);
        int i4 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return completableColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final io.reactivex.Flowable<br.com.xpinc.antifraud.data.models.SSEData> ColorUtilsCompanion(br.com.xpinc.antifraud.data.models.SSEData r23) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase.ColorUtilsCompanion(br.com.xpinc.antifraud.data.models.SSEData):io.reactivex.Flowable");
    }

    private void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1073081561, new Object[]{"[AntifraudFacialBiometricsRegistrationUseCase] Iniciando o fluxo de registro de face com a sdk de bio"}, zzct.ColorUtils(), zzct.ColorUtils(), -1073081552);
        FlutterError().FlutterError(new FacialBiometricsFlow.Signup(str, IsEnabledMessageCompanion().getProductAggregateId()));
        int i2 = WakelockPlusApiCompanion + 115;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Completable ColorUtilsCompanion(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, String str, String str2, AntifraudFlow antifraudFlow, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 21;
        int i4 = i3 % 128;
        WakelockPlusApiCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 109;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = "";
        }
        if ((i & 4) != 0) {
            int i7 = ToggleMessageCompanion + 91;
            WakelockPlusApiCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                AntifraudFlow antifraudFlow2 = AntifraudFlow.IsEnabledMessageCompanion;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            antifraudFlow = AntifraudFlow.IsEnabledMessageCompanion;
        }
        return (Completable) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1821117743, new Object[]{antifraudFacialBiometricsRegistrationUseCase, str, str2, antifraudFlow}, zzct.ColorUtils(), zzct.ColorUtils(), -1821117738);
    }

    private static final Completable ColorUtilsCompanion(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, AntifraudFlow antifraudFlow, String str, String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudFacialBiometricsRegistrationUseCase, "");
        Intrinsics.checkNotNullParameter(antifraudFlow, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Completable completableFlutterError = AntifraudRepository.DefaultImpls.FlutterError(antifraudFacialBiometricsRegistrationUseCase.Messages_gKt, new AntifraudAnalysisData(antifraudFlow.ColorUtils(), antifraudFacialBiometricsRegistrationUseCase.IsEnabledMessageCompanion().getProductId(), antifraudFacialBiometricsRegistrationUseCase.IsEnabledMessageCompanion().getProductAggregateId(), 1, antifraudFacialBiometricsRegistrationUseCase.IsEnabledMessageCompanion().getFingerprintSessionId(), str, str2));
        int i2 = WakelockPlusApiCompanion + 3;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return completableFlutterError;
        }
        throw null;
    }

    private static final CompletableSource WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 5;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return completableSource;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CompletableSource completableSource;
        Function1 function1 = (Function1) objArr[0];
        Otp otp = (Otp) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(otp, "");
            completableSource = (CompletableSource) function1.invoke(otp.ColorUtils());
            int i3 = 16 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(otp, "");
            completableSource = (CompletableSource) function1.invoke(otp.ColorUtils());
        }
        int i4 = ToggleMessageCompanion + 123;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSource;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        final AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = (AntifraudFacialBiometricsRegistrationUseCase) objArr[0];
        String str = (String) objArr[1];
        final String str2 = (String) objArr[2];
        final AntifraudFlow antifraudFlow = (AntifraudFlow) objArr[3];
        int i = 2 % 2;
        int iColorUtils = antifraudFlow.ColorUtils();
        StringBuilder sb = new StringBuilder("[AntifraudFacialBiometricsRegistrationUseCase] Enviando dados para análise: Otp: ");
        sb.append(str);
        sb.append(" / FacialBiometricsId: ");
        sb.append(str2);
        sb.append(" / Flow: ");
        sb.append(iColorUtils);
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1073081561, new Object[]{sb.toString()}, zzct.ColorUtils(), zzct.ColorUtils(), -1073081552);
        Single<Otp> singleColorUtils = antifraudFacialBiometricsRegistrationUseCase.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda17
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    AntifraudFacialBiometricsRegistrationUseCase.ColorUtils(this.ColorUtils, antifraudFlow, str2, (String) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Completable completableColorUtils = AntifraudFacialBiometricsRegistrationUseCase.ColorUtils(this.ColorUtils, antifraudFlow, str2, (String) obj);
                int i4 = FlutterError + 23;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 84 / 0;
                }
                return completableColorUtils;
            }
        };
        if (antifraudFlow != AntifraudFlow.IsEnabledMessageCompanion) {
            return (Completable) function1.invoke(str);
        }
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceIsEnabledMessageCompanion = AntifraudFacialBiometricsRegistrationUseCase.IsEnabledMessageCompanion(function1, (Otp) obj);
                int i5 = IsEnabledMessage + 21;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceIsEnabledMessageCompanion;
            }
        };
        Completable completableFlatMapCompletable = singleColorUtils.flatMapCompletable(new Function() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                CompletableSource completableSourceColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    completableSourceColorUtilsCompanion = AntifraudFacialBiometricsRegistrationUseCase.ColorUtilsCompanion(function12, obj);
                    int i4 = 28 / 0;
                } else {
                    completableSourceColorUtilsCompanion = AntifraudFacialBiometricsRegistrationUseCase.ColorUtilsCompanion(function12, obj);
                }
                int i5 = IsEnabledMessageCompanion + 3;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 49 / 0;
                }
                return completableSourceColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNull(completableFlatMapCompletable);
        int i2 = ToggleMessageCompanion + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return completableFlatMapCompletable;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = (AntifraudFacialBiometricsRegistrationUseCase) objArr[0];
        Otp otp = (Otp) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudFacialBiometricsRegistrationUseCase, "");
        Intrinsics.checkNotNullParameter(otp, "");
        antifraudFacialBiometricsRegistrationUseCase.FlutterError().ColorUtilsCompanion(new OtpToken(otp.ColorUtilsCompanion(), otp.ColorUtils()));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private final Single<Otp> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<Otp> singleColorUtilsCompanion = this.FlutterError.ToggleMessageCompanion() ? this.WakelockPlusApi.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 63;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = this.ColorUtils;
                Otp otp = (Otp) obj;
                if (i6 == 0) {
                    return AntifraudFacialBiometricsRegistrationUseCase.ColorUtilsCompanion(antifraudFacialBiometricsRegistrationUseCase, otp);
                }
                AntifraudFacialBiometricsRegistrationUseCase.ColorUtilsCompanion(antifraudFacialBiometricsRegistrationUseCase, otp);
                throw null;
            }
        }) : this.WakelockPlusApi.FlutterError();
        int i4 = WakelockPlusApiCompanion + 85;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 391668875, new Object[]{str, EventType.ColorUtilsCompanion}, zzct.ColorUtils(), zzct.ColorUtils(), -391668874);
            return null;
        }
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 391668875, new Object[]{str, EventType.ColorUtilsCompanion}, zzct.ColorUtils(), zzct.ColorUtils(), -391668874);
        int i3 = 35 / 0;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        LOGGER.INSTANCE.logEvent(new AntifraudEvent((EventType) objArr[1], str));
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private int IsEnabledMessage(AntifraudAnalysisInputData antifraudAnalysisInputData) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(antifraudAnalysisInputData, "");
            String lowerCase = this.FlutterError.FlutterError().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            Intrinsics.areEqual(lowerCase, "xpempresas");
            throw null;
        }
        Intrinsics.checkNotNullParameter(antifraudAnalysisInputData, "");
        Intrinsics.checkNotNullExpressionValue(this.FlutterError.FlutterError().toLowerCase(Locale.ROOT), "");
        if (!Intrinsics.areEqual(r1, "xpempresas")) {
            String lowerCase2 = this.FlutterError.FlutterError().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
            if (!Intrinsics.areEqual(lowerCase2, "xpempresasbeta")) {
                int i3 = ToggleMessageCompanion + 45;
                WakelockPlusApiCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return antifraudAnalysisInputData.getProductId();
                }
                antifraudAnalysisInputData.getProductId();
                obj.hashCode();
                throw null;
            }
        }
        return 94;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SSEData sSEData = (SSEData) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(ToggleMessageCompanion(sSEData));
        }
        ToggleMessageCompanion(sSEData);
        throw null;
    }

    private void ColorUtils(AntifraudAnalysisInputData antifraudAnalysisInputData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisInputData, "");
        this.ColorUtilsCompanion = antifraudAnalysisInputData;
        int i4 = WakelockPlusApiCompanion + 99;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion(FacialBiometricsCallback facialBiometricsCallback) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsCallback, "");
        this.ColorUtils = facialBiometricsCallback;
        int i4 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final CompletableSource ColorUtilsCompanion(Function1 function1, Otp otp) {
        return (CompletableSource) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 2041656116, new Object[]{function1, otp}, zzct.ColorUtils(), zzct.ColorUtils(), -2041656114);
    }

    private final Completable ColorUtils(String str, String str2, AntifraudFlow antifraudFlow) {
        return (Completable) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1821117743, new Object[]{this, str, str2, antifraudFlow}, zzct.ColorUtils(), zzct.ColorUtils(), -1821117738);
    }

    private static final Unit ColorUtilsCompanion(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, Throwable th) {
        return (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1909208419, new Object[]{antifraudFacialBiometricsRegistrationUseCase, th}, zzct.ColorUtils(), zzct.ColorUtils(), -1909208411);
    }

    private static final Unit ColorUtils(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase) {
        return (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 907226751, new Object[]{antifraudFacialBiometricsRegistrationUseCase}, zzct.ColorUtils(), zzct.ColorUtils(), -907226745);
    }

    private final void IsEnabledMessage(FacialBiometricsResult facialBiometricsResult, SingleEmitter<AntifraudAnalysisResponse> singleEmitter) {
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1223670718, new Object[]{this, facialBiometricsResult, singleEmitter}, zzct.ColorUtils(), zzct.ColorUtils(), -1223670708);
    }

    private static void IsEnabledMessageCompanion(String str, EventType eventType) {
        IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 391668875, new Object[]{str, eventType}, zzct.ColorUtils(), zzct.ColorUtils(), -391668874);
    }

    private static final Unit ColorUtils(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, Otp otp) {
        return (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 335761386, new Object[]{antifraudFacialBiometricsRegistrationUseCase, otp}, zzct.ColorUtils(), zzct.ColorUtils(), -335761382);
    }

    public static /* synthetic */ Unit FlutterError(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 907226751, new Object[]{antifraudFacialBiometricsRegistrationUseCase}, zzct.ColorUtils(), zzct.ColorUtils(), -907226745);
        int i4 = WakelockPlusApiCompanion + 85;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Publisher ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        ToggleMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
            throw null;
        }
        Publisher publisherWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i3 = WakelockPlusApiCompanion + 45;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return publisherWakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ AntifraudAnalysisResponse ColorUtils(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudAnalysisResponse antifraudAnalysisResponseIsEnabledMessage = IsEnabledMessage(sSEData);
        int i4 = WakelockPlusApiCompanion + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antifraudAnalysisResponseIsEnabledMessage;
    }

    public static /* synthetic */ boolean Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zArtificialStackFrames = ArtificialStackFrames(function1, obj);
        int i4 = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zArtificialStackFrames;
    }

    public static /* synthetic */ Publisher FlutterError(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherColorUtils = ColorUtils(antifraudFacialBiometricsRegistrationUseCase, sSEData);
        int i4 = WakelockPlusApiCompanion + 7;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publisherColorUtils;
    }

    public static /* synthetic */ CompletableSource FlutterError(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, Otp otp) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(antifraudFacialBiometricsRegistrationUseCase, otp);
        int i4 = WakelockPlusApiCompanion + 69;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 1909208419, new Object[]{antifraudFacialBiometricsRegistrationUseCase, th}, zzct.ColorUtils(), zzct.ColorUtils(), -1909208411);
        int i4 = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Completable ColorUtils(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, AntifraudFlow antifraudFlow, String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(antifraudFacialBiometricsRegistrationUseCase, antifraudFlow, str, str2);
            throw null;
        }
        Completable completableColorUtilsCompanion = ColorUtilsCompanion(antifraudFacialBiometricsRegistrationUseCase, antifraudFlow, str, str2);
        int i3 = WakelockPlusApiCompanion + 11;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return completableColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessageCompanion(Function1 function1, Otp otp) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        CompletableSource completableSource = (CompletableSource) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 2041656116, new Object[]{function1, otp}, zzct.ColorUtils(), zzct.ColorUtils(), -2041656114);
        int i3 = WakelockPlusApiCompanion + 49;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return completableSource;
    }

    public static /* synthetic */ AntifraudAnalysisResponse IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        ToggleMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
            obj2.hashCode();
            throw null;
        }
        AntifraudAnalysisResponse antifraudAnalysisResponseWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i3 = WakelockPlusApiCompanion + 61;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return antifraudAnalysisResponseWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(antifraudFacialBiometricsRegistrationUseCase, singleEmitter);
        int i4 = ToggleMessageCompanion + 5;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
    }

    public static /* synthetic */ CompletableSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        int i4 = ToggleMessageCompanion + 105;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceWakelockPlusApiCodec;
    }

    public static /* synthetic */ CompletableSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = WakelockPlusApiCompanion + 53;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceWakelockPlusApi;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FacialBiometricsResult facialBiometricsResult, AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(facialBiometricsResult, antifraudEvent);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(facialBiometricsResult, antifraudEvent);
        int i3 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, Otp otp) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessageCompanion = i2 % 128;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = antifraudFacialBiometricsRegistrationUseCase;
            objArr[1] = otp;
            unit = (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 335761386, objArr, zzct.ColorUtils(), zzct.ColorUtils(), -335761382);
            int i3 = 60 / 0;
        } else {
            objArr[0] = antifraudFacialBiometricsRegistrationUseCase;
            objArr[1] = otp;
            unit = (Unit) IsEnabledMessage(zzct.ColorUtils(), zzct.ColorUtils(), 335761386, objArr, zzct.ColorUtils(), zzct.ColorUtils(), -335761382);
        }
        int i4 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return unit;
    }
}
