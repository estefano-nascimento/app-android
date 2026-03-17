package br.com.xpinc.soma.riskgenius;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "This will be replaced sooner by model/SomaRiskGeniusChartData.")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusChartData;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "IsEnabledMessage", "J", "FlutterError", "()J", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaRiskGeniusChartData {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long ColorUtils;

    public final String toString() {
        int i = 2 % 2;
        long j = this.ColorUtilsCompanion;
        long j2 = this.ColorUtils;
        long j3 = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("SomaRiskGeniusChartData(ColorUtilsCompanion=");
        sb.append(j);
        sb.append(", ColorUtils=");
        sb.append(j2);
        sb.append(", IsEnabledMessage=");
        sb.append(j3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int iM = i2 % 2 == 0 ? (((UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion) << 44) / UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) >> 24) << UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage) : (((UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int i3 = ColorUtils + 81;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iM;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.IsEnabledMessage;
        int i4 = i3 + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final long ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        long j = this.ColorUtils;
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 13 / 0;
        }
        return j;
    }

    public final long FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaRiskGeniusChartData)) {
            return false;
        }
        SomaRiskGeniusChartData somaRiskGeniusChartData = (SomaRiskGeniusChartData) p0;
        if (this.ColorUtilsCompanion != somaRiskGeniusChartData.ColorUtilsCompanion) {
            int i2 = ColorUtils + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (this.ColorUtils == somaRiskGeniusChartData.ColorUtils) {
            return this.IsEnabledMessage == somaRiskGeniusChartData.IsEnabledMessage;
        }
        int i4 = ColorUtilsCompanion + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
