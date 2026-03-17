package br.com.xpinc.stock.services.list.presentation.model;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JJ\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0012R\"\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/model/StockServicesItem;", "", "", "title", "subtitle", "icon", "", "status", "Ljava/lang/Class;", "Landroid/app/Activity;", "activityToOpen", "<init>", "(IIILjava/lang/String;Ljava/lang/Class;)V", "component1", "()I", "component2", "component3", "component4", "()Ljava/lang/String;", "component5", "()Ljava/lang/Class;", "copy", "(IIILjava/lang/String;Ljava/lang/Class;)Lbr/com/xpinc/stock/services/list/presentation/model/StockServicesItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getTitle", "getSubtitle", "getIcon", "Ljava/lang/String;", "getStatus", "Ljava/lang/Class;", "getActivityToOpen"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockServicesItem {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Class<? extends Activity> activityToOpen;
    private final int icon;
    private final String status;
    private final int subtitle;
    private final int title;

    public StockServicesItem(int i, int i2, int i3, String str, Class<? extends Activity> cls) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(cls, "");
        this.title = i;
        this.subtitle = i2;
        this.icon = i3;
        this.status = str;
        this.activityToOpen = cls;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.title;
        int i3 = this.subtitle;
        int i4 = this.icon;
        String str = this.status;
        Class<? extends Activity> cls = this.activityToOpen;
        StringBuilder sb = new StringBuilder("StockServicesItem(title=");
        sb.append(i2);
        sb.append(", subtitle=");
        sb.append(i3);
        sb.append(", icon=");
        sb.append(i4);
        sb.append(", status=");
        sb.append(str);
        sb.append(", activityToOpen=");
        sb.append(cls);
        sb.append(")");
        String string = sb.toString();
        int i5 = FlutterError + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.title * 31) + this.subtitle) * 31) + this.icon) * 31) + this.status.hashCode()) * 31) + this.activityToOpen.hashCode();
        int i4 = ColorUtils + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final int getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.title;
        int i6 = i3 + 69;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 27 / 0;
        }
        return i5;
    }

    public final int getSubtitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.subtitle;
        int i6 = i2 + 43;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.icon;
        int i6 = i2 + 113;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Class<? extends Activity> getActivityToOpen() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Class<? extends Activity> cls = this.activityToOpen;
        int i4 = i3 + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return cls;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockServicesItem)) {
            return false;
        }
        StockServicesItem stockServicesItem = (StockServicesItem) other;
        if (this.title != stockServicesItem.title) {
            int i5 = i3 + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.subtitle == stockServicesItem.subtitle) {
            return this.icon == stockServicesItem.icon && Intrinsics.areEqual(this.status, stockServicesItem.status) && Intrinsics.areEqual(this.activityToOpen, stockServicesItem.activityToOpen);
        }
        int i7 = i3 + 85;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final StockServicesItem copy(int title, int subtitle, int icon, String status, Class<? extends Activity> activityToOpen) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(activityToOpen, "");
        StockServicesItem stockServicesItem = new StockServicesItem(title, subtitle, icon, status, activityToOpen);
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockServicesItem;
    }

    public final Class<? extends Activity> component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Class<? extends Activity> cls = this.activityToOpen;
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return cls;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component2() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 91;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0) {
            i = this.subtitle;
            int i5 = 22 / 0;
        } else {
            i = this.subtitle;
        }
        int i6 = i4 + 3;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.title;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockServicesItem copy$default(StockServicesItem stockServicesItem, int i, int i2, int i3, String str, Class cls, int i4, Object obj) {
        int i5;
        int i6 = 2 % 2;
        if ((i4 & 1) != 0) {
            i = stockServicesItem.title;
        }
        int i7 = i;
        if ((i4 & 2) != 0) {
            int i8 = ColorUtils + 121;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = stockServicesItem.subtitle;
                throw null;
            }
            i2 = stockServicesItem.subtitle;
        }
        int i10 = i2;
        if ((i4 & 4) != 0) {
            int i11 = FlutterError + 7;
            ColorUtils = i11 % 128;
            if (i11 % 2 == 0) {
                i5 = stockServicesItem.icon;
                int i12 = 59 / 0;
            } else {
                i5 = stockServicesItem.icon;
            }
            i3 = i5;
        }
        int i13 = i3;
        if ((i4 & 8) != 0) {
            str = stockServicesItem.status;
        }
        String str2 = str;
        if ((i4 & 16) != 0) {
            int i14 = FlutterError + 111;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            cls = stockServicesItem.activityToOpen;
        }
        return stockServicesItem.copy(i7, i10, i13, str2, cls);
    }
}
