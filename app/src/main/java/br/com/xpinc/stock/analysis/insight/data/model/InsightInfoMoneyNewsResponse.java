package br.com.xpinc.stock.analysis.insight.data.model;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JL\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyNewsResponse;", "", "", "date", DynamicLink.Builder.KEY_LINK, "title", ErrorBundle.SUMMARY_ENTRY, "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyImageInfo;", "imageInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyImageInfo;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyImageInfo;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyImageInfo;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyNewsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDate", "getLink", "getTitle", "getSummary", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyImageInfo;", "getImageInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightInfoMoneyNewsResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String date;
    private final InsightInfoMoneyImageInfo imageInfo;
    private final String link;
    private final String summary;
    private final String title;

    public InsightInfoMoneyNewsResponse(@Json(name = "date") String str, @Json(name = DynamicLink.Builder.KEY_LINK) String str2, @Json(name = "title") String str3, @Json(name = ErrorBundle.SUMMARY_ENTRY) String str4, @Json(name = "image") InsightInfoMoneyImageInfo insightInfoMoneyImageInfo) {
        this.date = str;
        this.link = str2;
        this.title = str3;
        this.summary = str4;
        this.imageInfo = insightInfoMoneyImageInfo;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.date;
        String str2 = this.link;
        String str3 = this.title;
        String str4 = this.summary;
        InsightInfoMoneyImageInfo insightInfoMoneyImageInfo = this.imageInfo;
        StringBuilder sb = new StringBuilder("InsightInfoMoneyNewsResponse(date=");
        sb.append(str);
        sb.append(", link=");
        sb.append(str2);
        sb.append(", title=");
        sb.append(str3);
        sb.append(", summary=");
        sb.append(str4);
        sb.append(", imageInfo=");
        sb.append(insightInfoMoneyImageInfo);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.date;
        int iHashCode3 = 0;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.link;
        if (str2 == null) {
            int i4 = FlutterError + 13;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.title;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.summary;
        if (str4 == null) {
            int i6 = FlutterError + 55;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str4.hashCode();
        }
        InsightInfoMoneyImageInfo insightInfoMoneyImageInfo = this.imageInfo;
        if (insightInfoMoneyImageInfo != null) {
            int i8 = IsEnabledMessageCompanion + 57;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            iHashCode3 = insightInfoMoneyImageInfo.hashCode();
        }
        return (((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode5) * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return str;
    }

    public final String getSummary() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.summary;
        }
        throw null;
    }

    public final String getLink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.link;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final InsightInfoMoneyImageInfo getImageInfo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.imageInfo;
        }
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsightInfoMoneyNewsResponse)) {
            int i4 = i3 + 25;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }
        InsightInfoMoneyNewsResponse insightInfoMoneyNewsResponse = (InsightInfoMoneyNewsResponse) other;
        if (!Intrinsics.areEqual(this.date, insightInfoMoneyNewsResponse.date)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.link, insightInfoMoneyNewsResponse.link)) {
            int i5 = FlutterError + 115;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, insightInfoMoneyNewsResponse.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.summary, insightInfoMoneyNewsResponse.summary)) {
            return !(Intrinsics.areEqual(this.imageInfo, insightInfoMoneyNewsResponse.imageInfo) ^ true);
        }
        int i7 = IsEnabledMessageCompanion + 51;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final InsightInfoMoneyNewsResponse copy(@Json(name = "date") String date, @Json(name = DynamicLink.Builder.KEY_LINK) String link, @Json(name = "title") String title, @Json(name = ErrorBundle.SUMMARY_ENTRY) String summary, @Json(name = "image") InsightInfoMoneyImageInfo imageInfo) {
        int i = 2 % 2;
        InsightInfoMoneyNewsResponse insightInfoMoneyNewsResponse = new InsightInfoMoneyNewsResponse(date, link, title, summary, imageInfo);
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
        return insightInfoMoneyNewsResponse;
    }

    public final InsightInfoMoneyImageInfo component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        InsightInfoMoneyImageInfo insightInfoMoneyImageInfo = this.imageInfo;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return insightInfoMoneyImageInfo;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.summary;
            int i4 = 18 / 0;
        } else {
            str = this.summary;
        }
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 58 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.link;
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
        return str;
    }

    public static /* synthetic */ InsightInfoMoneyNewsResponse copy$default(InsightInfoMoneyNewsResponse insightInfoMoneyNewsResponse, String str, String str2, String str3, String str4, InsightInfoMoneyImageInfo insightInfoMoneyImageInfo, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = insightInfoMoneyNewsResponse.date;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 23;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str2 = insightInfoMoneyNewsResponse.link;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = insightInfoMoneyNewsResponse.title;
            int i5 = FlutterError + 19;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = insightInfoMoneyNewsResponse.summary;
            int i7 = FlutterError + 109;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            int i9 = FlutterError + 65;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                InsightInfoMoneyImageInfo insightInfoMoneyImageInfo2 = insightInfoMoneyNewsResponse.imageInfo;
                throw null;
            }
            insightInfoMoneyImageInfo = insightInfoMoneyNewsResponse.imageInfo;
        }
        return insightInfoMoneyNewsResponse.copy(str5, str6, str7, str8, insightInfoMoneyImageInfo);
    }
}
