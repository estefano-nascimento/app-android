package br.com.xpinc.global.quickaccess.data.service.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJn\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010'R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010'R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010$\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010'R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010$\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010.\u001a\u0004\b\b\u0010\u0016\"\u0004\b/\u00100R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010.\u001a\u0004\b\t\u0010\u0016\"\u0004\b1\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010\u0019\"\u0004\b4\u00105R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00106\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u00109"}, d2 = {"Lbr/com/xpinc/global/quickaccess/data/service/model/ShortcutVO;", "", "", "title", "image", "action", "tag", "", "isLoading", "isHighlighted", "", "badgeCount", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "()Ljava/lang/Integer;", "component8", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/global/quickaccess/data/service/model/ShortcutVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getImage", "setImage", "getAction", "setAction", "getTag", "setTag", "Ljava/lang/Boolean;", "setLoading", "(Ljava/lang/Boolean;)V", "setHighlighted", "Ljava/lang/Integer;", "getBadgeCount", "setBadgeCount", "(Ljava/lang/Integer;)V", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics", "setAnalytics", "(Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShortcutVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private String action;
    private AnalyticsModel analytics;
    private Integer badgeCount;
    private String image;
    private Boolean isHighlighted;
    private Boolean isLoading;
    private String tag;
    private String title;

    public ShortcutVO(@JsonProperty("title") String str, @JsonProperty("image") String str2, @JsonProperty("action") String str3, @JsonProperty("tag") String str4, @JsonProperty("isLoading") Boolean bool, @JsonProperty("isHighlighted") Boolean bool2, @JsonProperty("badgeCount") Integer num, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.image = str2;
        this.action = str3;
        this.tag = str4;
        this.isLoading = bool;
        this.isHighlighted = bool2;
        this.badgeCount = num;
        this.analytics = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ShortcutVO(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Integer num, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        Boolean bool3;
        Integer num2;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 1;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 40 / 0;
            }
            int i4 = 2 % 2;
            str5 = "";
        } else {
            str5 = str;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 105;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            if (i5 % 2 == 0) {
                analyticsModel.hashCode();
                throw null;
            }
            int i7 = i6 + 37;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 5 / 2;
            } else {
                int i9 = 2 % 2;
            }
            str6 = "";
        } else {
            str6 = str2;
        }
        String str7 = (i & 4) != 0 ? "" : str3;
        String str8 = (i & 8) == 0 ? str4 : "";
        Boolean bool4 = (i & 16) != 0 ? Boolean.FALSE : bool;
        if ((i & 32) != 0) {
            int i10 = ColorUtilsCompanion + 111;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                Boolean bool5 = Boolean.FALSE;
                analyticsModel.hashCode();
                throw null;
            }
            bool3 = Boolean.FALSE;
            int i11 = 2 % 2;
        } else {
            bool3 = bool2;
        }
        if ((i & 64) != 0) {
            int i12 = ColorUtilsCompanion + 37;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            num2 = 0;
        } else {
            num2 = num;
        }
        this(str5, str6, str7, str8, bool4, bool3, num2, (i & 128) == 0 ? analyticsModel : null);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.image;
        String str3 = this.action;
        String str4 = this.tag;
        Boolean bool = this.isLoading;
        Boolean bool2 = this.isHighlighted;
        Integer num = this.badgeCount;
        AnalyticsModel analyticsModel = this.analytics;
        StringBuilder sb = new StringBuilder("ShortcutVO(title=");
        sb.append(str);
        sb.append(", image=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(str3);
        sb.append(", tag=");
        sb.append(str4);
        sb.append(", isLoading=");
        sb.append(bool);
        sb.append(", isHighlighted=");
        sb.append(bool2);
        sb.append(", badgeCount=");
        sb.append(num);
        sb.append(", analytics=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        int i4 = ColorUtilsCompanion + 51;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTag(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.tag = str;
        if (i4 == 0) {
            int i5 = 49 / 0;
        }
        int i6 = i3 + 121;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final void setLoading(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.isLoading = bool;
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
    }

    public final void setImage(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.image = str;
        if (i4 == 0) {
            int i5 = 81 / 0;
        }
        int i6 = i2 + 35;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setHighlighted(Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.isHighlighted = bool;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setBadgeCount(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.badgeCount = num;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAnalytics(AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.analytics = analyticsModel;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setAction(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.action = str;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final Boolean isLoading() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isLoading;
        int i5 = i3 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Boolean isHighlighted() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isHighlighted;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode5 = this.title.hashCode();
        String str = this.image;
        int iHashCode6 = 0;
        int iHashCode7 = str == null ? 0 : str.hashCode();
        String str2 = this.action;
        if (str2 == null) {
            int i4 = ColorUtilsCompanion + 73;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.tag;
        if (str3 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
            int i6 = FlutterError + 37;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        Boolean bool = this.isLoading;
        if (bool == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = bool.hashCode();
            int i8 = ColorUtilsCompanion + 61;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        Boolean bool2 = this.isHighlighted;
        if (bool2 == null) {
            int i10 = ColorUtilsCompanion + 31;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = bool2.hashCode();
            int i12 = FlutterError + 67;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
        }
        Integer num = this.badgeCount;
        int iHashCode8 = num == null ? 0 : num.hashCode();
        AnalyticsModel analyticsModel = this.analytics;
        if (analyticsModel != null) {
            int i14 = ColorUtilsCompanion + 83;
            FlutterError = i14 % 128;
            if (i14 % 2 != 0) {
                int iHashCode9 = analyticsModel.hashCode();
                int i15 = 92 / 0;
                iHashCode6 = iHashCode9;
            } else {
                iHashCode6 = analyticsModel.hashCode();
            }
        }
        return (((((((((((((iHashCode5 * 31) + iHashCode7) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode8) * 31) + iHashCode6;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 5 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTag() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.tag;
        int i5 = i3 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.image;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getBadgeCount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.badgeCount;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.analytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ShortcutVO)) {
            return false;
        }
        ShortcutVO shortcutVO = (ShortcutVO) other;
        if (!Intrinsics.areEqual(this.title, shortcutVO.title) || !Intrinsics.areEqual(this.image, shortcutVO.image) || !Intrinsics.areEqual(this.action, shortcutVO.action) || !Intrinsics.areEqual(this.tag, shortcutVO.tag)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.isLoading, shortcutVO.isLoading)) {
            int i4 = FlutterError + 25;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.isHighlighted, shortcutVO.isHighlighted)) {
            int i6 = ColorUtilsCompanion + 65;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.badgeCount, shortcutVO.badgeCount)) {
            return false;
        }
        if (Intrinsics.areEqual(this.analytics, shortcutVO.analytics)) {
            return true;
        }
        int i8 = FlutterError + 65;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final ShortcutVO copy(@JsonProperty("title") String title, @JsonProperty("image") String image, @JsonProperty("action") String action, @JsonProperty("tag") String tag, @JsonProperty("isLoading") Boolean isLoading, @JsonProperty("isHighlighted") Boolean isHighlighted, @JsonProperty("badgeCount") Integer badgeCount, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        ShortcutVO shortcutVO = new ShortcutVO(title, image, action, tag, isLoading, isHighlighted, badgeCount, analytics);
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 7 / 0;
        }
        return shortcutVO;
    }

    public final AnalyticsModel component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analytics;
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return analyticsModel;
        }
        throw null;
    }

    public final Integer component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.badgeCount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isHighlighted;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isLoading;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tag;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 61;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.image;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 99;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ShortcutVO copy$default(ShortcutVO shortcutVO, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Integer num, AnalyticsModel analyticsModel, int i, Object obj) {
        String str5;
        Integer num2;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 121;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                String str6 = shortcutVO.title;
                throw null;
            }
            str5 = shortcutVO.title;
        } else {
            str5 = str;
        }
        String str7 = (i & 2) != 0 ? shortcutVO.image : str2;
        String str8 = (i & 4) != 0 ? shortcutVO.action : str3;
        String str9 = (i & 8) != 0 ? shortcutVO.tag : str4;
        Boolean bool3 = (i & 16) != 0 ? shortcutVO.isLoading : bool;
        Boolean bool4 = (i & 32) != 0 ? shortcutVO.isHighlighted : bool2;
        if ((i & 64) != 0) {
            int i7 = i3 + 39;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            num2 = shortcutVO.badgeCount;
        } else {
            num2 = num;
        }
        return shortcutVO.copy(str5, str7, str8, str9, bool3, bool4, num2, (i & 128) != 0 ? shortcutVO.analytics : analyticsModel);
    }

    public ShortcutVO() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
