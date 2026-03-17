package rico.com.br.library.bull.socketsdk.data.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0001\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018Jj\u0010\u0019\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00042\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b\u0006\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b&\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b'\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b(\u0010\u0012R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010\u0018"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/GraphResponse;", "", "", "code", "", "codeMsg", "isLastPiece", "piece", "requestId", "candleTimeFec", "", "Lrico/com/br/library/bull/socketsdk/data/model/GraphPointResponse;", "candles", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lrico/com/br/library/bull/socketsdk/data/model/GraphResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/Integer;", "getCode", "Ljava/lang/String;", "getCodeMsg", "getPiece", "getRequestId", "getCandleTimeFec", "Ljava/util/List;", "getCandles"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GraphResponse {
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
        return sb.toString();
    }

    public final String isLastPiece() {
        return this.isLastPiece;
    }

    public final int hashCode() {
        Integer num = this.code;
        int iHashCode = num == null ? 0 : num.hashCode();
        String str = this.codeMsg;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.isLastPiece;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.piece;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        Integer num2 = this.requestId;
        int iHashCode5 = num2 == null ? 0 : num2.hashCode();
        String str4 = this.candleTimeFec;
        int iHashCode6 = str4 == null ? 0 : str4.hashCode();
        List<GraphPointResponse> list = this.candles;
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final Integer getRequestId() {
        return this.requestId;
    }

    public final String getPiece() {
        return this.piece;
    }

    public final String getCodeMsg() {
        return this.codeMsg;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final List<GraphPointResponse> getCandles() {
        return this.candles;
    }

    public final String getCandleTimeFec() {
        return this.candleTimeFec;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphResponse)) {
            return false;
        }
        GraphResponse graphResponse = (GraphResponse) other;
        return Intrinsics.areEqual(this.code, graphResponse.code) && Intrinsics.areEqual(this.codeMsg, graphResponse.codeMsg) && Intrinsics.areEqual(this.isLastPiece, graphResponse.isLastPiece) && Intrinsics.areEqual(this.piece, graphResponse.piece) && Intrinsics.areEqual(this.requestId, graphResponse.requestId) && Intrinsics.areEqual(this.candleTimeFec, graphResponse.candleTimeFec) && Intrinsics.areEqual(this.candles, graphResponse.candles);
    }

    public final GraphResponse copy(@Json(name = "Code") Integer code, @Json(name = "CodeMsg") String codeMsg, @Json(name = "IsLastPiece") String isLastPiece, @Json(name = "Piece") String piece, @Json(name = "RequestId") Integer requestId, @Json(name = "CandleTimeFec") String candleTimeFec, @Json(name = "Candles") List<GraphPointResponse> candles) {
        return new GraphResponse(code, codeMsg, isLastPiece, piece, requestId, candleTimeFec, candles);
    }

    public final List<GraphPointResponse> component7() {
        return this.candles;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCandleTimeFec() {
        return this.candleTimeFec;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPiece() {
        return this.piece;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIsLastPiece() {
        return this.isLastPiece;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCodeMsg() {
        return this.codeMsg;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getCode() {
        return this.code;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GraphResponse copy$default(GraphResponse graphResponse, Integer num, String str, String str2, String str3, Integer num2, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = graphResponse.code;
        }
        if ((i & 2) != 0) {
            str = graphResponse.codeMsg;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = graphResponse.isLastPiece;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = graphResponse.piece;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            num2 = graphResponse.requestId;
        }
        Integer num3 = num2;
        if ((i & 32) != 0) {
            str4 = graphResponse.candleTimeFec;
        }
        String str8 = str4;
        if ((i & 64) != 0) {
            list = graphResponse.candles;
        }
        return graphResponse.copy(num, str5, str6, str7, num3, str8, list);
    }
}
