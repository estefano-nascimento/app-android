package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001d\u0010\r"}, d2 = {"Lbr/com/xp/dynamic/data/model/SimplePieChartItemVO;", "", "", "bigChartValue", "", "bigChartColor", "smallChartValue", "smallChartColor", "<init>", "(ILjava/lang/String;ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(ILjava/lang/String;ILjava/lang/String;)Lbr/com/xp/dynamic/data/model/SimplePieChartItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getBigChartValue", "Ljava/lang/String;", "getBigChartColor", "getSmallChartValue", "getSmallChartColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimplePieChartItemVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String bigChartColor;
    private final int bigChartValue;
    private final String smallChartColor;
    private final int smallChartValue;

    @JsonCreator
    public SimplePieChartItemVO(@JsonProperty("bigChartValue") int i, @JsonProperty("bigChartColor") String str, @JsonProperty("smallChartValue") int i2, @JsonProperty("smallChartColor") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.bigChartValue = i;
        this.bigChartColor = str;
        this.smallChartValue = i2;
        this.smallChartColor = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.bigChartValue;
        String str = this.bigChartColor;
        int i3 = this.smallChartValue;
        String str2 = this.smallChartColor;
        StringBuilder sb = new StringBuilder("SimplePieChartItemVO(bigChartValue=");
        sb.append(i2);
        sb.append(", bigChartColor=");
        sb.append(str);
        sb.append(", smallChartValue=");
        sb.append(i3);
        sb.append(", smallChartColor=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i4 = FlutterError + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.bigChartValue;
        return i3 != 0 ? (((((i4 / 104) / this.bigChartColor.hashCode()) >>> 14) * this.smallChartValue) % 91) * this.smallChartColor.hashCode() : (((((i4 * 31) + this.bigChartColor.hashCode()) * 31) + this.smallChartValue) * 31) + this.smallChartColor.hashCode();
    }

    public final int getSmallChartValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.smallChartValue;
        int i6 = i2 + 47;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getSmallChartColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.smallChartColor;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBigChartValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.bigChartValue;
        int i6 = i3 + 35;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final String getBigChartColor() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.bigChartColor;
            int i4 = 88 / 0;
        } else {
            str = this.bigChartColor;
        }
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xp.dynamic.data.model.SimplePieChartItemVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r1 = r1 + 5;
        br.com.xp.dynamic.data.model.SimplePieChartItemVO.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xp.dynamic.data.model.SimplePieChartItemVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r5.bigChartValue == r6.bigChartValue) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.bigChartColor, r6.bigChartColor) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r5.smallChartValue == r6.smallChartValue) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.smallChartColor, r6.smallChartColor) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        r6 = br.com.xp.dynamic.data.model.SimplePieChartItemVO.FlutterError + 119;
        br.com.xp.dynamic.data.model.SimplePieChartItemVO.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        if ((r6 % 2) == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.data.model.SimplePieChartItemVO.IsEnabledMessage
            int r2 = r1 + 87
            int r3 = r2 % 128
            br.com.xp.dynamic.data.model.SimplePieChartItemVO.FlutterError = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 93
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xp.dynamic.data.model.SimplePieChartItemVO
            if (r2 != 0) goto L25
            int r1 = r1 + 5
            int r6 = r1 % 128
            br.com.xp.dynamic.data.model.SimplePieChartItemVO.FlutterError = r6
            int r1 = r1 % r0
            return r4
        L25:
            br.com.xp.dynamic.data.model.SimplePieChartItemVO r6 = (br.com.xp.dynamic.data.model.SimplePieChartItemVO) r6
            int r1 = r5.bigChartValue
            int r2 = r6.bigChartValue
            if (r1 == r2) goto L2e
            return r4
        L2e:
            java.lang.String r1 = r5.bigChartColor
            java.lang.String r2 = r6.bigChartColor
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L39
            return r4
        L39:
            int r1 = r5.smallChartValue
            int r2 = r6.smallChartValue
            if (r1 == r2) goto L40
            return r4
        L40:
            java.lang.String r1 = r5.smallChartColor
            java.lang.String r6 = r6.smallChartColor
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L4b
            return r4
        L4b:
            int r6 = br.com.xp.dynamic.data.model.SimplePieChartItemVO.FlutterError
            int r6 = r6 + 119
            int r1 = r6 % 128
            br.com.xp.dynamic.data.model.SimplePieChartItemVO.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L57
            return r3
        L57:
            r6 = 0
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.data.model.SimplePieChartItemVO.equals(java.lang.Object):boolean");
    }

    public final SimplePieChartItemVO copy(@JsonProperty("bigChartValue") int bigChartValue, @JsonProperty("bigChartColor") String bigChartColor, @JsonProperty("smallChartValue") int smallChartValue, @JsonProperty("smallChartColor") String smallChartColor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bigChartColor, "");
        Intrinsics.checkNotNullParameter(smallChartColor, "");
        SimplePieChartItemVO simplePieChartItemVO = new SimplePieChartItemVO(bigChartValue, bigChartColor, smallChartValue, smallChartColor);
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 15 / 0;
        }
        return simplePieChartItemVO;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.smallChartColor;
            int i4 = 94 / 0;
        } else {
            str = this.smallChartColor;
        }
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.smallChartValue;
        int i6 = i3 + 3;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bigChartColor;
        int i4 = i3 + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.bigChartValue;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static /* synthetic */ SimplePieChartItemVO copy$default(SimplePieChartItemVO simplePieChartItemVO, int i, String str, int i2, String str2, int i3, Object obj) {
        int i4 = 2 % 2;
        int i5 = FlutterError + 29;
        int i6 = i5 % 128;
        IsEnabledMessage = i6;
        if (i5 % 2 != 0 && (i3 & 1) != 0) {
            int i7 = i6 + 11;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            i = simplePieChartItemVO.bigChartValue;
        }
        if ((i3 & 2) != 0) {
            str = simplePieChartItemVO.bigChartColor;
        }
        if ((i3 & 4) != 0) {
            i2 = simplePieChartItemVO.smallChartValue;
        }
        if ((i3 & 8) != 0) {
            int i9 = FlutterError + 3;
            int i10 = i9 % 128;
            IsEnabledMessage = i10;
            int i11 = i9 % 2;
            str2 = simplePieChartItemVO.smallChartColor;
            int i12 = i10 + 3;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
        }
        return simplePieChartItemVO.copy(i, str, i2, str2);
    }
}
