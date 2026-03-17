package br.com.xpinc.stock.exchange.data.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0001\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018Jj\u0010\u0019\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00042\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b\u0006\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b&\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b'\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b(\u0010\u0012R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/GraphResponse;", "", "", "code", "", "codeMsg", "isLastPiece", "piece", "requestId", "candleTimeFec", "", "Lbr/com/xpinc/stock/exchange/data/model/GraphPointResponse;", "candles", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/exchange/data/model/GraphResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/Integer;", "getCode", "Ljava/lang/String;", "getCodeMsg", "getPiece", "getRequestId", "getCandleTimeFec", "Ljava/util/List;", "getCandles"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String candleTimeFec;
    private final List<GraphPointResponse> candles;
    private final Integer code;
    private final String codeMsg;
    private final String isLastPiece;
    private final String piece;
    private final Integer requestId;

    public GraphResponse(@Json(name = "Code") Integer num, @Json(name = "CodeMsg") String str, @Json(name = "IsLastPiece") String str2, @Json(name = "Piece") String str3, @Json(name = "RequestId") Integer num2, @Json(name = "CandleTimeFec") String str4, @Json(name = "Candles") List<GraphPointResponse> list) {
        this.code = num;
        this.codeMsg = str;
        this.isLastPiece = str2;
        this.piece = str3;
        this.requestId = num2;
        this.candleTimeFec = str4;
        this.candles = list;
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.code;
        String str = this.codeMsg;
        String str2 = this.isLastPiece;
        String str3 = this.piece;
        Integer num2 = this.requestId;
        String str4 = this.candleTimeFec;
        List<GraphPointResponse> list = this.candles;
        StringBuilder sb = new StringBuilder("GraphResponse(code=");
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
        sb.append(", candles=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final String isLastPiece() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.isLastPiece;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int hashCode() {
        Integer num;
        int iHashCode;
        int i;
        int iHashCode2;
        int iHashCode3;
        int i2;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i4 % 128;
        int iHashCode4 = 1;
        if (i4 % 2 != 0) {
            num = this.code;
            if (num == null) {
                i = 1;
                iHashCode = i;
                iHashCode2 = 0;
            } else {
                iHashCode = 1;
                iHashCode2 = num.hashCode();
            }
        } else {
            num = this.code;
            if (num == null) {
                i = 0;
                iHashCode = i;
                iHashCode2 = 0;
            } else {
                iHashCode = 0;
                iHashCode2 = num.hashCode();
            }
        }
        String str = this.codeMsg;
        if (str == null) {
            int i5 = IsEnabledMessage;
            int i6 = i5 + 37;
            ColorUtilsCompanion = i6 % 128;
            iHashCode3 = i6 % 2 != 0 ? 1 : 0;
            i2 = i5 + 73;
        } else {
            iHashCode3 = str.hashCode();
            i2 = IsEnabledMessage + 67;
        }
        ColorUtilsCompanion = i2 % 128;
        int i7 = i2 % 2;
        String str2 = this.isLastPiece;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.piece;
        int iHashCode6 = str3 == null ? 0 : str3.hashCode();
        Integer num2 = this.requestId;
        if (num2 == null) {
            int i8 = IsEnabledMessage + 119;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                iHashCode4 = 0;
            }
        } else {
            iHashCode4 = num2.hashCode();
        }
        String str4 = this.candleTimeFec;
        int iHashCode7 = str4 != null ? str4.hashCode() : 0;
        List<GraphPointResponse> list = this.candles;
        if (list != null) {
            int i9 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            iHashCode = list.hashCode();
        }
        return (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode4) * 31) + iHashCode7) * 31) + iHashCode;
    }

    public final Integer getRequestId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.requestId;
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getPiece() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.piece;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCodeMsg() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.codeMsg;
        }
        throw null;
    }

    public final Integer getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.code;
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final List<GraphPointResponse> getCandles() {
        List<GraphPointResponse> list;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.candles;
            int i4 = 61 / 0;
        } else {
            list = this.candles;
        }
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getCandleTimeFec() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.candleTimeFec;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphResponse)) {
            return false;
        }
        GraphResponse graphResponse = (GraphResponse) other;
        if (!Intrinsics.areEqual(this.code, graphResponse.code)) {
            int i2 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.codeMsg, graphResponse.codeMsg)) {
            int i3 = IsEnabledMessage + 41;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.isLastPiece, graphResponse.isLastPiece) || !Intrinsics.areEqual(this.piece, graphResponse.piece) || !Intrinsics.areEqual(this.requestId, graphResponse.requestId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.candleTimeFec, graphResponse.candleTimeFec)) {
            int i5 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 24 / 0;
            }
            return false;
        }
        if (Intrinsics.areEqual(this.candles, graphResponse.candles)) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final GraphResponse copy(@Json(name = "Code") Integer code, @Json(name = "CodeMsg") String codeMsg, @Json(name = "IsLastPiece") String isLastPiece, @Json(name = "Piece") String piece, @Json(name = "RequestId") Integer requestId, @Json(name = "CandleTimeFec") String candleTimeFec, @Json(name = "Candles") List<GraphPointResponse> candles) {
        int i = 2 % 2;
        GraphResponse graphResponse = new GraphResponse(code, codeMsg, isLastPiece, piece, requestId, candleTimeFec, candles);
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
        return graphResponse;
    }

    public final List<GraphPointResponse> component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<GraphPointResponse> list = this.candles;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.candleTimeFec;
        }
        throw null;
    }

    public final Integer component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.requestId;
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.piece;
        int i4 = i2 + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.isLastPiece;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.codeMsg;
        int i4 = i3 + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Integer component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.code;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GraphResponse copy$default(GraphResponse graphResponse, Integer num, String str, String str2, String str3, Integer num2, String str4, List list, int i, Object obj) {
        String str5;
        String str6;
        List list2;
        int i2 = 2 % 2;
        Integer num3 = (i & 1) != 0 ? graphResponse.code : num;
        String str7 = (i & 2) != 0 ? graphResponse.codeMsg : str;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str5 = graphResponse.isLastPiece;
        } else {
            str5 = str2;
        }
        String str8 = (i & 8) != 0 ? graphResponse.piece : str3;
        Integer num4 = (i & 16) != 0 ? graphResponse.requestId : num2;
        if ((i & 32) != 0) {
            int i5 = IsEnabledMessage + 81;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str9 = graphResponse.candleTimeFec;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str6 = graphResponse.candleTimeFec;
        } else {
            str6 = str4;
        }
        if ((i & 64) != 0) {
            int i6 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            list2 = graphResponse.candles;
        } else {
            list2 = list;
        }
        return graphResponse.copy(num3, str7, str5, str8, num4, str6, list2);
    }
}
