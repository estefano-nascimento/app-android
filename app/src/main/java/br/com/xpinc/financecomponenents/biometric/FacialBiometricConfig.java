package br.com.xpinc.financecomponenents.biometric;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/FacialBiometricConfig;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialBiometricConfig {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;
    private final String IsEnabledMessageCompanion;

    public FacialBiometricConfig(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FacialBiometricConfig(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 59;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = i3 + 83;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.FlutterError;
        String str2 = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("FacialBiometricConfig(FlutterError=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031 A[PHI: r1 r3
      0x0031: PHI (r1v10 int) = (r1v5 int), (r1v12 int) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r1
      0x0027: PHI (r1v6 int) = (r1v5 int), (r1v12 int) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig.IsEnabledMessage
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1d
            java.lang.String r1 = r5.FlutterError
            int r1 = r1.hashCode()
            java.lang.String r3 = r5.IsEnabledMessageCompanion
            r4 = 56
            int r4 = r4 / r2
            if (r3 != 0) goto L31
            goto L27
        L1d:
            java.lang.String r1 = r5.FlutterError
            int r1 = r1.hashCode()
            java.lang.String r3 = r5.IsEnabledMessageCompanion
            if (r3 != 0) goto L31
        L27:
            int r3 = br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig.ColorUtils
            int r3 = r3 + 89
            int r4 = r3 % 128
            br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig.IsEnabledMessage = r4
            int r3 = r3 % r0
            goto L35
        L31:
            int r2 = r3.hashCode()
        L35:
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig.hashCode():int");
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i2 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.FlutterError;
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof FacialBiometricConfig)) {
            int i2 = IsEnabledMessage + 119;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        FacialBiometricConfig facialBiometricConfig = (FacialBiometricConfig) p0;
        if (!Intrinsics.areEqual(this.FlutterError, facialBiometricConfig.FlutterError)) {
            int i3 = IsEnabledMessage + 9;
            ColorUtils = i3 % 128;
            return i3 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, facialBiometricConfig.IsEnabledMessageCompanion)) {
            return true;
        }
        int i4 = IsEnabledMessage + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
