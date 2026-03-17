package br.com.xpinc.stock.commons.data.model;

import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/commons/data/model/ServicesLink;", "", "", DynamicLink.Builder.KEY_LINK, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/commons/data/model/ServicesLink;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLink"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServicesLink {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String link;

    public ServicesLink(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.link = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.link;
        StringBuilder sb = new StringBuilder("ServicesLink(link=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.link.hashCode();
        int i4 = ColorUtilsCompanion + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getLink() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.link;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 75;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof ServicesLink)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.link, ((ServicesLink) other).link))) {
            return true;
        }
        int i7 = ColorUtils + 11;
        ColorUtilsCompanion = i7 % 128;
        return i7 % 2 == 0;
    }

    public final ServicesLink copy(String link) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(link, "");
        ServicesLink servicesLink = new ServicesLink(link);
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return servicesLink;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.link;
        int i5 = i2 + 81;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ServicesLink copy$default(ServicesLink servicesLink, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 103;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            int i5 = i4 + 93;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = servicesLink.link;
            if (i6 != 0) {
                int i7 = 90 / 0;
            }
        }
        return servicesLink.copy(str);
    }
}
