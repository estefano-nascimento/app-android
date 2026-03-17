package br.com.xpinc.mobile.facialbiometrics.signup.presentation;

import br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupAnalyticsImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupAnalytics;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;)V", "", "ColorUtils", "()V", "Messages_gKt", "ToggleMessage", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignupAnalyticsImpl implements SignupAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final FacialBiometricsAnalytics FlutterError;

    public SignupAnalyticsImpl(FacialBiometricsAnalytics facialBiometricsAnalytics) {
        this.FlutterError = facialBiometricsAnalytics;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        FacialBiometricsAnalytics facialBiometricsAnalytics = this.FlutterError;
        if (facialBiometricsAnalytics != null) {
            int i2 = ColorUtils + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricsAnalytics.DefaultImpls.ColorUtilsCompanion(facialBiometricsAnalytics, "SignupActivity", "[brand] - app - [is_logged] - [path] - biometria - confirmar identidade");
            if (i3 != 0) {
                throw null;
            }
            int i4 = ColorUtils + 103;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ColorUtils + 31;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics
    public final void Messages_gKt() {
        int i = 2 % 2;
        FacialBiometricsAnalytics facialBiometricsAnalytics = this.FlutterError;
        if (facialBiometricsAnalytics != null) {
            int i2 = ColorUtils + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            facialBiometricsAnalytics.FlutterError("app_[path]-biometria-confirmar-identidade_click_continuar", "continuar");
            if (i3 != 0) {
                throw null;
            }
            int i4 = IsEnabledMessageCompanion + 75;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics
    public final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsAnalytics facialBiometricsAnalytics = this.FlutterError;
        if (facialBiometricsAnalytics != null) {
            facialBiometricsAnalytics.FlutterError("app_[path]-biometria-analisando-identidade_click_ok", "ok");
            int i4 = ColorUtils + 95;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 / 2;
            }
        }
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        FacialBiometricsAnalytics facialBiometricsAnalytics = this.FlutterError;
        Object obj = null;
        if (facialBiometricsAnalytics != null) {
            int i2 = ColorUtils + 21;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                facialBiometricsAnalytics.ColorUtils("SignupActivity", "[brand] - app - [is_logged] - [path] - biometria - confirmar identidade", MapsKt.mapOf(TuplesKt.to("warning_message", "confirme_sua_identidade_por_seguranca_skip")));
                obj.hashCode();
                throw null;
            }
            facialBiometricsAnalytics.ColorUtils("SignupActivity", "[brand] - app - [is_logged] - [path] - biometria - confirmar identidade", MapsKt.mapOf(TuplesKt.to("warning_message", "confirme_sua_identidade_por_seguranca_skip")));
        }
        int i3 = ColorUtils + 13;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsAnalytics facialBiometricsAnalytics = this.FlutterError;
        if (facialBiometricsAnalytics != null) {
            facialBiometricsAnalytics.FlutterError("app_[path]-biometria-confirmar-identidade_click_continuar", "continuar");
        }
        int i4 = IsEnabledMessageCompanion + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FacialBiometricsAnalytics facialBiometricsAnalytics = this.FlutterError;
        if (facialBiometricsAnalytics != null) {
            facialBiometricsAnalytics.FlutterError("app_[path]-biometria-confirmar-identidade_click_confirmar-depois", "confirmar-depois");
            int i3 = IsEnabledMessageCompanion + 81;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics) = 
      (r1v4 br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics)
      (r1v9 br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics)
     binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalytics
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalyticsImpl.IsEnabledMessageCompanion
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalyticsImpl.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics r1 = r4.FlutterError
            r2 = 93
            int r2 = r2 / 0
            if (r1 == 0) goto L22
            goto L1b
        L17:
            br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics r1 = r4.FlutterError
            if (r1 == 0) goto L22
        L1b:
            java.lang.String r2 = "FaceTecSessionActivity"
            java.lang.String r3 = "[brand] - app - [is_logged] - [path] - biometria - inicio biometria"
            br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics.DefaultImpls.ColorUtilsCompanion(r1, r2, r3)
        L22:
            int r1 = br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalyticsImpl.ColorUtils
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalyticsImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L2e
            return
        L2e:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupAnalyticsImpl.FlutterError():void");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 59;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
