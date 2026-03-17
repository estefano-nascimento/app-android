package br.com.xpinc.stock.services.list.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ2\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/LinkLandingPage;", "", "", "text", "url", "Lbr/com/xpinc/stock/services/list/data/model/LinkType;", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/list/data/model/LinkType;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/stock/services/list/data/model/LinkType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/list/data/model/LinkType;)Lbr/com/xpinc/stock/services/list/data/model/LinkLandingPage;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getUrl", "Lbr/com/xpinc/stock/services/list/data/model/LinkType;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LinkLandingPage {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String text;
    private final LinkType type;
    private final String url;

    public LinkLandingPage(String str, String str2, LinkType linkType) {
        Intrinsics.checkNotNullParameter(linkType, "");
        this.text = str;
        this.url = str2;
        this.type = linkType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LinkLandingPage(String str, String str2, LinkType linkType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 81;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = i3 + 95;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            str2 = null;
        }
        this(str, str2, linkType);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.url;
        LinkType linkType = this.type;
        StringBuilder sb = new StringBuilder("LinkLandingPage(text=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(", type=");
        sb.append(linkType);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.text;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.url;
        if (str2 != null) {
            int i4 = ColorUtilsCompanion + 35;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                str2.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode2 = str2.hashCode();
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + this.type.hashCode();
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final LinkType getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinkType linkType = this.type;
        int i4 = i2 + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linkType;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkLandingPage)) {
            return false;
        }
        LinkLandingPage linkLandingPage = (LinkLandingPage) other;
        if (!Intrinsics.areEqual(this.text, linkLandingPage.text)) {
            int i2 = ColorUtilsCompanion + 13;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.url, linkLandingPage.url)) {
            int i3 = IsEnabledMessageCompanion + 25;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.type == linkLandingPage.type) {
            return true;
        }
        int i5 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final LinkLandingPage copy(String text, String url, LinkType type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        LinkLandingPage linkLandingPage = new LinkLandingPage(text, url, type);
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 17 / 0;
        }
        return linkLandingPage;
    }

    public final LinkType component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinkType linkType = this.type;
        int i4 = i2 + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linkType;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.url;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.text;
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
        return str;
    }

    public static /* synthetic */ LinkLandingPage copy$default(LinkLandingPage linkLandingPage, String str, String str2, LinkType linkType, int i, Object obj) {
        String str3;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 99;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                str3 = linkLandingPage.text;
                int i5 = 27 / 0;
            } else {
                str3 = linkLandingPage.text;
            }
            int i6 = i3 + 103;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = str3;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtilsCompanion + 81;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                String str4 = linkLandingPage.url;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = linkLandingPage.url;
        }
        if ((i & 4) != 0) {
            linkType = linkLandingPage.type;
        }
        return linkLandingPage.copy(str, str2, linkType);
    }
}
