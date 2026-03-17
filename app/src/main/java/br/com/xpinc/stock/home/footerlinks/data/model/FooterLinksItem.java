package br.com.xpinc.stock.home.footerlinks.data.model;

import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinksItem;", "", "", "icon", "title", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinksItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getUrl", "iconRef", "getIconRef"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FooterLinksItem {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String icon;
    private final String iconRef;
    private final String title;
    private final String url;

    public FooterLinksItem(String str, String str2, String str3) {
        String string = "";
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.icon = str;
        this.title = str2;
        this.url = str3;
        if (!StringsKt.isBlank(str)) {
            String strReplace$default = StringsKt.replace$default(str, Global.HYPHEN, Global.UNDERSCORE, false, 4, (Object) null);
            StringBuilder sb = new StringBuilder("ic_md_");
            sb.append(strReplace$default);
            string = sb.toString();
            int i = ColorUtils + 11;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
            }
            this.iconRef = string;
        }
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 2 % 2;
        this.iconRef = string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.title;
        String str3 = this.url;
        StringBuilder sb = new StringBuilder("FooterLinksItem(icon=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", url=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.url.hashCode();
        int i4 = ColorUtils + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getUrl() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.url;
            int i4 = 54 / 0;
        } else {
            str = this.url;
        }
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIconRef() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.iconRef;
        int i4 = i2 + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof FooterLinksItem)) {
            int i4 = ColorUtils + 67;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        FooterLinksItem footerLinksItem = (FooterLinksItem) other;
        if (!Intrinsics.areEqual(this.icon, footerLinksItem.icon)) {
            return false;
        }
        if (Intrinsics.areEqual(this.title, footerLinksItem.title)) {
            if (Intrinsics.areEqual(this.url, footerLinksItem.url)) {
                return true;
            }
            int i5 = IsEnabledMessageCompanion + 23;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = ColorUtils + 119;
        int i8 = i7 % 128;
        IsEnabledMessageCompanion = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 73;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final FooterLinksItem copy(String icon, String title, String url) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(url, "");
        FooterLinksItem footerLinksItem = new FooterLinksItem(icon, title, url);
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return footerLinksItem;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.url;
        int i4 = i3 + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public static /* synthetic */ FooterLinksItem copy$default(FooterLinksItem footerLinksItem, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 73;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = footerLinksItem.icon;
            int i5 = i4 + 47;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = ColorUtils;
            int i8 = i7 + 41;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            String str4 = footerLinksItem.title;
            int i10 = i7 + 9;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            str2 = str4;
        }
        if ((i & 4) != 0) {
            int i12 = ColorUtils + 29;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            str3 = footerLinksItem.url;
        }
        return footerLinksItem.copy(str, str2, str3);
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.icon;
        int i4 = i2 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }
}
