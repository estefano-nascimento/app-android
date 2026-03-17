package br.com.xpinc.stock.home.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/data/model/Home;", "", "", "Lbr/com/xpinc/stock/home/data/model/Widget;", "widgets", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/home/data/model/Home;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getWidgets"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Home {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final List<Widget> widgets;

    public Home(List<Widget> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.widgets = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<Widget> list = this.widgets;
        StringBuilder sb = new StringBuilder("Home(widgets=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.widgets.hashCode();
            throw null;
        }
        int iHashCode = this.widgets.hashCode();
        int i3 = IsEnabledMessage + 17;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 91 / 0;
        }
        return iHashCode;
    }

    public final List<Widget> getWidgets() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<Widget> list = this.widgets;
        int i4 = i2 + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Home)) {
            int i5 = i2 + 55;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(!Intrinsics.areEqual(this.widgets, ((Home) other).widgets))) {
            return true;
        }
        int i6 = ColorUtils + 69;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final Home copy(List<Widget> widgets) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(widgets, "");
        Home home = new Home(widgets);
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return home;
        }
        throw null;
    }

    public final List<Widget> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<Widget> list = this.widgets;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Home copy$default(Home home, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 73;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            list = home.widgets;
        }
        Home homeCopy = home.copy(list);
        int i4 = IsEnabledMessage + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return homeCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
