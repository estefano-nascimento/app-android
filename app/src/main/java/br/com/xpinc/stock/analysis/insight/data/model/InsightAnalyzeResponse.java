package br.com.xpinc.stock.analysis.insight.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightAnalyzeResponse;", "", "", "title", "date", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPAnalyzeResponse;", "infoXp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPAnalyzeResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPAnalyzeResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPAnalyzeResponse;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightAnalyzeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDate", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPAnalyzeResponse;", "getInfoXp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightAnalyzeResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String date;
    private final InsightInfoXPAnalyzeResponse infoXp;
    private final String title;

    public InsightAnalyzeResponse(@Json(name = "post_title") String str, @Json(name = "post_date") String str2, @Json(name = "info_xp") InsightInfoXPAnalyzeResponse insightInfoXPAnalyzeResponse) {
        this.title = str;
        this.date = str2;
        this.infoXp = insightInfoXPAnalyzeResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightAnalyzeResponse(String str, String str2, InsightInfoXPAnalyzeResponse insightInfoXPAnalyzeResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 19;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 80 / 0;
            }
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 105;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i6 = IsEnabledMessage + 25;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 36 / 0;
            }
            int i8 = 2 % 2;
            insightInfoXPAnalyzeResponse = null;
        }
        this(str, str2, insightInfoXPAnalyzeResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.date;
        InsightInfoXPAnalyzeResponse insightInfoXPAnalyzeResponse = this.infoXp;
        StringBuilder sb = new StringBuilder("InsightAnalyzeResponse(title=");
        sb.append(str);
        sb.append(", date=");
        sb.append(str2);
        sb.append(", infoXp=");
        sb.append(insightInfoXPAnalyzeResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.date;
        if (str2 == null) {
            int i4 = FlutterError;
            int i5 = i4 + 13;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 53;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        InsightInfoXPAnalyzeResponse insightInfoXPAnalyzeResponse = this.infoXp;
        return (((iHashCode2 * 31) + iHashCode) * 31) + (insightInfoXPAnalyzeResponse != null ? insightInfoXPAnalyzeResponse.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final InsightInfoXPAnalyzeResponse getInfoXp() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        InsightInfoXPAnalyzeResponse insightInfoXPAnalyzeResponse = this.infoXp;
        int i5 = i3 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return insightInfoXPAnalyzeResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsightAnalyzeResponse)) {
            int i2 = FlutterError + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        InsightAnalyzeResponse insightAnalyzeResponse = (InsightAnalyzeResponse) other;
        if (!Intrinsics.areEqual(this.title, insightAnalyzeResponse.title)) {
            int i4 = FlutterError + 89;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.date, insightAnalyzeResponse.date)) {
            return false;
        }
        if (Intrinsics.areEqual(this.infoXp, insightAnalyzeResponse.infoXp)) {
            return true;
        }
        int i6 = FlutterError + 99;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final InsightAnalyzeResponse copy(@Json(name = "post_title") String title, @Json(name = "post_date") String date, @Json(name = "info_xp") InsightInfoXPAnalyzeResponse infoXp) {
        int i = 2 % 2;
        InsightAnalyzeResponse insightAnalyzeResponse = new InsightAnalyzeResponse(title, date, infoXp);
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return insightAnalyzeResponse;
        }
        throw null;
    }

    public final InsightInfoXPAnalyzeResponse component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InsightInfoXPAnalyzeResponse insightInfoXPAnalyzeResponse = this.infoXp;
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return insightInfoXPAnalyzeResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    public static /* synthetic */ InsightAnalyzeResponse copy$default(InsightAnalyzeResponse insightAnalyzeResponse, String str, String str2, InsightInfoXPAnalyzeResponse insightInfoXPAnalyzeResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 71;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = insightAnalyzeResponse.title;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 77;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = insightAnalyzeResponse.date;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 29;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            insightInfoXPAnalyzeResponse = insightAnalyzeResponse.infoXp;
        }
        return insightAnalyzeResponse.copy(str, str2, insightInfoXPAnalyzeResponse);
    }

    public InsightAnalyzeResponse() {
        this(null, null, null, 7, null);
    }
}
