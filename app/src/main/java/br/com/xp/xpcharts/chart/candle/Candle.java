package br.com.xp.xpcharts.chart.candle;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001d"}, d2 = {"Lbr/com/xp/xpcharts/chart/candle/Candle;", "", "min", "", "max", "close", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "isPositive", "", "<init>", "(FFFFZ)V", "getMin", "()F", "getMax", "getClose", "getOpen", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "xpcharts_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Candle {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private final float ColorUtils;
    private final float ColorUtilsCompanion;
    private final float FlutterError;
    private final boolean IsEnabledMessage;
    private final float IsEnabledMessageCompanion;

    public Candle(float f, float f2, float f3, float f4, boolean z) {
        this.ColorUtilsCompanion = f;
        this.ColorUtils = f2;
        this.FlutterError = f3;
        this.IsEnabledMessageCompanion = f4;
        this.IsEnabledMessage = z;
    }

    public final String toString() {
        int i = 2 % 2;
        float f = this.ColorUtilsCompanion;
        float f2 = this.ColorUtils;
        float f3 = this.FlutterError;
        float f4 = this.IsEnabledMessageCompanion;
        boolean z = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("Candle(min=");
        sb.append(f);
        sb.append(", max=");
        sb.append(f2);
        sb.append(", close=");
        sb.append(f3);
        sb.append(", open=");
        sb.append(f4);
        sb.append(", isPositive=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = WakelockPlusApi + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        boolean z = this.IsEnabledMessage;
        int i5 = i3 + 113;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iFloatToIntBits = (((((((Float.floatToIntBits(this.ColorUtilsCompanion) * 31) + Float.floatToIntBits(this.ColorUtils)) * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int i4 = WakelockPlusApi + 105;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return iFloatToIntBits;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 109;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        float f = this.IsEnabledMessageCompanion;
        int i5 = i2 + 73;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.ColorUtilsCompanion;
        int i4 = i3 + 19;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return f;
    }

    public final float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 7;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        float f = this.ColorUtils;
        int i5 = i2 + 1;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 119;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        float f = this.FlutterError;
        int i5 = i2 + 19;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 113;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 55;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof Candle)) {
            return false;
        }
        Candle candle = (Candle) other;
        if (Float.compare(this.ColorUtilsCompanion, candle.ColorUtilsCompanion) != 0) {
            int i7 = Messages_gKt + 35;
            WakelockPlusApi = i7 % 128;
            return i7 % 2 == 0;
        }
        if (Float.compare(this.ColorUtils, candle.ColorUtils) != 0) {
            int i8 = Messages_gKt + 5;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Float.compare(this.FlutterError, candle.FlutterError) != 0) {
            int i10 = Messages_gKt + 121;
            WakelockPlusApi = i10 % 128;
            if (i10 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (Float.compare(this.IsEnabledMessageCompanion, candle.IsEnabledMessageCompanion) != 0) {
            int i11 = Messages_gKt + 101;
            WakelockPlusApi = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (this.IsEnabledMessage != candle.IsEnabledMessage) {
            return false;
        }
        int i13 = Messages_gKt + 117;
        WakelockPlusApi = i13 % 128;
        int i14 = i13 % 2;
        return true;
    }

    private static Candle IsEnabledMessage(float f, float f2, float f3, float f4, boolean z) {
        int i = 2 % 2;
        Candle candle = new Candle(f, f2, f3, f4, z);
        int i2 = Messages_gKt + 55;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 86 / 0;
        }
        return candle;
    }

    public static /* synthetic */ Candle copy$default(Candle candle, float f, float f2, float f3, float f4, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            f = candle.ColorUtilsCompanion;
        }
        if ((i & 2) != 0) {
            f2 = candle.ColorUtils;
        }
        if ((i & 4) != 0) {
            f3 = candle.FlutterError;
        }
        if ((i & 8) != 0) {
            int i3 = Messages_gKt + 3;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                f4 = candle.IsEnabledMessageCompanion;
                int i4 = 25 / 0;
            } else {
                f4 = candle.IsEnabledMessageCompanion;
            }
        }
        if ((i & 16) != 0) {
            int i5 = Messages_gKt + 85;
            int i6 = i5 % 128;
            WakelockPlusApi = i6;
            int i7 = i5 % 2;
            z = candle.IsEnabledMessage;
            int i8 = i6 + 39;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
        }
        return IsEnabledMessage(f, f2, f3, f4, z);
    }
}
