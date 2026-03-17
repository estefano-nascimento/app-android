package br.com.xpinc.stock.analysis.insight.data.model;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JX\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b&\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b'\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightContentResponse;", "", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPResponse;", "infoXp", "", DynamicLink.Builder.KEY_LINK, "postName", "date", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRenderedResponse;", "rendered", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCustomDataResponse;", "customData", "<init>", "(Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRenderedResponse;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCustomDataResponse;)V", "component1", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPResponse;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRenderedResponse;", "component6", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCustomDataResponse;", "copy", "(Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRenderedResponse;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCustomDataResponse;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightContentResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPResponse;", "getInfoXp", "Ljava/lang/String;", "getLink", "getPostName", "getDate", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightRenderedResponse;", "getRendered", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCustomDataResponse;", "getCustomData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightContentResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final InsightCustomDataResponse customData;
    private final String date;
    private final InsightInfoXPResponse infoXp;
    private final String link;
    private final String postName;
    private final InsightRenderedResponse rendered;

    public InsightContentResponse(@Json(name = "info_xp") InsightInfoXPResponse insightInfoXPResponse, @Json(name = DynamicLink.Builder.KEY_LINK) String str, @Json(name = "post_name") String str2, @Json(name = "post_date") String str3, @Json(name = "title") InsightRenderedResponse insightRenderedResponse, @Json(name = "custom_data") InsightCustomDataResponse insightCustomDataResponse) {
        this.infoXp = insightInfoXPResponse;
        this.link = str;
        this.postName = str2;
        this.date = str3;
        this.rendered = insightRenderedResponse;
        this.customData = insightCustomDataResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightContentResponse(InsightInfoXPResponse insightInfoXPResponse, String str, String str2, String str3, InsightRenderedResponse insightRenderedResponse, InsightCustomDataResponse insightCustomDataResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        InsightRenderedResponse insightRenderedResponse2;
        InsightCustomDataResponse insightCustomDataResponse2 = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 80 / 0;
            }
            insightInfoXPResponse = null;
        }
        if ((i & 2) != 0) {
            int i4 = 2 % 2;
            str4 = null;
        } else {
            str4 = str;
        }
        String str5 = (i & 4) != 0 ? null : str2;
        String str6 = (i & 8) != 0 ? null : str3;
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                insightCustomDataResponse2.hashCode();
                throw null;
            }
            int i6 = 2 % 2;
            insightRenderedResponse2 = null;
        } else {
            insightRenderedResponse2 = insightRenderedResponse;
        }
        if ((i & 32) != 0) {
            int i7 = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
        } else {
            insightCustomDataResponse2 = insightCustomDataResponse;
        }
        this(insightInfoXPResponse, str4, str5, str6, insightRenderedResponse2, insightCustomDataResponse2);
    }

    public final String toString() {
        int i = 2 % 2;
        InsightInfoXPResponse insightInfoXPResponse = this.infoXp;
        String str = this.link;
        String str2 = this.postName;
        String str3 = this.date;
        InsightRenderedResponse insightRenderedResponse = this.rendered;
        InsightCustomDataResponse insightCustomDataResponse = this.customData;
        StringBuilder sb = new StringBuilder("InsightContentResponse(infoXp=");
        sb.append(insightInfoXPResponse);
        sb.append(", link=");
        sb.append(str);
        sb.append(", postName=");
        sb.append(str2);
        sb.append(", date=");
        sb.append(str3);
        sb.append(", rendered=");
        sb.append(insightRenderedResponse);
        sb.append(", customData=");
        sb.append(insightCustomDataResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        InsightInfoXPResponse insightInfoXPResponse = this.infoXp;
        int iHashCode3 = insightInfoXPResponse == null ? 0 : insightInfoXPResponse.hashCode();
        String str = this.link;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.postName;
        if (str2 == null) {
            int i4 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.date;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        InsightRenderedResponse insightRenderedResponse = this.rendered;
        int iHashCode5 = insightRenderedResponse == null ? 0 : insightRenderedResponse.hashCode();
        InsightCustomDataResponse insightCustomDataResponse = this.customData;
        return (((((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (insightCustomDataResponse != null ? insightCustomDataResponse.hashCode() : 0);
    }

    public final InsightRenderedResponse getRendered() {
        InsightRenderedResponse insightRenderedResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            insightRenderedResponse = this.rendered;
            int i4 = 94 / 0;
        } else {
            insightRenderedResponse = this.rendered;
        }
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return insightRenderedResponse;
    }

    public final String getPostName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.postName;
        int i5 = i3 + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getLink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.link;
        if (i3 == 0) {
            int i4 = 64 / 0;
        }
        return str;
    }

    public final InsightInfoXPResponse getInfoXp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        InsightInfoXPResponse insightInfoXPResponse = this.infoXp;
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return insightInfoXPResponse;
        }
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final InsightCustomDataResponse getCustomData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        InsightCustomDataResponse insightCustomDataResponse = this.customData;
        int i4 = i2 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return insightCustomDataResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsightContentResponse)) {
            return false;
        }
        InsightContentResponse insightContentResponse = (InsightContentResponse) other;
        if (!Intrinsics.areEqual(this.infoXp, insightContentResponse.infoXp)) {
            int i2 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.link, insightContentResponse.link)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.postName, insightContentResponse.postName)) {
            int i3 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i3 % 128;
            return i3 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.date, insightContentResponse.date) || !Intrinsics.areEqual(this.rendered, insightContentResponse.rendered)) {
            return false;
        }
        if (Intrinsics.areEqual(this.customData, insightContentResponse.customData)) {
            return true;
        }
        int i4 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final InsightContentResponse copy(@Json(name = "info_xp") InsightInfoXPResponse infoXp, @Json(name = DynamicLink.Builder.KEY_LINK) String link, @Json(name = "post_name") String postName, @Json(name = "post_date") String date, @Json(name = "title") InsightRenderedResponse rendered, @Json(name = "custom_data") InsightCustomDataResponse customData) {
        int i = 2 % 2;
        InsightContentResponse insightContentResponse = new InsightContentResponse(infoXp, link, postName, date, rendered, customData);
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return insightContentResponse;
        }
        throw null;
    }

    public final InsightCustomDataResponse component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InsightCustomDataResponse insightCustomDataResponse = this.customData;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return insightCustomDataResponse;
    }

    public final InsightRenderedResponse component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InsightRenderedResponse insightRenderedResponse = this.rendered;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return insightRenderedResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.postName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.link;
        int i5 = i2 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final InsightInfoXPResponse component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InsightInfoXPResponse insightInfoXPResponse = this.infoXp;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return insightInfoXPResponse;
    }

    public static /* synthetic */ InsightContentResponse copy$default(InsightContentResponse insightContentResponse, InsightInfoXPResponse insightInfoXPResponse, String str, String str2, String str3, InsightRenderedResponse insightRenderedResponse, InsightCustomDataResponse insightCustomDataResponse, int i, Object obj) {
        String str4;
        String str5;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        InsightInfoXPResponse insightInfoXPResponse2 = (i & 1) != 0 ? insightContentResponse.infoXp : insightInfoXPResponse;
        if ((i & 2) != 0) {
            int i6 = i3 + 83;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                String str6 = insightContentResponse.link;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str4 = insightContentResponse.link;
        } else {
            str4 = str;
        }
        String str7 = (i & 4) != 0 ? insightContentResponse.postName : str2;
        if ((i & 8) != 0) {
            int i7 = i3 + 65;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str5 = insightContentResponse.date;
        } else {
            str5 = str3;
        }
        return insightContentResponse.copy(insightInfoXPResponse2, str4, str7, str5, (i & 16) != 0 ? insightContentResponse.rendered : insightRenderedResponse, (i & 32) != 0 ? insightContentResponse.customData : insightCustomDataResponse);
    }

    public InsightContentResponse() {
        this(null, null, null, null, null, null, 63, null);
    }
}
