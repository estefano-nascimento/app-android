package br.com.xpinc.widgets.tabbar.data.model;

import br.com.xpinc.widgets.tabbar.domain.model.TabBar;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u000eR\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b\b\u0010\u0011\"\u0004\b#\u0010$R$\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u00178\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b&\u0010'\"\u0004\b(\u0010)"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/model/TabBarItem;", "", "Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;", "item", "", "title", "image", "", "isIncluded", "<init>", "(Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Z", "copy", "(Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/widgets/tabbar/data/model/TabBarItem;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;", "getItem", "setItem", "(Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;)V", "Ljava/lang/String;", "getTitle", "getImage", "Z", "setIncluded", "(Z)V", "value", "id", "I", "setId", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TabBarItem {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private int id;
    private final String image;
    private boolean isIncluded;
    private transient TabBar item;
    private final String title;

    public TabBarItem(TabBar tabBar, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(tabBar, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.item = tabBar;
        this.title = str;
        this.image = str2;
        this.isIncluded = z;
        this.id = -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TabBarItem(TabBar tabBar, String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                TabBar tabBar2 = TabBar.HOME;
                throw null;
            }
            tabBar = TabBar.HOME;
        }
        if ((i & 8) != 0) {
            int i3 = IsEnabledMessage + 53;
            ColorUtilsCompanion = i3 % 128;
            z = i3 % 2 != 0;
            int i4 = 2 % 2;
        }
        this(tabBar, str, str2, z);
    }

    private final void setId(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.id = i;
            TabBar.Companion companion = TabBar.INSTANCE;
            this.item = TabBar.Companion.ColorUtilsCompanion(i);
        } else {
            this.id = i;
            TabBar.Companion companion2 = TabBar.INSTANCE;
            this.item = TabBar.Companion.ColorUtilsCompanion(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        TabBar tabBar = this.item;
        String str = this.title;
        String str2 = this.image;
        boolean z = this.isIncluded;
        StringBuilder sb = new StringBuilder("TabBarItem(item=");
        sb.append(tabBar);
        sb.append(", title=");
        sb.append(str);
        sb.append(", image=");
        sb.append(str2);
        sb.append(", isIncluded=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setItem(TabBar tabBar) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBar, "");
        this.item = tabBar;
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setIncluded(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.isIncluded = z;
        int i5 = i3 + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final boolean isIncluded() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isIncluded;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.item.hashCode();
        return i3 == 0 ? (((((iHashCode >>> 80) >> this.title.hashCode()) / 102) / this.image.hashCode()) + 119) - UByte$$ExternalSyntheticBackport0.m(this.isIncluded) : (((((iHashCode * 31) + this.title.hashCode()) * 31) + this.image.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isIncluded);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 69 / 0;
        }
        return str;
    }

    public final TabBar getItem() {
        TabBar tabBar;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            tabBar = this.item;
            int i4 = 89 / 0;
        } else {
            tabBar = this.item;
        }
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return tabBar;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.image;
        int i5 = i2 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 41;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof TabBarItem)) {
            return false;
        }
        TabBarItem tabBarItem = (TabBarItem) other;
        if (this.item != tabBarItem.item) {
            int i4 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, tabBarItem.title)) {
            int i6 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.image, tabBarItem.image)) {
            return this.isIncluded == tabBarItem.isIncluded;
        }
        int i7 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 23 / 0;
        }
        return false;
    }

    public final TabBarItem copy(TabBar item, String title, String image, boolean isIncluded) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(image, "");
        TabBarItem tabBarItem = new TabBarItem(item, title, image, isIncluded);
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return tabBarItem;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isIncluded;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.image;
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TabBar component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.item;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TabBarItem copy$default(TabBarItem tabBarItem, TabBar tabBar, String str, String str2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 49;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 97;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            tabBar = tabBarItem.item;
        }
        if ((i & 2) != 0) {
            str = tabBarItem.title;
        }
        if ((i & 4) != 0) {
            int i8 = i4 + 61;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str2 = tabBarItem.image;
        }
        if ((i & 8) != 0) {
            z = tabBarItem.isIncluded;
        }
        return tabBarItem.copy(tabBar, str, str2, z);
    }
}
