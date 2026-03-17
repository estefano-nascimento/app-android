package br.com.xpinc.security.antifraud;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0010"}, d2 = {"Lbr/com/xpinc/security/antifraud/AntifraudNetworkEnvironment;", "", "", "p0", "p1", "p2", "p3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtils", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudNetworkEnvironment {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public AntifraudNetworkEnvironment(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.ColorUtils = str;
        this.IsEnabledMessage = str2;
        this.FlutterError = str3;
        this.ColorUtilsCompanion = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        String str2 = this.IsEnabledMessage;
        String str3 = this.FlutterError;
        String str4 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("AntifraudNetworkEnvironment(ColorUtils=");
        sb.append(str);
        sb.append(", IsEnabledMessage=");
        sb.append(str2);
        sb.append(", FlutterError=");
        sb.append(str3);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 71;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.ColorUtils.hashCode() * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.FlutterError.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode();
        int i4 = WakelockPlusApi + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.ColorUtils;
        int i4 = i3 + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 13 / 0;
        }
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = WakelockPlusApi + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof AntifraudNetworkEnvironment)) {
            int i4 = ColorUtilsCompanion + 115;
            WakelockPlusApi = i4 % 128;
            return i4 % 2 == 0;
        }
        AntifraudNetworkEnvironment antifraudNetworkEnvironment = (AntifraudNetworkEnvironment) p0;
        if (!Intrinsics.areEqual(this.ColorUtils, antifraudNetworkEnvironment.ColorUtils)) {
            int i5 = WakelockPlusApi + 81;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, antifraudNetworkEnvironment.IsEnabledMessage)) {
            return Intrinsics.areEqual(this.FlutterError, antifraudNetworkEnvironment.FlutterError) && Intrinsics.areEqual(this.ColorUtilsCompanion, antifraudNetworkEnvironment.ColorUtilsCompanion);
        }
        int i7 = ColorUtilsCompanion + 87;
        WakelockPlusApi = i7 % 128;
        return i7 % 2 == 0;
    }
}
