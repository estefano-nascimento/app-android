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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015Jd\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/ImageCellItemVO;", "", "", "title", "description", "icon", "iconColor", "backgroundIcon", "action", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analyticsModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/ImageCellItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getIcon", "getIconColor", "getBackgroundIcon", "getAction", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalyticsModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ImageCellItemVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String action;
    private final AnalyticsModel analyticsModel;
    private final String backgroundIcon;
    private final String description;
    private final String icon;
    private final String iconColor;
    private final String title;

    public ImageCellItemVO(@JsonProperty("title") String str, @JsonProperty("description") String str2, @JsonProperty("icon") String str3, @JsonProperty("iconColor") String str4, @JsonProperty("backgroundIcon") String str5, @JsonProperty("action") String str6, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        this.title = str;
        this.description = str2;
        this.icon = str3;
        this.iconColor = str4;
        this.backgroundIcon = str5;
        this.action = str6;
        this.analyticsModel = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ImageCellItemVO(String str, String str2, String str3, String str4, String str5, String str6, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        String str9;
        String str10 = "";
        String str11 = (i & 1) != 0 ? "" : str;
        String str12 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            int i2 = 2 % 2;
            str7 = "";
        } else {
            str7 = str3;
        }
        if ((i & 8) != 0) {
            int i3 = ColorUtils + 81;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 3;
            } else {
                int i5 = 2 % 2;
            }
            str8 = "";
        } else {
            str8 = str4;
        }
        Object obj = null;
        if ((i & 16) != 0) {
            int i6 = ColorUtils + 79;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            int i7 = 2 % 2;
        } else {
            str10 = str5;
        }
        if ((i & 32) != 0) {
            int i8 = ColorUtils + 79;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i9 = 2 % 2;
            str9 = null;
        } else {
            str9 = str6;
        }
        this(str11, str12, str7, str8, str10, str9, (i & 64) != 0 ? null : analyticsModel);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.icon;
        String str4 = this.iconColor;
        String str5 = this.backgroundIcon;
        String str6 = this.action;
        AnalyticsModel analyticsModel = this.analyticsModel;
        StringBuilder sb = new StringBuilder("ImageCellItemVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(", iconColor=");
        sb.append(str4);
        sb.append(", backgroundIcon=");
        sb.append(str5);
        sb.append(", action=");
        sb.append(str6);
        sb.append(", analyticsModel=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        String str = this.title;
        if (str == null) {
            int i2 = IsEnabledMessage + 41;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i4 = ColorUtils + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.description;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.icon;
        if (str3 == null) {
            int i6 = ColorUtils + 65;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.iconColor;
        int iHashCode6 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.backgroundIcon;
        if (str5 == null) {
            int i8 = ColorUtils + 65;
            IsEnabledMessage = i8 % 128;
            iHashCode3 = i8 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode3 = str5.hashCode();
        }
        String str6 = this.action;
        if (str6 == null) {
            int i9 = IsEnabledMessage + 13;
            int i10 = i9 % 128;
            ColorUtils = i10;
            iHashCode4 = i9 % 2 != 0 ? 0 : 1;
            int i11 = i10 + 81;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
        } else {
            iHashCode4 = str6.hashCode();
        }
        AnalyticsModel analyticsModel = this.analyticsModel;
        return (((((((((((iHashCode * 31) + iHashCode5) * 31) + iHashCode2) * 31) + iHashCode6) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (analyticsModel != null ? analyticsModel.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.iconColor;
        int i4 = i3 + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getBackgroundIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.backgroundIcon;
        int i5 = i2 + 121;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AnalyticsModel getAnalyticsModel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return analyticsModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.action;
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageCellItemVO)) {
            int i2 = ColorUtils + 37;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ImageCellItemVO imageCellItemVO = (ImageCellItemVO) other;
        if (!Intrinsics.areEqual(this.title, imageCellItemVO.title) || !Intrinsics.areEqual(this.description, imageCellItemVO.description)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.icon, imageCellItemVO.icon)) {
            int i4 = ColorUtils + 57;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.iconColor, imageCellItemVO.iconColor)) {
            int i6 = ColorUtils + 11;
            IsEnabledMessage = i6 % 128;
            return i6 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.backgroundIcon, imageCellItemVO.backgroundIcon)) {
            return Intrinsics.areEqual(this.action, imageCellItemVO.action) && Intrinsics.areEqual(this.analyticsModel, imageCellItemVO.analyticsModel);
        }
        int i7 = ColorUtils + 29;
        IsEnabledMessage = i7 % 128;
        return i7 % 2 != 0;
    }

    public final ImageCellItemVO copy(@JsonProperty("title") String title, @JsonProperty("description") String description, @JsonProperty("icon") String icon, @JsonProperty("iconColor") String iconColor, @JsonProperty("backgroundIcon") String backgroundIcon, @JsonProperty("action") String action, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        ImageCellItemVO imageCellItemVO = new ImageCellItemVO(title, description, icon, iconColor, backgroundIcon, action, analyticsModel);
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return imageCellItemVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel component7() {
        AnalyticsModel analyticsModel;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            analyticsModel = this.analyticsModel;
            int i4 = 81 / 0;
        } else {
            analyticsModel = this.analyticsModel;
        }
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.action;
        int i4 = i2 + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.backgroundIcon;
        int i4 = i2 + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.iconColor;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 58 / 0;
        }
        return str;
    }

    public static /* synthetic */ ImageCellItemVO copy$default(ImageCellItemVO imageCellItemVO, String str, String str2, String str3, String str4, String str5, String str6, AnalyticsModel analyticsModel, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 33;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                String str7 = imageCellItemVO.title;
                throw null;
            }
            str = imageCellItemVO.title;
        }
        String str8 = str;
        if ((i & 2) != 0) {
            str2 = imageCellItemVO.description;
        }
        String str9 = str2;
        if ((i & 4) != 0) {
            int i4 = ColorUtils + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str3 = imageCellItemVO.icon;
        }
        String str10 = str3;
        if ((i & 8) != 0) {
            int i6 = ColorUtils + 39;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                String str11 = imageCellItemVO.iconColor;
                obj2.hashCode();
                throw null;
            }
            str4 = imageCellItemVO.iconColor;
        }
        String str12 = str4;
        if ((i & 16) != 0) {
            str5 = imageCellItemVO.backgroundIcon;
        }
        String str13 = str5;
        if ((i & 32) != 0) {
            int i7 = IsEnabledMessage + 79;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str6 = imageCellItemVO.action;
        }
        String str14 = str6;
        if ((i & 64) != 0) {
            analyticsModel = imageCellItemVO.analyticsModel;
        }
        ImageCellItemVO imageCellItemVOCopy = imageCellItemVO.copy(str8, str9, str10, str12, str13, str14, analyticsModel);
        int i9 = IsEnabledMessage + 37;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return imageCellItemVOCopy;
    }

    public ImageCellItemVO() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
