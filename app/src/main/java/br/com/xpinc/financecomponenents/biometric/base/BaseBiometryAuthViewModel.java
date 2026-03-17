package br.com.xpinc.financecomponenents.biometric.base;

import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\r¢\u0006\u0004\b\u0005\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u000f8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0005\u0010\u0011R\"\u0010\u0014\u001a\u00020\u00138\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "p0", "", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometryException;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometryException;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "", "(Ljava/lang/Throwable;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/biometric/base/IBiometryAnalytics;", "bioAnalytics", "Lbr/com/xpinc/financecomponenents/biometric/base/IBiometryAnalytics;", "getBioAnalytics", "()Lbr/com/xpinc/financecomponenents/biometric/base/IBiometryAnalytics;", "setBioAnalytics", "(Lbr/com/xpinc/financecomponenents/biometric/base/IBiometryAnalytics;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseBiometryAuthViewModel extends BaseViewModel {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IReporter ColorUtils;

    @Inject
    public IBiometryAnalytics bioAnalytics;

    public final IBiometryAnalytics getBioAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        IBiometryAnalytics iBiometryAnalytics = this.bioAnalytics;
        if (iBiometryAnalytics != null) {
            int i4 = i3 + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iBiometryAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i6 = IsEnabledMessageCompanion + 59;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    public final void FlutterError(FacialBiometricsResult p0) {
        int i = 2 % 2;
        if (p0 == null) {
            getBioAnalytics().FlutterError();
            ColorUtilsCompanion("logException is null");
            return;
        }
        getBioAnalytics().ColorUtilsCompanion(p0);
        if (!(!(p0 instanceof FacialBiometricsResult.BiometrySuccess))) {
            FacialBiometricsResult.BiometrySuccess biometrySuccess = (FacialBiometricsResult.BiometrySuccess) p0;
            biometrySuccess.getCodId();
            biometrySuccess.getTransactionId();
            return;
        }
        if (p0 instanceof FacialBiometricsResult.UserNotEligible) {
            ColorUtilsCompanion("FacialBiometricsResult.UserNotEligible");
            return;
        }
        Object obj = null;
        if (p0 instanceof FacialBiometricsResult.BiometryException) {
            IsEnabledMessage((FacialBiometricsResult.BiometryException) p0);
            int i2 = ColorUtils + 25;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        if (p0 instanceof FacialBiometricsResult.BiometryUnknownException) {
            ColorUtilsCompanion("FacialBiometricsResult.BiometryUnknownException");
            return;
        }
        if (p0 instanceof FacialBiometricsResult.ChallengeError.Failed) {
            ColorUtilsCompanion("FacialBiometricsResult.ChallengeError.Failed");
            FacialBiometricsResult.ChallengeError.Failed failed = (FacialBiometricsResult.ChallengeError.Failed) p0;
            failed.getCodeId();
            failed.getTransactionId();
            return;
        }
        if (p0 instanceof FacialBiometricsResult.ChallengeError.Blocked) {
            ColorUtilsCompanion("FacialBiometricsResult.ChallengeError.Blocked");
            FacialBiometricsResult.ChallengeError.Blocked blocked = (FacialBiometricsResult.ChallengeError.Blocked) p0;
            blocked.getCodeId();
            blocked.getTransactionId();
            return;
        }
        if (Intrinsics.areEqual(p0, FacialBiometricsResult.Camera.PermissionDenied.INSTANCE)) {
            ColorUtilsCompanion("FacialBiometricsResult.Camera.PermissionDenied");
            return;
        }
        if (Intrinsics.areEqual(p0, FacialBiometricsResult.Camera.ValidationTimeout.INSTANCE)) {
            int i3 = ColorUtils + 81;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            ColorUtilsCompanion("FacialBiometricsResult.Camera.ValidationTimeout");
            int i5 = ColorUtils + 77;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        if (Intrinsics.areEqual(p0, FacialBiometricsResult.Camera.SkippedPictureError.INSTANCE)) {
            ColorUtilsCompanion("FacialBiometricsResult.Camera.SkippedPictureError");
            return;
        }
        if (p0 instanceof FacialBiometricsResult.Camera.CameraBindError) {
            ColorUtilsCompanion("FacialBiometricsResult.Camera.CameraBindError");
            return;
        }
        if (p0 instanceof FacialBiometricsResult.Camera.ImageCaptureError) {
            ColorUtilsCompanion("FacialBiometricsResult.Camera.ImageCaptureError");
            return;
        }
        if (Intrinsics.areEqual(p0, FacialBiometricsResult.UserCancelled.Signup.INSTANCE)) {
            return;
        }
        int i7 = IsEnabledMessageCompanion + 71;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            Intrinsics.areEqual(p0, FacialBiometricsResult.UserCancelled.RecognitionDetails.INSTANCE);
            obj.hashCode();
            throw null;
        }
        if (Intrinsics.areEqual(p0, FacialBiometricsResult.UserCancelled.RecognitionDetails.INSTANCE) || Intrinsics.areEqual(p0, FacialBiometricsResult.UserCancelled.Biometry.INSTANCE) || (p0 instanceof FacialBiometricsResult.UserCancelled)) {
            return;
        }
        ColorUtilsCompanion(p0.toString());
    }

    private final void IsEnabledMessage(FacialBiometricsResult.BiometryException p0) {
        int i = 2 % 2;
        IReporter iReporterFlutterError = FlutterError();
        String cause = p0.getCause();
        Integer code = p0.getCode();
        StringBuilder sb = new StringBuilder("TransactionAuthError: ");
        sb.append(cause);
        sb.append(" code: ");
        sb.append(code);
        iReporterFlutterError.FlutterError(new Exception(sb.toString()));
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 40 / 0;
        }
    }

    private final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        IReporter iReporterFlutterError = FlutterError();
        StringBuilder sb = new StringBuilder("TransactionAuthError: ");
        sb.append(p0);
        iReporterFlutterError.FlutterError(new Exception(sb.toString()));
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void FlutterError(Throwable p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FlutterError().FlutterError(p0);
        int i4 = ColorUtils + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBioAnalytics(IBiometryAnalytics iBiometryAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iBiometryAnalytics, "");
        this.bioAnalytics = iBiometryAnalytics;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IReporter FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        IReporter iReporter = this.ColorUtils;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return iReporter;
    }
}
