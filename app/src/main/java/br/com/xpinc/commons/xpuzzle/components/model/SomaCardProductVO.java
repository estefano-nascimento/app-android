package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017Jn\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b(\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b)\u0010\u000fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardProductVO;", "", "", "icon", "title", "subtitle", "description", "action", "cardSize", "linkText", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analyticsModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardProductVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getSubtitle", "getDescription", "getAction", "getCardSize", "getLinkText", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalyticsModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCardProductVO {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String action;
    private final AnalyticsModel analyticsModel;
    private final String cardSize;
    private final String description;
    private final String icon;
    private final String linkText;
    private final String subtitle;
    private final String title;

    public SomaCardProductVO(@JsonProperty("icon") String str, @JsonProperty("title") String str2, @JsonProperty("subtitle") String str3, @JsonProperty("description") String str4, @JsonProperty("action") String str5, @JsonProperty("cardSize") String str6, @JsonProperty("linkText") String str7, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        Intrinsics.checkNotNullParameter(str2, "");
        this.icon = str;
        this.title = str2;
        this.subtitle = str3;
        this.description = str4;
        this.action = str5;
        this.cardSize = str6;
        this.linkText = str7;
        this.analyticsModel = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCardProductVO(String str, String str2, String str3, String str4, String str5, String str6, String str7, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        AnalyticsModel analyticsModel2 = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str8 = null;
        } else {
            str8 = str;
        }
        String str13 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            int i4 = 2 % 2;
            str9 = null;
        } else {
            str9 = str3;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 73;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 63 / 0;
            }
            int i7 = 2 % 2;
            str10 = null;
        } else {
            str10 = str4;
        }
        String str14 = (i & 16) != 0 ? null : str5;
        if ((i & 32) != 0) {
            int i8 = ColorUtilsCompanion + 105;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str11 = null;
        } else {
            str11 = str6;
        }
        if ((i & 64) != 0) {
            int i10 = ColorUtilsCompanion + 109;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 53 / 0;
            }
            int i12 = 2 % 2;
            str12 = null;
        } else {
            str12 = str7;
        }
        if ((i & 128) != 0) {
            int i13 = ColorUtilsCompanion + 89;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
        } else {
            analyticsModel2 = analyticsModel;
        }
        this(str8, str13, str9, str10, str14, str11, str12, analyticsModel2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.description;
        String str5 = this.action;
        String str6 = this.cardSize;
        String str7 = this.linkText;
        AnalyticsModel analyticsModel = this.analyticsModel;
        StringBuilder sb = new StringBuilder("SomaCardProductVO(icon=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", subtitle=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        sb.append(", action=");
        sb.append(str5);
        sb.append(", cardSize=");
        sb.append(str6);
        sb.append(", linkText=");
        sb.append(str7);
        sb.append(", analyticsModel=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = 2 % 2;
        String str = this.icon;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode6 = this.title.hashCode();
        String str2 = this.subtitle;
        if (str2 == null) {
            int i4 = ColorUtilsCompanion + 61;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.description;
        if (str3 == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
            int i6 = FlutterError + 123;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        String str4 = this.action;
        if (str4 == null) {
            int i8 = FlutterError;
            int i9 = i8 + 31;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = i8 + 7;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str4.hashCode();
        }
        String str5 = this.cardSize;
        if (str5 == null) {
            int i13 = ColorUtilsCompanion + 25;
            FlutterError = i13 % 128;
            iHashCode5 = i13 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode5 = str5.hashCode();
        }
        String str6 = this.linkText;
        int iHashCode7 = str6 == null ? 0 : str6.hashCode();
        AnalyticsModel analyticsModel = this.analyticsModel;
        return (((((((((((((iHashCode * 31) + iHashCode6) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode7) * 31) + (analyticsModel != null ? analyticsModel.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLinkText() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.linkText;
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final String getCardSize() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.cardSize;
        int i4 = i2 + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final AnalyticsModel getAnalyticsModel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return analyticsModel;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 53;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof SomaCardProductVO)) {
            return false;
        }
        SomaCardProductVO somaCardProductVO = (SomaCardProductVO) other;
        if (!Intrinsics.areEqual(this.icon, somaCardProductVO.icon) || !Intrinsics.areEqual(this.title, somaCardProductVO.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.subtitle, somaCardProductVO.subtitle)) {
            return Intrinsics.areEqual(this.description, somaCardProductVO.description) && Intrinsics.areEqual(this.action, somaCardProductVO.action) && Intrinsics.areEqual(this.cardSize, somaCardProductVO.cardSize) && Intrinsics.areEqual(this.linkText, somaCardProductVO.linkText) && Intrinsics.areEqual(this.analyticsModel, somaCardProductVO.analyticsModel);
        }
        int i6 = FlutterError + 81;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final SomaCardProductVO copy(@JsonProperty("icon") String icon, @JsonProperty("title") String title, @JsonProperty("subtitle") String subtitle, @JsonProperty("description") String description, @JsonProperty("action") String action, @JsonProperty("cardSize") String cardSize, @JsonProperty("linkText") String linkText, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        SomaCardProductVO somaCardProductVO = new SomaCardProductVO(icon, title, subtitle, description, action, cardSize, linkText, analyticsModel);
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return somaCardProductVO;
        }
        throw null;
    }

    public final AnalyticsModel component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.linkText;
        int i5 = i2 + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.cardSize;
        int i4 = i2 + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.subtitle;
        int i4 = i2 + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.icon;
        int i4 = i3 + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return str;
    }

    public static /* synthetic */ SomaCardProductVO copy$default(SomaCardProductVO somaCardProductVO, String str, String str2, String str3, String str4, String str5, String str6, String str7, AnalyticsModel analyticsModel, int i, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        AnalyticsModel analyticsModel2;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 79;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str8 = somaCardProductVO.icon;
            int i6 = i4 + 29;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str8 = str;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtilsCompanion + 87;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str9 = somaCardProductVO.title;
        } else {
            str9 = str2;
        }
        String str12 = (i & 4) != 0 ? somaCardProductVO.subtitle : str3;
        if ((i & 8) != 0) {
            int i10 = FlutterError + 115;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            str10 = somaCardProductVO.description;
        } else {
            str10 = str4;
        }
        String str13 = (i & 16) != 0 ? somaCardProductVO.action : str5;
        if ((i & 32) != 0) {
            int i12 = ColorUtilsCompanion + 93;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            str11 = somaCardProductVO.cardSize;
        } else {
            str11 = str6;
        }
        String str14 = (i & 64) != 0 ? somaCardProductVO.linkText : str7;
        if ((i & 128) != 0) {
            int i14 = ColorUtilsCompanion + 99;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            analyticsModel2 = somaCardProductVO.analyticsModel;
        } else {
            analyticsModel2 = analyticsModel;
        }
        return somaCardProductVO.copy(str8, str9, str12, str10, str13, str11, str14, analyticsModel2);
    }

    public SomaCardProductVO() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
