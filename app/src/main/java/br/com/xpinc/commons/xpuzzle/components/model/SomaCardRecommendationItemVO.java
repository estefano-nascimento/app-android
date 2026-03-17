package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017Jp\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b(\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b)\u0010\u000fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardRecommendationItemVO;", "", "", "title", "caption", "description", "action", "leftImageName", "leftImageURL", "rightIconName", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analyticsModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardRecommendationItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getCaption", "getDescription", "getAction", "getLeftImageName", "getLeftImageURL", "getRightIconName", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalyticsModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCardRecommendationItemVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final AnalyticsModel analyticsModel;
    private final String caption;
    private final String description;
    private final String leftImageName;
    private final String leftImageURL;
    private final String rightIconName;
    private final String title;

    public SomaCardRecommendationItemVO(@JsonProperty("title") String str, @JsonProperty("caption") String str2, @JsonProperty("description") String str3, @JsonProperty("action") String str4, @JsonProperty("leftImageName") String str5, @JsonProperty("leftImageURL") String str6, @JsonProperty("rightIconName") String str7, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        this.title = str;
        this.caption = str2;
        this.description = str3;
        this.action = str4;
        this.leftImageName = str5;
        this.leftImageURL = str6;
        this.rightIconName = str7;
        this.analyticsModel = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCardRecommendationItemVO(String str, String str2, String str3, String str4, String str5, String str6, String str7, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 83;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            str8 = null;
        } else {
            str8 = str;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str9 = null;
        } else {
            str9 = str2;
        }
        if ((i & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                analyticsModel.hashCode();
                throw null;
            }
            str10 = null;
        } else {
            str10 = str3;
        }
        String str13 = (i & 8) != 0 ? null : str4;
        if ((i & 16) != 0) {
            int i7 = IsEnabledMessageCompanion + 65;
            int i8 = i7 % 128;
            ColorUtilsCompanion = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 81;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 2 % 2;
            }
            str11 = null;
        } else {
            str11 = str5;
        }
        String str14 = (i & 32) != 0 ? null : str6;
        if ((i & 64) != 0) {
            int i12 = 2 % 2;
            str12 = null;
        } else {
            str12 = str7;
        }
        this(str8, str9, str10, str13, str11, str14, str12, (i & 128) == 0 ? analyticsModel : null);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.caption;
        String str3 = this.description;
        String str4 = this.action;
        String str5 = this.leftImageName;
        String str6 = this.leftImageURL;
        String str7 = this.rightIconName;
        AnalyticsModel analyticsModel = this.analyticsModel;
        StringBuilder sb = new StringBuilder("SomaCardRecommendationItemVO(title=");
        sb.append(str);
        sb.append(", caption=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", action=");
        sb.append(str4);
        sb.append(", leftImageName=");
        sb.append(str5);
        sb.append(", leftImageURL=");
        sb.append(str6);
        sb.append(", rightIconName=");
        sb.append(str7);
        sb.append(", analyticsModel=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        String str = this.title;
        int iHashCode5 = 0;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        String str2 = this.caption;
        if (str2 == null) {
            int i2 = IsEnabledMessageCompanion + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.description;
        int iHashCode7 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.action;
        if (str4 == null) {
            int i4 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str4.hashCode();
        }
        String str5 = this.leftImageName;
        if (str5 == null) {
            int i6 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str5.hashCode();
        }
        String str6 = this.leftImageURL;
        int iHashCode8 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.rightIconName;
        if (str7 == null) {
            int i8 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str7.hashCode();
        }
        AnalyticsModel analyticsModel = this.analyticsModel;
        if (analyticsModel != null) {
            int i10 = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                analyticsModel.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode5 = analyticsModel.hashCode();
        }
        return (((((((((((((iHashCode6 * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode8) * 31) + iHashCode4) * 31) + iHashCode5;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getRightIconName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.rightIconName;
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLeftImageURL() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.leftImageURL;
        int i4 = i3 + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getLeftImageName() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.leftImageName;
            int i4 = 14 / 0;
        } else {
            str = this.leftImageName;
        }
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCaption() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.caption;
        }
        throw null;
    }

    public final AnalyticsModel getAnalyticsModel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AnalyticsModel analyticsModel = this.analyticsModel;
        int i4 = i2 + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsModel;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.action;
        int i4 = i2 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaCardRecommendationItemVO)) {
            int i2 = ColorUtilsCompanion + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        SomaCardRecommendationItemVO somaCardRecommendationItemVO = (SomaCardRecommendationItemVO) other;
        if (!Intrinsics.areEqual(this.title, somaCardRecommendationItemVO.title)) {
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.caption, somaCardRecommendationItemVO.caption) || !Intrinsics.areEqual(this.description, somaCardRecommendationItemVO.description) || !Intrinsics.areEqual(this.action, somaCardRecommendationItemVO.action) || !Intrinsics.areEqual(this.leftImageName, somaCardRecommendationItemVO.leftImageName) || !Intrinsics.areEqual(this.leftImageURL, somaCardRecommendationItemVO.leftImageURL)) {
            return false;
        }
        if (Intrinsics.areEqual(this.rightIconName, somaCardRecommendationItemVO.rightIconName)) {
            return !(Intrinsics.areEqual(this.analyticsModel, somaCardRecommendationItemVO.analyticsModel) ^ true);
        }
        int i6 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i6 % 128;
        return i6 % 2 == 0;
    }

    public final SomaCardRecommendationItemVO copy(@JsonProperty("title") String title, @JsonProperty("caption") String caption, @JsonProperty("description") String description, @JsonProperty("action") String action, @JsonProperty("leftImageName") String leftImageName, @JsonProperty("leftImageURL") String leftImageURL, @JsonProperty("rightIconName") String rightIconName, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        SomaCardRecommendationItemVO somaCardRecommendationItemVO = new SomaCardRecommendationItemVO(title, caption, description, action, leftImageName, leftImageURL, rightIconName, analyticsModel);
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return somaCardRecommendationItemVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return analyticsModel;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.rightIconName;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 11 / 0;
        }
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.leftImageURL;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.leftImageName;
        int i4 = i3 + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 45 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.action;
        int i4 = i3 + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.caption;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SomaCardRecommendationItemVO copy$default(SomaCardRecommendationItemVO somaCardRecommendationItemVO, String str, String str2, String str3, String str4, String str5, String str6, String str7, AnalyticsModel analyticsModel, int i, Object obj) {
        String str8;
        String str9;
        AnalyticsModel analyticsModel2;
        int i2 = 2 % 2;
        String str10 = (i & 1) != 0 ? somaCardRecommendationItemVO.title : str;
        String str11 = (i & 2) != 0 ? somaCardRecommendationItemVO.caption : str2;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str8 = somaCardRecommendationItemVO.description;
                int i4 = 42 / 0;
            } else {
                str8 = somaCardRecommendationItemVO.description;
            }
        } else {
            str8 = str3;
        }
        if ((i & 8) != 0) {
            str9 = somaCardRecommendationItemVO.action;
            int i5 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            str9 = str4;
        }
        String str12 = (i & 16) != 0 ? somaCardRecommendationItemVO.leftImageName : str5;
        String str13 = (i & 32) != 0 ? somaCardRecommendationItemVO.leftImageURL : str6;
        String str14 = (i & 64) != 0 ? somaCardRecommendationItemVO.rightIconName : str7;
        if ((i & 128) != 0) {
            int i7 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                AnalyticsModel analyticsModel3 = somaCardRecommendationItemVO.analyticsModel;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            analyticsModel2 = somaCardRecommendationItemVO.analyticsModel;
        } else {
            analyticsModel2 = analyticsModel;
        }
        return somaCardRecommendationItemVO.copy(str10, str11, str8, str9, str12, str13, str14, analyticsModel2);
    }

    public SomaCardRecommendationItemVO() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
