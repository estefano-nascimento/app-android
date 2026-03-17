package br.com.xpinc.mobile.facialbiometrics.shared.log;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\f\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/log/FacialBiometricEvent;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtils", "ColorUtilsCompanion", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialBiometricEvent {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtils;

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        int i2 = this.FlutterError;
        StringBuilder sb = new StringBuilder("FacialBiometricEvent(ColorUtils=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.ColorUtils.hashCode() * 31) + this.FlutterError;
        int i4 = ColorUtils + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtils + 59;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof FacialBiometricEvent)) {
            int i4 = IsEnabledMessage + 53;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        FacialBiometricEvent facialBiometricEvent = (FacialBiometricEvent) p0;
        if (!Intrinsics.areEqual(this.ColorUtils, facialBiometricEvent.ColorUtils)) {
            return false;
        }
        if (this.FlutterError == facialBiometricEvent.FlutterError) {
            return true;
        }
        int i5 = IsEnabledMessage + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
