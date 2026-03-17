package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J<\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0019"}, d2 = {"Lbr/com/xp/dynamic/data/model/GraphVO;", "", "", "symbol", "", "points", "", "previousClosing", "", "marcoIndex", "<init>", "(Ljava/lang/String;[FLjava/lang/Double;Ljava/lang/Integer;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "()[F", "component3", "()Ljava/lang/Double;", "component4", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;[FLjava/lang/Double;Ljava/lang/Integer;)Lbr/com/xp/dynamic/data/model/GraphVO;", "toString", "Ljava/lang/String;", "getSymbol", "[F", "getPoints", "Ljava/lang/Double;", "getPreviousClosing", "Ljava/lang/Integer;", "getMarcoIndex"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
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

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        r1 = getClass();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r7 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        r4 = br.com.xp.dynamic.data.model.GraphVO.IsEnabledMessage + 117;
        br.com.xp.dynamic.data.model.GraphVO.FlutterError = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        if ((r4 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        r2 = r7.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        r7.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r2) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r7, "");
        r0 = (br.com.xp.dynamic.data.model.GraphVO) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        return kotlin.jvm.internal.Intrinsics.areEqual(r6.points, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r2 = r2 + 93;
        br.com.xp.dynamic.data.model.GraphVO.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.data.model.GraphVO.IsEnabledMessage
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xp.dynamic.data.model.GraphVO.FlutterError = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L15
            r1 = 24
            int r1 = r1 / r3
            if (r6 != r7) goto L20
            goto L17
        L15:
            if (r6 != r7) goto L20
        L17:
            int r2 = r2 + 93
            int r7 = r2 % 128
            br.com.xp.dynamic.data.model.GraphVO.IsEnabledMessage = r7
            int r2 = r2 % r0
            r7 = 1
            return r7
        L20:
            java.lang.Class r1 = r6.getClass()
            r2 = 0
            if (r7 == 0) goto L3b
            int r4 = br.com.xp.dynamic.data.model.GraphVO.IsEnabledMessage
            int r4 = r4 + 117
            int r5 = r4 % 128
            br.com.xp.dynamic.data.model.GraphVO.FlutterError = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L37
            java.lang.Class r2 = r7.getClass()
            goto L3b
        L37:
            r7.getClass()
            throw r2
        L3b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L50
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)
            r0 = r7
            br.com.xp.dynamic.data.model.GraphVO r0 = (br.com.xp.dynamic.data.model.GraphVO) r0
            float[] r0 = r6.points
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            return r7
        L50:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.data.model.GraphVO.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.points.hashCode();
            throw null;
        }
        int iHashCode = this.points.hashCode();
        int i3 = FlutterError + 23;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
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
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string2;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.previousClosing;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float[] getPoints() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        float[] fArr = this.points;
        int i5 = i2 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return fArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getMarcoIndex() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Integer num = this.marcoIndex;
        int i4 = i2 + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final GraphVO copy(String symbol, @JsonProperty("symbols") float[] points, Double previousClosing, Integer marcoIndex) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(points, "");
        GraphVO graphVO = new GraphVO(symbol, points, previousClosing, marcoIndex);
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return graphVO;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.marcoIndex;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.previousClosing;
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        return d;
    }

    public final float[] component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.points;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ GraphVO copy$default(GraphVO graphVO, String str, float[] fArr, Double d, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = graphVO.symbol;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 1;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                float[] fArr2 = graphVO.points;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            fArr = graphVO.points;
        }
        if ((i & 4) != 0) {
            d = graphVO.previousClosing;
        }
        if ((i & 8) != 0) {
            int i6 = i3 + 49;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            num = graphVO.marcoIndex;
            if (i7 == 0) {
                int i8 = 60 / 0;
            }
        }
        return graphVO.copy(str, fArr, d, num);
    }
}
