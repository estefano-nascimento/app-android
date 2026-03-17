package br.com.xpinc.stock.analysis.insight.data.model;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ>\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportPostResponse;", "", "", "title", DynamicLink.Builder.KEY_LINK, "date", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportImageResponse;", "info_xp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportImageResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportImageResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportImageResponse;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportPostResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getLink", "getDate", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportImageResponse;", "getInfo_xp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightReportPostResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String date;
    private final InsightReportImageResponse info_xp;
    private final String link;
    private final String title;

    public InsightReportPostResponse(@Json(name = "post_title") String str, @Json(name = DynamicLink.Builder.KEY_LINK) String str2, @Json(name = "post_date") String str3, @Json(name = "info_xp") InsightReportImageResponse insightReportImageResponse) {
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.link = str2;
        this.date = str3;
        this.info_xp = insightReportImageResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.link;
        String str3 = this.date;
        InsightReportImageResponse insightReportImageResponse = this.info_xp;
        StringBuilder sb = new StringBuilder("InsightReportPostResponse(title=");
        sb.append(str);
        sb.append(", link=");
        sb.append(str2);
        sb.append(", date=");
        sb.append(str3);
        sb.append(", info_xp=");
        sb.append(insightReportImageResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int iHashCode3 = 0;
        if (str == null) {
            int i5 = i3 + 101;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i7 = ColorUtils + 45;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 4 / 4;
            }
        }
        String str2 = this.link;
        if (str2 == null) {
            int i9 = IsEnabledMessage + 123;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        int iHashCode4 = this.date.hashCode();
        InsightReportImageResponse insightReportImageResponse = this.info_xp;
        if (insightReportImageResponse != null) {
            int i11 = ColorUtils + 101;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 == 0) {
                insightReportImageResponse.hashCode();
                throw null;
            }
            iHashCode3 = insightReportImageResponse.hashCode();
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iHashCode3;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.link;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InsightReportImageResponse getInfo_xp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        InsightReportImageResponse insightReportImageResponse = this.info_xp;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return insightReportImageResponse;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 58 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsightReportPostResponse)) {
            return false;
        }
        InsightReportPostResponse insightReportPostResponse = (InsightReportPostResponse) other;
        if (!Intrinsics.areEqual(this.title, insightReportPostResponse.title)) {
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.link, insightReportPostResponse.link)) {
            return Intrinsics.areEqual(this.date, insightReportPostResponse.date) && Intrinsics.areEqual(this.info_xp, insightReportPostResponse.info_xp);
        }
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final InsightReportPostResponse copy(@Json(name = "post_title") String title, @Json(name = DynamicLink.Builder.KEY_LINK) String link, @Json(name = "post_date") String date, @Json(name = "info_xp") InsightReportImageResponse info_xp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        InsightReportPostResponse insightReportPostResponse = new InsightReportPostResponse(title, link, date, info_xp);
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return insightReportPostResponse;
    }

    public final InsightReportImageResponse component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        InsightReportImageResponse insightReportImageResponse = this.info_xp;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return insightReportImageResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 45;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 20 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.link;
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        return str;
    }

    public static /* synthetic */ InsightReportPostResponse copy$default(InsightReportPostResponse insightReportPostResponse, String str, String str2, String str3, InsightReportImageResponse insightReportImageResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 119;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = insightReportPostResponse.title;
        }
        if ((i & 2) != 0) {
            str2 = insightReportPostResponse.link;
        }
        if ((i & 4) != 0) {
            str3 = insightReportPostResponse.date;
            int i8 = i3 + 1;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 8) != 0) {
            int i10 = i3 + 17;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            insightReportImageResponse = insightReportPostResponse.info_xp;
        }
        return insightReportPostResponse.copy(str, str2, str3, insightReportImageResponse);
    }
}
