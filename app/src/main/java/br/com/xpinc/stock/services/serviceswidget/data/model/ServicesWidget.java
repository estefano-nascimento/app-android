package br.com.xpinc.stock.services.serviceswidget.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;", "", "", "title", "", "Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidgetItem;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServicesWidget {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<ServicesWidgetItem> items;
    private final String title;

    public ServicesWidget(String str, List<ServicesWidgetItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.items = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        List<ServicesWidgetItem> list = this.items;
        StringBuilder sb = new StringBuilder("ServicesWidget(title=");
        sb.append(str);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 43 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.items.hashCode();
        int i4 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        return str;
    }

    public final List<ServicesWidgetItem> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<ServicesWidgetItem> list = this.items;
        int i5 = i2 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 3;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ServicesWidget)) {
            return false;
        }
        ServicesWidget servicesWidget = (ServicesWidget) other;
        if (!Intrinsics.areEqual(this.title, servicesWidget.title) || !Intrinsics.areEqual(this.items, servicesWidget.items)) {
            return false;
        }
        int i4 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return true;
    }

    public final ServicesWidget copy(String title, List<ServicesWidgetItem> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(items, "");
        ServicesWidget servicesWidget = new ServicesWidget(title, items);
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return servicesWidget;
    }

    public final List<ServicesWidgetItem> component2() {
        List<ServicesWidgetItem> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.items;
            int i4 = 53 / 0;
        } else {
            list = this.items;
        }
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServicesWidget copy$default(ServicesWidget servicesWidget, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 27;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 19;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = servicesWidget.title;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                List<ServicesWidgetItem> list2 = servicesWidget.items;
                throw null;
            }
            list = servicesWidget.items;
        }
        ServicesWidget servicesWidgetCopy = servicesWidget.copy(str, list);
        int i9 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return servicesWidgetCopy;
    }
}
