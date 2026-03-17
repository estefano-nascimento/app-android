package br.com.xpinc.soma.riskgenius;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use model/SomaRiskGeniusSubtitle.")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\f\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0013\u0010\u000b"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusSubtitle;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "ColorUtilsCompanion", "ColorUtils", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaRiskGeniusSubtitle {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Integer IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        Integer num = this.IsEnabledMessageCompanion;
        String str2 = this.FlutterError;
        String str3 = this.IsEnabledMessage;
        String str4 = this.ColorUtils;
        StringBuilder sb = new StringBuilder("SomaRiskGeniusSubtitle(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(num);
        sb.append(", FlutterError=");
        sb.append(str2);
        sb.append(", IsEnabledMessage=");
        sb.append(str3);
        sb.append(", ColorUtils=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ToggleMessageCompanion + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        Messages_gKt = i2 % 128;
        int iHashCode2 = 0;
        if (i2 % 2 == 0) {
            str = this.ColorUtilsCompanion;
            iHashCode = 1;
            if (str != null) {
                iHashCode2 = 1;
                iHashCode = iHashCode2;
                iHashCode2 = str.hashCode();
            }
        } else {
            str = this.ColorUtilsCompanion;
            if (str == null) {
                iHashCode = 0;
            } else {
                iHashCode = iHashCode2;
                iHashCode2 = str.hashCode();
            }
        }
        Integer num = this.IsEnabledMessageCompanion;
        if (num != null) {
            int i3 = Messages_gKt + 107;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = num.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode) * 31) + this.FlutterError.hashCode()) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.ColorUtils.hashCode();
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 43;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i2 + 67;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Integer ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.ColorUtilsCompanion;
        int i4 = i3 + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        String str = this.FlutterError;
        int i5 = i3 + 39;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = Messages_gKt + 91;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof SomaRiskGeniusSubtitle)) {
            return false;
        }
        SomaRiskGeniusSubtitle somaRiskGeniusSubtitle = (SomaRiskGeniusSubtitle) p0;
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, somaRiskGeniusSubtitle.ColorUtilsCompanion)) {
            int i4 = ToggleMessageCompanion + 79;
            int i5 = i4 % 128;
            Messages_gKt = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 55;
            ToggleMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 90 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaRiskGeniusSubtitle.IsEnabledMessageCompanion)) {
            int i9 = ToggleMessageCompanion + 65;
            Messages_gKt = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.FlutterError, somaRiskGeniusSubtitle.FlutterError)) {
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, somaRiskGeniusSubtitle.IsEnabledMessage)) {
            return Intrinsics.areEqual(this.ColorUtils, somaRiskGeniusSubtitle.ColorUtils);
        }
        int i11 = Messages_gKt + 109;
        ToggleMessageCompanion = i11 % 128;
        return i11 % 2 != 0;
    }
}
