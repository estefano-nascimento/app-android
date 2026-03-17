package br.com.xp.dynamic.data.model;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJX\u0010\u0015\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0012R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u000fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b$\u0010\u0012R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b%\u0010\u000f"}, d2 = {"Lbr/com/xp/dynamic/data/model/FooterVO;", "", "", "Lbr/com/xp/dynamic/data/model/FooterItemVO;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xp/dynamic/data/model/IconVO;", "icons", "", "text", "action", "Lbr/com/xp/dynamic/data/model/ButtonVO;", MessagingConstants.ContentCard.UIKeys.BUTTONS, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/dynamic/data/model/FooterVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getItems", "getIcons", "Ljava/lang/String;", "getText", "getAction", "getButtons"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FooterVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final List<ButtonVO> buttons;
    private final List<IconVO> icons;
    private final List<FooterItemVO> items;
    private final String text;

    @JsonCreator
    public FooterVO(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<FooterItemVO> list, @JsonProperty("icons") List<IconVO> list2, @JsonProperty("text") String str, @JsonProperty("action") String str2, @JsonProperty(MessagingConstants.ContentCard.UIKeys.BUTTONS) List<ButtonVO> list3) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.items = list;
        this.icons = list2;
        this.text = str;
        this.action = str2;
        this.buttons = list3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FooterVO(List list, List list2, String str, String str2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        list = (i & 1) != 0 ? CollectionsKt.emptyList() : list;
        List list4 = null;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                CollectionsKt.emptyList();
                list4.hashCode();
                throw null;
            }
            list2 = CollectionsKt.emptyList();
            int i3 = IsEnabledMessageCompanion + 17;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
        }
        List list5 = list2;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = "";
            int i7 = 2 % 2;
        }
        String str3 = str;
        String str4 = (i & 8) != 0 ? null : str2;
        if ((i & 16) != 0) {
            int i8 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                list4.hashCode();
                throw null;
            }
        } else {
            list4 = list3;
        }
        this(list, list5, str3, str4, list4);
    }

    public final String toString() {
        int i = 2 % 2;
        List<FooterItemVO> list = this.items;
        List<IconVO> list2 = this.icons;
        String str = this.text;
        String str2 = this.action;
        List<ButtonVO> list3 = this.buttons;
        StringBuilder sb = new StringBuilder("FooterVO(items=");
        sb.append(list);
        sb.append(", icons=");
        sb.append(list2);
        sb.append(", text=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", buttons=");
        sb.append(list3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.items.hashCode();
        int iHashCode3 = this.icons.hashCode();
        int iHashCode4 = this.text.hashCode();
        String str = this.action;
        int iHashCode5 = 0;
        if (str == null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 31;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 77;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 / 4;
            }
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        List<ButtonVO> list = this.buttons;
        if (list != null) {
            int i7 = IsEnabledMessage + 111;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode5 = list.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode5;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<FooterItemVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<FooterItemVO> list = this.items;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
        return list;
    }

    public final List<IconVO> getIcons() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<IconVO> list = this.icons;
        int i5 = i2 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<ButtonVO> getButtons() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buttons;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof FooterVO) {
            FooterVO footerVO = (FooterVO) other;
            return Intrinsics.areEqual(this.items, footerVO.items) && Intrinsics.areEqual(this.icons, footerVO.icons) && Intrinsics.areEqual(this.text, footerVO.text) && Intrinsics.areEqual(this.action, footerVO.action) && Intrinsics.areEqual(this.buttons, footerVO.buttons);
        }
        int i4 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i4 % 128;
        return i4 % 2 != 0;
    }

    public final FooterVO copy(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<FooterItemVO> list, @JsonProperty("icons") List<IconVO> icons, @JsonProperty("text") String text, @JsonProperty("action") String action, @JsonProperty(MessagingConstants.ContentCard.UIKeys.BUTTONS) List<ButtonVO> list2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(icons, "");
        Intrinsics.checkNotNullParameter(text, "");
        FooterVO footerVO = new FooterVO(list, icons, text, action, list2);
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return footerVO;
    }

    public final List<ButtonVO> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buttons;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.action;
        int i4 = i3 + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<IconVO> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icons;
        }
        throw null;
    }

    public final List<FooterItemVO> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<FooterItemVO> list = this.items;
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FooterVO copy$default(FooterVO footerVO, List list, List list2, String str, String str2, List list3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = footerVO.items;
        }
        List list4 = list;
        if ((i & 2) != 0) {
            list2 = footerVO.icons;
        }
        List list5 = list2;
        if ((i & 4) != 0) {
            str = footerVO.text;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            int i3 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str4 = footerVO.action;
                throw null;
            }
            str2 = footerVO.action;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            list3 = footerVO.buttons;
        }
        FooterVO footerVOCopy = footerVO.copy(list4, list5, str3, str5, list3);
        int i4 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
        return footerVOCopy;
    }

    @JsonCreator
    public FooterVO() {
        this(null, null, null, null, null, 31, null);
    }
}
