package br.com.xpinc.mobile.facialbiometrics.signup.presentation;

import br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/PreSignupAnalyticsImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/PreSignupAnalytics;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;)V", "FlutterError", "Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreSignupAnalyticsImpl implements PreSignupAnalytics {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FacialBiometricsAnalytics ColorUtilsCompanion;

    public PreSignupAnalyticsImpl(FacialBiometricsAnalytics facialBiometricsAnalytics) {
        this.ColorUtilsCompanion = facialBiometricsAnalytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/PreSignupAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 121;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
