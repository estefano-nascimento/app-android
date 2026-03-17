package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BU\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJ\\\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b#\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b$\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xp/dynamic/data/model/EmptyStateActionVO;", "", "", "description", "title", "icon", "actionDescription", "iconColor", "backgroundDrawable", "backgroundDrawableColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/EmptyStateActionVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "getTitle", "getIcon", "getActionDescription", "getIconColor", "getBackgroundDrawable", "getBackgroundDrawableColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EmptyStateActionVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String actionDescription;
    private final String backgroundDrawable;
    private final String backgroundDrawableColor;
    private final String description;
    private final String icon;
    private final String iconColor;
    private final String title;

    @JsonCreator
    public EmptyStateActionVO(@JsonProperty("description") String str, @JsonProperty("title") String str2, @JsonProperty("icon") String str3, @JsonProperty("actionDescription") String str4, @JsonProperty("iconColor") String str5, @JsonProperty("backgroundDrawable") String str6, @JsonProperty("backgroundDrawableColor") String str7) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.description = str;
        this.title = str2;
        this.icon = str3;
        this.actionDescription = str4;
        this.iconColor = str5;
        this.backgroundDrawable = str6;
        this.backgroundDrawableColor = str7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EmptyStateActionVO(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        String str10;
        if ((i & 16) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 125;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 105;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i & 32) != 0) {
            int i8 = 2 % 2;
            str9 = null;
        } else {
            str9 = str6;
        }
        if ((i & 64) != 0) {
            int i9 = ColorUtilsCompanion + 117;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                throw null;
            }
            str10 = null;
        } else {
            str10 = str7;
        }
        this(str, str2, str3, str4, str8, str9, str10);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        String str2 = this.title;
        String str3 = this.icon;
        String str4 = this.actionDescription;
        String str5 = this.iconColor;
        String str6 = this.backgroundDrawable;
        String str7 = this.backgroundDrawableColor;
        StringBuilder sb = new StringBuilder("EmptyStateActionVO(description=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(", actionDescription=");
        sb.append(str4);
        sb.append(", iconColor=");
        sb.append(str5);
        sb.append(", backgroundDrawable=");
        sb.append(str6);
        sb.append(", backgroundDrawableColor=");
        sb.append(str7);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.description.hashCode();
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.icon.hashCode();
        int iHashCode5 = this.actionDescription.hashCode();
        String str = this.iconColor;
        if (str == null) {
            int i2 = FlutterError;
            int i3 = i2 + 41;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 109;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.backgroundDrawable;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.backgroundDrawableColor;
        return (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode6) * 31) + (str3 != null ? str3.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final String getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.iconColor;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBackgroundDrawableColor() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.backgroundDrawableColor;
            int i4 = 92 / 0;
        } else {
            str = this.backgroundDrawableColor;
        }
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBackgroundDrawable() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.backgroundDrawable;
        int i5 = i3 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getActionDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.actionDescription;
        int i4 = i2 + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 79;
            FlutterError = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!(other instanceof EmptyStateActionVO)) {
            int i7 = i2 + 39;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        EmptyStateActionVO emptyStateActionVO = (EmptyStateActionVO) other;
        if (!Intrinsics.areEqual(this.description, emptyStateActionVO.description)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, emptyStateActionVO.title)) {
            int i9 = FlutterError + 55;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.icon, emptyStateActionVO.icon)) {
            int i11 = ColorUtilsCompanion + 15;
            FlutterError = i11 % 128;
            return i11 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.actionDescription, emptyStateActionVO.actionDescription)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.iconColor, emptyStateActionVO.iconColor)) {
            int i12 = FlutterError + 43;
            int i13 = i12 % 128;
            ColorUtilsCompanion = i13;
            int i14 = i12 % 2;
            int i15 = i13 + 85;
            FlutterError = i15 % 128;
            if (i15 % 2 != 0) {
                int i16 = 19 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.backgroundDrawable, emptyStateActionVO.backgroundDrawable)) {
            int i17 = ColorUtilsCompanion + 111;
            FlutterError = i17 % 128;
            int i18 = i17 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.backgroundDrawableColor, emptyStateActionVO.backgroundDrawableColor)) {
            return true;
        }
        int i19 = FlutterError + 117;
        int i20 = i19 % 128;
        ColorUtilsCompanion = i20;
        int i21 = i19 % 2;
        int i22 = i20 + 99;
        FlutterError = i22 % 128;
        if (i22 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final EmptyStateActionVO copy(@JsonProperty("description") String description, @JsonProperty("title") String title, @JsonProperty("icon") String icon, @JsonProperty("actionDescription") String actionDescription, @JsonProperty("iconColor") String iconColor, @JsonProperty("backgroundDrawable") String backgroundDrawable, @JsonProperty("backgroundDrawableColor") String backgroundDrawableColor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(actionDescription, "");
        EmptyStateActionVO emptyStateActionVO = new EmptyStateActionVO(description, title, icon, actionDescription, iconColor, backgroundDrawable, backgroundDrawableColor);
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return emptyStateActionVO;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.backgroundDrawableColor;
        int i4 = i3 + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.backgroundDrawable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.iconColor;
        int i4 = i2 + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.actionDescription;
        int i4 = i2 + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 64 / 0;
        }
        return str;
    }

    public static /* synthetic */ EmptyStateActionVO copy$default(EmptyStateActionVO emptyStateActionVO, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        int i2 = 2 % 2;
        String str12 = (i & 1) != 0 ? emptyStateActionVO.description : str;
        String str13 = (i & 2) != 0 ? emptyStateActionVO.title : str2;
        if ((i & 4) != 0) {
            str8 = emptyStateActionVO.icon;
            int i3 = FlutterError + 1;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str8 = str3;
        }
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str9 = emptyStateActionVO.actionDescription;
        } else {
            str9 = str4;
        }
        if ((i & 16) != 0) {
            str10 = emptyStateActionVO.iconColor;
            int i7 = ColorUtilsCompanion + 3;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        } else {
            str10 = str5;
        }
        String str14 = (i & 32) != 0 ? emptyStateActionVO.backgroundDrawable : str6;
        if ((i & 64) != 0) {
            str11 = emptyStateActionVO.backgroundDrawableColor;
            int i9 = FlutterError + 5;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        } else {
            str11 = str7;
        }
        return emptyStateActionVO.copy(str12, str13, str8, str9, str10, str14, str11);
    }
}
