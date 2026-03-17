package br.com.xpinc.stock.exchange.domain.model;

import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u008a\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010#J\u0010\u0010+\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b+\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b\u0006\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b0\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b1\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b2\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b4\u0010\u001dR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00105\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u00108R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010!\"\u0004\b;\u0010<R\"\u0010\u0011\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010=\u001a\u0004\b>\u0010#\"\u0004\b?\u0010@"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Graph;", "", "", "code", "", "codeMsg", "isLastPiece", "piece", "requestId", "candleTimeFec", "Ljava/util/Date;", "candleTimeFecDate", "", "previousClosing", "", "Lbr/com/xpinc/stock/exchange/domain/model/GraphPoint;", "candles", "marcoIndex", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Double;Ljava/util/List;I)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/Date;", "component8", "()Ljava/lang/Double;", "component9", "()Ljava/util/List;", "component10", "()I", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/lang/Double;Ljava/util/List;I)Lbr/com/xpinc/stock/exchange/domain/model/Graph;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/Integer;", "getCode", "Ljava/lang/String;", "getCodeMsg", "getPiece", "getRequestId", "getCandleTimeFec", "Ljava/util/Date;", "getCandleTimeFecDate", "Ljava/lang/Double;", "getPreviousClosing", "setPreviousClosing", "(Ljava/lang/Double;)V", "Ljava/util/List;", "getCandles", "setCandles", "(Ljava/util/List;)V", "I", "getMarcoIndex", "setMarcoIndex", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Graph {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String candleTimeFec;
    private final Date candleTimeFecDate;
    private List<GraphPoint> candles;
    private final Integer code;
    private final String codeMsg;
    private final String isLastPiece;
    private int marcoIndex;
    private final String piece;
    private Double previousClosing;
    private final Integer requestId;

    public Graph(Integer num, String str, String str2, String str3, Integer num2, String str4, Date date, Double d, List<GraphPoint> list, int i) {
        Intrinsics.checkNotNullParameter(list, "");
        this.code = num;
        this.codeMsg = str;
        this.isLastPiece = str2;
        this.piece = str3;
        this.requestId = num2;
        this.candleTimeFec = str4;
        this.candleTimeFecDate = date;
        this.previousClosing = d;
        this.candles = list;
        this.marcoIndex = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Graph(Integer num, String str, String str2, String str3, Integer num2, String str4, Date date, Double d, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Double d2;
        int i3;
        if ((i2 & 128) != 0) {
            int i4 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = 2 % 2;
            d2 = null;
        } else {
            d2 = d;
        }
        if ((i2 & 512) != 0) {
            int i6 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 87 / 0;
            }
            int i8 = 2 % 2;
            i3 = -1;
        } else {
            i3 = i;
        }
        this(num, str, str2, str3, num2, str4, date, d2, list, i3);
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.code;
        String str = this.codeMsg;
        String str2 = this.isLastPiece;
        String str3 = this.piece;
        Integer num2 = this.requestId;
        String str4 = this.candleTimeFec;
        Date date = this.candleTimeFecDate;
        Double d = this.previousClosing;
        List<GraphPoint> list = this.candles;
        int i2 = this.marcoIndex;
        StringBuilder sb = new StringBuilder("Graph(code=");
        sb.append(num);
        sb.append(", codeMsg=");
        sb.append(str);
        sb.append(", isLastPiece=");
        sb.append(str2);
        sb.append(", piece=");
        sb.append(str3);
        sb.append(", requestId=");
        sb.append(num2);
        sb.append(", candleTimeFec=");
        sb.append(str4);
        sb.append(", candleTimeFecDate=");
        sb.append(date);
        sb.append(", previousClosing=");
        sb.append(d);
        sb.append(", candles=");
        sb.append(list);
        sb.append(", marcoIndex=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final void setPreviousClosing(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.previousClosing = d;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMarcoIndex(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 99;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        this.marcoIndex = i;
        int i6 = i4 + 27;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setCandles(List<GraphPoint> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.candles = list;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String isLastPiece() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isLastPiece;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int i = 2 % 2;
        Integer num = this.code;
        int iHashCode7 = 0;
        if (num == null) {
            int i2 = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        String str = this.codeMsg;
        if (str == null) {
            int i4 = IsEnabledMessageCompanion + 43;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        String str2 = this.isLastPiece;
        int iHashCode8 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.piece;
        if (str3 == null) {
            int i6 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i6 % 128;
            iHashCode3 = i6 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode3 = str3.hashCode();
        }
        Integer num2 = this.requestId;
        if (num2 == null) {
            int i7 = IsEnabledMessageCompanion + 35;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = num2.hashCode();
        }
        String str4 = this.candleTimeFec;
        if (str4 == null) {
            int i9 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            iHashCode5 = 0;
        } else {
            iHashCode5 = str4.hashCode();
            int i11 = IsEnabledMessageCompanion + 43;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
        }
        Date date = this.candleTimeFecDate;
        if (date == null) {
            iHashCode6 = 0;
        } else {
            iHashCode6 = date.hashCode();
            int i13 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i13 % 128;
            int i14 = i13 % 2;
        }
        Double d = this.previousClosing;
        if (d != null) {
            int i15 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i15 % 128;
            if (i15 % 2 == 0) {
                int iHashCode9 = d.hashCode();
                int i16 = 52 / 0;
                iHashCode7 = iHashCode9;
            } else {
                iHashCode7 = d.hashCode();
            }
        }
        return (((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode8) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + this.candles.hashCode()) * 31) + this.marcoIndex;
    }

    public final Integer getRequestId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.requestId;
        int i5 = i2 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.previousClosing;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
        return d;
    }

    public final String getPiece() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.piece;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int getMarcoIndex() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.marcoIndex;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return i4;
    }

    public final String getCodeMsg() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.codeMsg;
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return str;
    }

    public final Integer getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.code;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final List<GraphPoint> getCandles() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<GraphPoint> list = this.candles;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Date getCandleTimeFecDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.candleTimeFecDate;
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return date;
        }
        throw null;
    }

    public final String getCandleTimeFec() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.candleTimeFec;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Graph)) {
            int i2 = IsEnabledMessage + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        Graph graph = (Graph) other;
        if ((!Intrinsics.areEqual(this.code, graph.code)) || !Intrinsics.areEqual(this.codeMsg, graph.codeMsg) || !Intrinsics.areEqual(this.isLastPiece, graph.isLastPiece) || !Intrinsics.areEqual(this.piece, graph.piece) || !Intrinsics.areEqual(this.requestId, graph.requestId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.candleTimeFec, graph.candleTimeFec)) {
            int i4 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.candleTimeFecDate, graph.candleTimeFecDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.previousClosing, (Object) graph.previousClosing)) {
            int i5 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.candles, graph.candles)) {
            return this.marcoIndex == graph.marcoIndex;
        }
        int i7 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i7 % 128;
        return i7 % 2 != 0;
    }

    public final Graph copy(Integer code, String codeMsg, String isLastPiece, String piece, Integer requestId, String candleTimeFec, Date candleTimeFecDate, Double previousClosing, List<GraphPoint> candles, int marcoIndex) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(candles, "");
        Graph graph = new Graph(code, codeMsg, isLastPiece, piece, requestId, candleTimeFec, candleTimeFecDate, previousClosing, candles, marcoIndex);
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return graph;
    }

    public final List<GraphPoint> component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<GraphPoint> list = this.candles;
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return list;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.previousClosing;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 42 / 0;
        }
        return d;
    }

    public final Date component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Date date = this.candleTimeFecDate;
        int i4 = i2 + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return date;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.candleTimeFec;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.requestId;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.piece;
        int i4 = i3 + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.isLastPiece;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.codeMsg;
        int i5 = i3 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
        return str;
    }

    public final int component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.marcoIndex;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final Integer component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.code;
        int i5 = i2 + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Graph copy$default(Graph graph, Integer num, String str, String str2, String str3, Integer num2, String str4, Date date, Double d, List list, int i, int i2, Object obj) {
        Integer num3;
        String str5;
        String str6;
        Integer num4;
        String str7;
        List list2;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 31;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i5 + 25;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            num3 = graph.code;
        } else {
            num3 = num;
        }
        String str8 = (i2 & 2) != 0 ? graph.codeMsg : str;
        if ((i2 & 4) != 0) {
            int i9 = i5 + 55;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            str5 = graph.isLastPiece;
        } else {
            str5 = str2;
        }
        if ((i2 & 8) != 0) {
            int i11 = i5 + 123;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            str6 = graph.piece;
        } else {
            str6 = str3;
        }
        if ((i2 & 16) != 0) {
            int i13 = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 == 0) {
                Integer num5 = graph.requestId;
                throw null;
            }
            num4 = graph.requestId;
        } else {
            num4 = num2;
        }
        if ((i2 & 32) != 0) {
            int i14 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i14 % 128;
            if (i14 % 2 != 0) {
                str7 = graph.candleTimeFec;
                int i15 = 58 / 0;
            } else {
                str7 = graph.candleTimeFec;
            }
        } else {
            str7 = str4;
        }
        Date date2 = (i2 & 64) != 0 ? graph.candleTimeFecDate : date;
        Double d2 = (i2 & 128) != 0 ? graph.previousClosing : d;
        if ((i2 & 256) != 0) {
            list2 = graph.candles;
            int i16 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
        } else {
            list2 = list;
        }
        return graph.copy(num3, str8, str5, str6, num4, str7, date2, d2, list2, (i2 & 512) != 0 ? graph.marcoIndex : i);
    }
}
