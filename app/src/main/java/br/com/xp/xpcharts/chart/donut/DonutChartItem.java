package br.com.xp.xpcharts.chart.donut;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lbr/com/xp/xpcharts/chart/donut/DonutChartItem;", "", TtmlNode.ATTR_TTS_COLOR, "", "start", "", TtmlNode.END, "<init>", "(IFF)V", "getColor", "()I", "getStart", "()F", "getEnd", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "xpcharts_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DonutChartItem {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final float ColorUtils;
    private final float ColorUtilsCompanion;
    private final int FlutterError;

    public DonutChartItem(int i, float f, float f2) {
        this.FlutterError = i;
        this.ColorUtils = f;
        this.ColorUtilsCompanion = f2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.FlutterError;
        float f = this.ColorUtils;
        float f2 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("DonutChartItem(color=");
        sb.append(i2);
        sb.append(", start=");
        sb.append(f);
        sb.append(", end=");
        sb.append(f2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 13 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iFloatToIntBits = (((this.FlutterError * 31) + Float.floatToIntBits(this.ColorUtils)) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion);
        int i4 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iFloatToIntBits;
    }

    public final float FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.ColorUtils;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        float f = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        return f;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof DonutChartItem)) {
            return false;
        }
        DonutChartItem donutChartItem = (DonutChartItem) other;
        if (this.FlutterError != donutChartItem.FlutterError) {
            return false;
        }
        if (Float.compare(this.ColorUtils, donutChartItem.ColorUtils) == 0) {
            return Float.compare(this.ColorUtilsCompanion, donutChartItem.ColorUtilsCompanion) == 0;
        }
        int i4 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private static DonutChartItem FlutterError(int i, float f, float f2) {
        int i2 = 2 % 2;
        DonutChartItem donutChartItem = new DonutChartItem(i, f, f2);
        int i3 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return donutChartItem;
        }
        throw null;
    }

    public static /* synthetic */ DonutChartItem copy$default(DonutChartItem donutChartItem, int i, float f, float f2, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion;
        int i5 = i4 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0 && (i2 & 1) != 0) {
            i = donutChartItem.FlutterError;
        }
        if ((i2 & 2) != 0) {
            f = donutChartItem.ColorUtils;
            int i6 = i4 + 23;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i2 & 4) != 0) {
            f2 = donutChartItem.ColorUtilsCompanion;
        }
        return FlutterError(i, f, f2);
    }
}
