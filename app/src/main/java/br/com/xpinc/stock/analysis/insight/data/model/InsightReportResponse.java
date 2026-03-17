package br.com.xpinc.stock.analysis.insight.data.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\u00020\u00002\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportResponse;", "", "", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportPostResponse;", "posts", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getPosts"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightReportResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final List<InsightReportPostResponse> posts;

    public InsightReportResponse(@Json(name = "posts") List<InsightReportPostResponse> list) {
        this.posts = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<InsightReportPostResponse> list = this.posts;
        StringBuilder sb = new StringBuilder("InsightReportResponse(posts=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<InsightReportPostResponse> list = this.posts;
        int iHashCode = list == null ? 0 : list.hashCode();
        int i3 = IsEnabledMessage + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final List<InsightReportPostResponse> getPosts() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<InsightReportPostResponse> list = this.posts;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InsightReportResponse)) {
            return false;
        }
        Object obj = null;
        if (!Intrinsics.areEqual(this.posts, ((InsightReportResponse) other).posts)) {
            int i4 = IsEnabledMessage + 71;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            throw null;
        }
        int i5 = IsEnabledMessage + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return true;
        }
        obj.hashCode();
        throw null;
    }

    public final InsightReportResponse copy(@Json(name = "posts") List<InsightReportPostResponse> posts) {
        int i = 2 % 2;
        InsightReportResponse insightReportResponse = new InsightReportResponse(posts);
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return insightReportResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<InsightReportPostResponse> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<InsightReportPostResponse> list = this.posts;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InsightReportResponse copy$default(InsightReportResponse insightReportResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i & 1;
        if (i3 % 2 != 0 ? i4 != 0 : i4 != 0) {
            list = insightReportResponse.posts;
        }
        InsightReportResponse insightReportResponseCopy = insightReportResponse.copy(list);
        int i5 = FlutterError + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return insightReportResponseCopy;
    }
}
