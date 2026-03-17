package br.com.xpinc.widgets.tabbar.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/domain/model/TabBarNavigation;", "", "", "id", "Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;", "item", "<init>", "(ILbr/com/xpinc/widgets/tabbar/domain/model/TabBar;)V", "component1", "()I", "component2", "()Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;", "copy", "(ILbr/com/xpinc/widgets/tabbar/domain/model/TabBar;)Lbr/com/xpinc/widgets/tabbar/domain/model/TabBarNavigation;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getId", "Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;", "getItem"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TabBarNavigation {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final int id;
    private final TabBar item;

    public TabBarNavigation(int i, TabBar tabBar) {
        Intrinsics.checkNotNullParameter(tabBar, "");
        this.id = i;
        this.item = tabBar;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        TabBar tabBar = this.item;
        StringBuilder sb = new StringBuilder("TabBarNavigation(id=");
        sb.append(i2);
        sb.append(", item=");
        sb.append(tabBar);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        return i3 == 0 ? (i4 >> 56) << this.item.hashCode() : (i4 * 31) + this.item.hashCode();
    }

    public final TabBar getItem() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        TabBar tabBar = this.item;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return tabBar;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 1;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabBarNavigation)) {
            int i2 = ColorUtils + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        TabBarNavigation tabBarNavigation = (TabBarNavigation) other;
        if (this.id == tabBarNavigation.id) {
            return this.item == tabBarNavigation.item;
        }
        int i4 = ColorUtils + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TabBarNavigation copy(int id, TabBar item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        TabBarNavigation tabBarNavigation = new TabBarNavigation(id, item);
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return tabBarNavigation;
    }

    public final TabBar component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        TabBar tabBar = this.item;
        int i4 = i2 + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return tabBar;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 25;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TabBarNavigation copy$default(TabBarNavigation tabBarNavigation, int i, TabBar tabBar, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtils;
        int i5 = i4 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
            i = tabBarNavigation.id;
        }
        if ((i2 & 2) != 0) {
            tabBar = tabBarNavigation.item;
            int i6 = i4 + 105;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return tabBarNavigation.copy(i, tabBar);
    }
}
