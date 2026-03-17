package br.com.xpinc.stock.analysis.watchlist.list.domain.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J<\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;", "", "", "symbol", "", "points", "", "previousClosing", "", "marcoIndex", "<init>", "(Ljava/lang/String;[FLjava/lang/Double;Ljava/lang/Integer;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "()[F", "component3", "()Ljava/lang/Double;", "component4", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;[FLjava/lang/Double;Ljava/lang/Integer;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/GraphVO;", "toString", "Ljava/lang/String;", "getSymbol", "[F", "getPoints", "Ljava/lang/Double;", "getPreviousClosing", "Ljava/lang/Integer;", "getMarcoIndex"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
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
        Class<?> cls;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (other != null) {
            int i4 = FlutterError + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            cls = other.getClass();
        } else {
            cls = null;
        }
        if (!(!Intrinsics.areEqual(cls2, cls))) {
            Intrinsics.checkNotNull(other, "");
            return Intrinsics.areEqual(this.points, other);
        }
        int i6 = IsEnabledMessageCompanion + 97;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.points.hashCode();
        int i4 = FlutterError + 47;
        IsEnabledMessageCompanion = i4 % 128;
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
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string2;
        }
        throw null;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return str;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.previousClosing;
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        return d;
    }

    public final float[] getPoints() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        float[] fArr = this.points;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return fArr;
        }
        throw null;
    }

    public final Integer getMarcoIndex() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.marcoIndex;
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
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return graphVO;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.marcoIndex;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        return num;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.previousClosing;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float[] component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.points;
        }
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.symbol;
            int i4 = 74 / 0;
        } else {
            str = this.symbol;
        }
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
        return str;
    }

    public static /* synthetic */ GraphVO copy$default(GraphVO graphVO, String str, float[] fArr, Double d, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = graphVO.symbol;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError + 85;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            fArr = graphVO.points;
            int i6 = i4 + 107;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 4) != 0) {
            int i8 = IsEnabledMessageCompanion + 13;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            d = graphVO.previousClosing;
        }
        if ((i & 8) != 0) {
            int i10 = FlutterError + 95;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                Integer num2 = graphVO.marcoIndex;
                throw null;
            }
            num = graphVO.marcoIndex;
        }
        return graphVO.copy(str, fArr, d, num);
    }
}
