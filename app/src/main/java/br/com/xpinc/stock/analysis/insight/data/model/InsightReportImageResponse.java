package br.com.xpinc.stock.analysis.insight.data.model;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportImageResponse;", "", "", "imageUrl", DynamicLink.Builder.KEY_LINK, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportImageResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getImageUrl", "getLink"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightReportImageResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String imageUrl;
    private final String link;

    public InsightReportImageResponse(@Json(name = "img") String str, @Json(name = DynamicLink.Builder.KEY_LINK) String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.imageUrl = str;
        this.link = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.imageUrl;
        String str2 = this.link;
        StringBuilder sb = new StringBuilder("InsightReportImageResponse(imageUrl=");
        sb.append(str);
        sb.append(", link=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.imageUrl.hashCode();
        return i3 == 0 ? (iHashCode << 109) >>> this.link.hashCode() : (iHashCode * 31) + this.link.hashCode();
    }

    public final String getLink() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.link;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
        return str;
    }

    public final String getImageUrl() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.imageUrl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this != other) {
            if (other instanceof InsightReportImageResponse) {
                InsightReportImageResponse insightReportImageResponse = (InsightReportImageResponse) other;
                return Intrinsics.areEqual(this.imageUrl, insightReportImageResponse.imageUrl) && Intrinsics.areEqual(this.link, insightReportImageResponse.link);
            }
            int i2 = ColorUtilsCompanion + 121;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = ColorUtilsCompanion + 65;
        int i5 = i4 % 128;
        FlutterError = i5;
        boolean z = i4 % 2 == 0;
        int i6 = i5 + 53;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final InsightReportImageResponse copy(@Json(name = "img") String imageUrl, @Json(name = DynamicLink.Builder.KEY_LINK) String link) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(imageUrl, "");
        Intrinsics.checkNotNullParameter(link, "");
        InsightReportImageResponse insightReportImageResponse = new InsightReportImageResponse(imageUrl, link);
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return insightReportImageResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.link;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 1 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.imageUrl;
        int i4 = i3 + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ InsightReportImageResponse copy$default(InsightReportImageResponse insightReportImageResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 25;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = insightReportImageResponse.imageUrl;
            if (i7 != 0) {
                int i8 = 12 / 0;
            }
        }
        if ((i & 2) != 0) {
            int i9 = FlutterError + 99;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            str2 = insightReportImageResponse.link;
        }
        InsightReportImageResponse insightReportImageResponseCopy = insightReportImageResponse.copy(str, str2);
        int i11 = FlutterError + 21;
        ColorUtilsCompanion = i11 % 128;
        int i12 = i11 % 2;
        return insightReportImageResponseCopy;
    }
}
