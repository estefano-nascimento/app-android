package br.com.xpinc.stock.home.data.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/data/model/Widget;", "", "Lbr/com/xpinc/stock/home/data/model/WidgetKeys;", Constants.KEY, "", Constants.TIMESTAMP, "<init>", "(Lbr/com/xpinc/stock/home/data/model/WidgetKeys;Ljava/lang/Double;)V", "component1", "()Lbr/com/xpinc/stock/home/data/model/WidgetKeys;", "component2", "()Ljava/lang/Double;", "copy", "(Lbr/com/xpinc/stock/home/data/model/WidgetKeys;Ljava/lang/Double;)Lbr/com/xpinc/stock/home/data/model/Widget;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/home/data/model/WidgetKeys;", "getKey", "Ljava/lang/Double;", "getTimestamp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Widget {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final WidgetKeys key;
    private final Double timestamp;

    public Widget(WidgetKeys widgetKeys, Double d) {
        this.key = widgetKeys;
        this.timestamp = d;
    }

    public final String toString() {
        int i = 2 % 2;
        WidgetKeys widgetKeys = this.key;
        Double d = this.timestamp;
        StringBuilder sb = new StringBuilder("Widget(key=");
        sb.append(widgetKeys);
        sb.append(", timestamp=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        WidgetKeys widgetKeys = this.key;
        int iHashCode2 = 0;
        if (widgetKeys == null) {
            int i2 = FlutterError + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = widgetKeys.hashCode();
        }
        Double d = this.timestamp;
        if (d != null) {
            int i4 = FlutterError + 113;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                d.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode2 = d.hashCode();
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final Double getTimestamp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.timestamp;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WidgetKeys getKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.key;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Widget)) {
            int i5 = i3 + 101;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        Widget widget = (Widget) other;
        if (this.key != widget.key) {
            int i6 = i3 + 83;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual((Object) this.timestamp, (Object) widget.timestamp)) {
            return true;
        }
        int i8 = FlutterError + 107;
        IsEnabledMessageCompanion = i8 % 128;
        return i8 % 2 == 0;
    }

    public final Widget copy(WidgetKeys key, Double timestamp) {
        int i = 2 % 2;
        Widget widget = new Widget(key, timestamp);
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return widget;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.timestamp;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WidgetKeys component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        WidgetKeys widgetKeys = this.key;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return widgetKeys;
    }

    public static /* synthetic */ Widget copy$default(Widget widget, WidgetKeys widgetKeys, Double d, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 99;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                WidgetKeys widgetKeys2 = widget.key;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            widgetKeys = widget.key;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError;
            int i5 = i4 + 91;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Double d2 = widget.timestamp;
            int i7 = i4 + 87;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 / 3;
            }
            d = d2;
        }
        return widget.copy(widgetKeys, d);
    }
}
