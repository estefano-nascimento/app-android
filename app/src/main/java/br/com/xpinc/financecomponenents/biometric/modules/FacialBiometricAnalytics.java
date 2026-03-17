package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.financecomponenents.biometric.model.AntiFraudEventType;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/modules/FacialBiometricAnalytics;", "Lbr/com/xpinc/financecomponenents/biometric/modules/IFacialBiometricAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "p1", "Lbr/com/xpinc/financecomponenents/biometric/model/AntiFraudEventType;", "p2", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/biometric/model/AntiFraudEventType;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricAnalytics implements IFacialBiometricAnalytics {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessage;

    @Inject
    public FacialBiometricAnalytics(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessage = iAnalytics;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/modules/FacialBiometricAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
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
        StringBuilder sb2 = new StringBuilder("productId: ");
        sb2.append(str2);
        sb2.append(", correlation: ");
        sb2.append(str3);
        sb2.append(", fingerprint: ");
        sb2.append(str4);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(sb2.toString());
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 62 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }

    @Override // br.com.xpinc.financecomponenents.biometric.modules.IFacialBiometricAnalytics
    public final void FlutterError(final String p0, final String p1, final AntiFraudEventType p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessage, new Function1() { // from class: br.com.xpinc.financecomponenents.biometric.modules.FacialBiometricAnalytics$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 67;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                if (i4 != 0) {
                    return FacialBiometricAnalytics.IsEnabledMessage(str, p1, p2, (AnalyticsImpl.AnalyticsParams) obj);
                }
                FacialBiometricAnalytics.IsEnabledMessage(str, p1, p2, (AnalyticsImpl.AnalyticsParams) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(String str, String str2, AntiFraudEventType antiFraudEventType, AnalyticsImpl.AnalyticsParams analyticsParams) {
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
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return analyticsParamsIsEnabledMessage;
        }
        throw null;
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
        StringBuilder sb2 = new StringBuilder("correlation: ");
        sb2.append(str2);
        sb2.append(", antifraudId: ");
        sb2.append(str3);
        sb2.append(", status: ");
        sb2.append(str4);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(sb2.toString());
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsParamsIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(java.lang.String r4, java.lang.String r5, java.lang.String r6, br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.AnalyticsParams r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.lang.String r2 = "antifraud"
            r7.ColorUtils(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "error_in_"
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r7.FlutterError(r2)
            if (r6 == 0) goto L39
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = ", message: "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            if (r6 != 0) goto L37
            goto L39
        L37:
            r1 = r6
            goto L42
        L39:
            int r6 = br.com.xpinc.financecomponenents.biometric.modules.FacialBiometricAnalytics.FlutterError
            int r6 = r6 + 41
            int r2 = r6 % 128
            br.com.xpinc.financecomponenents.biometric.modules.FacialBiometricAnalytics.IsEnabledMessage = r2
            int r6 = r6 % r0
        L42:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "source: "
            r6.<init>(r0)
            r6.append(r4)
            java.lang.String r4 = ", correlationId: "
            r6.append(r4)
            r6.append(r5)
            r6.append(r1)
            java.lang.String r4 = r6.toString()
            br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$AnalyticsParams r4 = r7.IsEnabledMessage(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.biometric.modules.FacialBiometricAnalytics.ColorUtilsCompanion(java.lang.String, java.lang.String, java.lang.String, br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$AnalyticsParams):br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$AnalyticsParams");
    }

    static {
        int i = IsEnabledMessageCompanion + 37;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 43 / 0;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(String str, String str2, String str3, String str4, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(str, str2, str3, str4, analyticsParams);
        int i4 = IsEnabledMessage + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return analyticsParamsFlutterError;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams FlutterError(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(str, str2, str3, analyticsParams);
        int i4 = FlutterError + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, String str2, AntiFraudEventType antiFraudEventType, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(str, str2, antiFraudEventType, analyticsParams);
            obj.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(str, str2, antiFraudEventType, analyticsParams);
        int i3 = IsEnabledMessage + 83;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return analyticsParamsColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtils(String str, String str2, String str3, String str4, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(str, str2, str3, str4, analyticsParams);
        }
        IsEnabledMessage(str, str2, str3, str4, analyticsParams);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
