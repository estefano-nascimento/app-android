package br.com.xpinc.financecomponenents.biometric.base;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.mvp.R;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import com.dynatrace.android.agent.Global;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/base/BiometryAnalytics;", "Lbr/com/xpinc/financecomponenents/biometric/base/IBiometryAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", "FlutterError", "()V", "", "ColorUtils", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Ljava/lang/String;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometryAnalytics implements IBiometryAnalytics {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = i2 | i7 | (~i6);
        int i9 = ~i2;
        int i10 = (~(i6 | i7)) | (~(i7 | i9));
        int i11 = i4 + i2 + i + ((-92689393) * i3) + (1942122663 * i5);
        int i12 = i11 * i11;
        int i13 = (((-665130586) * i4) - 357761024) + ((-674687396) * i2) + (4778405 * i8) + (i9 * (-4778405)) + ((-4778405) * i10) + ((-669908992) * i) + ((-1056047104) * i3) + ((-742522880) * i5) + ((-592117760) * i12);
        int i14 = (i4 * 1048061654) + 1366922925 + (i2 * 1048062268) + (i8 * (-307)) + (i9 * StatusLine.HTTP_TEMP_REDIRECT) + (i10 * StatusLine.HTTP_TEMP_REDIRECT) + (i * 1048061961) + (i3 * 439444615) + (i5 * (-1279783457)) + (i12 * 173867008);
        if (i13 + (i14 * i14 * (-1898250240)) != 1) {
            return IsEnabledMessage(objArr);
        }
        BiometryAnalytics biometryAnalytics = (BiometryAnalytics) objArr[0];
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[1];
        int i15 = 2 % 2;
        int i16 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i16 % 128;
        int i17 = i16 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = IsEnabledMessageCompanion(biometryAnalytics, analyticsParams);
        int i18 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i18 % 128;
        int i19 = i18 % 2;
        return analyticsParamsIsEnabledMessageCompanion;
    }

    @Inject
    public BiometryAnalytics(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtilsCompanion = iAnalytics;
        this.IsEnabledMessage = Global.UNKNOWN;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/base/BiometryAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("biometry_v2");
            analyticsParams.FlutterError(str);
            analyticsParams.IsEnabledMessage("open_biometric");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("biometry_v2");
        analyticsParams.FlutterError(str);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("open_biometric");
        int i3 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 87 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.financecomponenents.biometric.base.IBiometryAnalytics
    public final void ColorUtilsCompanion(final FacialBiometricsResult p0) {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.financecomponenents.biometric.base.BiometryAnalytics$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    analyticsParamsIsEnabledMessage = BiometryAnalytics.IsEnabledMessage(this.ColorUtilsCompanion, p0, (AnalyticsImpl.AnalyticsParams) obj);
                    int i4 = 61 / 0;
                } else {
                    analyticsParamsIsEnabledMessage = BiometryAnalytics.IsEnabledMessage(this.ColorUtilsCompanion, p0, (AnalyticsImpl.AnalyticsParams) obj);
                }
                int i5 = IsEnabledMessage + 81;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParamsIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(BiometryAnalytics biometryAnalytics, FacialBiometricsResult facialBiometricsResult, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(biometryAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("biometry_v2");
        analyticsParams.FlutterError(biometryAnalytics.IsEnabledMessage);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(ColorUtils(facialBiometricsResult));
        int i4 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 42 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(String str, String str2, BiometryAnalytics biometryAnalytics, FacialBiometricsResult facialBiometricsResult, AnalyticsImpl.AnalyticsParams analyticsParams) {
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(biometryAnalytics, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError(str2);
            analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(ColorUtils(facialBiometricsResult));
            int i3 = 77 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(biometryAnalytics, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError(str2);
            analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(ColorUtils(facialBiometricsResult));
        }
        int i4 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.financecomponenents.biometric.base.IBiometryAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.ColorUtilsCompanion, new Function1() { // from class: br.com.xpinc.financecomponenents.biometric.base.BiometryAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return (AnalyticsImpl.AnalyticsParams) BiometryAnalytics.IsEnabledMessage(R.id.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (AnalyticsImpl.AnalyticsParams) obj}, 1219817571, R.id.ColorUtils(), -1219817570, R.id.ColorUtils(), R.id.ColorUtils());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(BiometryAnalytics biometryAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(biometryAnalytics, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils("biometry_v2");
            analyticsParams.FlutterError(biometryAnalytics.IsEnabledMessage);
            return analyticsParams.IsEnabledMessage("BiometryUnknownException");
        }
        Intrinsics.checkNotNullParameter(biometryAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("biometry_v2");
        analyticsParams.FlutterError(biometryAnalytics.IsEnabledMessage);
        analyticsParams.IsEnabledMessage("BiometryUnknownException");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtils(FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        if (facialBiometricsResult instanceof FacialBiometricsResult.BiometrySuccess) {
            double codId = ((FacialBiometricsResult.BiometrySuccess) facialBiometricsResult).getCodId();
            StringBuilder sb = new StringBuilder("BiometrySuccess (");
            sb.append(codId);
            sb.append(")");
            return sb.toString();
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.UserNotEligible) {
            return "UserNotEligible";
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.BiometryException) {
            Integer code = ((FacialBiometricsResult.BiometryException) facialBiometricsResult).getCode();
            StringBuilder sb2 = new StringBuilder("BiometryException (");
            sb2.append(code);
            sb2.append(")");
            return sb2.toString();
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.BiometryUnknownException) {
            int i2 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return "BiometryUnknownException";
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.ChallengeError.Failed) {
            double codeId = ((FacialBiometricsResult.ChallengeError.Failed) facialBiometricsResult).getCodeId();
            StringBuilder sb3 = new StringBuilder("ChallengeErrorFailed (");
            sb3.append(codeId);
            sb3.append(")");
            return sb3.toString();
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.ChallengeError.Blocked) {
            double codeId2 = ((FacialBiometricsResult.ChallengeError.Blocked) facialBiometricsResult).getCodeId();
            StringBuilder sb4 = new StringBuilder("ChallengeErrorBlocked (");
            sb4.append(codeId2);
            sb4.append(")");
            return sb4.toString();
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.UserCancelled.Signup) {
            return "UserCancelledSignup";
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.UserCancelled.RecognitionDetails) {
            int i4 = IsEnabledMessage + 57;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return "UserCancelledRecognitionDetails";
        }
        if (!(!(facialBiometricsResult instanceof FacialBiometricsResult.UserCancelled.Biometry))) {
            int i6 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return "UserCancelledBiometry";
            }
            throw null;
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.Camera.PermissionDenied) {
            int i7 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return "CameraPermissionDenied";
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.Camera.ValidationTimeout) {
            return "CameraValidationTimeout";
        }
        if (facialBiometricsResult instanceof FacialBiometricsResult.Camera.SkippedPictureError) {
            return "CameraSkippedPictureError";
        }
        if (!(!(facialBiometricsResult instanceof FacialBiometricsResult.Camera.CameraBindError))) {
            return "CameraCameraBindError";
        }
        if (!(facialBiometricsResult instanceof FacialBiometricsResult.Camera.ImageCaptureError)) {
            String strValueOf = String.valueOf(facialBiometricsResult);
            int i9 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return strValueOf;
        }
        int i11 = IsEnabledMessageCompanion + 83;
        int i12 = i11 % 128;
        IsEnabledMessage = i12;
        if (i11 % 2 != 0) {
            int i13 = 65 / 0;
        }
        int i14 = i12 + 99;
        IsEnabledMessageCompanion = i14 % 128;
        int i15 = i14 % 2;
        return "CameraImageCaptureError";
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) IsEnabledMessage(R.id.ColorUtils(), new Object[]{str, analyticsParams}, -1394867493, R.id.ColorUtils(), 1394867493, R.id.ColorUtils(), R.id.ColorUtils());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanion + 5;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(String str, String str2, BiometryAnalytics biometryAnalytics, FacialBiometricsResult facialBiometricsResult, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(str, str2, biometryAnalytics, facialBiometricsResult, analyticsParams);
        int i4 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParams2 = (AnalyticsImpl.AnalyticsParams) IsEnabledMessage(R.id.ColorUtils(), new Object[]{str, analyticsParams}, -1394867493, R.id.ColorUtils(), 1394867493, R.id.ColorUtils(), R.id.ColorUtils());
        int i4 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParams2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams FlutterError(BiometryAnalytics biometryAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        return (AnalyticsImpl.AnalyticsParams) IsEnabledMessage(R.id.ColorUtils(), new Object[]{biometryAnalytics, analyticsParams}, 1219817571, R.id.ColorUtils(), -1219817570, R.id.ColorUtils(), R.id.ColorUtils());
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(BiometryAnalytics biometryAnalytics, FacialBiometricsResult facialBiometricsResult, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(biometryAnalytics, facialBiometricsResult, analyticsParams);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(biometryAnalytics, facialBiometricsResult, analyticsParams);
        int i3 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsColorUtilsCompanion;
    }
}
