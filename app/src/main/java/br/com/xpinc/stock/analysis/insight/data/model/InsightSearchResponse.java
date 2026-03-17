package br.com.xpinc.stock.analysis.insight.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightSearchResponse;", "", "", "id", "<init>", "(Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/Integer;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightSearchResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightSearchResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Integer id;

    public InsightSearchResponse(@Json(name = "ID") Integer num) {
        this.id = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightSearchResponse(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 75;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 67;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            num = null;
        }
        this(num);
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.id;
        StringBuilder sb = new StringBuilder("InsightSearchResponse(id=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.id;
        int iHashCode = num == null ? 0 : num.hashCode();
        int i3 = IsEnabledMessageCompanion + 77;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 37 / 0;
        }
        return iHashCode;
    }

    public final Integer getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.id;
        int i5 = i2 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsightSearchResponse)) {
            int i4 = i3 + 103;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.id, ((InsightSearchResponse) other).id)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 85;
        FlutterError = i6 % 128;
        return i6 % 2 == 0;
    }

    public final InsightSearchResponse copy(@Json(name = "ID") Integer id) {
        int i = 2 % 2;
        InsightSearchResponse insightSearchResponse = new InsightSearchResponse(id);
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 87 / 0;
        }
        return insightSearchResponse;
    }

    public final Integer component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.id;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return num;
    }

    public static /* synthetic */ InsightSearchResponse copy$default(InsightSearchResponse insightSearchResponse, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            num = insightSearchResponse.id;
        }
        InsightSearchResponse insightSearchResponseCopy = insightSearchResponse.copy(num);
        int i4 = IsEnabledMessageCompanion + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return insightSearchResponseCopy;
    }

    public InsightSearchResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
