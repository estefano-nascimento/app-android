package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJH\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b$\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xp/dynamic/data/model/MultipleChartItemVO;", "", "", "label", "", "profit", "", "wealth", "percent", FirebaseAnalytics.Param.INDEX, "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Double;Ljava/lang/Float;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Float;", "component3", "()Ljava/lang/Double;", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Double;Ljava/lang/Float;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/MultipleChartItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Ljava/lang/Float;", "getProfit", "Ljava/lang/Double;", "getWealth", "getPercent", "getIndex"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MultipleChartItemVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String index;
    private final String label;
    private final Float percent;
    private final Float profit;
    private final Double wealth;

    @JsonCreator
    public MultipleChartItemVO(@JsonProperty("label") String str, @JsonProperty("profit") Float f, @JsonProperty("wealth") Double d, @JsonProperty("percent") Float f2, @JsonProperty(FirebaseAnalytics.Param.INDEX) String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.label = str;
        this.profit = f;
        this.wealth = d;
        this.percent = f2;
        this.index = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        Float f = this.profit;
        Double d = this.wealth;
        Float f2 = this.percent;
        String str2 = this.index;
        StringBuilder sb = new StringBuilder("MultipleChartItemVO(label=");
        sb.append(str);
        sb.append(", profit=");
        sb.append(f);
        sb.append(", wealth=");
        sb.append(d);
        sb.append(", percent=");
        sb.append(f2);
        sb.append(", index=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 12 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026 A[PHI: r1 r3
      0x0026: PHI (r1v16 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r3v3 java.lang.Float) = (r3v0 java.lang.Float), (r3v5 java.lang.Float) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r1
      0x0024: PHI (r1v6 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.data.model.MultipleChartItemVO.IsEnabledMessage
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xp.dynamic.data.model.MultipleChartItemVO.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L1a
            java.lang.String r1 = r6.label
            int r1 = r1.hashCode()
            java.lang.Float r3 = r6.profit
            if (r3 != 0) goto L26
            goto L24
        L1a:
            java.lang.String r1 = r6.label
            int r1 = r1.hashCode()
            java.lang.Float r3 = r6.profit
            if (r3 != 0) goto L26
        L24:
            r3 = r2
            goto L2a
        L26:
            int r3 = r3.hashCode()
        L2a:
            java.lang.Double r4 = r6.wealth
            if (r4 != 0) goto L39
            int r4 = br.com.xp.dynamic.data.model.MultipleChartItemVO.FlutterError
            int r4 = r4 + 25
            int r5 = r4 % 128
            br.com.xp.dynamic.data.model.MultipleChartItemVO.IsEnabledMessage = r5
            int r4 = r4 % r0
            r0 = r2
            goto L3d
        L39:
            int r0 = r4.hashCode()
        L3d:
            java.lang.Float r4 = r6.percent
            if (r4 == 0) goto L45
            int r2 = r4.hashCode()
        L45:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r0 = r6.index
            int r0 = r0.hashCode()
            int r1 = r1 + r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.data.model.MultipleChartItemVO.hashCode():int");
    }

    public final Double getWealth() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.wealth;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Float getProfit() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Float f = this.profit;
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final Float getPercent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Float f = this.percent;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        return f;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getIndex() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.index;
        int i4 = i2 + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultipleChartItemVO)) {
            return false;
        }
        MultipleChartItemVO multipleChartItemVO = (MultipleChartItemVO) other;
        if (!Intrinsics.areEqual(this.label, multipleChartItemVO.label)) {
            int i3 = IsEnabledMessage + 99;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.profit, (Object) multipleChartItemVO.profit)) {
            return false;
        }
        if (Intrinsics.areEqual((Object) this.wealth, (Object) multipleChartItemVO.wealth)) {
            return Intrinsics.areEqual((Object) this.percent, (Object) multipleChartItemVO.percent) && Intrinsics.areEqual(this.index, multipleChartItemVO.index);
        }
        int i5 = FlutterError + 89;
        IsEnabledMessage = i5 % 128;
        return i5 % 2 != 0;
    }

    public final MultipleChartItemVO copy(@JsonProperty("label") String label, @JsonProperty("profit") Float profit, @JsonProperty("wealth") Double wealth, @JsonProperty("percent") Float percent, @JsonProperty(FirebaseAnalytics.Param.INDEX) String index) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(index, "");
        MultipleChartItemVO multipleChartItemVO = new MultipleChartItemVO(label, profit, wealth, percent, index);
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return multipleChartItemVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.index;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return str;
    }

    public final Float component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Float f = this.percent;
        int i5 = i2 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.wealth;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Float component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Float f = this.profit;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ MultipleChartItemVO copy$default(MultipleChartItemVO multipleChartItemVO, String str, Float f, Double d, Float f2, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 5;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = multipleChartItemVO.label;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            int i5 = FlutterError + 21;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            f = multipleChartItemVO.profit;
        }
        Float f3 = f;
        if ((i & 4) != 0) {
            d = multipleChartItemVO.wealth;
        }
        Double d2 = d;
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessage + 55;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                Float f4 = multipleChartItemVO.percent;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            f2 = multipleChartItemVO.percent;
        }
        Float f5 = f2;
        if ((i & 16) != 0) {
            str2 = multipleChartItemVO.index;
        }
        return multipleChartItemVO.copy(str3, f3, d2, f5, str2);
    }
}
