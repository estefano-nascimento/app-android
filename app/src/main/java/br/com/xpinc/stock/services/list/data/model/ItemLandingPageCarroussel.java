package br.com.xpinc.stock.services.list.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPageCarroussel;", "", "", "iconIos", "iconAndroid", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPageCarroussel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIconIos", "getIconAndroid", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ItemLandingPageCarroussel {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String description;
    private final String iconAndroid;
    private final String iconIos;
    private final String title;

    public ItemLandingPageCarroussel(String str, String str2, String str3, String str4) {
        this.iconIos = str;
        this.iconAndroid = str2;
        this.title = str3;
        this.description = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ItemLandingPageCarroussel(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str = null;
        }
        str2 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            int i3 = FlutterError + 79;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str3 = null;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 83;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 28 / 0;
            }
            int i7 = 2 % 2;
            str4 = null;
        }
        this(str, str2, str3, str4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.iconIos;
        String str2 = this.iconAndroid;
        String str3 = this.title;
        String str4 = this.description;
        StringBuilder sb = new StringBuilder("ItemLandingPageCarroussel(iconIos=");
        sb.append(str);
        sb.append(", iconAndroid=");
        sb.append(str2);
        sb.append(", title=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0 ? (str = this.iconIos) != null : (str = this.iconIos) != null) {
            iHashCode = str.hashCode();
        } else {
            int i4 = i3 + 113;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 / 4;
            }
            iHashCode = 0;
        }
        String str2 = this.iconAndroid;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.title;
        if (str3 == null) {
            int i6 = IsEnabledMessage + 59;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.description;
        return (((((iHashCode * 31) + iHashCode3) * 31) + iHashCode2) * 31) + (str4 != null ? str4.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIconIos() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.iconIos;
        int i4 = i2 + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getIconAndroid() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.iconAndroid;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 89;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof ItemLandingPageCarroussel)) {
            return false;
        }
        ItemLandingPageCarroussel itemLandingPageCarroussel = (ItemLandingPageCarroussel) other;
        if (!Intrinsics.areEqual(this.iconIos, itemLandingPageCarroussel.iconIos) || !Intrinsics.areEqual(this.iconAndroid, itemLandingPageCarroussel.iconAndroid)) {
            return false;
        }
        if (Intrinsics.areEqual(this.title, itemLandingPageCarroussel.title)) {
            return Intrinsics.areEqual(this.description, itemLandingPageCarroussel.description);
        }
        int i6 = FlutterError + 1;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final ItemLandingPageCarroussel copy(String iconIos, String iconAndroid, String title, String description) {
        int i = 2 % 2;
        ItemLandingPageCarroussel itemLandingPageCarroussel = new ItemLandingPageCarroussel(iconIos, iconAndroid, title, description);
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return itemLandingPageCarroussel;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.iconAndroid;
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.iconIos;
        int i4 = i2 + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ ItemLandingPageCarroussel copy$default(ItemLandingPageCarroussel itemLandingPageCarroussel, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 69;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = itemLandingPageCarroussel.iconIos;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 35;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                str2 = itemLandingPageCarroussel.iconAndroid;
                int i6 = 63 / 0;
            } else {
                str2 = itemLandingPageCarroussel.iconAndroid;
            }
            int i7 = i4 + 31;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 4) != 0) {
            str3 = itemLandingPageCarroussel.title;
        }
        if ((i & 8) != 0) {
            str4 = itemLandingPageCarroussel.description;
        }
        return itemLandingPageCarroussel.copy(str, str2, str3, str4);
    }

    public ItemLandingPageCarroussel() {
        this(null, null, null, null, 15, null);
    }
}
