package br.com.xpinc.security.antifraud;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r"}, d2 = {"Lbr/com/xpinc/security/antifraud/FacialBiometricAnalyticsImpl;", "Lbr/com/xpinc/security/antifraud/FacialBiometricAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "p1", "Lbr/com/xpinc/security/antifraud/AntiFraudEventType;", "p2", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/security/antifraud/AntiFraudEventType;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricAnalyticsImpl implements FacialBiometricAnalytics {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAnalytics FlutterError;

    @Inject
    public FacialBiometricAnalyticsImpl(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.FlutterError = iAnalytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/security/antifraud/FacialBiometricAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, String str2, String str3, String str4, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("antifraud");
        StringBuilder sb = new StringBuilder("open_by_");
        sb.append(str);
        analyticsParams.FlutterError(sb.toString());
        StringBuilder sb2 = new StringBuilder("productId: ");
        sb2.append(str2);
        sb2.append(", correlation: ");
        sb2.append(str3);
        sb2.append(", fingerprint: ");
        sb2.append(str4);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(sb2.toString());
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.security.antifraud.FacialBiometricAnalytics
    public final void ColorUtilsCompanion(final String p0, final String p1, final AntiFraudEventType p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        IAnalytics.DefaultImpls.IsEnabledMessage(this.FlutterError, new Function1() { // from class: br.com.xpinc.security.antifraud.FacialBiometricAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = FacialBiometricAnalyticsImpl.IsEnabledMessageCompanion(p0, p1, p2, (AnalyticsImpl.AnalyticsParams) obj);
                int i5 = ColorUtils + 23;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsParamsIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(String str, String str2, AntiFraudEventType antiFraudEventType, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(antiFraudEventType, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("antifraud");
        analyticsParams.FlutterError("log");
        String strName = antiFraudEventType.name();
        StringBuilder sb = new StringBuilder("antiFraudEventName: ");
        sb.append(str);
        sb.append(", antiFraudEventMessage: ");
        sb.append(str2);
        sb.append(", cameFrom: ");
        sb.append(strName);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(sb.toString());
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 96 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(String str, String str2, String str3, String str4, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("antifraud");
        StringBuilder sb = new StringBuilder("open_by_");
        sb.append(str);
        analyticsParams.FlutterError(sb.toString());
        StringBuilder sb2 = new StringBuilder("correlation: ");
        sb2.append(str2);
        sb2.append(", antifraudId: ");
        sb2.append(str3);
        sb2.append(", status: ");
        sb2.append(str4);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(sb2.toString());
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsParamsIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        String str4 = "";
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("antifraud");
        StringBuilder sb = new StringBuilder("error_in_");
        sb.append(str);
        analyticsParams.FlutterError(sb.toString());
        if (str3 != null) {
            StringBuilder sb2 = new StringBuilder(", message: ");
            sb2.append(str3);
            String string = sb2.toString();
            if (string != null) {
                str4 = string;
            }
        }
        StringBuilder sb3 = new StringBuilder("source: ");
        sb3.append(str);
        sb3.append(", correlationId: ");
        sb3.append(str2);
        sb3.append(str4);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(sb3.toString());
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return analyticsParamsIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 109;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(str, str2, str3, analyticsParams);
            obj.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, str3, analyticsParams);
        int i3 = IsEnabledMessage + 1;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return analyticsParamsIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(String str, String str2, String str3, String str4, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(str, str2, str3, str4, analyticsParams);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(str, str2, str3, str4, analyticsParams);
        int i3 = FlutterError + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 58 / 0;
        }
        return analyticsParamsFlutterError;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(String str, String str2, AntiFraudEventType antiFraudEventType, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(str, str2, antiFraudEventType, analyticsParams);
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(str, str2, antiFraudEventType, analyticsParams);
        int i3 = IsEnabledMessage + 77;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return analyticsParamsFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(String str, String str2, String str3, String str4, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = IsEnabledMessage(str, str2, str3, str4, analyticsParams);
        int i4 = IsEnabledMessage + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsIsEnabledMessage;
        }
        throw null;
    }
}
