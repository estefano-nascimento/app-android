package br.com.xp.dynamic.data.model;

import br.com.xp.dynamic.domain.DynamicComparable;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bs\b\u0007\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJz\u0010 \u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b/\u0010\u0015R$\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010-\u001a\u0004\b\u000b\u0010\u001b\"\u0004\b0\u00101R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00102\u001a\u0004\b3\u0010\u001f\"\u0004\b4\u00105"}, d2 = {"Lbr/com/xp/dynamic/data/model/ButtonVO;", "Lbr/com/xp/dynamic/domain/DynamicComparable;", "", "title", "action", TtmlNode.ATTR_TTS_COLOR, "textColor", "image", "", "enabled", "style", "isLoading", "Lbr/com/xp/dynamic/data/model/ViewItemVO;", "viewItem", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lbr/com/xp/dynamic/data/model/ViewItemVO;)V", "", "other", "contentEquals", "(Ljava/lang/Object;)Z", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "component9", "()Lbr/com/xp/dynamic/data/model/ViewItemVO;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lbr/com/xp/dynamic/data/model/ViewItemVO;)Lbr/com/xp/dynamic/data/model/ButtonVO;", "equals", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAction", "getColor", "getTextColor", "getImage", "Ljava/lang/Boolean;", "getEnabled", "getStyle", "setLoading", "(Ljava/lang/Boolean;)V", "Lbr/com/xp/dynamic/data/model/ViewItemVO;", "getViewItem", "setViewItem", "(Lbr/com/xp/dynamic/data/model/ViewItemVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ButtonVO implements DynamicComparable {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final String color;
    private final Boolean enabled;
    private final String image;
    private Boolean isLoading;
    private final String style;
    private final String textColor;
    private final String title;
    private ViewItemVO viewItem;

    @JsonCreator
    public ButtonVO(@JsonProperty("title") String str, @JsonProperty("action") String str2, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String str3, @JsonProperty("textColor") String str4, @JsonProperty("image") String str5, @JsonProperty("enabled") Boolean bool, @JsonProperty("style") String str6, @JsonProperty("isLoading") Boolean bool2, @JsonProperty("viewItem") ViewItemVO viewItemVO) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.action = str2;
        this.color = str3;
        this.textColor = str4;
        this.image = str5;
        this.enabled = bool;
        this.style = str6;
        this.isLoading = bool2;
        this.viewItem = viewItemVO;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ButtonVO(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, Boolean bool2, ViewItemVO viewItemVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        String str9;
        String str10;
        Boolean bool3;
        String str11;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            str7 = "";
        } else {
            str7 = str;
        }
        ViewItemVO viewItemVO2 = null;
        String str12 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessageCompanion + 35;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str8 = null;
        } else {
            str8 = str3;
        }
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessageCompanion + 57;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str9 = null;
        } else {
            str9 = str4;
        }
        if ((i & 16) != 0) {
            int i9 = FlutterError;
            int i10 = i9 + 51;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
            int i11 = i9 + 63;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 2 % 2;
            }
            str10 = null;
        } else {
            str10 = str5;
        }
        if ((i & 32) != 0) {
            int i13 = IsEnabledMessageCompanion + 39;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            bool3 = null;
        } else {
            bool3 = bool;
        }
        if ((i & 64) != 0) {
            int i15 = 2 % 2;
            str11 = null;
        } else {
            str11 = str6;
        }
        Boolean bool4 = (i & 128) != 0 ? Boolean.FALSE : bool2;
        if ((i & 256) != 0) {
            int i16 = 2 % 2;
        } else {
            viewItemVO2 = viewItemVO;
        }
        this(str7, str12, str8, str9, str10, bool3, str11, bool4, viewItemVO2);
    }

    @Override // br.com.xp.dynamic.domain.DynamicComparable
    public final boolean contentEquals(Object other) {
        int i = 2 % 2;
        if (!Intrinsics.areEqual(this, other)) {
            int i2 = IsEnabledMessageCompanion + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        ButtonVO buttonVO = (ButtonVO) other;
        if (Intrinsics.areEqual(buttonVO.enabled, this.enabled) && Intrinsics.areEqual(buttonVO.isLoading, this.isLoading) && Intrinsics.areEqual(buttonVO.title, this.title) && !(!Intrinsics.areEqual(buttonVO.action, this.action)) && Intrinsics.areEqual(buttonVO.color, this.color)) {
            int i4 = FlutterError + 31;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (Intrinsics.areEqual(buttonVO.image, this.image) && Intrinsics.areEqual(buttonVO.style, this.style)) {
                int i6 = FlutterError + 47;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                String str = buttonVO.textColor;
                String str2 = this.textColor;
                if (i7 != 0) {
                    Intrinsics.areEqual(str, str2);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (Intrinsics.areEqual(str, str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.action;
        String str3 = this.color;
        String str4 = this.textColor;
        String str5 = this.image;
        Boolean bool = this.enabled;
        String str6 = this.style;
        Boolean bool2 = this.isLoading;
        ViewItemVO viewItemVO = this.viewItem;
        StringBuilder sb = new StringBuilder("ButtonVO(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", color=");
        sb.append(str3);
        sb.append(", textColor=");
        sb.append(str4);
        sb.append(", image=");
        sb.append(str5);
        sb.append(", enabled=");
        sb.append(bool);
        sb.append(", style=");
        sb.append(str6);
        sb.append(", isLoading=");
        sb.append(bool2);
        sb.append(", viewItem=");
        sb.append(viewItemVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setViewItem(ViewItemVO viewItemVO) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.viewItem = viewItemVO;
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLoading(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.isLoading = bool;
        int i5 = i2 + 75;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean isLoading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.isLoading;
        int i4 = i3 + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        int iHashCode4 = this.title.hashCode();
        String str = this.action;
        int iHashCode5 = 0;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        String str2 = this.color;
        int iHashCode7 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.textColor;
        int iHashCode8 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.image;
        if (str4 == null) {
            iHashCode = 0;
        } else {
            iHashCode = str4.hashCode();
            int i2 = IsEnabledMessageCompanion + 1;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        Boolean bool = this.enabled;
        int iHashCode9 = bool == null ? 0 : bool.hashCode();
        String str5 = this.style;
        if (str5 == null) {
            int i4 = FlutterError + 37;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str5.hashCode();
        }
        Boolean bool2 = this.isLoading;
        if (bool2 == null) {
            int i6 = FlutterError + 81;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = bool2.hashCode();
        }
        ViewItemVO viewItemVO = this.viewItem;
        if (viewItemVO != null) {
            int i8 = FlutterError + 107;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            iHashCode5 = viewItemVO.hashCode();
        }
        return (((((((((((((((iHashCode4 * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode) * 31) + iHashCode9) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode5;
    }

    public final ViewItemVO getViewItem() {
        ViewItemVO viewItemVO;
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            viewItemVO = this.viewItem;
            int i4 = 93 / 0;
        } else {
            viewItemVO = this.viewItem;
        }
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return viewItemVO;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.textColor;
        int i5 = i3 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 26 / 0;
        }
        return str;
    }

    public final String getStyle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.style;
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        return str;
    }

    public final String getImage() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.image;
            int i4 = 76 / 0;
        } else {
            str = this.image;
        }
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getEnabled() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            bool = this.enabled;
            int i4 = 27 / 0;
        } else {
            bool = this.enabled;
        }
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.color;
        int i4 = i3 + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.action;
        int i4 = i3 + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonVO)) {
            return false;
        }
        ButtonVO buttonVO = (ButtonVO) other;
        if (!Intrinsics.areEqual(this.title, buttonVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.action, buttonVO.action)) {
            int i2 = IsEnabledMessageCompanion + 45;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.color, buttonVO.color)) || (!Intrinsics.areEqual(this.textColor, buttonVO.textColor)) || !Intrinsics.areEqual(this.image, buttonVO.image)) {
            return false;
        }
        if (Intrinsics.areEqual(this.enabled, buttonVO.enabled)) {
            return Intrinsics.areEqual(this.style, buttonVO.style) && Intrinsics.areEqual(this.isLoading, buttonVO.isLoading) && Intrinsics.areEqual(this.viewItem, buttonVO.viewItem);
        }
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ButtonVO copy(@JsonProperty("title") String title, @JsonProperty("action") String action, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String color, @JsonProperty("textColor") String textColor, @JsonProperty("image") String image, @JsonProperty("enabled") Boolean enabled, @JsonProperty("style") String style, @JsonProperty("isLoading") Boolean isLoading, @JsonProperty("viewItem") ViewItemVO viewItem) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        ButtonVO buttonVO = new ButtonVO(title, action, color, textColor, image, enabled, style, isLoading, viewItem);
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return buttonVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ViewItemVO component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ViewItemVO viewItemVO = this.viewItem;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return viewItemVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isLoading;
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.style;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.enabled;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.image;
        int i5 = i2 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.textColor;
        int i4 = i3 + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.color;
        int i4 = i2 + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return str;
    }

    public static /* synthetic */ ButtonVO copy$default(ButtonVO buttonVO, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, Boolean bool2, ViewItemVO viewItemVO, int i, Object obj) {
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 101;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str7 = buttonVO.title;
                int i4 = 93 / 0;
            } else {
                str7 = buttonVO.title;
            }
        } else {
            str7 = str;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 113;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                str8 = buttonVO.action;
                int i6 = 26 / 0;
            } else {
                str8 = buttonVO.action;
            }
        } else {
            str8 = str2;
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 119;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str9 = buttonVO.color;
        } else {
            str9 = str3;
        }
        if ((i & 8) != 0) {
            int i9 = IsEnabledMessageCompanion + 1;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                String str12 = buttonVO.textColor;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str10 = buttonVO.textColor;
        } else {
            str10 = str4;
        }
        if ((i & 16) != 0) {
            str11 = buttonVO.image;
            int i10 = FlutterError + 1;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            str11 = str5;
        }
        return buttonVO.copy(str7, str8, str9, str10, str11, (i & 32) != 0 ? buttonVO.enabled : bool, (i & 64) != 0 ? buttonVO.style : str6, (i & 128) != 0 ? buttonVO.isLoading : bool2, (i & 256) != 0 ? buttonVO.viewItem : viewItemVO);
    }

    @JsonCreator
    public ButtonVO() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}
