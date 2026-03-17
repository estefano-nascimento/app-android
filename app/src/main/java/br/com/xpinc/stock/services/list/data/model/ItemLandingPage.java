package br.com.xpinc.stock.services.list.data.model;

import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014JL\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b'\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPage;", "", "Lbr/com/xpinc/stock/services/list/data/model/Carrousel;", "carrousel", "", "highlight", "Lbr/com/xpinc/stock/services/list/data/model/LinkLandingPage;", DynamicLink.Builder.KEY_LINK, "", "text", "title", "<init>", "(Lbr/com/xpinc/stock/services/list/data/model/Carrousel;Ljava/lang/Boolean;Lbr/com/xpinc/stock/services/list/data/model/LinkLandingPage;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/stock/services/list/data/model/Carrousel;", "component2", "()Ljava/lang/Boolean;", "component3", "()Lbr/com/xpinc/stock/services/list/data/model/LinkLandingPage;", "component4", "()Ljava/lang/String;", "component5", "copy", "(Lbr/com/xpinc/stock/services/list/data/model/Carrousel;Ljava/lang/Boolean;Lbr/com/xpinc/stock/services/list/data/model/LinkLandingPage;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPage;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/stock/services/list/data/model/Carrousel;", "getCarrousel", "Ljava/lang/Boolean;", "getHighlight", "Lbr/com/xpinc/stock/services/list/data/model/LinkLandingPage;", "getLink", "Ljava/lang/String;", "getText", "getTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ItemLandingPage {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Carrousel carrousel;
    private final Boolean highlight;
    private final LinkLandingPage link;
    private final String text;
    private final String title;

    public ItemLandingPage(Carrousel carrousel, Boolean bool, LinkLandingPage linkLandingPage, String str, String str2) {
        this.carrousel = carrousel;
        this.highlight = bool;
        this.link = linkLandingPage;
        this.text = str;
        this.title = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ItemLandingPage(Carrousel carrousel, Boolean bool, LinkLandingPage linkLandingPage, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool2;
        String str3;
        Carrousel carrousel2 = (i & 1) != 0 ? null : carrousel;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            bool2 = null;
        } else {
            bool2 = bool;
        }
        LinkLandingPage linkLandingPage2 = (i & 4) != 0 ? null : linkLandingPage;
        if ((i & 8) != 0) {
            int i4 = IsEnabledMessage + 115;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str3 = null;
        } else {
            str3 = str;
        }
        this(carrousel2, bool2, linkLandingPage2, str3, (i & 16) != 0 ? null : str2);
    }

    public final String toString() {
        int i = 2 % 2;
        Carrousel carrousel = this.carrousel;
        Boolean bool = this.highlight;
        LinkLandingPage linkLandingPage = this.link;
        String str = this.text;
        String str2 = this.title;
        StringBuilder sb = new StringBuilder("ItemLandingPage(carrousel=");
        sb.append(carrousel);
        sb.append(", highlight=");
        sb.append(bool);
        sb.append(", link=");
        sb.append(linkLandingPage);
        sb.append(", text=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 88 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        Carrousel carrousel = this.carrousel;
        if (carrousel == null) {
            int i2 = IsEnabledMessage + 9;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = carrousel.hashCode();
        }
        Boolean bool = this.highlight;
        if (bool == null) {
            int i4 = IsEnabledMessage + 11;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = bool.hashCode();
        }
        LinkLandingPage linkLandingPage = this.link;
        int iHashCode3 = linkLandingPage == null ? 0 : linkLandingPage.hashCode();
        String str = this.text;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.title;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.text;
        int i4 = i3 + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
        return str;
    }

    public final LinkLandingPage getLink() {
        LinkLandingPage linkLandingPage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            linkLandingPage = this.link;
            int i4 = 13 / 0;
        } else {
            linkLandingPage = this.link;
        }
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
        return linkLandingPage;
    }

    public final Boolean getHighlight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.highlight;
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 47 / 0;
        }
        return bool;
    }

    public final Carrousel getCarrousel() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Carrousel carrousel = this.carrousel;
        int i4 = i2 + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return carrousel;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 55;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof ItemLandingPage)) {
            return false;
        }
        ItemLandingPage itemLandingPage = (ItemLandingPage) other;
        if (!Intrinsics.areEqual(this.carrousel, itemLandingPage.carrousel)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.highlight, itemLandingPage.highlight)) {
            int i3 = ColorUtils + 3;
            IsEnabledMessage = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.link, itemLandingPage.link)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.text, itemLandingPage.text)) {
            int i4 = ColorUtils + 89;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.title, itemLandingPage.title)) {
            return true;
        }
        int i6 = IsEnabledMessage + 89;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ItemLandingPage copy(Carrousel carrousel, Boolean highlight, LinkLandingPage link, String text, String title) {
        int i = 2 % 2;
        ItemLandingPage itemLandingPage = new ItemLandingPage(carrousel, highlight, link, text, title);
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return itemLandingPage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        throw null;
    }

    public final LinkLandingPage component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.link;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component2() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            bool = this.highlight;
            int i4 = 72 / 0;
        } else {
            bool = this.highlight;
        }
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Carrousel component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Carrousel carrousel = this.carrousel;
        int i5 = i3 + 21;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return carrousel;
    }

    public static /* synthetic */ ItemLandingPage copy$default(ItemLandingPage itemLandingPage, Carrousel carrousel, Boolean bool, LinkLandingPage linkLandingPage, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 97;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                Carrousel carrousel2 = itemLandingPage.carrousel;
                throw null;
            }
            carrousel = itemLandingPage.carrousel;
        }
        Carrousel carrousel3 = carrousel;
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 11;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            bool = itemLandingPage.highlight;
        }
        Boolean bool2 = bool;
        if ((i & 4) != 0) {
            linkLandingPage = itemLandingPage.link;
        }
        LinkLandingPage linkLandingPage2 = linkLandingPage;
        if ((i & 8) != 0) {
            str = itemLandingPage.text;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            str2 = itemLandingPage.title;
        }
        return itemLandingPage.copy(carrousel3, bool2, linkLandingPage2, str3, str2);
    }

    public ItemLandingPage() {
        this(null, null, null, null, null, 31, null);
    }
}
