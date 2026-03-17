package br.com.xpinc.soma.chart.barchart.vo;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J:\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0013"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineVO;", "", "", "value", "", "label", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineState;", "state", "", "lineColor", "<init>", "(FLjava/lang/String;Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineState;Ljava/lang/Integer;)V", "component1", "()F", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineState;", "component4", "()Ljava/lang/Integer;", "copy", "(FLjava/lang/String;Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineState;Ljava/lang/Integer;)Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", CoreConstants.Wrapper.Type.FLUTTER, "getValue", "Ljava/lang/String;", "getLabel", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineState;", "getState", "Ljava/lang/Integer;", "getLineColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaBarChartLineVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String label;
    private final Integer lineColor;
    private final SomaBarChartLineState state;
    private final float value;

    public SomaBarChartLineVO(float f, String str, SomaBarChartLineState somaBarChartLineState, Integer num) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaBarChartLineState, "");
        this.value = f;
        this.label = str;
        this.state = somaBarChartLineState;
        this.lineColor = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaBarChartLineVO(float f, String str, SomaBarChartLineState somaBarChartLineState, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessageCompanion + 65;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                somaBarChartLineState = SomaBarChartLineState.ColorUtils;
                int i3 = 5 / 0;
            } else {
                somaBarChartLineState = SomaBarChartLineState.ColorUtils;
            }
        }
        if ((i & 8) != 0) {
            int i4 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 % 2;
            } else {
                int i6 = 2 % 2;
            }
            num = null;
        }
        this(f, str, somaBarChartLineState, num);
    }

    public final String toString() {
        int i = 2 % 2;
        float f = this.value;
        String str = this.label;
        SomaBarChartLineState somaBarChartLineState = this.state;
        Integer num = this.lineColor;
        StringBuilder sb = new StringBuilder("SomaBarChartLineVO(value=");
        sb.append(f);
        sb.append(", label=");
        sb.append(str);
        sb.append(", state=");
        sb.append(somaBarChartLineState);
        sb.append(", lineColor=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049 A[PHI: r1 r3 r4 r5
      0x0049: PHI (r1v14 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r3v5 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r4v4 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r5v4 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v5 java.lang.Integer) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[PHI: r1 r3 r4
      0x003f: PHI (r1v6 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r3v2 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x003d, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO.IsEnabledMessageCompanion
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L29
            float r1 = r7.value
            int r1 = java.lang.Float.floatToIntBits(r1)
            java.lang.String r3 = r7.label
            int r3 = r3.hashCode()
            br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineState r4 = r7.state
            int r4 = r4.hashCode()
            java.lang.Integer r5 = r7.lineColor
            r6 = 58
            int r6 = r6 / r2
            if (r5 != 0) goto L49
            goto L3f
        L29:
            float r1 = r7.value
            int r1 = java.lang.Float.floatToIntBits(r1)
            java.lang.String r3 = r7.label
            int r3 = r3.hashCode()
            br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineState r4 = r7.state
            int r4 = r4.hashCode()
            java.lang.Integer r5 = r7.lineColor
            if (r5 != 0) goto L49
        L3f:
            int r5 = br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO.IsEnabledMessageCompanion
            int r5 = r5 + 37
            int r6 = r5 % 128
            br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO.ColorUtilsCompanion = r6
            int r5 = r5 % r0
            goto L4d
        L49:
            int r2 = r5.hashCode()
        L4d:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r2 = br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO.ColorUtilsCompanion
            int r2 = r2 + 59
            int r3 = r2 % 128
            br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO.hashCode():int");
    }

    public final float getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final SomaBarChartLineState getState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.state;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getLineColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.lineColor;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaBarChartLineVO)) {
            return false;
        }
        SomaBarChartLineVO somaBarChartLineVO = (SomaBarChartLineVO) other;
        if (Float.compare(this.value, somaBarChartLineVO.value) != 0) {
            int i2 = IsEnabledMessageCompanion + 99;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.label, somaBarChartLineVO.label)) {
            int i3 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        if (this.state == somaBarChartLineVO.state) {
            return Intrinsics.areEqual(this.lineColor, somaBarChartLineVO.lineColor);
        }
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i4 % 128;
        return i4 % 2 == 0;
    }

    public final SomaBarChartLineVO copy(float value, String label, SomaBarChartLineState state, Integer lineColor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(state, "");
        SomaBarChartLineVO somaBarChartLineVO = new SomaBarChartLineVO(value, label, state, lineColor);
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaBarChartLineVO;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.lineColor;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final SomaBarChartLineState component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaBarChartLineState somaBarChartLineState = this.state;
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return somaBarChartLineState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.label;
            int i4 = 80 / 0;
        } else {
            str = this.label;
        }
        int i5 = i3 + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final float component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        float f = this.value;
        int i4 = i3 + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return f;
        }
        throw null;
    }

    public static /* synthetic */ SomaBarChartLineVO copy$default(SomaBarChartLineVO somaBarChartLineVO, float f, String str, SomaBarChartLineState somaBarChartLineState, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 85;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                float f2 = somaBarChartLineVO.value;
                throw null;
            }
            f = somaBarChartLineVO.value;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = somaBarChartLineVO.label;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtilsCompanion + 37;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            somaBarChartLineState = somaBarChartLineVO.state;
        }
        if ((i & 8) != 0) {
            num = somaBarChartLineVO.lineColor;
        }
        SomaBarChartLineVO somaBarChartLineVOCopy = somaBarChartLineVO.copy(f, str, somaBarChartLineState, num);
        int i8 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return somaBarChartLineVOCopy;
    }
}
