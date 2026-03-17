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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0015J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b\"\u0010#J¬\u0001\u0010$\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b1\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b2\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b3\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b4\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b5\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b6\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\b9\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b:\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b;\u0010\u0015R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\b=\u0010#"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextVO;", "", "", "icon", "backgroundIcon", "title", "subtitle", "subtitleIcon", "description", "linkText", "linkIcon", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;", "secondaryButton", "rightGhostButton", "leftGhostButton", "action", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analyticsModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;", "component10", "component11", "component12", "component13", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getBackgroundIcon", "getTitle", "getSubtitle", "getSubtitleIcon", "getDescription", "getLinkText", "getLinkIcon", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;", "getSecondaryButton", "getRightGhostButton", "getLeftGhostButton", "getAction", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalyticsModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCardTextVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final AnalyticsModel analyticsModel;
    private final String backgroundIcon;
    private final String description;
    private final String icon;
    private final SomaCardTextButtonV0 leftGhostButton;
    private final String linkIcon;
    private final String linkText;
    private final SomaCardTextButtonV0 rightGhostButton;
    private final SomaCardTextButtonV0 secondaryButton;
    private final String subtitle;
    private final String subtitleIcon;
    private final String title;

    public SomaCardTextVO(@JsonProperty("icon") String str, @JsonProperty("backgroundIcon") String str2, @JsonProperty("title") String str3, @JsonProperty("rightTitle") @Json(name = "rightTitle") String str4, @JsonProperty("rightIcon") @Json(name = "rightIcon") String str5, @JsonProperty("description") String str6, @JsonProperty("linkText") String str7, @JsonProperty("linkIcon") String str8, @JsonProperty("secondaryButton") SomaCardTextButtonV0 somaCardTextButtonV0, @JsonProperty("rightGhostButton") SomaCardTextButtonV0 somaCardTextButtonV02, @JsonProperty("leftGhostButton") SomaCardTextButtonV0 somaCardTextButtonV03, @JsonProperty("linkAction") @Json(name = "linkAction") String str9, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        this.icon = str;
        this.backgroundIcon = str2;
        this.title = str3;
        this.subtitle = str4;
        this.subtitleIcon = str5;
        this.description = str6;
        this.linkText = str7;
        this.linkIcon = str8;
        this.secondaryButton = somaCardTextButtonV0;
        this.rightGhostButton = somaCardTextButtonV02;
        this.leftGhostButton = somaCardTextButtonV03;
        this.action = str9;
        this.analyticsModel = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCardTextVO(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, SomaCardTextButtonV0 somaCardTextButtonV0, SomaCardTextButtonV0 somaCardTextButtonV02, SomaCardTextButtonV0 somaCardTextButtonV03, String str9, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        SomaCardTextButtonV0 somaCardTextButtonV04;
        SomaCardTextButtonV0 somaCardTextButtonV05;
        String str15;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            str10 = null;
        } else {
            str10 = str;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 123;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            str11 = null;
        } else {
            str11 = str2;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 77;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str12 = "";
        } else {
            str12 = str3;
        }
        if ((i & 8) != 0) {
            int i7 = ColorUtils + 99;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                analyticsModel.hashCode();
                throw null;
            }
            int i8 = 2 % 2;
            str13 = null;
        } else {
            str13 = str4;
        }
        String str16 = (i & 16) != 0 ? null : str5;
        String str17 = (i & 32) != 0 ? null : str6;
        if ((i & 64) != 0) {
            int i9 = IsEnabledMessageCompanion + 17;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            str14 = null;
        } else {
            str14 = str7;
        }
        String str18 = (i & 128) != 0 ? null : str8;
        if ((i & 256) != 0) {
            int i12 = ColorUtils + 43;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                throw null;
            }
            somaCardTextButtonV04 = null;
        } else {
            somaCardTextButtonV04 = somaCardTextButtonV0;
        }
        if ((i & 512) != 0) {
            int i13 = 2 % 2;
            somaCardTextButtonV05 = null;
        } else {
            somaCardTextButtonV05 = somaCardTextButtonV02;
        }
        SomaCardTextButtonV0 somaCardTextButtonV06 = (i & 1024) != 0 ? null : somaCardTextButtonV03;
        if ((i & 2048) != 0) {
            int i14 = 2 % 2;
            str15 = null;
        } else {
            str15 = str9;
        }
        this(str10, str11, str12, str13, str16, str17, str14, str18, somaCardTextButtonV04, somaCardTextButtonV05, somaCardTextButtonV06, str15, (i & 4096) == 0 ? analyticsModel : null);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.backgroundIcon;
        String str3 = this.title;
        String str4 = this.subtitle;
        String str5 = this.subtitleIcon;
        String str6 = this.description;
        String str7 = this.linkText;
        String str8 = this.linkIcon;
        SomaCardTextButtonV0 somaCardTextButtonV0 = this.secondaryButton;
        SomaCardTextButtonV0 somaCardTextButtonV02 = this.rightGhostButton;
        SomaCardTextButtonV0 somaCardTextButtonV03 = this.leftGhostButton;
        String str9 = this.action;
        AnalyticsModel analyticsModel = this.analyticsModel;
        StringBuilder sb = new StringBuilder("SomaCardTextVO(icon=");
        sb.append(str);
        sb.append(", backgroundIcon=");
        sb.append(str2);
        sb.append(", title=");
        sb.append(str3);
        sb.append(", subtitle=");
        sb.append(str4);
        sb.append(", subtitleIcon=");
        sb.append(str5);
        sb.append(", description=");
        sb.append(str6);
        sb.append(", linkText=");
        sb.append(str7);
        sb.append(", linkIcon=");
        sb.append(str8);
        sb.append(", secondaryButton=");
        sb.append(somaCardTextButtonV0);
        sb.append(", rightGhostButton=");
        sb.append(somaCardTextButtonV02);
        sb.append(", leftGhostButton=");
        sb.append(somaCardTextButtonV03);
        sb.append(", action=");
        sb.append(str9);
        sb.append(", analyticsModel=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.icon;
        int iHashCode4 = 0;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i2 = IsEnabledMessageCompanion + 15;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }
        String str2 = this.backgroundIcon;
        int iHashCode5 = 1;
        if (str2 == null) {
            int i4 = IsEnabledMessageCompanion + 89;
            ColorUtils = i4 % 128;
            iHashCode2 = i4 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.title;
        int iHashCode6 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.subtitle;
        int iHashCode7 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.subtitleIcon;
        int iHashCode8 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.description;
        int iHashCode9 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.linkText;
        int iHashCode10 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.linkIcon;
        int iHashCode11 = str8 == null ? 0 : str8.hashCode();
        SomaCardTextButtonV0 somaCardTextButtonV0 = this.secondaryButton;
        if (somaCardTextButtonV0 == null) {
            int i5 = IsEnabledMessageCompanion + 71;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                iHashCode5 = 0;
            }
        } else {
            iHashCode5 = somaCardTextButtonV0.hashCode();
        }
        SomaCardTextButtonV0 somaCardTextButtonV02 = this.rightGhostButton;
        int iHashCode12 = somaCardTextButtonV02 == null ? 0 : somaCardTextButtonV02.hashCode();
        SomaCardTextButtonV0 somaCardTextButtonV03 = this.leftGhostButton;
        if (somaCardTextButtonV03 == null) {
            int i6 = ColorUtils + 53;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = somaCardTextButtonV03.hashCode();
        }
        String str9 = this.action;
        int iHashCode13 = str9 == null ? 0 : str9.hashCode();
        AnalyticsModel analyticsModel = this.analyticsModel;
        if (analyticsModel != null) {
            int i8 = IsEnabledMessageCompanion + 73;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                analyticsModel.hashCode();
                throw null;
            }
            iHashCode4 = analyticsModel.hashCode();
        }
        return (((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode5) * 31) + iHashCode12) * 31) + iHashCode3) * 31) + iHashCode13) * 31) + iHashCode4;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    public final String getSubtitleIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.subtitleIcon;
        int i4 = i3 + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final SomaCardTextButtonV0 getSecondaryButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaCardTextButtonV0 somaCardTextButtonV0 = this.secondaryButton;
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
        return somaCardTextButtonV0;
    }

    public final SomaCardTextButtonV0 getRightGhostButton() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.rightGhostButton;
        }
        throw null;
    }

    public final String getLinkText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.linkText;
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLinkIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.linkIcon;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SomaCardTextButtonV0 getLeftGhostButton() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaCardTextButtonV0 somaCardTextButtonV0 = this.leftGhostButton;
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return somaCardTextButtonV0;
        }
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return str;
    }

    public final String getBackgroundIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.backgroundIcon;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final AnalyticsModel getAnalyticsModel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return analyticsModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 55;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SomaCardTextVO)) {
            int i4 = ColorUtils + 45;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        SomaCardTextVO somaCardTextVO = (SomaCardTextVO) other;
        if (!Intrinsics.areEqual(this.icon, somaCardTextVO.icon) || !Intrinsics.areEqual(this.backgroundIcon, somaCardTextVO.backgroundIcon) || !Intrinsics.areEqual(this.title, somaCardTextVO.title) || !Intrinsics.areEqual(this.subtitle, somaCardTextVO.subtitle) || !Intrinsics.areEqual(this.subtitleIcon, somaCardTextVO.subtitleIcon)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, somaCardTextVO.description)) {
            int i6 = ColorUtils + 3;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.linkText, somaCardTextVO.linkText)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.linkIcon, somaCardTextVO.linkIcon)) {
            int i8 = IsEnabledMessageCompanion + 5;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.secondaryButton, somaCardTextVO.secondaryButton) || !Intrinsics.areEqual(this.rightGhostButton, somaCardTextVO.rightGhostButton)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.leftGhostButton, somaCardTextVO.leftGhostButton)) {
            int i10 = IsEnabledMessageCompanion + 41;
            ColorUtils = i10 % 128;
            return i10 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.action, somaCardTextVO.action)) {
            return false;
        }
        if (Intrinsics.areEqual(this.analyticsModel, somaCardTextVO.analyticsModel)) {
            return true;
        }
        int i11 = ColorUtils + 59;
        IsEnabledMessageCompanion = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final SomaCardTextVO copy(@JsonProperty("icon") String icon, @JsonProperty("backgroundIcon") String backgroundIcon, @JsonProperty("title") String title, @JsonProperty("rightTitle") @Json(name = "rightTitle") String subtitle, @JsonProperty("rightIcon") @Json(name = "rightIcon") String subtitleIcon, @JsonProperty("description") String description, @JsonProperty("linkText") String linkText, @JsonProperty("linkIcon") String linkIcon, @JsonProperty("secondaryButton") SomaCardTextButtonV0 secondaryButton, @JsonProperty("rightGhostButton") SomaCardTextButtonV0 rightGhostButton, @JsonProperty("leftGhostButton") SomaCardTextButtonV0 leftGhostButton, @JsonProperty("linkAction") @Json(name = "linkAction") String action, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        SomaCardTextVO somaCardTextVO = new SomaCardTextVO(icon, backgroundIcon, title, subtitle, subtitleIcon, description, linkText, linkIcon, secondaryButton, rightGhostButton, leftGhostButton, action, analyticsModel);
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return somaCardTextVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaCardTextButtonV0 component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.secondaryButton;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.linkIcon;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.linkText;
        int i5 = i3 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.subtitleIcon;
        int i4 = i2 + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.subtitle;
        int i4 = i2 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.backgroundIcon;
        }
        throw null;
    }

    public final AnalyticsModel component13() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
        return analyticsModel;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SomaCardTextButtonV0 component11() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaCardTextButtonV0 somaCardTextButtonV0 = this.leftGhostButton;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return somaCardTextButtonV0;
    }

    public final SomaCardTextButtonV0 component10() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaCardTextButtonV0 somaCardTextButtonV0 = this.rightGhostButton;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return somaCardTextButtonV0;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public static /* synthetic */ SomaCardTextVO copy$default(SomaCardTextVO somaCardTextVO, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, SomaCardTextButtonV0 somaCardTextButtonV0, SomaCardTextButtonV0 somaCardTextButtonV02, SomaCardTextButtonV0 somaCardTextButtonV03, String str9, AnalyticsModel analyticsModel, int i, Object obj) {
        String str10;
        String str11;
        String str12;
        String str13;
        SomaCardTextButtonV0 somaCardTextButtonV04;
        SomaCardTextButtonV0 somaCardTextButtonV05;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 43;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 43;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                str10 = somaCardTextVO.icon;
                int i7 = 24 / 0;
            } else {
                str10 = somaCardTextVO.icon;
            }
        } else {
            str10 = str;
        }
        String str14 = (i & 2) != 0 ? somaCardTextVO.backgroundIcon : str2;
        if ((i & 4) != 0) {
            int i8 = i4 + 21;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str11 = somaCardTextVO.title;
        } else {
            str11 = str3;
        }
        String str15 = (i & 8) != 0 ? somaCardTextVO.subtitle : str4;
        if ((i & 16) != 0) {
            int i10 = i4 + 23;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                str12 = somaCardTextVO.subtitleIcon;
                int i11 = 92 / 0;
            } else {
                str12 = somaCardTextVO.subtitleIcon;
            }
        } else {
            str12 = str5;
        }
        String str16 = (i & 32) != 0 ? somaCardTextVO.description : str6;
        Object obj2 = null;
        if ((i & 64) != 0) {
            int i12 = IsEnabledMessageCompanion + 101;
            ColorUtils = i12 % 128;
            if (i12 % 2 == 0) {
                String str17 = somaCardTextVO.linkText;
                obj2.hashCode();
                throw null;
            }
            str13 = somaCardTextVO.linkText;
        } else {
            str13 = str7;
        }
        String str18 = (i & 128) != 0 ? somaCardTextVO.linkIcon : str8;
        SomaCardTextButtonV0 somaCardTextButtonV06 = (i & 256) != 0 ? somaCardTextVO.secondaryButton : somaCardTextButtonV0;
        if ((i & 512) != 0) {
            int i13 = IsEnabledMessageCompanion;
            int i14 = i13 + 107;
            ColorUtils = i14 % 128;
            if (i14 % 2 == 0) {
                SomaCardTextButtonV0 somaCardTextButtonV07 = somaCardTextVO.rightGhostButton;
                obj2.hashCode();
                throw null;
            }
            somaCardTextButtonV04 = somaCardTextVO.rightGhostButton;
            int i15 = i13 + 101;
            ColorUtils = i15 % 128;
            int i16 = i15 % 2;
        } else {
            somaCardTextButtonV04 = somaCardTextButtonV02;
        }
        if ((i & 1024) != 0) {
            int i17 = ColorUtils + 95;
            IsEnabledMessageCompanion = i17 % 128;
            int i18 = i17 % 2;
            somaCardTextButtonV05 = somaCardTextVO.leftGhostButton;
            if (i18 != 0) {
                int i19 = 22 / 0;
            }
        } else {
            somaCardTextButtonV05 = somaCardTextButtonV03;
        }
        return somaCardTextVO.copy(str10, str14, str11, str15, str12, str16, str13, str18, somaCardTextButtonV06, somaCardTextButtonV04, somaCardTextButtonV05, (i & 2048) != 0 ? somaCardTextVO.action : str9, (i & 4096) != 0 ? somaCardTextVO.analyticsModel : analyticsModel);
    }

    public SomaCardTextVO() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }
}
