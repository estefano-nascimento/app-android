package br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates;

import androidx.view.LiveData;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.network.RequestResult;
import br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum;
import br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor;
import br.com.xpinc.mobile.facialbiometrics.signup.domain.models.SignupResponseVO;
import br.com.xpinc.riskgenius.library.R;
import com.dynatrace.android.agent.Global;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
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
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\fJA\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0016JC\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t0\u00182\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u001aH\u0002¢\u0006\u0004\b\n\u0010\u001bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\n\u0010\u001dR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0011\u0010\"\u001a\u00020!8\u0006¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010$\u001a\u0004\u0018\u00010\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b$\u0010%R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0&8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b\u0013\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0)8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010*"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegateImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegate;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "p1", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;)V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", "()V", "", "p2", "p3", "p4", "Lcom/facetec/sdk/FaceTecFaceScanResultCallback;", "p5", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facetec/sdk/FaceTecFaceScanResultCallback;)V", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserStatusReasonEnum;", "Lkotlin/Function1;", "", "Lkotlin/Function0;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserStatusReasonEnum;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/models/SignupResponseVO;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/models/SignupResponseVO;)V", "Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "Lio/reactivex/disposables/CompositeDisposable;", "ColorUtils", "Lio/reactivex/disposables/CompositeDisposable;", "IsEnabledMessageCompanion", "Lcom/facetec/sdk/FaceTecFaceScanResultCallback;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "WakelockPlusApi", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignUpAfterFacialBiometricCollectionDelegateImpl implements SignUpAfterFacialBiometricCollectionDelegate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final CompositeDisposable ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SignupInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AppSchedulers FlutterError;
    public FaceTecFaceScanResultCallback IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~((~i5) | i7 | i3);
        int i9 = ~i3;
        int i10 = (~(i7 | i5)) | (~(i7 | i9)) | (~(i9 | i5));
        int i11 = (~(i9 | i)) | i5;
        int i12 = i + i5 + i2 + ((-946781377) * i6) + ((-59450693) * i4);
        int i13 = i12 * i12;
        int i14 = (((-143250568) * i) - 346488832) + (357422218 * i5) + (i8 * (-1897147255)) + ((-1897147255) * i10) + (1897147255 * i11) + ((-2040397824) * i2) + ((-1205993472) * i6) + ((-1651113984) * i4) + ((-884408320) * i13);
        int i15 = ((i * 358501064) - 1042343473) + (i5 * 358500518) + (i8 * (-273)) + (i10 * (-273)) + (i11 * 273) + (i2 * 358500791) + (i6 * (-249165559)) + (i4 * 1905372845) + (i13 * 573505536);
        switch (i14 + (i15 * i15 * (-553189376))) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl = (SignUpAfterFacialBiometricCollectionDelegateImpl) objArr[0];
                FacialBiometricsResult facialBiometricsResult = (FacialBiometricsResult) objArr[1];
                int i16 = 2 % 2;
                int i17 = ToggleMessageCompanion + 91;
                ToggleMessage = i17 % 128;
                int i18 = i17 % 2;
                Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl, "");
                Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
                signUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(facialBiometricsResult);
                Unit unit = Unit.INSTANCE;
                int i19 = ToggleMessage + 5;
                ToggleMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                return unit;
            case 3:
                return FlutterError(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl2 = (SignUpAfterFacialBiometricCollectionDelegateImpl) objArr[0];
                int i21 = 2 % 2;
                int i22 = ToggleMessage + 15;
                ToggleMessageCompanion = i22 % 128;
                int i23 = i22 % 2;
                Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl2, "");
                SignupInteractor signupInteractor = signUpAfterFacialBiometricCollectionDelegateImpl2.IsEnabledMessage;
                Intrinsics.checkNotNull(signupInteractor);
                int i24 = ToggleMessage + 73;
                ToggleMessageCompanion = i24 % 128;
                int i25 = i24 % 2;
                return signupInteractor;
            case 8:
                return WakelockPlusApi(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public SignUpAfterFacialBiometricCollectionDelegateImpl(SignupInteractor signupInteractor, AppSchedulers appSchedulers) {
        Intrinsics.checkNotNullParameter(appSchedulers, "");
        this.IsEnabledMessage = signupInteractor;
        this.FlutterError = appSchedulers;
        this.ColorUtils = new CompositeDisposable();
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 57;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtils();
                }
                SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtils();
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegateImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ToggleMessage + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    private final SingleLiveEvent<FacialBiometricsResult> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<FacialBiometricsResult> singleLiveEvent = (SingleLiveEvent) this.ColorUtilsCompanion.getValue();
        int i4 = ToggleMessageCompanion + 103;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegate
    public final LiveData<FacialBiometricsResult> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<FacialBiometricsResult> singleLiveEventFlutterError = FlutterError();
        int i3 = ToggleMessageCompanion + 71;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return singleLiveEventFlutterError;
        }
        throw null;
    }

    private void ColorUtilsCompanion(FacialBiometricsResult p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FlutterError().setValue(p0);
        int i4 = ToggleMessageCompanion + 1;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegate
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = this.IsEnabledMessageCompanion;
        if (faceTecFaceScanResultCallback != null) {
            int i2 = ToggleMessage + 17;
            ToggleMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            if (faceTecFaceScanResultCallback != null) {
                faceTecFaceScanResultCallback.cancel();
            }
            this.IsEnabledMessageCompanion = null;
        }
        this.ColorUtils.dispose();
        int i3 = ToggleMessage + 51;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final SignupInteractor Messages_gKt(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl, "");
        SignupInteractor signupInteractor = signUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessage;
        Intrinsics.checkNotNull(signupInteractor);
        int i4 = ToggleMessageCompanion + 75;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return signupInteractor;
        }
        throw null;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(String str, String str2, String str3, String str4, String str5, SignupInteractor signupInteractor) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(signupInteractor, "");
        Single<RequestResult<SignupResponseVO>> singleFlutterError = signupInteractor.FlutterError(str, str2, str3, str4, str5);
        int i4 = ToggleMessageCompanion + 109;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleFlutterError;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl = (SignUpAfterFacialBiometricCollectionDelegateImpl) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String message = th.getMessage();
        StringBuilder sb = new StringBuilder("[SignupViewModel][signupFlow][registerActionOnRemote] Erro: ");
        sb.append(th);
        sb.append(" Mensagem: ");
        sb.append(message);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = signUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessageCompanion;
        if (faceTecFaceScanResultCallback != null) {
            int i2 = ToggleMessageCompanion + 123;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            faceTecFaceScanResultCallback.uploadProgress(0.7f);
            int i4 = ToggleMessageCompanion + 79;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][signupFlow][registerActionOnRemote] Upload progress - 3");
        signUpAfterFacialBiometricCollectionDelegateImpl.FlutterError().setValue(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit ToggleMessageCompanion(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][signupFlow][registerActionOnRemote] Complete");
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = signUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessageCompanion;
        if (faceTecFaceScanResultCallback != null) {
            int i2 = ToggleMessageCompanion + 107;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                faceTecFaceScanResultCallback.uploadProgress(0.7f);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            faceTecFaceScanResultCallback.uploadProgress(0.7f);
            int i3 = ToggleMessage + 123;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][signupFlow][registerActionOnRemote] Upload progress - 2");
        signUpAfterFacialBiometricCollectionDelegateImpl.FlutterError().setValue(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessageCompanion(final SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String message = th.getMessage();
        StringBuilder sb = new StringBuilder("[SignupViewModel][signupFlow] Erro: ");
        sb.append(th);
        sb.append(" Mensagem: ");
        sb.append(message);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        signUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(UserStatusReasonEnum.DEVICE_FAILURES_BY_FACIAL_BIOMETRICS_SDK, th.getMessage(), new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtils, (Throwable) obj};
                Unit unit = (Unit) SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(-1293238749, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1293238752, R.drawable.ColorUtils(), objArr);
                int i5 = ColorUtilsCompanion + 87;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }, new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    SignUpAfterFacialBiometricCollectionDelegateImpl.FlutterError(this.IsEnabledMessage);
                    throw null;
                }
                Unit unitFlutterError = SignUpAfterFacialBiometricCollectionDelegateImpl.FlutterError(this.IsEnabledMessage);
                int i4 = IsEnabledMessageCompanion + 75;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 24 / 0;
                }
                return unitFlutterError;
            }
        });
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl, RequestResult requestResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[SignupViewModel][signupFlow] Sucesso: ");
        sb.append(requestResult);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        if (!(!(requestResult instanceof RequestResult.Success))) {
            int i2 = ToggleMessage + 19;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                signUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion((SignupResponseVO) ((RequestResult.Success) requestResult).ColorUtils());
                throw null;
            }
            signUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion((SignupResponseVO) ((RequestResult.Success) requestResult).ColorUtils());
            int i3 = ToggleMessage + 37;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (!(requestResult instanceof RequestResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = ToggleMessage + 101;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            signUpAfterFacialBiometricCollectionDelegateImpl.FlutterError().setValue(((RequestResult.Error) requestResult).IsEnabledMessageCompanion());
        }
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegate
    public final void FlutterError(final String p0, final String p1, final String p2, final String p3, final String p4, FaceTecFaceScanResultCallback p5) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[SignupViewModel][signupFlow] faceScan: ");
        sb.append(p0);
        sb.append("\nauditTrailImage: ");
        sb.append(p1);
        sb.append("\nlowQuality:");
        sb.append(p2);
        sb.append("\nantifraudID: ");
        sb.append(p3);
        sb.append("\nproductAggregateId: ");
        sb.append(p4);
        sb.append(Global.NEWLINE);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        this.IsEnabledMessageCompanion = p5;
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][signupFlow] Callback setado");
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = this.IsEnabledMessageCompanion;
        if (faceTecFaceScanResultCallback != null) {
            int i2 = ToggleMessage + 29;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                faceTecFaceScanResultCallback.uploadProgress(0.5f);
                int i3 = 65 / 0;
            } else {
                faceTecFaceScanResultCallback.uploadProgress(0.5f);
            }
            int i4 = ToggleMessage + 33;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        FacialBiometricsSDK facialBiometricsSDK3 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][signupFlow] Upload progress - 1");
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i6 = 2 % 2;
                int i7 = FlutterError + 107;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                SignupInteractor signupInteractorColorUtils = SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtils(this.IsEnabledMessageCompanion);
                int i9 = ColorUtilsCompanion + 69;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return signupInteractorColorUtils;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda7
            private static int ToggleMessageCompanion = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = WakelockPlusApiCompanion + 17;
                ToggleMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                SingleSource singleSourceIsEnabledMessage = SignUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessage(p0, p1, p2, p3, p4, (SignupInteractor) obj);
                int i9 = ToggleMessageCompanion + 109;
                WakelockPlusApiCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 36 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        };
        Single singleObserveOn = singleFromCallable.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                SingleSource singleSourceFlutterError;
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 89;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    singleSourceFlutterError = SignUpAfterFacialBiometricCollectionDelegateImpl.FlutterError(function1, obj);
                    int i8 = 16 / 0;
                } else {
                    singleSourceFlutterError = SignUpAfterFacialBiometricCollectionDelegateImpl.FlutterError(function1, obj);
                }
                int i9 = IsEnabledMessageCompanion + 29;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return singleSourceFlutterError;
            }
        }).subscribeOn(this.FlutterError.ColorUtilsCompanion()).observeOn(this.FlutterError.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 107;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Object[] objArr = {this.IsEnabledMessageCompanion, (Throwable) obj};
                Unit unit = (Unit) SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(-1021636935, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1021636943, R.drawable.ColorUtils(), objArr);
                int i9 = ColorUtils + 17;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return unit;
            }
        }, new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i6 = 2 % 2;
                int i7 = ColorUtils + 91;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    unitIsEnabledMessage = SignUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessage(this.ColorUtilsCompanion, (RequestResult) obj);
                    int i8 = 92 / 0;
                } else {
                    unitIsEnabledMessage = SignUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessage(this.ColorUtilsCompanion, (RequestResult) obj);
                }
                int i9 = IsEnabledMessage + 61;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                return unitIsEnabledMessage;
            }
        }), this.ColorUtils);
    }

    private static final SignupInteractor WakelockPlusApi(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl, "");
        SignupInteractor signupInteractor = signUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessage;
        Intrinsics.checkNotNull(signupInteractor);
        int i4 = ToggleMessageCompanion + 5;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return signupInteractor;
    }

    private static final CompletableSource IsEnabledMessage(UserActivity userActivity, SignupInteractor signupInteractor) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(userActivity, "");
        Intrinsics.checkNotNullParameter(signupInteractor, "");
        Completable completableColorUtilsCompanion = signupInteractor.ColorUtilsCompanion(userActivity);
        int i4 = ToggleMessage + 101;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableColorUtilsCompanion;
    }

    private static final CompletableSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = ToggleMessage + 59;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSource;
    }

    private static final Unit FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(th, "");
        int i3 = 37 / 0;
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegate
    public final void FlutterError(final UserActivity p0, final FacialBiometricsResult p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SignupInteractor signupInteractorIsEnabledMessage = SignUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessage(this.FlutterError);
                int i5 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return signupInteractorIsEnabledMessage;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda17
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {p0, (SignupInteractor) obj};
                CompletableSource completableSource = (CompletableSource) SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(-1742889411, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1742889417, R.drawable.ColorUtils(), objArr);
                int i5 = FlutterError + 91;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 33 / 0;
                }
                return completableSource;
            }
        };
        Completable completableObserveOn = singleFromCallable.flatMapCompletable(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda18
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceColorUtilsCompanion = SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessage + 107;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceColorUtilsCompanion;
            }
        }).subscribeOn(this.FlutterError.ColorUtilsCompanion()).observeOn(this.FlutterError.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(completableObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(completableObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 17;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = SignUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessage((Throwable) obj);
                int i5 = FlutterError + 91;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, (Function0<Unit>) new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.ColorUtils, p1};
                    return (Unit) SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(-443177979, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 443177980, R.drawable.ColorUtils(), objArr);
                }
                Object[] objArr2 = {this.ColorUtils, p1};
                int i4 = 33 / 0;
                return (Unit) SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(-443177979, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 443177980, R.drawable.ColorUtils(), objArr2);
            }
        }), this.ColorUtils);
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final CompletableSource FlutterError(UserActivity userActivity, SignupInteractor signupInteractor) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(userActivity, "");
        Intrinsics.checkNotNullParameter(signupInteractor, "");
        Completable completableColorUtilsCompanion = signupInteractor.ColorUtilsCompanion(userActivity);
        int i4 = ToggleMessageCompanion + 121;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return completableColorUtilsCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (CompletableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(Function1 function1, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(th, "");
            function1.invoke(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(th, "");
        function1.invoke(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion(UserStatusReasonEnum p0, String p1, final Function1<? super Throwable, Unit> p2, final Function0<Unit> p3) {
        int i = 2 % 2;
        final UserActivity userActivity = new UserActivity(p0.name(), p1);
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl = this.ColorUtils;
                if (i4 != 0) {
                    return SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(signUpAfterFacialBiometricCollectionDelegateImpl);
                }
                SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(signUpAfterFacialBiometricCollectionDelegateImpl);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda12
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceIsEnabledMessageCompanion = SignUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessageCompanion(userActivity, (SignupInteractor) obj);
                int i5 = FlutterError + 103;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceIsEnabledMessageCompanion;
            }
        };
        Completable completableObserveOn = singleFromCallable.flatMapCompletable(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda13
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceColorUtils = SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtils(function1, obj);
                int i5 = IsEnabledMessage + 117;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceColorUtils;
            }
        }).subscribeOn(this.FlutterError.ColorUtilsCompanion()).observeOn(this.FlutterError.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(completableObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(completableObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 41;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = p2;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtils(function12, th);
                }
                SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtils(function12, th);
                throw null;
            }
        }, (Function0<Unit>) new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = SignUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessage(p3);
                int i5 = ColorUtils + 99;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        }), this.ColorUtils);
        int i2 = ToggleMessage + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(SignupResponseVO p0) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[SignupViewModel][handleSignupResponse] response: ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        if (!p0.getWasProcessed()) {
            FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][handleSignupResponse] FacialBiometricsResult.BiometryUnknownException");
            ColorUtilsCompanion(UserStatusReasonEnum.DEVICE_FAILURES_BY_FACETEC_SDK, "FacetecScanResult 'WasProcessed' false", new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda4
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 75;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitColorUtils = SignUpAfterFacialBiometricCollectionDelegateImpl.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
                    int i5 = ColorUtilsCompanion + 77;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    return unitColorUtils;
                }
            }, new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl$$ExternalSyntheticLambda5
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 89;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitIsEnabledMessageCompanion = SignUpAfterFacialBiometricCollectionDelegateImpl.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                    int i5 = ColorUtilsCompanion + 19;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    return unitIsEnabledMessageCompanion;
                }
            });
            return;
        }
        int i2 = ToggleMessageCompanion + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = this.IsEnabledMessageCompanion;
        if (faceTecFaceScanResultCallback != null) {
            faceTecFaceScanResultCallback.uploadProgress(0.7f);
        }
        FacialBiometricsSDK facialBiometricsSDK3 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][handleSignupResponse] uploadProgress - 3");
        String scanResultBlob = p0.getScanResultBlob();
        if (scanResultBlob == null) {
            FacialBiometricsSDK facialBiometricsSDK4 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][handleSignupResponse] emptyBlob");
            ColorUtilsCompanion(new FacialBiometricsResult.BiometrySuccess(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 3, null));
            return;
        }
        FacialBiometricsSDK facialBiometricsSDK5 = FacialBiometricsSDK.FlutterError;
        StringBuilder sb2 = new StringBuilder("[SignupViewModel][handleSignupResponse] proceedToNextStep com blob: ");
        sb2.append(scanResultBlob);
        FacialBiometricsSDK.ColorUtilsCompanion(sb2.toString());
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback2 = this.IsEnabledMessageCompanion;
        Boolean boolValueOf = null;
        if (faceTecFaceScanResultCallback2 != null) {
            int i4 = ToggleMessageCompanion + 29;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                Boolean.valueOf(faceTecFaceScanResultCallback2.proceedToNextStep(p0.getScanResultBlob()));
                throw null;
            }
            boolValueOf = Boolean.valueOf(faceTecFaceScanResultCallback2.proceedToNextStep(p0.getScanResultBlob()));
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            FacialBiometricsSDK facialBiometricsSDK6 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][checkSuccess] FacialBiometricsResult.BiometrySuccess");
            ColorUtilsCompanion(new FacialBiometricsResult.BiometrySuccess(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 3, null));
            int i5 = ToggleMessageCompanion + 23;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private static final Unit IsEnabledMessage(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String message = th.getMessage();
        StringBuilder sb = new StringBuilder("[SignupViewModel][handleSignupResponse][registerActionOnRemote] Erro: ");
        sb.append(th);
        sb.append(" Mensagem: ");
        sb.append(message);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        signUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApiCompanion(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl, "");
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][handleSignupResponse][registerActionOnRemote] Complete");
            signUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(signUpAfterFacialBiometricCollectionDelegateImpl, "");
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupViewModel][handleSignupResponse][registerActionOnRemote] Complete");
        signUpAfterFacialBiometricCollectionDelegateImpl.ColorUtilsCompanion(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
        int i3 = 84 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl = (SignUpAfterFacialBiometricCollectionDelegateImpl) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(signUpAfterFacialBiometricCollectionDelegateImpl, th);
        int i4 = ToggleMessageCompanion + 101;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        UserActivity userActivity = (UserActivity) objArr[0];
        SignupInteractor signupInteractor = (SignupInteractor) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(userActivity, signupInteractor);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CompletableSource completableSourceIsEnabledMessage = IsEnabledMessage(userActivity, signupInteractor);
        int i3 = ToggleMessage + 87;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return completableSourceIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl = (SignUpAfterFacialBiometricCollectionDelegateImpl) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = R.drawable.ColorUtils();
        Unit unit = (Unit) ColorUtilsCompanion(1545842024, R.drawable.ColorUtils(), iColorUtils, R.drawable.ColorUtils(), -1545842024, R.drawable.ColorUtils(), new Object[]{signUpAfterFacialBiometricCollectionDelegateImpl, th});
        int i4 = ToggleMessageCompanion + 25;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl = (SignUpAfterFacialBiometricCollectionDelegateImpl) objArr[0];
        FacialBiometricsResult facialBiometricsResult = (FacialBiometricsResult) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = R.drawable.ColorUtils();
        Unit unit = (Unit) ColorUtilsCompanion(-2123769848, R.drawable.ColorUtils(), iColorUtils, R.drawable.ColorUtils(), 2123769850, R.drawable.ColorUtils(), new Object[]{signUpAfterFacialBiometricCollectionDelegateImpl, facialBiometricsResult});
        int i4 = ToggleMessageCompanion + 11;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ToggleMessageCompanion(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl, Throwable th) {
        Object[] objArr = {signUpAfterFacialBiometricCollectionDelegateImpl, th};
        return (Unit) ColorUtilsCompanion(1545842024, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1545842024, R.drawable.ColorUtils(), objArr);
    }

    private static final CompletableSource IsEnabledMessage(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (CompletableSource) ColorUtilsCompanion(713432892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -713432887, R.drawable.ColorUtils(), objArr);
    }

    private static final SignupInteractor ToggleMessage(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl) {
        Object[] objArr = {signUpAfterFacialBiometricCollectionDelegateImpl};
        return (SignupInteractor) ColorUtilsCompanion(1402321605, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1402321598, R.drawable.ColorUtils(), objArr);
    }

    private static final Unit FlutterError(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl, FacialBiometricsResult facialBiometricsResult) {
        Object[] objArr = {signUpAfterFacialBiometricCollectionDelegateImpl, facialBiometricsResult};
        return (Unit) ColorUtilsCompanion(-2123769848, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 2123769850, R.drawable.ColorUtils(), objArr);
    }

    private static final SingleLiveEvent IsEnabledMessageCompanion() {
        int iColorUtils = R.drawable.ColorUtils();
        int iColorUtils2 = R.drawable.ColorUtils();
        int iColorUtils3 = R.drawable.ColorUtils();
        return (SingleLiveEvent) ColorUtilsCompanion(-903128492, iColorUtils2, iColorUtils, R.drawable.ColorUtils(), 903128496, iColorUtils3, new Object[0]);
    }

    static {
        int i = WakelockPlusApiCompanion + 7;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit ColorUtils(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(signUpAfterFacialBiometricCollectionDelegateImpl, th);
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        int i5 = ToggleMessage + 121;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanion(signUpAfterFacialBiometricCollectionDelegateImpl);
        }
        WakelockPlusApiCompanion(signUpAfterFacialBiometricCollectionDelegateImpl);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl, Throwable th) {
        Object[] objArr = {signUpAfterFacialBiometricCollectionDelegateImpl, th};
        return (Unit) ColorUtilsCompanion(-1021636935, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1021636943, R.drawable.ColorUtils(), objArr);
    }

    public static /* synthetic */ SignupInteractor IsEnabledMessage(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApi(signUpAfterFacialBiometricCollectionDelegateImpl);
            throw null;
        }
        SignupInteractor signupInteractorWakelockPlusApi = WakelockPlusApi(signUpAfterFacialBiometricCollectionDelegateImpl);
        int i3 = ToggleMessageCompanion + 9;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return signupInteractorWakelockPlusApi;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl, FacialBiometricsResult facialBiometricsResult) {
        Object[] objArr = {signUpAfterFacialBiometricCollectionDelegateImpl, facialBiometricsResult};
        return (Unit) ColorUtilsCompanion(-443177979, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 443177980, R.drawable.ColorUtils(), objArr);
    }

    public static /* synthetic */ Unit IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(function0);
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ SignupInteractor ColorUtils(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SignupInteractor signupInteractorMessages_gKt = Messages_gKt(signUpAfterFacialBiometricCollectionDelegateImpl);
        int i4 = ToggleMessage + 89;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return signupInteractorMessages_gKt;
    }

    public static /* synthetic */ CompletableSource ColorUtils(UserActivity userActivity, SignupInteractor signupInteractor) {
        Object[] objArr = {userActivity, signupInteractor};
        return (CompletableSource) ColorUtilsCompanion(-1742889411, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1742889417, R.drawable.ColorUtils(), objArr);
    }

    public static /* synthetic */ CompletableSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {function1, obj};
            return (CompletableSource) ColorUtilsCompanion(713432892, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), -713432887, R.drawable.ColorUtils(), objArr);
        }
        int iColorUtils = R.drawable.ColorUtils();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(signUpAfterFacialBiometricCollectionDelegateImpl);
        int i4 = ToggleMessage + 121;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl, Throwable th) {
        Object[] objArr = {signUpAfterFacialBiometricCollectionDelegateImpl, th};
        return (Unit) ColorUtilsCompanion(-1293238749, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1293238752, R.drawable.ColorUtils(), objArr);
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApi(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i3 = ToggleMessageCompanion + 117;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceWakelockPlusApi;
    }

    public static /* synthetic */ Unit ColorUtils(Function1 function1, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, th);
        int i4 = ToggleMessage + 67;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl, RequestResult requestResult) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(signUpAfterFacialBiometricCollectionDelegateImpl, requestResult);
        int i4 = ToggleMessageCompanion + 117;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(String str, String str2, String str3, String str4, String str5, SignupInteractor signupInteractor) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, str3, str4, str5, signupInteractor);
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(th);
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = R.drawable.ColorUtils();
            int iColorUtils2 = R.drawable.ColorUtils();
            int iColorUtils3 = R.drawable.ColorUtils();
            return (SingleLiveEvent) ColorUtilsCompanion(-903128492, iColorUtils2, iColorUtils, R.drawable.ColorUtils(), 903128496, iColorUtils3, new Object[0]);
        }
        int iColorUtils4 = R.drawable.ColorUtils();
        int iColorUtils5 = R.drawable.ColorUtils();
        int iColorUtils6 = R.drawable.ColorUtils();
        int i3 = 87 / 0;
        return (SingleLiveEvent) ColorUtilsCompanion(-903128492, iColorUtils5, iColorUtils4, R.drawable.ColorUtils(), 903128496, iColorUtils6, new Object[0]);
    }

    public static /* synthetic */ SignupInteractor ColorUtilsCompanion(SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = R.drawable.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iColorUtils2 = R.drawable.ColorUtils();
        SignupInteractor signupInteractor = (SignupInteractor) ColorUtilsCompanion(1402321605, R.drawable.ColorUtils(), iColorUtils2, R.drawable.ColorUtils(), -1402321598, R.drawable.ColorUtils(), new Object[]{signUpAfterFacialBiometricCollectionDelegateImpl});
        int i3 = ToggleMessageCompanion + 3;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return signupInteractor;
    }

    public static /* synthetic */ CompletableSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        int i5 = ToggleMessage + 99;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return completableSourceIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessageCompanion(UserActivity userActivity, SignupInteractor signupInteractor) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(userActivity, signupInteractor);
            obj.hashCode();
            throw null;
        }
        CompletableSource completableSourceFlutterError = FlutterError(userActivity, signupInteractor);
        int i3 = ToggleMessageCompanion + 75;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return completableSourceFlutterError;
        }
        obj.hashCode();
        throw null;
    }
}
