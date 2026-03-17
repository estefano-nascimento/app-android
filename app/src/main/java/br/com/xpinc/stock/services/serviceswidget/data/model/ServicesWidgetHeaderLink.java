package br.com.xpinc.stock.services.serviceswidget.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidgetHeaderLink;", "", "", "text", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidgetHeaderLink;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServicesWidgetHeaderLink {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String text;
    private final String url;

    public ServicesWidgetHeaderLink(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.text = str;
        this.url = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.url;
        StringBuilder sb = new StringBuilder("ServicesWidgetHeaderLink(text=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.text.hashCode();
        return i3 == 0 ? (iHashCode + 117) % this.url.hashCode() : (iHashCode * 31) + this.url.hashCode();
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.url;
        }
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 47;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ServicesWidgetHeaderLink)) {
            int i4 = ColorUtilsCompanion + 47;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ServicesWidgetHeaderLink servicesWidgetHeaderLink = (ServicesWidgetHeaderLink) other;
        if (!Intrinsics.areEqual(this.text, servicesWidgetHeaderLink.text)) {
            return false;
        }
        if (Intrinsics.areEqual(this.url, servicesWidgetHeaderLink.url)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 63;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ServicesWidgetHeaderLink copy(String text, String url) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(url, "");
        ServicesWidgetHeaderLink servicesWidgetHeaderLink = new ServicesWidgetHeaderLink(text, url);
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return servicesWidgetHeaderLink;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.url;
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        throw null;
    }

    public static /* synthetic */ ServicesWidgetHeaderLink copy$default(ServicesWidgetHeaderLink servicesWidgetHeaderLink, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 93;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = servicesWidgetHeaderLink.text;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 111;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                str2 = servicesWidgetHeaderLink.url;
                int i6 = 95 / 0;
            } else {
                str2 = servicesWidgetHeaderLink.url;
            }
        }
        return servicesWidgetHeaderLink.copy(str, str2);
    }
}
