package br.com.xpinc.stock.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/InsightItemVO;", "", "", "title", ErrorBundle.SUMMARY_ENTRY, "date", "dateString", "image", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/dynamic/data/model/InsightItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSummary", "getDate", "getDateString", "getImage", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightItemVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String action;
    private final String date;
    private final String dateString;
    private final String image;
    private final String summary;
    private final String title;

    @JsonCreator
    public InsightItemVO(@JsonProperty("title") String str, @JsonProperty(ErrorBundle.SUMMARY_ENTRY) String str2, @JsonProperty("date") String str3, @JsonProperty("dateString") String str4, @JsonProperty("image") String str5, @JsonProperty("action") String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.title = str;
        this.summary = str2;
        this.date = str3;
        this.dateString = str4;
        this.image = str5;
        this.action = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightItemVO(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 57;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 71;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str2 = " ";
        }
        this(str, str2, str3, str4, str5, str6);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.summary;
        String str3 = this.date;
        String str4 = this.dateString;
        String str5 = this.image;
        String str6 = this.action;
        StringBuilder sb = new StringBuilder("InsightItemVO(title=");
        sb.append(str);
        sb.append(", summary=");
        sb.append(str2);
        sb.append(", date=");
        sb.append(str3);
        sb.append(", dateString=");
        sb.append(str4);
        sb.append(", image=");
        sb.append(str5);
        sb.append(", action=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.title.hashCode() * 31) + this.summary.hashCode()) * 31) + this.date.hashCode()) * 31) + this.dateString.hashCode()) * 31) + this.image.hashCode()) * 31) + this.action.hashCode();
        int i4 = IsEnabledMessage + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSummary() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.summary;
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.image;
        int i4 = i3 + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getDateString() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.dateString;
        int i4 = i2 + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.action;
        int i4 = i3 + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 15;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof InsightItemVO)) {
            int i8 = i2 + 95;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        InsightItemVO insightItemVO = (InsightItemVO) other;
        if (!Intrinsics.areEqual(this.title, insightItemVO.title)) {
            int i10 = IsEnabledMessage + 19;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.summary, insightItemVO.summary)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.date, insightItemVO.date)) {
            int i12 = IsEnabledMessage + 29;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.dateString, insightItemVO.dateString) || !Intrinsics.areEqual(this.image, insightItemVO.image)) {
            return false;
        }
        if (Intrinsics.areEqual(this.action, insightItemVO.action)) {
            return true;
        }
        int i14 = ColorUtils + 39;
        IsEnabledMessage = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    public final InsightItemVO copy(@JsonProperty("title") String title, @JsonProperty(ErrorBundle.SUMMARY_ENTRY) String summary, @JsonProperty("date") String date, @JsonProperty("dateString") String dateString, @JsonProperty("image") String image, @JsonProperty("action") String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(summary, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(dateString, "");
        Intrinsics.checkNotNullParameter(image, "");
        Intrinsics.checkNotNullParameter(action, "");
        InsightItemVO insightItemVO = new InsightItemVO(title, summary, date, dateString, image, action);
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return insightItemVO;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.image;
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.dateString;
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.summary;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InsightItemVO copy$default(InsightItemVO insightItemVO, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        String str7;
        String str8;
        String str9;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 17;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        String str10 = (i3 % 2 == 0 && (i & 1) != 0) ? insightItemVO.title : str;
        if ((i & 2) != 0) {
            int i5 = i4 + 21;
            int i6 = i5 % 128;
            ColorUtils = i6;
            if (i5 % 2 == 0) {
                str7 = insightItemVO.summary;
                int i7 = 22 / 0;
            } else {
                str7 = insightItemVO.summary;
            }
            int i8 = i6 + 35;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        } else {
            str7 = str2;
        }
        if ((i & 4) != 0) {
            int i10 = IsEnabledMessage + 83;
            ColorUtils = i10 % 128;
            if (i10 % 2 == 0) {
                String str11 = insightItemVO.date;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str8 = insightItemVO.date;
        } else {
            str8 = str3;
        }
        if ((i & 8) != 0) {
            str9 = insightItemVO.dateString;
            int i11 = IsEnabledMessage + 117;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
        } else {
            str9 = str4;
        }
        return insightItemVO.copy(str10, str7, str8, str9, (i & 16) != 0 ? insightItemVO.image : str5, (i & 32) != 0 ? insightItemVO.action : str6);
    }
}
