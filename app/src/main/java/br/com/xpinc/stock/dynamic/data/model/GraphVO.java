package br.com.xpinc.stock.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J<\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/GraphVO;", "", "", "symbol", "", "points", "", "previousClosing", "", "marcoIndex", "<init>", "(Ljava/lang/String;[FLjava/lang/Double;Ljava/lang/Integer;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "()[F", "component3", "()Ljava/lang/Double;", "component4", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;[FLjava/lang/Double;Ljava/lang/Integer;)Lbr/com/xpinc/stock/dynamic/data/model/GraphVO;", "toString", "Ljava/lang/String;", "getSymbol", "[F", "getPoints", "Ljava/lang/Double;", "getPreviousClosing", "Ljava/lang/Integer;", "getMarcoIndex"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Integer marcoIndex;
    private final float[] points;
    private final Double previousClosing;
    private final String symbol;

    @JsonCreator
    public GraphVO(String str, @JsonProperty("symbols") float[] fArr, Double d, Integer num) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        this.symbol = str;
        this.points = fArr;
        this.previousClosing = d;
        this.marcoIndex = num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        boolean zAreEqual = Intrinsics.areEqual(this.points, other);
        int i4 = ColorUtilsCompanion + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return zAreEqual;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.points.hashCode();
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.symbol;
        String string = Arrays.toString(this.points);
        Double d = this.previousClosing;
        Integer num = this.marcoIndex;
        StringBuilder sb = new StringBuilder("GraphVO(symbol=");
        sb.append(str);
        sb.append(", points=");
        sb.append(string);
        sb.append(", previousClosing=");
        sb.append(d);
        sb.append(", marcoIndex=");
        sb.append(num);
        sb.append(")");
        String string2 = sb.toString();
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 17 / 0;
        }
        return string2;
    }

    public final String getSymbol() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.symbol;
            int i4 = 42 / 0;
        } else {
            str = this.symbol;
        }
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.previousClosing;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float[] getPoints() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        float[] fArr = this.points;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return fArr;
    }

    public final Integer getMarcoIndex() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.marcoIndex;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final GraphVO copy(String symbol, @JsonProperty("symbols") float[] points, Double previousClosing, Integer marcoIndex) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(points, "");
        GraphVO graphVO = new GraphVO(symbol, points, previousClosing, marcoIndex);
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return graphVO;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.marcoIndex;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.previousClosing;
        if (i3 != 0) {
            int i4 = 20 / 0;
        }
        return d;
    }

    public final float[] component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        float[] fArr = this.points;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return fArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 87;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ GraphVO copy$default(GraphVO graphVO, String str, float[] fArr, Double d, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 49;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = graphVO.symbol;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 33;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            fArr = graphVO.points;
        }
        if ((i & 4) != 0) {
            int i7 = ColorUtilsCompanion + 113;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                d = graphVO.previousClosing;
                int i8 = 13 / 0;
            } else {
                d = graphVO.previousClosing;
            }
        }
        if ((i & 8) != 0) {
            int i9 = ColorUtilsCompanion + 93;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                num = graphVO.marcoIndex;
                int i10 = 96 / 0;
            } else {
                num = graphVO.marcoIndex;
            }
        }
        return graphVO.copy(str, fArr, d, num);
    }
}
