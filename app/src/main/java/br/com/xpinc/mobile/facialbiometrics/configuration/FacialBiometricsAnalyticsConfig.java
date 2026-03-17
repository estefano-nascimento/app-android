package br.com.xpinc.mobile.facialbiometrics.configuration;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00128\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\r\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "IsEnabledMessageCompanion", "Ljava/util/List;", "FlutterError", "()Ljava/util/List;", "ColorUtilsCompanion", "", "Ljava/util/Map;", "()Ljava/util/Map;", "IsEnabledMessage", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialBiometricsAnalyticsConfig {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private Map<String, String> FlutterError;
    private String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private List<String> ColorUtilsCompanion;

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.ColorUtilsCompanion;
        Map<String, String> map = this.FlutterError;
        String str = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("FacialBiometricsAnalyticsConfig(ColorUtilsCompanion=");
        sb.append(list);
        sb.append(", FlutterError=");
        sb.append(map);
        sb.append(", IsEnabledMessage=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 12 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034 A[PHI: r1 r3 r4
      0x0034: PHI (r1v11 int) = (r1v5 int), (r1v13 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v2 java.lang.String) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAnalyticsConfig.ColorUtils
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAnalyticsConfig.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L23
            java.util.List<java.lang.String> r1 = r6.ColorUtilsCompanion
            int r1 = r1.hashCode()
            java.util.Map<java.lang.String, java.lang.String> r3 = r6.FlutterError
            int r3 = r3.hashCode()
            java.lang.String r4 = r6.IsEnabledMessage
            r5 = 77
            int r5 = r5 / r2
            if (r4 != 0) goto L34
            goto L38
        L23:
            java.util.List<java.lang.String> r1 = r6.ColorUtilsCompanion
            int r1 = r1.hashCode()
            java.util.Map<java.lang.String, java.lang.String> r3 = r6.FlutterError
            int r3 = r3.hashCode()
            java.lang.String r4 = r6.IsEnabledMessage
            if (r4 != 0) goto L34
            goto L38
        L34:
            int r2 = r4.hashCode()
        L38:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r2 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAnalyticsConfig.ColorUtilsCompanion
            int r2 = r2 + 85
            int r3 = r2 % 128
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAnalyticsConfig.ColorUtils = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L4a
            return r1
        L4a:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAnalyticsConfig.hashCode():int");
    }

    public final Map<String, String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Map<String, String> map = this.FlutterError;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return map;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<String> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 19 / 0;
        }
        return list;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtilsCompanion + 35;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(p0 instanceof FacialBiometricsAnalyticsConfig)) {
            int i3 = ColorUtils + 65;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig = (FacialBiometricsAnalyticsConfig) p0;
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, facialBiometricsAnalyticsConfig.ColorUtilsCompanion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.FlutterError, facialBiometricsAnalyticsConfig.FlutterError)) {
            int i5 = ColorUtilsCompanion + 81;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, facialBiometricsAnalyticsConfig.IsEnabledMessage)) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 103;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
