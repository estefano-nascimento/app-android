package br.com.xpinc.credit.network.security;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/network/security/FacialBiometricConfig;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialBiometricConfig {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    private FacialBiometricConfig(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = str;
        this.IsEnabledMessageCompanion = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FacialBiometricConfig(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 43;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i4 = i3 + 113;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 / 4;
            } else {
                int i6 = 2 % 2;
            }
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        String str2 = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("FacialBiometricConfig(IsEnabledMessage=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 72 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.IsEnabledMessage.hashCode();
        String str = this.IsEnabledMessageCompanion;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i4 = (iHashCode2 * 31) + iHashCode;
        int i5 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == p0) {
            int i4 = i3 + 33;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (p0 instanceof FacialBiometricConfig) {
            FacialBiometricConfig facialBiometricConfig = (FacialBiometricConfig) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessage, facialBiometricConfig.IsEnabledMessage)) {
                return Intrinsics.areEqual(this.IsEnabledMessageCompanion, facialBiometricConfig.IsEnabledMessageCompanion);
            }
            int i6 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = i3 + 109;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        int i10 = i3 + 113;
        ColorUtilsCompanion = i10 % 128;
        if (i10 % 2 == 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }
}
