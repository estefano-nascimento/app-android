package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation;

import br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalyticsImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalytics;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;)V", "", "FlutterError", "()V", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RecognitionRouterAnalyticsImpl implements RecognitionRouterAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FacialBiometricsAnalytics FlutterError;

    public RecognitionRouterAnalyticsImpl(FacialBiometricsAnalytics facialBiometricsAnalytics) {
        this.FlutterError = facialBiometricsAnalytics;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        FacialBiometricsAnalytics facialBiometricsAnalytics = this.FlutterError;
        Object obj = null;
        if (facialBiometricsAnalytics != null) {
            int i2 = FlutterError + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricsAnalytics.DefaultImpls.ColorUtilsCompanion(facialBiometricsAnalytics, "RecognitionRouterActivity", "[brand] - app - [is_logged] - [path] - biometria - processando solicitacao");
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = FlutterError + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = IsEnabledMessage + 101;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FacialBiometricsAnalytics facialBiometricsAnalytics = this.FlutterError;
        if (facialBiometricsAnalytics != null) {
            int i4 = i3 + 65;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            FacialBiometricsAnalytics.DefaultImpls.ColorUtilsCompanion(facialBiometricsAnalytics, "OtpDialog", "[brand] - app - [is_logged] - [path] - biometria - validacao token");
            if (i5 != 0) {
                int i6 = 11 / 0;
            }
        }
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        FacialBiometricsAnalytics facialBiometricsAnalytics = this.FlutterError;
        if (facialBiometricsAnalytics != null) {
            int i5 = i3 + 65;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            FacialBiometricsAnalytics.DefaultImpls.ColorUtilsCompanion(facialBiometricsAnalytics, "FaceTecSessionActivity", "[brand] - app - [is_logged] - [path] - biometria - inicio biometria");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 11;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
